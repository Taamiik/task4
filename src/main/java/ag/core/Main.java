package ag.core;

import ag.core.entity.User;
import ag.core.service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(Main.class, args);

        UserService userService = context.getBean(UserService.class);

        performAllOperations(userService);
    }

    private static void performAllOperations(UserService userService) {
        try {
            // 1. СОЗДАНИЕ ПОЛЬЗОВАТЕЛЕЙ
            User user1 = userService.createUser("Ivan");
            User user2 = userService.createUser("Alexandr");

            // 2. ПОЛУЧЕНИЕ ПОЛЬЗОВАТЕЛЯ ПО ID
            Optional<User> foundedUser = userService.getUserById(user1.getId());

            // 3. ПОЛУЧЕНИЕ ВСЕХ ПОЛЬЗОВАТЕЛЕЙ
            List<User> allUsers = userService.getAllUsers();

            // 4. ОБНОВЛЕНИЕ ПОЛЬЗОВАТЕЛЯ
            user2.setUsername("Sergey");
            User updatedUser = userService.updateUser(user2);

            // 5. УДАЛЕНИЕ ПОЛЬЗОВАТЕЛЯ ПО ID
            String statusDeletedUser = userService.deleteUser(user1.getId());
            System.out.println(statusDeletedUser);

        } catch (Exception e) {
            System.err.println("Ошибка во время выполнения операций: " + e.getMessage());
        }
    }
}