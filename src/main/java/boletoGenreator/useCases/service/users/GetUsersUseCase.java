package boletoGenreator.useCases.service.users;

import java.util.List;

import boletoGenreator.infrastructure.repository.user.UserRepository;
import boletoGenreator.useCases.UseCase;
import boletoGenreator.useCases.entity.user.EntityUser;
import jakarta.transaction.Transactional;
import lombok.Value;

public class GetUsersUseCase implements UseCase<GetUsersUseCase.InputValues, GetUsersUseCase.OutPutValues> {
    private final UserRepository userRepository;

    public GetUsersUseCase(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Transactional
    @Override
    public OutPutValues execute(InputValues input){
        Long pageNumber = Long.valueOf(input.getPageNumber());

        List<EntityUser> users = userRepository.findUsersByPagination(pageNumber);

        return new OutPutValues(users);
    }   

    @Value
    public static class InputValues implements UseCase.InputValues{
        String pageNumber;
    }

    @Value
    public static class OutPutValues implements UseCase.OutPutValues{
        List<EntityUser> users;
    }
}
