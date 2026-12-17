package boletoGenreator.infrastructure.repository.user;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import boletoGenreator.useCases.entity.user.EntityUser;
import boletoGenreator.useCases.entity.user.EntityUserRefreshToken;

public interface UserRefreshTokenRepository extends JpaRepository<EntityUserRefreshToken, Long>{

    @Query("SELECT token FROM EntityUserRefreshToken token WHERE token.refreshToken = :refreshToken")
    Optional<EntityUserRefreshToken> findByRefreshToken(UUID refreshToken);

    Optional<EntityUserRefreshToken> findByUserRefreshToken(EntityUser user);
}