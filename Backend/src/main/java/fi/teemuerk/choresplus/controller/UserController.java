package fi.teemuerk.choresplus.controller;

import fi.teemuerk.choresplus.model.dto.user.UserDto;
import fi.teemuerk.choresplus.model.entity.User;
import fi.teemuerk.choresplus.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;




}
