package fi.teemuerk.choresplus.model.dto.user;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class AuthResponseDto {
    private String token;
    private UserDto userDto;
}
