package org.ong.dryforest.modules.person;

import org.jspecify.annotations.Nullable;
import org.ong.dryforest.modules.site.Site;
import org.springframework.stereotype.Component;

@Component
public class PersonMapper {

    public PersonDTO toDTO(Person person) {

        PersonDTO dto = new PersonDTO();

        dto.setId(person.getId());
        dto.setCin(person.getCin());
        dto.setLastName(person.getLastName());
        dto.setFirstName(person.getFirstName());
        dto.setEmail(person.getEmail());
        dto.setPhoneNumber(person.getPhoneNumber());
        dto.setAddress(person.getAddress());
        dto.setSalary(person.getSalary());
        dto.setGender(person.getGender());

        dto.setSiteId(
                person.getSite() != null
                        ? person.getSite().getId()
                        : null
        );

        dto.setCreatedAt(person.getCreatedAt());
        dto.setUpdatedAt(person.getUpdatedAt());

        return dto;
    }

    public Person toEntity(
            PersonDTO dto,
            @Nullable Site site
    ) {

        Person person = new Person();

        person.setCin(dto.getCin().trim());
        person.setLastName(normalizeOptionalValue(dto.getLastName()));
        person.setFirstName(dto.getFirstName());
        person.setEmail(dto.getEmail());
        person.setPhoneNumber(normalizeOptionalValue(dto.getPhoneNumber()));
        person.setAddress(normalizeOptionalValue(dto.getAddress()));
        person.setGender(dto.getGender());
        person.setSalary(dto.getSalary());
        person.setSite(site);

        return person;
    }

    public void updateEntity(
            Person person,
            PersonDTO dto,
            @Nullable Site site
    ) {

        person.setCin(dto.getCin().trim());
        person.setLastName(normalizeOptionalValue(dto.getLastName()));
        person.setFirstName(dto.getFirstName());
        person.setEmail(dto.getEmail());
        person.setPhoneNumber(normalizeOptionalValue(dto.getPhoneNumber()));
        person.setAddress(normalizeOptionalValue(dto.getAddress()));
        person.setGender(dto.getGender());
        person.setSalary(dto.getSalary());
        person.setSite(site);
    }

    @Nullable
    private String normalizeOptionalValue(@Nullable String value) {

        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }
}