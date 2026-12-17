package boletoGenreator.useCases.service.inAndOut.register;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.mindrot.jbcrypt.BCrypt;

import boletoGenreator.domain.model.InAndOut.register.ResumeRegisterRequest;
import boletoGenreator.infrastructure.repository.adress.AdressRepository;
import boletoGenreator.infrastructure.repository.user.UserRefreshTokenRepository;
import boletoGenreator.infrastructure.repository.user.UserRepository;
import boletoGenreator.useCases.UseCase;
import boletoGenreator.useCases.entity.user.EntityAdress;
import boletoGenreator.useCases.entity.user.EntityUser;
import boletoGenreator.useCases.entity.user.EntityUserRefreshToken;
import io.micrometer.common.util.StringUtils;
import jakarta.transaction.Transactional;
import lombok.Value;

public class ResumeRegisterUseCase implements UseCase<ResumeRegisterUseCase.InputValues, ResumeRegisterUseCase.OutPutValues> {
    
    public final UserRepository userRepository;
    public final AdressRepository adressRepository;
    public final UserRefreshTokenRepository userRefreshTokenRepository;

    public ResumeRegisterUseCase(UserRepository userRepository, AdressRepository adressRepository, UserRefreshTokenRepository userRefreshTokenRepository){
       this.userRepository = userRepository;
       this.adressRepository = adressRepository;
       this.userRefreshTokenRepository = userRefreshTokenRepository;
    }

    @Transactional
    @Override
    public OutPutValues execute(InputValues input){

        ResumeRegisterRequest request = input.getData();
        EntityUser user = createUser(request, userRepository);
        createAdress(request,user, adressRepository);
        createRefreshToken(user, userRefreshTokenRepository);

        return new OutPutValues(200L, " Resume register done", user.getId());
    }

    @Value
    public static class InputValues implements UseCase.InputValues{
        ResumeRegisterRequest data;
    }

    @Value
    public static class OutPutValues implements UseCase.OutPutValues{
        Long code;
        String message;
        Long userId;
    }

    public EntityUser createUser(ResumeRegisterRequest request, UserRepository repository){
        EntityUser user = new EntityUser();
        user.setEmail(request.getEmail());

        //crypt password;
        String cryptedPassword = BCrypt.hashpw(request.getPassword(), BCrypt.gensalt());
        user.setPassword(cryptedPassword);

        user.setBirthday(LocalDate.parse(
            request.getBirthday(), DateTimeFormatter.ofPattern("yyyy-MM-dd")
        ).atStartOfDay());
        user.setActive("ACTIVE");

        String typeOfUser = request.getTypeUser();
        String cleanCic = request.getCic();
        if(!StringUtils.isBlank(typeOfUser) && "P".equals(typeOfUser)){
            user.setGender(request.getGender());
            cleanCic = cleanCic.replace(".", "") 
            .replace("-", "");
        } else{
            cleanCic = cleanCic.replace(".", "") 
            .replace("-", "")
            .replace("/", "");
        }

        user.setTypeUser(typeOfUser);
        user.setCic(cleanCic);
        user.setCreationDate(LocalDateTime.now());

        repository.save(user);
        return user;
    }

    public void createAdress(ResumeRegisterRequest request,  EntityUser user, AdressRepository repository){
        EntityAdress adress = new EntityAdress();
        String cleanCEP = request.getCep().replace("-", "");
        adress.setAdress(request.getAdress());
        adress.setNeighborhood(request.getNeighborhood());
        adress.setState(request.getState());
        adress.setCep(cleanCEP);
        adress.setUserAdress(user);

        repository.save(adress);
    }

    public void createRefreshToken(EntityUser user, UserRefreshTokenRepository repository){
        EntityUserRefreshToken refreshToken = new EntityUserRefreshToken();
        refreshToken.setUserRefreshToken(user);
        refreshToken.setRevoked(false);

        repository.save(refreshToken);
    }
}
