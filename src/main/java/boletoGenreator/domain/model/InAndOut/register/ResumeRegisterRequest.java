package boletoGenreator.domain.model.InAndOut.register;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResumeRegisterRequest {

    @NotNull(message = "Email cannot be null")
    @NotBlank(message = "Email cannot be blank")
    @NotEmpty(message = "Email cannot be empty")
    public String email;

    @NotNull(message = "Password cannot be null")
    @NotBlank(message = "Password cannot be blank")
    @NotEmpty(message = "Password cannot be empty")
    public String password;

    @NotNull(message = "BirthDay cannot be null")
    @NotBlank(message = "BirthDay cannot be blank")
    @NotEmpty(message = "BirthDay cannot be empty")
    public String birthday;

    @NotNull(message = "Type of user cannot be null")
    @NotBlank(message = "Type of user cannot be blank")
    @NotEmpty(message = "Type of user cannot be empty")
    public String typeUser;

    @NotNull(message = "Cic cannot be null")
    @NotBlank(message = "Cic cannot be blank")
    @NotEmpty(message = "Cic cannot be empty")
    public String cic;

    public String gender;

    @NotNull(message = "Adress cannot be null")
    @NotBlank(message = "Adress cannot be blank")
    @NotEmpty(message = "Adress cannot be empty")
    public String adress;

    @NotNull(message = "Neighborhood cannot be null")
    @NotBlank(message = "Neighborhood cannot be blank")
    @NotEmpty(message = "Neighborhood cannot be empty")
    public String neighborhood;
 
    @NotNull(message = "State cannot be null")
    @NotBlank(message = "State cannot be blank")
    @NotEmpty(message = "State cannot be empty")
    public String state;

    @NotNull(message = "Cep cannot be null")
    @NotBlank(message = "Cep cannot be blank")
    @NotEmpty(message = "Cep cannot be empty")
    public String cep;
}
