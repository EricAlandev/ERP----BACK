package boletoGenreator.useCases.service.inAndOut.register;
import java.math.BigDecimal;
import boletoGenreator.domain.model.InAndOut.register.FullRegisterRequest;
import boletoGenreator.domain.model.users.Profession;
import boletoGenreator.infrastructure.errors.GenericException;
import boletoGenreator.infrastructure.repository.UserIntegrityRepository;
import boletoGenreator.infrastructure.repository.user.UserProfessionRepository;
import boletoGenreator.infrastructure.repository.user.UserRepository;
import boletoGenreator.infrastructure.repository.user.UserScoreRepository;
import boletoGenreator.useCases.UseCase;
import boletoGenreator.useCases.entity.user.EntityUser;
import boletoGenreator.useCases.entity.user.EntityUserIntegrity;
import boletoGenreator.useCases.entity.user.EntityUserProfession;
import boletoGenreator.useCases.entity.user.EntityUserScore;
import jakarta.transaction.Transactional;
import lombok.Value;

public class FullRegisterUseCase implements UseCase<FullRegisterUseCase.InputValues, FullRegisterUseCase.OutPutValues> {

    public final UserRepository userRepository;
    public final UserProfessionRepository userProfessionRepository;
    public final UserIntegrityRepository userIntegrityRepository;
    public final UserScoreRepository userScoreRepository;

    public FullRegisterUseCase(UserRepository userRepository, UserProfessionRepository userProfessionRepository, UserIntegrityRepository userIntegrityRepository, UserScoreRepository userScoreRepository){
        this.userRepository = userRepository;
        this.userProfessionRepository = userProfessionRepository;
        this.userIntegrityRepository = userIntegrityRepository;
        this.userScoreRepository = userScoreRepository;
    }
    
    @Transactional
    @Override
    public OutPutValues execute(InputValues input){
        FullRegisterRequest request = input.getData();

        String idUser = input.getIdUser();
        EntityUser user = userRepository.findById(Long.valueOf(idUser))
        .orElseThrow(() -> new GenericException("User not found"));

        //Professions save
        BigDecimal totalSalary = BigDecimal.ZERO;
        for(int i = 0; i < request.getProfessions().size(); i++){
            EntityUserProfession poObject = new EntityUserProfession();
            Profession profession = request.getProfessions().get(i);

            BigDecimal salary = BigDecimal.valueOf(Double.valueOf(profession.getSalary()));
            poObject.setJob(profession.getJob());
            poObject.setSalary(salary);
            poObject.setUserByProfession(user);
            poObject.setJobDescription(profession.getJobDescription()); 
            userProfessionRepository.save(poObject);
            totalSalary = totalSalary.add(salary);
        }

        //Integrity
        EntityUserIntegrity integrity = new EntityUserIntegrity();

        String stats = (totalSalary.compareTo(BigDecimal.valueOf(20000L))  >= 0) ? "VIP" : "COM" ;
        integrity.setStats(stats);
        integrity.setUserByIntegrity(user);
        userIntegrityRepository.save(integrity);

        //UserScore
        EntityUserScore score = new EntityUserScore();
        score.setScoreClient(BigDecimal.valueOf(100L));
        score.setPaymentSituation("NC");
        score.setUserFromScore(user);
        userScoreRepository.save(score);


        return new OutPutValues("The user got registrated");
    }

    @Value
    public static class InputValues implements UseCase.InputValues{
        FullRegisterRequest data;
        String idUser;
    }

    @Value
    public static class OutPutValues implements UseCase.OutPutValues{
        String message;
    }
}
