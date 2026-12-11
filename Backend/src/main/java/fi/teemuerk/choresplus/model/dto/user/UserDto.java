package fi.teemuerk.choresplus.model.dto.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import fi.teemuerk.choresplus.model.entity.HouseholdMember;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
public class UserDto {
    UUID id;
    String email;
    String name;
    @JsonProperty("active_household_id")
    UUID activeHouseholdId;
    @JsonProperty("belongs_to")
    List<HouseholdMember> belongsTo;
}
