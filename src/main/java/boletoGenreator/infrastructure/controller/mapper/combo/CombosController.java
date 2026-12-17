package boletoGenreator.infrastructure.controller.mapper.combo;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import boletoGenreator.useCases.ServiceExecute;
import boletoGenreator.useCases.service.combos.ComboProfissionsUseCase;
import boletoGenreator.useCases.service.combos.ComboStateUseCase;

@RestController 
@CrossOrigin(origins = "http://localhost:5173/")
public class CombosController implements CombosResource {

    private final ComboStateUseCase comboStateUseCase;
    private final ComboProfissionsUseCase comboProfissionsUseCase;

    public CombosController(ComboStateUseCase comboStateUseCase, ComboProfissionsUseCase comboProfissionsUseCase){
        this.comboStateUseCase = comboStateUseCase;
        this.comboProfissionsUseCase = comboProfissionsUseCase;
    }
 
    @Override 
    public CompletableFuture<List<String>> getStates() {
        return ServiceExecute.execute(
            comboStateUseCase, 
            new ComboStateUseCase.InputValues(), 
            (output) -> output.getStates()
        );
    }

    @Override 
    public CompletableFuture<List<String>> getProfissions(String typeProfission) {
        return ServiceExecute.execute(
            comboProfissionsUseCase, 
            new ComboProfissionsUseCase.InputValues(typeProfission), 
            (output) -> output.getProfessions()
        );
    }
    
}
