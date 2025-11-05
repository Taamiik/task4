package ag.core.service;

import ag.core.dao.UserDao;
import ag.core.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserDao userDao;

    public User createUser(String username) {
        User user = new User(username);
        return userDao.save(user);
    }


    public String deleteUser(Long id) {
        if (userDao.existsById(id)) {
            userDao.deleteById(id);
            return "Пользователь успешно удален";
        }
        return "Не удалось удалить пользователя";
    }

    public Optional<User> getUserById(Long id) {
        return userDao.findById(id);
    }

    public List<User> getAllUsers() {
        return userDao.findAll();
    }

    public User updateUser(User user) {
        return userDao.save(user);
    }
}