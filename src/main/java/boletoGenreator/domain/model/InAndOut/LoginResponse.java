package boletoGenreator.domain.model.InAndOut;

import java.util.List;
import java.util.UUID;

import boletoGenreator.useCases.entity.user.EntityUser;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private String email;
    private String token;
    private UUID refreshToken;
    private List<String> permissions;
    
    public static LoginResponse from(EntityUser user, String token, UUID refreshToken, List<String> permissions){

        return LoginResponse.builder()
            .email(user.getEmail())
            .token(token)
            .refreshToken(refreshToken)
            .permissions(permissions)
            .build();
    }
}
