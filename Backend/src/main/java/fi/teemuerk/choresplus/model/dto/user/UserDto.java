package fi.teemuerk.choresplus.model.dto.user;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class UserDto {
    UUID id;
    String email;
    String name;
}
