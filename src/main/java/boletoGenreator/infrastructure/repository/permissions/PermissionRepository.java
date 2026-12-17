package boletoGenreator.infrastructure.repository.permissions;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import boletoGenreator.useCases.entity.permissions.EntityPermission;
import boletoGenreator.useCases.entity.user.EntityUser;


public interface PermissionRepository  extends JpaRepository<EntityPermission, Long> {
    
    @Query("""
            select DISTINCT p.permission from EntityUserRoles ru 
            left join EntityPermissionsRoles rp on rp.role = ru.roleUserRoles
            left join EntityPermission p on p = rp.permission
            where ru.usersRoles =:user
        """)
    List<String> findPermissionsByUser(EntityUser user);

    @Query("""
            SELECT p from EntityPermission p
    """)
    List<EntityPermission> findAllPermissions();
}
