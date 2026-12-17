package boletoGenreator.useCases.service.inAndOut;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;

import boletoGenreator.domain.model.InAndOut.LoginData;
import boletoGenreator.infrastructure.errors.GenericException;
import boletoGenreator.infrastructure.repository.permissions.PermissionRepository;
import boletoGenreator.infrastructure.repository.user.UserRefreshTokenRepository;
import boletoGenreator.infrastructure.repository.user.UserRepository;
import boletoGenreator.useCases.UseCase;
import boletoGenreator.useCases.entity.user.EntityUser;
import boletoGenreator.useCases.entity.user.EntityUserRefreshToken;
import boletoGenreator.useCases.service.jwt.JwtAuthorization;
import jakarta.transaction.Transactional;
import lombok.Value;

@Service
public class LoginUseCase implements UseCase<LoginUseCase.InputValues, LoginUseCase.OutPutValues>{

    private final UserRepository userRepository;
    private final JwtAuthorization jwtAuthorization;
    private final UserRefreshTokenRepository userRefreshTokenRepository;
    private final PermissionRepository permissionRepository;

    public LoginUseCase(UserRepository userRepository, JwtAuthorization jwtAuthorization,  UserRefreshTokenRepository userRefreshTokenRepository, PermissionRepository permissionRepository){
        this.userRepository = userRepository;
        this.jwtAuthorization = jwtAuthorization;
        this.userRefreshTokenRepository = userRefreshTokenRepository;
        this.permissionRepository = permissionRepository;
    }

    @Transactional
    @Override
    public OutPutValues execute(InputValues input){

        String email = input.getData().getEmail().trim();
        String password = input.getData().getPassword().trim();

        EntityUser user = userRepository.findByEmail(email)
        .orElseThrow(() -> new GenericException("Wrong email"));

        if(user.getEmail().isEmpty()){
            throw new GenericException("wrong email");
        }

        if(!BCrypt.checkpw(password, user.getPassword())){
            throw new GenericException("wrong password");
        }

        String token = jwtAuthorization.createToken(user.getId());

        //user roles
        List<String> permissions = permissionRepository.findPermissionsByUser(user);

        //refreshToken
        EntityUserRefreshToken userRefreshToken = userRefreshTokenRepository.findByUserRefreshToken(user)
        .orElseThrow(() -> new GenericException(" refresh token not found"));

        UUID refreshToken = UUID.randomUUID();
        LocalDateTime expiration = LocalDateTime.now().plusDays(7);

        userRefreshToken.setRefreshToken(refreshToken);
        userRefreshToken.setExpirationDate(expiration);
        userRefreshToken.setRevoked(false);
        userRefreshToken.setUserRefreshToken(user);

        userRefreshTokenRepository.save(userRefreshToken);

        return new OutPutValues(user, token, refreshToken, permissions);
    }

    @Value
    public static class InputValues implements UseCase.InputValues{
        LoginData data;
    }

    @Value
    public static class OutPutValues implements UseCase.OutPutValues{
        EntityUser user;
        String token;
        UUID refreshToken;
        List<String> permissions;
    }
}
