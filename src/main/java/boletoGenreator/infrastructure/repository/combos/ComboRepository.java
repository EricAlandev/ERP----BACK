package boletoGenreator.infrastructure.repository.combos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import boletoGenreator.useCases.entity.domains.EntityDova;

public interface ComboRepository extends JpaRepository<EntityDova, Long> {
    @Query("SELECT dov.value FROM EntityDova dov WHERE EXISTS (SELECT d.code FROM EntityDomain d WHERE d.sigle = :typeProfession AND dov.code = d.code)")
    public List<String> findComboBySigla(@Param("typeProfession") String typeProfession);
}
