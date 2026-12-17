package boletoGenreator.infrastructure.repository.permissions;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import boletoGenreator.useCases.entity.permissions.EntityPermission;
import boletoGenreator.useCases.entity.permissions.EntityPermissionsRoles;
import boletoGenreator.useCases.entity.permissions.EntityRole;
public interface PermissionRoleRepository  extends JpaRepository<EntityPermissionsRoles, Long> {

    @Modifying
    @Transactional
    @Query("""
        DELETE FROM EntityPermissionsRoles p
        WHERE p.permission =:permission AND p.role =:role
    """)
    void deletePermission(EntityPermission permission, EntityRole role);
}