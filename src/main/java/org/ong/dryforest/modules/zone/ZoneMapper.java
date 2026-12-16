
package org.ong.dryforest.modules.zone;

import lombok.RequiredArgsConstructor;
import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.Polygon;
import org.ong.dryforest.modules.zone.dto.PolygonDTO;
import org.ong.dryforest.modules.zone.dto.ZoneDTO;
import org.ong.dryforest.modules.zone.dto.ZoneTranslationDTO;
import org.ong.dryforest.shared.utils.ServiceUtils;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class ZoneMapper {

    private final ZoneGeometryValidator geometryValidator;

    public ZoneDTO toDTO(Zone entity) {

        Objects.requireNonNull(entity, "Zone must not be null");

        var id = ServiceUtils.requireId(
                entity.getId(),
                "Zone ID must not be null"
        );

        ZoneDTO dto = new ZoneDTO();

        dto.setId(id);
        UUID uuid = Objects.requireNonNull(
                entity.getUuid(),
                "Zone UUID must not be null"
        );

        dto.setUuid(uuid);
        dto.setArea(entity.getArea());

        dto.setTypeZoneId(
                ServiceUtils.requireId(
                        entity.getTypeZone().getId(),
                        "TypeZone ID must not be null"
                )
        );

        dto.setSiteId(
                ServiceUtils.requireId(
                        entity.getSite().getId(),
                        "Site ID must not be null"
                )
        );

        if (entity.getGeom() != null) {
            dto.setGeom(polygonToDTO(entity.getGeom()));
        }

        dto.setTranslations(
                entity.getTranslations()
                        .stream()
                        .map(this::translationToDTO)
                        .toList()
        );

        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());

        return dto;
    }

    public Zone toEntity(ZoneDTO dto) {

        Zone zone = new Zone();

        zone.setArea(dto.getArea());

        zone.setGeom(
                geometryValidator.validateAndConvert(dto.getGeom())
        );

        return zone;
    }

    public ZoneTranslationDTO translationToDTO(
            ZoneTranslation translation
    ) {

        var id = ServiceUtils.requireId(
                translation.getId(),
                "ZoneTranslation ID must not be null"
        );

        ZoneTranslationDTO dto = new ZoneTranslationDTO(
                id,
                translation.getLocale(),
                translation.getName()
        );

        dto.setCreatedAt(translation.getCreatedAt());
        dto.setUpdatedAt(translation.getUpdatedAt());

        return dto;
    }

    public ZoneTranslation toTranslation(
            Zone zone,
            ZoneTranslationDTO dto
    ) {

        ZoneTranslation translation = new ZoneTranslation();

        translation.setZone(zone);
        translation.setLocale(dto.getLocale());
        translation.setName(dto.getName().trim());

        return translation;
    }

    public PolygonDTO polygonToDTO(Polygon polygon) {

        List<List<List<Double>>> rings = new ArrayList<>();

        rings.add(
                coordinatesToList(
                        polygon.getExteriorRing().getCoordinates()
                )
        );

        for (int i = 0; i < polygon.getNumInteriorRing(); i++) {

            rings.add(
                    coordinatesToList(
                            polygon.getInteriorRingN(i).getCoordinates()
                    )
            );
        }

        return new PolygonDTO(
                "Polygon",
                rings
        );
    }

    private List<List<Double>> coordinatesToList(
            Coordinate[] coordinates
    ) {

        List<List<Double>> points = new ArrayList<>();

        for (Coordinate coordinate : coordinates) {

            points.add(
                    List.of(
                            coordinate.getX(),
                            coordinate.getY()
                    )
            );
        }

        return points;
    }

    public Polygon toPolygon(PolygonDTO dto) {
        return geometryValidator.validateAndConvert(dto);
    }
}
