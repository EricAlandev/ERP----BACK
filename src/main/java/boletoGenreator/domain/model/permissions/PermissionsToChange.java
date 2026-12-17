package boletoGenreator.domain.model.permissions;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PermissionsToChange {
    private Long idPermission;
    private String roleName;
    private Boolean checked;
}
