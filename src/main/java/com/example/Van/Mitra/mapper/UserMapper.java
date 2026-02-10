//package com.example.Van.Mitra.mapper;
//import com.example.Van.Mitra.dto.UserDTO;
//import com.example.Van.Mitra.entity.User;
//
//public class UserMapper {
//
//    // DTO → Entity // Used when -> Save / Update -> client to database
//    public static User toEntity(UserDTO dto) {
//        if (dto == null) return null;
//
//        User user = new User();
//        user.setFirstName(dto.getFirstName());
//        user.setLastName(dto.getLastName());
//        user.setPhone(dto.getPhone());
//        user.setEmailId(dto.getEmailId());
//        return user;
//    }
//
//    // Entity → DTO/// used when fetch the data from database
//
//    public static UserDTO toDTO(User user) {
//        if (user == null) return null;
//
//        UserDTO dto = new UserDTO();
//        dto.setFirstName(user.getFirstName());
//        dto.setLastName(user.getLastName());
//        dto.setPhone(user.getPhone());
//        dto.setEmailId(user.getEmailId());
//        return dto;
//    }
//}
