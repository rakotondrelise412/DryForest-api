
package org.ong.dryforest.modules.person;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.ong.dryforest.shared.search.SearchResult;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/persons")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;


    @GetMapping
    public SearchResult<PersonDTO> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return personService.findAll(page, size);
    }


    @GetMapping("/{id}")
    public PersonDTO findById(
            @PathVariable Long id
    ) {
        return personService.findById(id);
    }


    @PostMapping("/search")
    public SearchResult<PersonDTO> search(
            @RequestBody PersonSearchQuery request
    ) {
        return personService.search(request);
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PersonDTO create(
            @Valid @RequestBody PersonDTO dto
    ) {
        return personService.create(dto);
    }


    @PutMapping("/{id}")
    public PersonDTO update(
            @PathVariable Long id,
            @Valid @RequestBody PersonDTO dto
    ) {
        return personService.update(id, dto);
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Long id
    ) {
        personService.delete(id);
    }
}
