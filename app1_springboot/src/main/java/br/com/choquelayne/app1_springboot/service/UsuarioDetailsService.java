package br.com.choquelayne.app1_springboot.service;

import org.springframework.security.core.userdetails.User;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import br.com.choquelayne.app1_springboot.model.Usuario;
import br.com.choquelayne.app1_springboot.repository.UsuarioRepository;

@Service
public class UsuarioDetailsService implements UserDetailsService{

    private UsuarioRepository usuarioRepository; 

    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
      Usuario usuario = usuarioRepository.findByUsername(username)
                          .orElseThrow(() -> new UsernameNotFoundException("Usuario não encointrado"));
      
      return User.builder()
                .username(usuario.getUsername())
                .password(usuario.getPassword())
                .roles("USER")
                .build();
    }
    
    
}
