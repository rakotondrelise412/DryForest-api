
package org.ong.dryforest.modules.zone.zoneNeed;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.ong.dryforest.modules.zone.zoneNeed.dto.ZoneNeedDTO;
import org.ong.dryforest.shared.search.SearchResult;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/zone-needs")
@RequiredArgsConstructor
public class ZoneNeedController {

    private final ZoneNeedService zoneNeedService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ZoneNeedDTO create(
            @Valid @RequestBody ZoneNeedDTO dto
    ) {
        return zoneNeedService.create(dto);
    }

    @GetMapping
    public Page<ZoneNeedDTO> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.DESC, "createdAt")
        );

        return zoneNeedService.findAll(pageable);
    }

    @PostMapping("/search")
    public SearchResult<ZoneNeedDTO> search(
            @RequestBody ZoneNeedSearchQuery query
    ) {
        return zoneNeedService.search(query);
    }

    @GetMapping("/{uuid}")
    public ZoneNeedDTO findByUuid(
            @PathVariable UUID uuid
    ) {
        return zoneNeedService.findByUuid(uuid);
    }

    @PutMapping("/{uuid}")
    public ZoneNeedDTO update(
            @PathVariable UUID uuid,
            @Valid @RequestBody ZoneNeedDTO dto
    ) {
        return zoneNeedService.update(uuid, dto);
    }

    @DeleteMapping("/{uuid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable UUID uuid
    ) {
        zoneNeedService.delete(uuid);
    }
}
