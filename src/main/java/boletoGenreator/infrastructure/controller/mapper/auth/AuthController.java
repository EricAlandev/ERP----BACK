package boletoGenreator.infrastructure.controller.mapper.auth;

import java.util.concurrent.CompletableFuture;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import boletoGenreator.useCases.ServiceExecute;
import boletoGenreator.useCases.service.auth.RefreshUseCase;

@RestController 
@CrossOrigin(origins = "http://localhost:5173/")
public class AuthController implements AuthResource {

    private final RefreshUseCase refreshUseCase;

    public AuthController(RefreshUseCase refreshUseCase){
        this.refreshUseCase = refreshUseCase;
    }

    @Override
    public CompletableFuture<String>refresh(String refreshToken){

        return ServiceExecute.execute(
            refreshUseCase, 
            new RefreshUseCase.InputValues(refreshToken), 
            (output) -> output.getNewToken()
        );
    }

}
