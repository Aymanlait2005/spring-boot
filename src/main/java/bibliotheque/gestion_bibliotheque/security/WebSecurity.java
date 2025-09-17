package bibliotheque.gestion_bibliotheque.security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
public class WebSecurity {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // تعطيل CSRF
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll() // السماح لكل request بلا authentication
            );

        return http.build();
    }
}
