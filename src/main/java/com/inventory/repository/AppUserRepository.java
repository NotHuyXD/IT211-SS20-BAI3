package com.inventory.repository;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;
import com.inventory.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);
}