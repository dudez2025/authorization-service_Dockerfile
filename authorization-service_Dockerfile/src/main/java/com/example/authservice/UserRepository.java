package com.example.authservice;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Repository
public class UserRepository {
    
    public List<Authorities> getUserAuthorities(String user, String password) {
        // Имитация базы данных пользователей
        List<User> users = Arrays.asList(
            new User("admin", "admin123", Arrays.asList(Authorities.READ, Authorities.WRITE, Authorities.DELETE)),
            new User("user", "user123", Arrays.asList(Authorities.READ)),
            new User("editor", "editor123", Arrays.asList(Authorities.READ, Authorities.WRITE))
        );
        
        // Поиск пользователя с совпадающими логином и паролем
        return users.stream()
                .filter(u -> u.getUsername().equals(user) && u.getPassword().equals(password))
                .findFirst()
                .map(User::getAuthorities)
                .orElse(new ArrayList<>());
    }
    
    // Вспомогательный класс для хранения данных пользователя
    private static class User {
        private String username;
        private String password;
        private List<Authorities> authorities;
        
        public User(String username, String password, List<Authorities> authorities) {
            this.username = username;
            this.password = password;
            this.authorities = authorities;
        }
        
        public String getUsername() { return username; }
        public String getPassword() { return password; }
        public List<Authorities> getAuthorities() { return authorities; }
    }
}