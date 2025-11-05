package org.smartstitch.repository.impl;

import jakarta.persistence.EntityManager;
import org.smartstitch.entity.User;
import org.smartstitch.repository.UserDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UserDaoImpl implements UserDao {


    @Autowired
    EntityManager entityManager;

    @Override
    public User save(User user) {
        entityManager.persist(user);
        return user;
    }

//    @Override
//    public User getUserByName(String name) {
//        return entityManager.find(User.class, name);
//
//    }

    @Override
    public User getUserById(Long id) {
        return entityManager.find(User.class, id);

    }

    @Override
    public void deleteUserById(Long id) {
        User user = getUserById(id);
        entityManager.remove(user);
    }
}
