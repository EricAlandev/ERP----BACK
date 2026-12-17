package boletoGenreator.domain.model.InAndOut.register;

import java.util.List;

import boletoGenreator.domain.model.users.Profession;
import jakarta.validation.constraints.NotEmpty;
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
public class FullRegisterRequest {

    @NotEmpty(message = "The professions list cannot be empty")
    private List<Profession> professions;
}
