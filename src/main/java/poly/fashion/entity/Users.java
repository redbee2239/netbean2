package poly.fashion.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Users {
    private String username;
    private String password;
    private boolean enabled;
    private String fullname;
    private String photo;
    private boolean manager;
}