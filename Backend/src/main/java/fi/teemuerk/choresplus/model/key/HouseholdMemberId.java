package fi.teemuerk.choresplus.model.key;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Getter
@Setter
@Embeddable
public class HouseholdMemberId implements Serializable {
    @Column(name = "household_id")
    private UUID householdId;

    @Column(name="user_id")
    private UUID userId;

    public HouseholdMemberId(){}


    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(!(o instanceof HouseholdMemberId)) return false;
        HouseholdMemberId that = (HouseholdMemberId) o;
        return Objects.equals(householdId, that.householdId) && Objects.equals(userId, that.userId);
    }
    @Override
    public int hashCode() {return Objects.hash(householdId, userId);};
}
