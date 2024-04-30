package emsi.java.wunderlist.web;

import emsi.java.wunderlist.repository2.UserRepository;
import emsi.java.wunderlist.user.Utilisateur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class SecurityController {
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String Utilisateur(Model model) {
        List<Utilisateur> users = userRepository.findAll();
        model.addAttribute("users", users);
        return "taches";
    }


}
