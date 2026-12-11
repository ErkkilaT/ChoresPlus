package fi.teemuerk.choresplus.service;

import fi.teemuerk.choresplus.mapper.UserMapper;
import fi.teemuerk.choresplus.model.dto.user.AuthResponseDto;
import fi.teemuerk.choresplus.model.dto.user.LoginDto;
import fi.teemuerk.choresplus.model.dto.user.RegisterDto;
import fi.teemuerk.choresplus.model.dto.user.UserDto;
import fi.teemuerk.choresplus.model.entity.User;
import fi.teemuerk.choresplus.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repo;
    private final JwtService jwtService;
    private final AuthenticationManager authManager;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);
    @Autowired
    private UserMapper userMapper;

    public AuthResponseDto register(RegisterDto registerDto){
        User user = userMapper.toEntity(registerDto);
        user.setPassword(encoder.encode(registerDto.getPassword()));
        User savedUser = repo.save(user);
        String token = jwtService.generateToken(savedUser.getEmail());
        UserDto userDto = userMapper.toUserDto(savedUser);
        AuthResponseDto authResponseDto = new AuthResponseDto();
        authResponseDto.setUserDto(userDto);
        authResponseDto.setToken(token);
        return authResponseDto;
    }
    public AuthResponseDto verify(LoginDto loginDto){
        User user = repo.findByEmail(loginDto.getEmail());
        Authentication authentication = authManager.authenticate(new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword()));
        if(!authentication.isAuthenticated()){
            throw new RuntimeException("Invalid Credentials");
        }
        AuthResponseDto authResponseDto = new AuthResponseDto();
        authResponseDto.setToken(jwtService.generateToken(loginDto.getEmail()));

        authResponseDto.setUserDto(userMapper.toUserDto(user));
        return authResponseDto;
    }
    public UserDto getUserByEmail(String email){
        User user = repo.findByEmail(email);
        return userMapper.toUserDto(user);
    }
}
