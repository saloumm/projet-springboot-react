package com.tonprojet.gestionetudiants.service;

import com.tonprojet.gestionetudiants.entity.AppUser;
import com.tonprojet.gestionetudiants.repository.AppUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private AppUserRepository repo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    AppUser user = repo.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé: " + username));
    
    return User.withUsername(user.getUsername())
        .password(user.getPassword())
        .authorities(user.getRole())
        .build();
    }

}