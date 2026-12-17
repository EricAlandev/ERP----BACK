package boletoGenreator.domain.model.InAndOut.register;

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
public class ResumeRegisterResponse {
    public Long code;
    public String message;
    public Long userId;

    public static ResumeRegisterResponse from(Long code, String message,Long userId){

        return ResumeRegisterResponse.builder()
        .code(code)
        .message(message)
        .userId(userId)
        .build();
    }
}
