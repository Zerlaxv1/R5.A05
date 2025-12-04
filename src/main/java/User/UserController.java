package User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    // Récupérer tous les utilisateurs
    @GetMapping
    public Iterable<UserData> getUsers() {
        return userService.getAllUsers();
    }

    // Récupérer un utilisateur par ID
    @GetMapping("/{id}")
    public UserData getUserById(@PathVariable Integer id) {
        return userService.getUserById(id).orElse(null);
    }

    // Créer un nouvel utilisateur
    @PostMapping
    public UserData createUser(@RequestBody UserData user) {
        return userService.createUser(user);
    }

    // Modifier un utilisateur
    @PutMapping("/{id}")
    public UserData updateUser(@PathVariable Integer id, @RequestBody UserData userDetails) {
        return userService.updateUser(id, userDetails);
    }

    // Supprimer un utilisateur
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable Integer id) {
        userService.deleteUser(id);
        return "Utilisateur supprimé avec succès";
    }
}
