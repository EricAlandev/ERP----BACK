package boletoGenreator.useCases.service.combos;

import java.util.List;

import boletoGenreator.infrastructure.errors.GenericException;
import boletoGenreator.infrastructure.repository.combos.ComboRepository;
import boletoGenreator.useCases.UseCase;
import lombok.Value;


public class ComboProfissionsUseCase implements
 UseCase<ComboProfissionsUseCase.InputValues, ComboProfissionsUseCase.OutPutValues> {
    
    private final ComboRepository comboRepository;

    public ComboProfissionsUseCase(ComboRepository comboRepository){
        this.comboRepository = comboRepository;
    }

    @Override
    public OutPutValues execute(InputValues input){
        String sigla = ("C".equals(input.getTypeProfession())) ? "PPJ" : "PPF";

        List<String> professions = comboRepository.findComboBySigla(sigla);

        if(professions.size() == 0 ){
            throw new GenericException("Erro fetching professions");
        }

        return new OutPutValues(professions);
    }

    @Value
    public static class InputValues implements UseCase.InputValues{
        String typeProfession;
    }

    @Value
    public static class OutPutValues implements UseCase.OutPutValues{
        List<String> professions;
    }
}
