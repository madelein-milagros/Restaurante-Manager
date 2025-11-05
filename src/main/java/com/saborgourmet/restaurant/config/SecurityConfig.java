package com.saborgourmet.restaurant.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        // Recursos estáticos permitidos para todos
                        .requestMatchers("/static/css/**", "/static/css/js/**", "/images/**").permitAll()

                        // Rutas públicas
                        .requestMatchers("/", "/login").permitAll()

                        // Rutas con control de roles según tu requerimiento
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/pedidos/**").hasAnyRole("MOZO", "COCINERO")
                        .requestMatchers("/ventas/**").hasAnyRole("CAJERO", "ADMIN")
                        .requestMatchers("/inventario/**").hasRole("ADMIN")
                        .requestMatchers("/admin/bitacora/**").hasRole("ADMIN")

                        // Rutas de los módulos que ya tenemos
                        .requestMatchers("/clientes/**").hasAnyRole("ADMIN", "MOZO", "CAJERO")
                        .requestMatchers("/mesas/**").hasAnyRole("ADMIN", "MOZO")

                        // Cualquier otra ruta requiere autenticación
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/")
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutRequestMatcher(new AntPathRequestMatcher("/logout"))
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                )
                .exceptionHandling(exception -> exception
                        .accessDeniedPage("/access-denied")
                );

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        UserDetails admin = User.builder()
                .username("admin")
                .password(passwordEncoder().encode("admin123"))
                .roles("ADMIN")
                .build();

        UserDetails mozo = User.builder()
                .username("mozo")
                .password(passwordEncoder().encode("mozo123"))
                .roles("MOZO")
                .build();

        UserDetails cajero = User.builder()
                .username("cajero")
                .password(passwordEncoder().encode("cajero123"))
                .roles("CAJERO")
                .build();

        UserDetails cocinero = User.builder()
                .username("cocinero")
                .password(passwordEncoder().encode("cocinero123"))
                .roles("COCINERO")
                .build();

        return new InMemoryUserDetailsManager(admin, mozo, cajero, cocinero);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}