package learningSpringbootApp.springSecurity.inDBUserCreation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserAuthController {

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private UserAuthEntityService userAuthEntityService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserAuthEntity userAuth) {
        userAuth.setPassword(passwordEncoder.encode(userAuth.getPassword()));

        userAuthEntityService.save(userAuth);

        return ResponseEntity.ok("User registered successfully");
    }

    @GetMapping("/user")
    public ResponseEntity<String> getHello() {
        return ResponseEntity.ok("Hello");
    }
}
