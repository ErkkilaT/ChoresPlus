package fi.teemuerk.choresplus.mapper;

import fi.teemuerk.choresplus.model.dto.user.LoginDto;
import fi.teemuerk.choresplus.model.dto.user.RegisterDto;
import fi.teemuerk.choresplus.model.dto.user.UserDto;
import fi.teemuerk.choresplus.model.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserDto toUserDto(User user){
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setEmail(user.getEmail());
        userDto.setName(user.getName());
        userDto.setActiveHouseholdId(user.getActiveHouseholdId());
        return userDto;
    }
//    public RegisterDto toRegisterDto(User user){
//        RegisterDto registerDto = new RegisterDto();
//        registerDto.setEmail(user.getEmail());
//        registerDto.setName(user.getName());
//        registerDto.setPassword(user.getPassword());
//        return registerDto;
//    }
//    public LoginDto toLoginDto(User user){
//        LoginDto loginDto = new LoginDto();
//        loginDto.setEmail(user.getEmail());
//        loginDto.setPassword(user.getPassword());
//        return loginDto;
//    }

    public User toEntity(RegisterDto registerDto){
        User user = new User();
        user.setEmail((registerDto.getEmail()));
        user.setName((registerDto.getName()));
        return user;
    }
//    public User toEntity(LoginDto loginDto){
//        User user = new User();
//        user.setEmail(loginDto.getEmail());
//        user.setPassword(loginDto.getPassword());
//        return user;
//    }
    public User toEntity(UserDto userDto){
        User user = new User();
        user.setId(userDto.getId());
        user.setEmail(userDto.getEmail());
        user.setName(userDto.getName());
        return user;
    }
}
