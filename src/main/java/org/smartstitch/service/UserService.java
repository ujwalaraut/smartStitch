package org.smartstitch.service;

import org.smartstitch.dto.UserDTORequest;
import org.smartstitch.dto.UserDTOResponse;

public interface UserService {

    UserDTOResponse createUser(UserDTORequest user);

    UserDTOResponse getUser(Long id);

    UserDTOResponse updateUser(Long id, UserDTORequest user);

    void deleteUser(Long id);

//    void deactivateUser(Long id);
//    void assignRoleToUser(Long userId, String Role);
//    List<UserDTOResponse> getAllUsers();
}
