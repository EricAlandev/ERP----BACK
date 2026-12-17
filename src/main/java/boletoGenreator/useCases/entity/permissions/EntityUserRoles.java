package boletoGenreator.useCases.entity.permissions;

import boletoGenreator.useCases.entity.user.EntityUser;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Table(name = "role_users")
@Entity
@Getter
@Setter
public class EntityUserRoles {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private EntityUser usersRoles;

    @ManyToOne
    @JoinColumn(name = "role_id")
    private EntityRole roleUserRoles;
}
