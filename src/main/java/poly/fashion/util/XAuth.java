package poly.fashion.util;

import poly.fashion.entity.Users;

public class XAuth {
    public static Users user = Users.builder()
            .username("admin")
            .password("123")
            .enabled(true)
            .manager(true)
            .fullname("Võ Thành Danh")
            .photo("trump.png")
            .build();

    public static boolean isManager() {
        return user != null && user.isManager();
    }

}
