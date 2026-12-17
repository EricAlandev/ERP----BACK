package boletoGenreator.infrastructure.repository.user;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import boletoGenreator.useCases.entity.user.EntityUser;

public interface UserRepository  extends JpaRepository<EntityUser, Long>{
    
    Optional<EntityUser> findByEmail(String email);


    @Query("""
            SELECT user FROM EntityUser as user
            ORDER BY user.creationDate DESC
            LIMIT 25 OFFSET :pageNumber
    """)
    List<EntityUser> findUsersByPagination(Long pageNumber);
}
