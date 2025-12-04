package User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    public List<UserData> getAllUsers() {
        return userRepo.findAll();
    }

    public Optional<UserData> getUserById(Integer id) {
        return userRepo.findById(id);
    }

    public UserData createUser(UserData user) {
        return userRepo.save(user);
    }

    public UserData updateUser(Integer id, UserData userDetails) {
        Optional<UserData> optionalUser = userRepo.findById(id);
        if (optionalUser.isPresent()) {
            UserData user = optionalUser.get();
            user.setUsername(userDetails.getUsername());
            user.setPassword(userDetails.getPassword());
            user.setRole(userDetails.getRole());
            return userRepo.save(user);
        }
        return null;
    }

    public void deleteUser(Integer id) {
        userRepo.deleteById(id);
    }
}
