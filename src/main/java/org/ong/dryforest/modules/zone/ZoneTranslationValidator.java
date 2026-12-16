
package org.ong.dryforest.modules.zone;

import lombok.RequiredArgsConstructor;
import org.ong.dryforest.enums.Locale;
import org.ong.dryforest.modules.zone.dto.ZoneTranslationDTO;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class ZoneTranslationValidator {

    private final ZoneRepository zoneRepository;

    public void validateUniqueTranslationsForCreate(
            List<ZoneTranslationDTO> translations
    ) {

        validateTranslations(translations);
        validateFrenchRequired(translations);

        for (ZoneTranslationDTO dto : translations) {

            String name = dto.getName().trim();

            if (zoneRepository.existsDuplicateTranslation(
                    name,
                    dto.getLocale()
            )) {

                throw new IllegalArgumentException(
                        "Le nom '" + name
                                + "' existe déjà pour une zone "
                                + "dans la langue " + dto.getLocale() + "."
                );
            }
        }
    }

    public void validateUniqueTranslationsForUpdate(
            Zone zone,
            List<ZoneTranslationDTO> translations,
            Long zoneId
    ) {

        validateTranslations(translations);

        for (ZoneTranslationDTO dto : translations) {

            String name = dto.getName().trim();

            ZoneTranslation existing = zone.getTranslations()
                    .stream()
                    .filter(t -> t.getLocale() == dto.getLocale())
                    .findFirst()
                    .orElse(null);

            if (existing != null
                    && existing.getName().trim().equalsIgnoreCase(name)) {

                continue;
            }

            if (zoneRepository.existsDuplicateTranslationForUpdate(
                    name,
                    dto.getLocale(),
                    zoneId
            )) {

                throw new IllegalArgumentException(
                        "Le nom '" + name
                                + "' existe déjà pour une autre zone "
                                + "dans la langue " + dto.getLocale() + "."
                );
            }
        }
    }

    public void validateMergedTranslations(Zone zone) {

        boolean hasFrench = zone.getTranslations()
                .stream()
                .anyMatch(t -> t.getLocale() == Locale.FR);

        if (!hasFrench) {
            throw new IllegalArgumentException(
                    "La traduction française (FR) est obligatoire."
            );
        }
    }

    private void validateFrenchRequired(
            List<ZoneTranslationDTO> translations
    ) {

        boolean hasFrench = translations.stream()
                .anyMatch(t -> t.getLocale() == Locale.FR);

        if (!hasFrench) {
            throw new IllegalArgumentException(
                    "La traduction française (FR) est obligatoire."
            );
        }
    }

    private void validateTranslations(
            List<ZoneTranslationDTO> translations
    ) {

        Set<Locale> locales = new HashSet<>();

        for (ZoneTranslationDTO dto : translations) {

            if (!locales.add(dto.getLocale())) {

                throw new IllegalArgumentException(
                        "Une seule traduction par langue est autorisée : "
                                + dto.getLocale()
                );
            }
        }
    }
}
