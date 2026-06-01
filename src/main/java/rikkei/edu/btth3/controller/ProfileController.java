package rikkei.edu.btth3.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import rikkei.edu.btth3.security.UserPrincipal;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class ProfileController {

    @GetMapping("/api/profile")
    public Map<String, Object> profile(Authentication authentication) {
        UserPrincipal principal = (UserPrincipal) authentication.getPrincipal();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("id", principal.getId());
        result.put("username", principal.getUsername());
        result.put("role", principal.getUser().getRole());
        result.put("enabled", principal.isEnabled());

        return result;
    }
}