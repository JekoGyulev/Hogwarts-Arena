package main.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.URL;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class EditProfileRequest {
    @NotBlank
    @Size(min = 6, max = 12)
    private String username;
    @NotBlank
    @URL
    private String avatarUrl;
}
