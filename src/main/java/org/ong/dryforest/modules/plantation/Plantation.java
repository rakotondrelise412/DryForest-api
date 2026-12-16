package org.ong.dryforest.modules.plantation;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ong.dryforest.modules.plot.SubPlot;
import org.ong.dryforest.modules.reforestation.Reforestation;
import org.ong.dryforest.modules.species.Species;
import org.ong.dryforest.shared.base.AbstractEntity;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(
        name = "plantations",
        indexes = {
                @Index(columnList = "date")
        }
)
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Plantation extends AbstractEntity {

    @Column(name = "plant_number", unique = true)
    private String plantNumber;

    @Column(name = "date")
    private LocalDate date;

    @Column(name = "diameter")
    private Double diameter = 0.0d;

    @Column(name = "height")
    private Double height = 0.0d;

    @Column(name = "carbon_sequestered")
    private Double carbonSequestered = 0.0d;

    @Column(name = "image")
    private String image;

    @Column(name = "status")
    private Boolean status = false;

    @Column(name = "uuid", columnDefinition = "uuid", unique = true)
    private UUID uuid;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reforestation_id")
    private Reforestation reforestation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "species_id")
    private Species species;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sub_plot_id")
    private SubPlot subPlot;
}