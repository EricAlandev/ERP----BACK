package boletoGenreator.useCases.service.auth;

import java.time.LocalDateTime;
import java.util.UUID;

import boletoGenreator.infrastructure.errors.GenericException;
import boletoGenreator.infrastructure.repository.user.UserRefreshTokenRepository;
import boletoGenreator.useCases.UseCase;
import boletoGenreator.useCases.entity.user.EntityUserRefreshToken;
import boletoGenreator.useCases.service.jwt.JwtAuthorization;
import lombok.Value;

public class RefreshUseCase implements UseCase<RefreshUseCase.InputValues, RefreshUseCase.OutPutValues> {

    private final UserRefreshTokenRepository userRefreshTokenRepository;
    private final JwtAuthorization jwtAuthorization;

    public RefreshUseCase(UserRefreshTokenRepository userRefreshTokenRepository, JwtAuthorization jwtAuthorization){
        this.userRefreshTokenRepository = userRefreshTokenRepository;
        this.jwtAuthorization = jwtAuthorization;
    }

    @Override 
    public OutPutValues execute(InputValues input){
        UUID parsedRefreshToken = parseToUUID(input.getRefreshToken());

        EntityUserRefreshToken refresh = userRefreshTokenRepository.findByRefreshToken(parsedRefreshToken)
        .orElseThrow(() -> new GenericException("incorrect refresh token"));

        if(LocalDateTime.now().isAfter(refresh.getExpirationDate())){
            throw new GenericException("Refresh token its expired");
        }

        if(refresh.getRevoked()){
            throw new GenericException("Refresh token its revoked");
        }

        String newToken = jwtAuthorization.createToken(refresh.getUserRefreshToken().getId());
        
        return new OutPutValues(newToken);
    }

    @Value 
    public static class InputValues implements UseCase.InputValues{
        private String refreshToken;
    }

    @Value 
    public static class OutPutValues implements UseCase.OutPutValues{
        private String newToken;
    }

    public UUID parseToUUID(String refreshToken) throws GenericException{
        try {
            return UUID.fromString(refreshToken);
        } catch (Exception e) {
            throw new GenericException("Error parsing token to UUID" + e);
        }
    }
}
