package boletoGenreator.infrastructure.repository.permissions;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import boletoGenreator.useCases.entity.permissions.EntityRole;

public interface RolesRepository  extends JpaRepository<EntityRole, Long> {
    
    @Query(
        value = """
            select r.role , json_agg(p.*) as permissions from roles r 
            left join role_permissions rp on rp.role_id = r.id
            left join permissions p on p.id = rp.permission_id 
            group by r.role 
        """,
        nativeQuery = true
    )
    List<Object[]> findRolesByUser();

    Optional<EntityRole> findByRole(String name);
}