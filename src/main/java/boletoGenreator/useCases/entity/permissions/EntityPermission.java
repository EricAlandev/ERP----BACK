package boletoGenreator.useCases.entity.permissions;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "permissions")
public class EntityPermission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 50, name = "permission")
    private String permission;

     @Column(length = 255, name = "description")
    private String description;

    @OneToMany(mappedBy = "permission", cascade = CascadeType.ALL)
    private List<EntityPermissionsRoles> permissionsUser;

}
