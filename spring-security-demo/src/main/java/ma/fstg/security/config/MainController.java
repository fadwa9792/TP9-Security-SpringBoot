package ma.fstg.security.config;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {

    @GetMapping("/home")
    public String accueil() {
        return "Bienvenue dans l'application sécurisée.";
    }

    @GetMapping("/client-area/dashboard")
    public String espaceClient() {
        return "Zone client accessible aux rôles CLIENT et MANAGER.";
    }

    @GetMapping("/management/panel")
    public String espaceManager() {
        return "Zone manager réservée uniquement au rôle MANAGER.";
    }

}