//package learningSpringbootApp.springSecurity.inMemoryUserCreation;
//
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.core.userdetails.User;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig {
//
//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return new BCryptPasswordEncoder();     //by doing this we dont need to mention {id} inside .password()
//    }
//
//    @Bean
//    public UserDetailsService userDetailsService() {
//        UserDetails user1 = User.withUsername("user1")
//                .password("{noop}password1")
//                .roles("ADMIN").build();
//
//        UserDetails user2 = User.withUsername("user2")
//                .password("{noop}password2")
//                .roles("USER").build();
//
//        // password hashed using bcrypt algorithm
//        UserDetails user3 = User.withUsername("user3")
//                .password("{bcrypt}" + new BCryptPasswordEncoder().encode("password3"))
//                .roles("USER").build();
//
//        // password hashed using bcrypt algorithm without {id} in .password()
//        UserDetails user4 = User.withUsername("user3")
//                .password(new BCryptPasswordEncoder().encode("password3"))
//                .roles("USER").build();
//
//        return new InMemoryUserDetailsManager(user1, user2);
//    }
//}
