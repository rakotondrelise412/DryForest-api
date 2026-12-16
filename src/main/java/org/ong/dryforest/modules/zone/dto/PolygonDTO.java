
package org.ong.dryforest.modules.zone.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PolygonDTO {

    @NotBlank(message = "Le type de géométrie est obligatoire.")
    @Pattern(
            regexp = "Polygon",
            message = "Le type de géométrie doit être Polygon."
    )
    private String type;

    @NotEmpty(message = "Les coordonnées du polygone sont obligatoires.")
    private List<
            @NotNull
            @Size(min = 4, message = "Chaque anneau doit contenir au moins 4 positions.")
            @Valid
                    List<
                            @NotNull
                            @Size(
                                    min = 2,
                                    max = 2,
                                    message = "Chaque position doit contenir exactement 2 coordonnées."
                            )
                            @Valid
                                    List<@NotNull Double>
                            >
            > coordinates;
}
