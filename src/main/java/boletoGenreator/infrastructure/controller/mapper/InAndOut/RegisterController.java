package boletoGenreator.infrastructure.controller.mapper.InAndOut;

import java.util.concurrent.CompletableFuture;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import boletoGenreator.domain.model.InAndOut.register.FullRegisterRequest;
import boletoGenreator.domain.model.InAndOut.register.ResumeRegisterRequest;
import boletoGenreator.domain.model.InAndOut.register.ResumeRegisterResponse;
import boletoGenreator.useCases.ServiceExecute;
import boletoGenreator.useCases.service.inAndOut.register.FullRegisterUseCase;
import boletoGenreator.useCases.service.inAndOut.register.ResumeRegisterUseCase;

@RestController
@CrossOrigin(origins = "http://localhost:5173/")
public class RegisterController implements RegisterResource {

    private ResumeRegisterUseCase resumeRegisterUseCase;
    private FullRegisterUseCase fullRegisterUseCase;

    public RegisterController(ResumeRegisterUseCase resumeRegisterUseCase, FullRegisterUseCase fullRegisterUseCase){
        this.resumeRegisterUseCase = resumeRegisterUseCase;
        this.fullRegisterUseCase = fullRegisterUseCase;
    }

    @Override
    public CompletableFuture<ResumeRegisterResponse> resumeRegister(ResumeRegisterRequest data){
        
        return ServiceExecute.execute(resumeRegisterUseCase,
        new ResumeRegisterUseCase.InputValues(data),
        (output) -> ResumeRegisterResponse.from(output.getCode(), output.getMessage(), output.getUserId()));
    };

    @Override
    public CompletableFuture<String> fullRegister(FullRegisterRequest data, String idUser){
            
         return ServiceExecute.execute(fullRegisterUseCase,
        new FullRegisterUseCase.InputValues(data, idUser),
        (output) -> output.getMessage());
    };
}
