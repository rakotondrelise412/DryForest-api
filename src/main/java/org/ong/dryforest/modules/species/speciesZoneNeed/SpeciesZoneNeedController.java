package org.ong.dryforest.modules.species.speciesZoneNeed;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/species-zone-needs")
@RequiredArgsConstructor
public class SpeciesZoneNeedController {

    private final SpeciesZoneNeedService service;

    @GetMapping
    @PreAuthorize("hasAuthority('REFERENCE_READ')")
    public List<SpeciesZoneNeedDTO> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('REFERENCE_READ')")
    public SpeciesZoneNeedDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/uuid/{uuid}")
    @PreAuthorize("hasAuthority('REFERENCE_READ')")
    public SpeciesZoneNeedDTO findByUuid(
            @PathVariable UUID uuid
    ) {
        return service.findByUuid(uuid);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('REFERENCE_CREATE')")
    public SpeciesZoneNeedDTO create(
            @RequestBody SpeciesZoneNeedDTO dto
    ) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('REFERENCE_UPDATE')")
    public SpeciesZoneNeedDTO update(
            @PathVariable Long id,
            @RequestBody SpeciesZoneNeedDTO dto
    ) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('REFERENCE_DELETE')")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @GetMapping("/species/{idSpecies}")
    @PreAuthorize("hasAuthority('REFERENCE_READ')")
    public List<SpeciesZoneNeedDTO> findBySpecies(
            @PathVariable Long idSpecies
    ) {
        return service.findBySpecies(idSpecies);
    }

    @GetMapping("/zone-need/{idZoneNeed}")
    @PreAuthorize("hasAuthority('REFERENCE_READ')")
    public List<SpeciesZoneNeedDTO> findByZoneNeed(
            @PathVariable Long idZoneNeed
    ) {
        return service.findByZoneNeed(idZoneNeed);
    }
}

