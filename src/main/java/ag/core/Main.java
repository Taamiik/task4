package ag.core;

import ag.core.entity.User;
import ag.core.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.Random;
import java.util.UUID;
import java.util.stream.Collectors;

@Configuration
@ComponentScan
public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Main.class);

        UserService userService = context.getBean(UserService.class);

        System.out.println(
                userService.getAllUsers().stream()
                        .map(User::getUsername)
                        .collect(Collectors.joining(" , "))
        );
        System.out.println("Кол-во пользователей : " + userService.getAllUsers().size());

        boolean toggle = false;
        for (int i = 0; i < 2; i++) {
            String newUsername = "user" + UUID.randomUUID().toString().substring(0, 5);
            if (toggle){
                userService.createUser(newUsername);
            }
        }

        for (int i = 1; i < 4; i++) {
            long randId = new Random().nextInt(userService.getAllUsers().size());
            userService.getUsernameById(randId).ifPresentOrElse(
                    name -> System.out.println("ID: " + randId + " - " + "username: " + name),
                    () -> System.out.println("Пользователь с ID: " + randId + " не найден")
            );
        }

        userService.changeUsername(10,"user_2");
        userService.deleteUser(11);
        context.close();
    }
}