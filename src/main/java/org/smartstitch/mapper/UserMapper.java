package org.smartstitch.mapper;

import org.smartstitch.dto.UserDTORequest;
import org.smartstitch.dto.UserDTOResponse;
import org.smartstitch.entity.User;

public class UserMapper {
        //  DTO to Entity

        public static User toEntity(UserDTORequest dtoRequest){
            User user = new User();

            user.setName(dtoRequest.getName());

            return user;
        }

        // Entity to ResponseDTO
        public static UserDTOResponse toDtoResponse(User user){
            UserDTOResponse dtoResponse = new UserDTOResponse();

            dtoResponse.setId(user.getId());
            dtoResponse.setName(user.getName());
            dtoResponse.setContactNo(user.getContactNo());
            dtoResponse.setEmailId(user.getEmailId());

            return dtoResponse;
        }
}
