
package org.ong.dryforest.modules.zone.zoneType;

import lombok.RequiredArgsConstructor;
import org.ong.dryforest.enums.Locale;
import org.ong.dryforest.modules.zone.zoneType.dto.ZoneTypeTranslationDTO;
import org.ong.dryforest.shared.exceptions.ApiException;
import org.ong.dryforest.shared.exceptions.ErrorCode;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.BiPredicate;

@Component
@RequiredArgsConstructor
public class ZoneTypeTranslationValidator {

    private final ZoneTypeRepository zoneTypeRepository;

    public void validateForCreate(
            List<ZoneTypeTranslationDTO> translations
    ) {
        validateTranslations(
                translations,
                zoneTypeRepository::existsTranslationName
        );
    }

    public void validateForUpdate(
            Long zoneTypeId,
            List<ZoneTypeTranslationDTO> translations
    ) {
        validateTranslations(
                translations,
                (locale, name) ->
                        zoneTypeRepository.existsTranslationNameForOtherZoneType(
                                locale,
                                name,
                                zoneTypeId
                        )
        );
    }

    private void validateTranslations(
            List<ZoneTypeTranslationDTO> translations,
            BiPredicate<Locale, String> nameExists
    ) {
        validateFrenchTranslation(translations);

        Set<Locale> locales = new HashSet<>();
        Set<String> names = new HashSet<>();

        for (ZoneTypeTranslationDTO dto : translations) {

            if (!StringUtils.hasText(dto.getName())) {
                continue;
            }

            if (!locales.add(dto.getLocale())) {
                throw new ApiException(
                        HttpStatus.CONFLICT,
                        ErrorCode.ZONE_TYPE_TRANSLATION_LOCALE_DUPLICATED,
                        "Duplicate translation locale: " + dto.getLocale()
                );
            }

            String name = normalize(dto.getName(), dto.getLocale());

            if (!names.add(name)) {
                throw new ApiException(
                        HttpStatus.CONFLICT,
                        ErrorCode.ZONE_TYPE_TRANSLATION_ALREADY_EXISTS,
                        "Duplicate translation name: " + dto.getName()
                );
            }

            if (nameExists.test(dto.getLocale(), dto.getName().trim())) {
                throw new ApiException(
                        HttpStatus.CONFLICT,
                        ErrorCode.ZONE_TYPE_TRANSLATION_ALREADY_EXISTS,
                        "Translation name already exists: " + dto.getName()
                );
            }
        }
    }

    private void validateFrenchTranslation(
            List<ZoneTypeTranslationDTO> translations
    ) {
        boolean hasFrench = translations.stream()
                .anyMatch(this::isValidFrenchTranslation);

        if (!hasFrench) {
            throw new ApiException(
                    HttpStatus.BAD_REQUEST,
                    ErrorCode.ZONE_TYPE_FRENCH_TRANSLATION_REQUIRED,
                    "A French translation is required"
            );
        }
    }

    private boolean isValidFrenchTranslation(
            ZoneTypeTranslationDTO dto
    ) {
        return dto.getLocale() == Locale.FR
                && StringUtils.hasText(dto.getName());
    }

    private String normalize(String name, Locale locale) {
        return locale.name() + ":"
                + name.trim().toLowerCase(java.util.Locale.ROOT);
    }
}
