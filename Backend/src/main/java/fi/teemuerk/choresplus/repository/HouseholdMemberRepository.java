package fi.teemuerk.choresplus.repository;

import fi.teemuerk.choresplus.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface HouseholdMemberRepository  extends JpaRepository<User, UUID> {

}
