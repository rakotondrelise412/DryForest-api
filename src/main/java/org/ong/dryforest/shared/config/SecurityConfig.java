
package org.ong.dryforest.shared.config;

import lombok.RequiredArgsConstructor;
import org.ong.dryforest.modules.identity.service.UserService;
import org.ong.dryforest.shared.constants.RoutesConstants;
import org.ong.dryforest.shared.security.CustomAccessDeniedHandler;
import org.ong.dryforest.shared.security.CustomAuthenticationEntryPoint;
import org.ong.dryforest.shared.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtFilter jwtFilter;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    private final CustomAuthenticationEntryPoint authenticationEntryPoint;
    private final CustomAccessDeniedHandler accessDeniedHandler;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {

        return http
                .csrf(AbstractHttpConfigurer::disable)

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(RoutesConstants.PUBLIC).permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/users").hasAnyRole("ADMIN")
                        .requestMatchers(HttpMethod.GET, "/api/persons").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers(HttpMethod.GET, "/api/categories").hasAnyRole("ADMIN", "MANAGER", "OBSERVER", "PATROL_AGENT")
                        .requestMatchers(HttpMethod.GET, "/api/species-types").hasAnyRole("ADMIN", "OBSERVER")
                        .requestMatchers(HttpMethod.GET, "/api/species").hasAnyRole("ADMIN", "OBSERVER")
                        .requestMatchers(HttpMethod.GET, "/api/zone-types").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers(HttpMethod.GET, "/api/zone-needs").hasAnyRole("ADMIN", "MANAGER", "OBSERVER", "PATROL_AGENT")
                        .requestMatchers(HttpMethod.GET, "/api/severities").hasAnyRole("ADMIN", "OBSERVER")
                        .requestMatchers(HttpMethod.GET, "/api/incident-types").hasAnyRole("ADMIN", "OBSERVER")
                        .requestMatchers(HttpMethod.GET, "/api/observation-types").hasAnyRole("ADMIN", "MANAGER")
                        .requestMatchers(HttpMethod.GET, "/api/patrol-groups").hasAnyRole("ADMIN", "MANAGER", "OBSERVER", "PATROL_AGENT")
                        .requestMatchers(HttpMethod.GET, "/api/sites").hasAnyRole("ADMIN", "OBSERVER")
                        .requestMatchers(HttpMethod.GET, "/api/zones").hasAnyRole("ADMIN", "OBSERVER")
                        .anyRequest().authenticated()
                )

                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(authenticationEntryPoint)
                        .accessDeniedHandler(accessDeniedHandler)
                )

                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                )

                .build();
    }

    @Bean
    public AuthenticationManager authenticationManager() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(userService);

        provider.setPasswordEncoder(passwordEncoder);

        return new ProviderManager(provider);
    }
}
