package boletoGenreator.domain.model.users;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Profession {

    @NotBlank(message = "Profession ID is required")
    private String idProfessionId;

    @NotBlank(message = "Job is required")
    private String job;

    private String jobDescription;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be greater than zero")
    private String salary;

    @NotBlank(message = "Type of user is required")
    @Pattern(regexp = "[CP]", message = "Type of user must be either 'C' or 'P'")
    private String typeUser;
}