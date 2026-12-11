package fi.teemuerk.choresplus.controller;

import fi.teemuerk.choresplus.model.dto.user.AuthResponseDto;
import fi.teemuerk.choresplus.model.dto.user.LoginDto;
import fi.teemuerk.choresplus.model.dto.user.RegisterDto;
import fi.teemuerk.choresplus.model.dto.user.UserDto;
import fi.teemuerk.choresplus.model.entity.User;
import fi.teemuerk.choresplus.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService service;


    @PostMapping("/register")
    public AuthResponseDto register(@RequestBody RegisterDto registerDto){
        return service.register(registerDto);
    }
    @PostMapping("/login")
    public AuthResponseDto login(@RequestBody LoginDto loginDto){
        return service.verify(loginDto);
    }
    @GetMapping("/me")
    public UserDto me(@AuthenticationPrincipal UserDetails userDetails){
        return service.getUserByEmail(userDetails.getUsername());
    }

}
