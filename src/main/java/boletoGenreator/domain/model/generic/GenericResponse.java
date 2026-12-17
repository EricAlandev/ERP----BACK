package boletoGenreator.domain.model.generic;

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
public class GenericResponse {
    private String code;
    private String message;

    public static GenericResponse from(String code, String message){

        return GenericResponse.builder()
        .code(code)
        .message(message)
        .build();
    }
}
