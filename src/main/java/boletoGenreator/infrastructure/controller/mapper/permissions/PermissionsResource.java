package boletoGenreator.infrastructure.controller.mapper.permissions;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import boletoGenreator.domain.model.generic.GenericResponse;
import boletoGenreator.domain.model.permissions.PermissionsToChange;
import boletoGenreator.domain.model.permissions.RoleCheckedPermissions;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@CrossOrigin(origins = "http://localhost:5173/")
@RequestMapping(PermissionsEndpoints.PERMISSIONS) 
public interface PermissionsResource {

    @GetMapping(PermissionsEndpoints.ROLES)
    public CompletableFuture<List<RoleCheckedPermissions>> getPermissions();

    @PutMapping(PermissionsEndpoints.ROLES)
    public CompletableFuture<GenericResponse> updateRolePermissions(@RequestBody List<PermissionsToChange> toChange);
}
