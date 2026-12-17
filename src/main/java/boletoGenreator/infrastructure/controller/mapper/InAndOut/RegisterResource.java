package boletoGenreator.infrastructure.controller.mapper.InAndOut;

import java.util.concurrent.CompletableFuture;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import boletoGenreator.domain.model.InAndOut.register.FullRegisterRequest;
import boletoGenreator.domain.model.InAndOut.register.ResumeRegisterRequest;
import boletoGenreator.domain.model.InAndOut.register.ResumeRegisterResponse;

@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping(RegisterEndpoints.REGISTER) 
public interface RegisterResource {
        
    @PostMapping(RegisterEndpoints.RESUME)
    public CompletableFuture<ResumeRegisterResponse> resumeRegister(@RequestBody ResumeRegisterRequest data);

    @PostMapping(RegisterEndpoints.FULL)
    public CompletableFuture<String> fullRegister(@RequestBody FullRegisterRequest data, @PathVariable("id") String idUser); 
}
