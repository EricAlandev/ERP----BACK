package boletoGenreator.infrastructure.controller.mapper.auth;

import java.util.concurrent.CompletableFuture;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;



@RestController 
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping(AuthEndpoints.AUTH)
public interface AuthResource {
    @PostMapping(AuthEndpoints.REFRESH)
    public CompletableFuture<String> refresh(@RequestBody String refreshToken); 
}