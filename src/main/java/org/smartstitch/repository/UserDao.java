package org.smartstitch.repository;

import org.smartstitch.entity.User;

public interface UserDao {

    public User save(User user);

    public User getUserById(Long id);

    void deleteUserById(Long id);
}
