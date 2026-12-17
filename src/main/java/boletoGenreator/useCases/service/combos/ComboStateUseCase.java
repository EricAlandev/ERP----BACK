package boletoGenreator.useCases.service.combos;

import java.util.List;

import boletoGenreator.infrastructure.repository.combos.ComboRepository;
import boletoGenreator.useCases.UseCase;
import lombok.Value;

public class ComboStateUseCase implements UseCase<ComboStateUseCase.InputValues, ComboStateUseCase.OutPutValues> {

    private final ComboRepository comboStateRepository;

    public ComboStateUseCase(ComboRepository comboStateRepository){
        this.comboStateRepository = comboStateRepository;
    }
    
    @Override 
    public OutPutValues execute(InputValues input){

        List<String> states = comboStateRepository.findComboBySigla("EST");

        return new OutPutValues(states);
    }

    @Value 
    public static class InputValues implements UseCase.InputValues{

    }

    @Value 
    public static class OutPutValues implements UseCase.OutPutValues{
        List<String> states;
    }
}
