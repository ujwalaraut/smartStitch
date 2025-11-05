package org.smartstitch.service.impl;

import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.smartstitch.dto.UserDTORequest;
import org.smartstitch.dto.UserDTOResponse;
import org.smartstitch.entity.User;
import org.smartstitch.exception.ResourceNotFoundException;
import org.smartstitch.exception.UpdateFailedException;
import org.smartstitch.mapper.UserMapper;
import org.smartstitch.repository.UserDao;
import org.smartstitch.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UserServiceImpl implements UserService {
    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    UserDao userDao;


    @Override
    public UserDTOResponse createUser(UserDTORequest userDTORequest) {
        log.info("Adding admin: {}", userDTORequest.getName());
        String name = userDTORequest.getName().toLowerCase();

//        if(productDao.getProductByName(name) != null) {
//            log.error("Error while adding product: {}", productDTORequest.getName());
//            throw new ResourceAlreadyExistException("Product Already Exist with name: "+name);
//        }

        User user = UserMapper.toEntity(userDTORequest);
        User savedUser = userDao.save(user);
        return UserMapper.toDtoResponse(savedUser);
    }

    @Override
    public UserDTOResponse getUser(Long id) {
        log.info("Retrieving user with id: {}", id);
        User user = userDao.getUserById(id);
        if(user!= null){
            return UserMapper.toDtoResponse(user);
        }else{
            log.error("Error while retrieving user: {}", user.getName());
            throw new ResourceNotFoundException("User not found with id: "+id);
        }
    }

    @Override
    public UserDTOResponse updateUser(Long id, UserDTORequest user) {
        User existingUser = userDao.getUserById(id);

        if(existingUser == null){
            log.error("Error while updating user with id: {}", id);
            throw new UpdateFailedException("Cannot update user not found with id: "+id);
        }

        log.info("Updating user with id: {}", existingUser.getId());
        existingUser.setName(user.getName());
//        if(productDao.getProductByName(name) != null) {
//            System.out.println("Product with given name already exists");
//            return null;
//        }

        //existingAdmin.setBrand(admin.getBrand());

        User savedUser = userDao.save(existingUser);
        return UserMapper.toDtoResponse(savedUser);
    }

    @Override
    public void deleteUser(Long id) {
        if(getUser(id) !=null) {
            log.info("Deleting user with id: {}", id);
            userDao.deleteUserById(id);
        }else{
            log.error("Error while deleting user with id: {}", id);
            throw new ResourceNotFoundException("User not found with id: "+id);
        }
    }
}
