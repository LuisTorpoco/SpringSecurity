package es.neesis.security.controller;

import es.neesis.security.entities.UserEntity;
import es.neesis.security.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProfileController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/private/profile")
    public String profile(Authentication authentication, Model model) {
        // Recuperamos el usuario autenticado a partir del nombre que Spring Security ha puesto en el contexto
        String username = authentication.getName();
        UserEntity user = userRepository.findByUsername(username);

        model.addAttribute("user", user);
        return "profile";
    }
}
