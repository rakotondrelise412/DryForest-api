
package org.ong.dryforest.modules.zone.zoneNeed;

import lombok.RequiredArgsConstructor;
import org.ong.dryforest.enums.Locale;
import org.ong.dryforest.modules.zone.zoneNeed.dto.ZoneNeedTranslationDTO;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class ZoneNeedTranslationValidator {

    private final ZoneNeedRepository zoneNeedRepository;

    public void validateUniqueTranslationsForCreate(
            List<ZoneNeedTranslationDTO> translations
    ) {

        validateLocales(translations);

        for (ZoneNeedTranslationDTO dto : translations) {

            String name = dto.getName().trim();

            if (zoneNeedRepository.existsDuplicateTranslation(
                    name,
                    dto.getLocale()
            )) {
                throw new IllegalArgumentException(
                        "Le nom '" + name
                                + "' existe déjà pour la langue "
                                + dto.getLocale()
                );
            }
        }
    }

    public void validateUniqueTranslationsForUpdate(
            ZoneNeed zoneNeed,
            List<ZoneNeedTranslationDTO> translations,
            Long zoneNeedId
    ) {

        validateLocales(translations);

        for (ZoneNeedTranslationDTO dto : translations) {

            String name = dto.getName().trim();

            ZoneNeedTranslation existingTranslation =
                    zoneNeed.getTranslations()
                            .stream()
                            .filter(t -> t.getLocale() == dto.getLocale())
                            .findFirst()
                            .orElse(null);

            if (existingTranslation != null
                    && existingTranslation.getName().trim()
                    .equalsIgnoreCase(name)) {
                continue;
            }

            if (zoneNeedRepository.existsDuplicateTranslationForUpdate(
                    name,
                    dto.getLocale(),
                    zoneNeedId
            )) {
                throw new IllegalArgumentException(
                        "Le nom '" + name
                                + "' existe déjà dans un autre besoin "
                                + "pour la langue " + dto.getLocale()
                );
            }
        }
    }

    public void ensureFrenchTranslation(ZoneNeed zoneNeed) {

        boolean frenchExists = zoneNeed.getTranslations()
                .stream()
                .anyMatch(t ->
                        t.getLocale() == Locale.FR
                                && !t.getName().isBlank()
                );

        if (!frenchExists) {
            throw new IllegalArgumentException(
                    "La traduction française (FR) est obligatoire."
            );
        }
    }

    private void validateLocales(
            List<ZoneNeedTranslationDTO> translations
    ) {

        Set<Locale> locales = new HashSet<>();

        for (ZoneNeedTranslationDTO dto : translations) {

            if (!locales.add(dto.getLocale())) {
                throw new IllegalArgumentException(
                        "La langue " + dto.getLocale()
                                + " est présente plusieurs fois."
                );
            }
        }
    }
}
