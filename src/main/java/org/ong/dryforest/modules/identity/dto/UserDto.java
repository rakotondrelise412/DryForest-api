
package org.ong.dryforest.modules.identity.dto;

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
import org.ong.dryforest.enums.Role;
import org.ong.dryforest.shared.base.AbstractTimestamps;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@NullMarked
public class UserDto extends AbstractTimestamps {

        @Nullable
        private Long id;

        @NotBlank
        private String username;

        @Nullable
        private String password;

        @NotBlank
        private String firstName;

        @Nullable
        private String lastName;

        @NotBlank
        @Email
        private String email;

        @NotBlank
        @Size(max = 12)
        private String cin;

        @NotNull
        private Gender gender;

        @NotBlank
        private String phoneNumber;

        @Nullable
        private String address;

        @NotNull
        @PositiveOrZero
        private Long salary;

        @Nullable
        private Long siteId;

        @NotNull
        private Role role;
}
