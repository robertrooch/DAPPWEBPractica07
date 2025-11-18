package org.uv.DAPPWEBPractica07.service;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.uv.DAPPWEBPractica07.models.Usuario;
import org.uv.DAPPWEBPractica07.models.enums.Estado;
import org.uv.DAPPWEBPractica07.repository.UsuarioRepository;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    @Autowired
    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Usuario u = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + u.getRol().name());

        return User.builder()
                .username(u.getUsername())
                .password(u.getPassword())
                // Usamos authorities y le pasamos el objeto de autoridad creado
                .authorities(Collections.singletonList(authority)) 
                .disabled(u.getEstado() == Estado.DESHABILITADO)
                .build();
    }
}
