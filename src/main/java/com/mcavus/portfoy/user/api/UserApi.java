package com.mcavus.portfoy.user.api;

public interface UserApi {
    boolean userExists(Long userId);
    String findUsernameById(Long id);
}
