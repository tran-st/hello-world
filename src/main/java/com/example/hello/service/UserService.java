package com.example.hello.service;
import com.example.hello.dto.LoginResponse;
import com.example.hello.model.UserRecord;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {
    private final Set<String> blacklistedTokens = ConcurrentHashMap.newKeySet();
    private final Map<String, Integer> loginAttempts = new ConcurrentHashMap<>();
    private final Map<String, UserRecord> users = new ConcurrentHashMap<>();
    private final JwtService jwtService;

    public UserService(JwtService jwtService) {
        users.put("admin", new UserRecord("1234", "ADMIN"));
        users.put("npc", new UserRecord("123", "NPC"));
        this.jwtService = jwtService;
    }

    public LoginResponse login(String username, String password) {
        String message;
        String token = null;

        int attempts = loginAttempts.getOrDefault(username, 0) + 1;
        loginAttempts.put(username, attempts);

        if (attempts > 3) {
            message = "Get this tosser out of here!";
            return new LoginResponse(message, false, attempts, token);
        }

        UserRecord user = users.get(username);

        if (user != null && user.password().equals(password)) {
            if ("admin".equals(username)){
                message = username + " has logged in with maximum permissions. Get them an Irish whiskey, by order of the Peaky Blinders.";
            } else {
                message = "Get this " + username + " a seat by the bathroom.";
            }
            token = jwtService.generateToken(username, user.role());
            loginAttempts.put(username, 0);
            return new LoginResponse(message, true, attempts, token);
        }

        message = "Incorrect login.";
        return new LoginResponse(message, false, attempts, token);
    }

    public String logout(String token) {
        if (blacklistedTokens.contains(token)) {
            return "Token is already blacklisted. Go home.";
        }

        String username = jwtService.extractUsername(token);
        blacklistedTokens.add(token);

        return username + " has left the pub";
    }

    public String me(String token) {
        try {
            if (blacklistedTokens.contains(token)) {
                return "Token is blacklisted. You're now cut off.";
            }

            String username = jwtService.extractUsername(token);
            if (!username.isEmpty() && jwtService.isTokenValid(token, username)) {
                return username + " is logged in.";
            } else {
                return "Nobody is at the bar.";
            }
        } catch (IllegalArgumentException e) {
            return "Invalid or expired token.";
        }
    }

    public boolean isAdmin(String token) {
        return jwtService.extractUserRole(token).equals("ADMIN");
    }
}
