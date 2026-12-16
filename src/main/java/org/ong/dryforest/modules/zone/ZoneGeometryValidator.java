
package org.ong.dryforest.modules.zone;

import org.locationtech.jts.geom.Coordinate;
import org.locationtech.jts.geom.GeometryFactory;
import org.locationtech.jts.geom.LinearRing;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.operation.valid.IsValidOp;
import org.ong.dryforest.modules.zone.dto.PolygonDTO;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ZoneGeometryValidator {

    private static final double MIN_LONGITUDE = -180.0;
    private static final double MAX_LONGITUDE = 180.0;

    private static final double MIN_LATITUDE = -90.0;
    private static final double MAX_LATITUDE = 90.0;

    private final GeometryFactory geometryFactory =
            new GeometryFactory();

    public Polygon validateAndConvert(PolygonDTO dto) {

        if (!"Polygon".equals(dto.getType())) {
            throw new IllegalArgumentException(
                    "Le type de géométrie doit être Polygon."
            );
        }

        List<List<List<Double>>> rings = dto.getCoordinates();

        LinearRing[] linearRings = new LinearRing[rings.size()];

        for (int ringIndex = 0;
             ringIndex < rings.size();
             ringIndex++) {

            List<List<Double>> points = rings.get(ringIndex);

            Coordinate[] coordinates = new Coordinate[points.size()];

            for (int i = 0; i < points.size(); i++) {
                coordinates[i] = toCoordinate(points.get(i));
            }

            Coordinate first = coordinates[0];
            Coordinate last = coordinates[coordinates.length - 1];

            if (!first.equals2D(last)) {
                throw new IllegalArgumentException(
                        "Le premier et le dernier point de chaque anneau "
                                + "doivent être identiques."
                );
            }

            linearRings[ringIndex] =
                    geometryFactory.createLinearRing(coordinates);
        }

        Polygon polygon = geometryFactory.createPolygon(
                linearRings[0],
                java.util.Arrays.copyOfRange(
                        linearRings,
                        1,
                        linearRings.length
                )
        );
        polygon.setSRID(4326);

        IsValidOp validity = new IsValidOp(polygon);

        if (!validity.isValid()) {
            throw new IllegalArgumentException(
                    "Polygone invalide : "
                            + validity.getValidationError().getMessage()
            );
        }

        if (polygon.isEmpty() || polygon.getArea() <= 0) {
            throw new IllegalArgumentException(
                    "Le polygone doit avoir une superficie non nulle."
            );
        }

        return polygon;
    }

    private Coordinate toCoordinate(List<Double> point) {

        double longitude = point.get(0);
        double latitude = point.get(1);

        validateLongitude(longitude);
        validateLatitude(latitude);

        return new Coordinate(longitude, latitude);
    }

    private void validateLongitude(double longitude) {

        if (!Double.isFinite(longitude)
                || longitude < MIN_LONGITUDE
                || longitude > MAX_LONGITUDE) {

            throw new IllegalArgumentException(
                    "La longitude doit être un nombre fini "
                            + "compris entre -180 et 180."
            );
        }
    }

    private void validateLatitude(double latitude) {

        if (!Double.isFinite(latitude)
                || latitude < MIN_LATITUDE
                || latitude > MAX_LATITUDE) {

            throw new IllegalArgumentException(
                    "La latitude doit être un nombre fini "
                            + "compris entre -90 et 90."
            );
        }
    }
}
