package boletoGenreator.useCases.service.permissions;

import java.util.ArrayList;
import java.util.List;

import boletoGenreator.domain.model.permissions.CheckedPermissions;
import boletoGenreator.domain.model.permissions.PermissionsDTO;
import boletoGenreator.domain.model.permissions.RoleCheckedPermissions;
import boletoGenreator.domain.model.permissions.RolePermissionDTO;
import boletoGenreator.infrastructure.repository.permissions.PermissionRepository;
import boletoGenreator.infrastructure.repository.permissions.RolesRepository;
import boletoGenreator.useCases.UseCase;
import boletoGenreator.useCases.entity.permissions.EntityPermission;
import boletoGenreator.useCases.helper.gson.GsonFunctions;
import lombok.Value;

public class FindPermissionsUseCase implements UseCase<FindPermissionsUseCase.InputValues, FindPermissionsUseCase.OutPutValues> {

    private final PermissionRepository permissionRepository;
    private final RolesRepository rolesRepository;

    public FindPermissionsUseCase(PermissionRepository permissionRepository, RolesRepository rolesRepository){
        this.rolesRepository = rolesRepository;
        this.permissionRepository = permissionRepository;
    }
    
    @Override
    public OutPutValues execute(InputValues input){
        List<EntityPermission> allPermissions  = permissionRepository.findAllPermissions();
        List<Object[]> rawRolePerms = rolesRepository.findRolesByUser();

        //parse the raw text into a object
        List<RolePermissionDTO> parsedRoles = parsePermissions(rawRolePerms);

        //compare roles with each perms;

        //array that gonna save all the role + permissions check;
        List<RoleCheckedPermissions> permissions = new ArrayList<>();

        for(RolePermissionDTO actualRole: parsedRoles){

            //array that gonna save the actual role + permissions check;
            List<CheckedPermissions> arrayWithCheckObjects = new ArrayList<>();

            String roleName = actualRole.getRole();
            List<PermissionsDTO> actualPermsRole = actualRole.getPerms();

            for(EntityPermission actualPermission : allPermissions){
                String actualPermissionName = actualPermission.getPermission();

                //verify if the role have the value
                Boolean checked = checkPermissionExistence(actualPermsRole,actualPermissionName);

                CheckedPermissions object = createCheckedPerms(actualPermission.getId(), actualPermission.getPermission(),actualPermission.getDescription(), checked);
                arrayWithCheckObjects.add(object);
            }


            RoleCheckedPermissions checkedPerms = createRoleCheckedPerm(roleName, arrayWithCheckObjects);
            permissions.add(checkedPerms);
        }

        return new OutPutValues(permissions);
    }
    
    @Value
    public static class InputValues implements UseCase.InputValues{

    }

    @Value
    public static class OutPutValues implements UseCase.OutPutValues{
        private List<RoleCheckedPermissions> rolePerms;
    }

    public List<RolePermissionDTO> parsePermissions (List<Object[]> objectsToParse){
        List<RolePermissionDTO> parsedRoles = new ArrayList<>();

        for(Object[] actualObject : objectsToParse){
            String role = actualObject[0].toString();
            String permissions = actualObject[1].toString();

            List<PermissionsDTO> parsedPermissions = GsonFunctions.organizeBankBillet(permissions, PermissionsDTO.class);

            parsedRoles.add(
                RolePermissionDTO.builder()
                .role(role)
                .perms(parsedPermissions)
                .build()
            );
        }
        
        return parsedRoles;
    }


    private Boolean checkPermissionExistence(List<PermissionsDTO> permissions, String actualPermissionName){
        if(permissions != null){
            for(PermissionsDTO permission : permissions){
                String actualRolePerm = permission.getPermission();
        
                if(actualPermissionName.equals(actualRolePerm)){
                    return true;
                }
            }
        }
        return false;
    }


    private CheckedPermissions createCheckedPerms (Long id, String permissionName, String description, Boolean checked){
        return CheckedPermissions.builder()
        .id(id)
        .permission(permissionName)
        .description(description)
        .checked(checked)
        .build();
    }

    private RoleCheckedPermissions createRoleCheckedPerm(String roleName, List<CheckedPermissions> checkedPerms){
        return RoleCheckedPermissions.builder()
        .role(roleName)
        .perms(checkedPerms)
        .build();
    }

}
