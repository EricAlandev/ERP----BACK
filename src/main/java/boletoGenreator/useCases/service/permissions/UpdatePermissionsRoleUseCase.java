package boletoGenreator.useCases.service.permissions;
import java.util.List;

import boletoGenreator.domain.model.permissions.PermissionsToChange;
import boletoGenreator.infrastructure.errors.GenericException;
import boletoGenreator.infrastructure.repository.permissions.PermissionRepository;
import boletoGenreator.infrastructure.repository.permissions.PermissionRoleRepository;
import boletoGenreator.infrastructure.repository.permissions.RolesRepository;
import boletoGenreator.useCases.UseCase;
import boletoGenreator.useCases.entity.permissions.EntityPermission;
import boletoGenreator.useCases.entity.permissions.EntityPermissionsRoles;
import boletoGenreator.useCases.entity.permissions.EntityRole;
import lombok.Value;

public class UpdatePermissionsRoleUseCase implements UseCase<UpdatePermissionsRoleUseCase.InputValues, 
UpdatePermissionsRoleUseCase.OutPutValues>{

    private RolesRepository rolesRepository;
    private PermissionRepository permissionRepository;
    private PermissionRoleRepository permissionRoleRepository;

    public UpdatePermissionsRoleUseCase(RolesRepository rolesRepository, PermissionRepository permissionRepository, PermissionRoleRepository permissionRoleRepository){
        this.rolesRepository = rolesRepository;
        this.permissionRepository = permissionRepository;
        this.permissionRoleRepository = permissionRoleRepository;
    }

    @Override
    public OutPutValues execute(InputValues input) {
        List<PermissionsToChange> toChange = input.getToChange();

        for(PermissionsToChange actualPerm : toChange){
            EntityRole role = rolesRepository.findByRole(actualPerm.getRoleName())
            .orElseThrow(() -> new GenericException("error trying to find role"));

            EntityPermission permission = permissionRepository.findById(actualPerm.getIdPermission())
            .orElseThrow(() -> new GenericException("error trying to find permission"));

            if(actualPerm.getChecked()){
                this.insertPermissionRole(permission, role);
            }

            else if(!actualPerm.getChecked()){
                permissionRoleRepository.deletePermission(permission, role);
            }
        }

        return new OutPutValues("SUCESS", "Objects updated with success");
    }
        
    @Value
    public static class InputValues implements UseCase.InputValues{
        private List<PermissionsToChange> toChange;
    }

    @Value
    public static class OutPutValues implements UseCase.OutPutValues{
        private String code;
        private String message;
    }

    private void insertPermissionRole(EntityPermission permission, EntityRole role){
        try {
            EntityPermissionsRoles object = new EntityPermissionsRoles();
            object.setPermission(permission);
            object.setRole(role);

            permissionRoleRepository.save(object);
        } catch (Exception e) {
            throw new GenericException("error inserting permission role :" + e);
        }
    }

}
