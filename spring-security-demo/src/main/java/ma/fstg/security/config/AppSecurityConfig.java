package ma.fstg.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class AppSecurityConfig {

    @Bean
    public UserDetailsService customUsers() {
        UserDetails manager = User.withUsername("manager")
                .password("{noop}2222")
                .roles("MANAGER")
                .build();

        UserDetails client = User.withUsername("client")
                .password("{noop}3333")
                .roles("CLIENT")
                .build();

        return new InMemoryUserDetailsManager(manager, client);
    }

    @Bean
    public SecurityFilterChain filterChainConfig(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/management/**").hasRole("MANAGER")
                        .requestMatchers("/client-area/**").hasAnyRole("CLIENT", "MANAGER")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/signin")
                        .loginProcessingUrl("/perform_login")
                        .defaultSuccessUrl("/home", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/signin?logout")
                        .permitAll()
                );

        return http.build();
    }
}