
package org.ong.dryforest.modules.person;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.ong.dryforest.enums.Gender;
import org.ong.dryforest.shared.base.AbstractTimestamps;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@NullMarked
public class PersonDTO extends AbstractTimestamps {

    @Nullable
    private Long id;

    @Nullable
    private String lastName;

    @NotBlank
    private String firstName;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(max = 12)
    private String cin;

    @Nullable
    private String phoneNumber;

    @Nullable
    private String address;

    @NotNull
    @PositiveOrZero
    private Long salary;

    @NotNull
    private Gender gender;

    @Nullable
    private Long siteId;
}
