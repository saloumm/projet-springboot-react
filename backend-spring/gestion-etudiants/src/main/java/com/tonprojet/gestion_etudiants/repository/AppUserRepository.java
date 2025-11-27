package com.tonprojet.gestionetudiants.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tonprojet.gestionetudiants.entity.AppUser;
import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);
}