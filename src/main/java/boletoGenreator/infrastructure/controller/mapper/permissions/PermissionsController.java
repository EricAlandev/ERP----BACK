package boletoGenreator.infrastructure.controller.mapper.permissions;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import boletoGenreator.domain.model.generic.GenericResponse;
import boletoGenreator.domain.model.permissions.PermissionsToChange;
import boletoGenreator.domain.model.permissions.RoleCheckedPermissions;
import boletoGenreator.useCases.ServiceExecute;
import boletoGenreator.useCases.service.permissions.FindPermissionsUseCase;
import boletoGenreator.useCases.service.permissions.UpdatePermissionsRoleUseCase;

@RestController
@CrossOrigin(origins = "http://localhost:5173/")
public class PermissionsController implements PermissionsResource {
    
    private FindPermissionsUseCase findPermissionsUseCase;
    private UpdatePermissionsRoleUseCase updatePermissionsRoleUseCase;

    public PermissionsController(FindPermissionsUseCase findPermissionsUseCase, UpdatePermissionsRoleUseCase updatePermissionsRoleUseCase){
        this.findPermissionsUseCase = findPermissionsUseCase;
        this.updatePermissionsRoleUseCase = updatePermissionsRoleUseCase;
    }
    
    @Override
    public CompletableFuture<List<RoleCheckedPermissions>> getPermissions(){
        return ServiceExecute.execute(
            findPermissionsUseCase, 
            new FindPermissionsUseCase.InputValues(), 
            (output) -> output.getRolePerms()
        );
    }

    @Override
    public CompletableFuture<GenericResponse> updateRolePermissions(List<PermissionsToChange> toChange){
        return ServiceExecute.execute(
            updatePermissionsRoleUseCase, 
            new UpdatePermissionsRoleUseCase.InputValues(toChange), 
            (output) -> GenericResponse.from(output.getCode(), output.getMessage())
        );
    }

}
