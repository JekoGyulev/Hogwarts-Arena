package main.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import main.model.House;
import main.model.WizardAlignment;
import org.hibernate.validator.constraints.URL;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class RegisterRequest {
    @Size(min = 6, max = 12)
    @NotBlank
    private String username;
    @NotBlank
    @Size(min = 6, max = 6)
    private String password;
    @URL
    @NotBlank
    private String avatarUrl;
    @NotNull
    private House house;
    @NotNull
    private WizardAlignment alignment;
}
