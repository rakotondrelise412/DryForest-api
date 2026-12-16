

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


                        // =========================
                        // PUBLIC ROUTES
                        // =========================
                        .requestMatchers(RoutesConstants.PUBLIC).permitAll()


                        // =========================
                        // GET - READ
                        // =========================


                        // Users : ADMIN uniquement
                        .requestMatchers(HttpMethod.GET,
                                "/api/users", "/api/users/**")
                        .hasRole("ADMIN")


                        // Persons : ADMIN et MANAGER
                        .requestMatchers(HttpMethod.GET,
                                "/api/persons", "/api/persons/**")
                        .hasAnyRole("ADMIN", "MANAGER")


                        // Categories
                        .requestMatchers(HttpMethod.GET,
                                "/api/categories", "/api/categories/**")
                        .hasAnyRole("ADMIN", "MANAGER", "OBSERVER", "PATROL_AGENT")


                        // Species types
                        .requestMatchers(HttpMethod.GET,
                                "/api/species-types", "/api/species-types/**")
                        .hasAnyRole("ADMIN", "OBSERVER")


                        // Species
                        .requestMatchers(HttpMethod.GET,
                                "/api/species", "/api/species/**")
                        .hasAnyRole("ADMIN", "OBSERVER")


                        // Zone types
                        .requestMatchers(HttpMethod.GET,
                                "/api/zone-types", "/api/zone-types/**")
                        .hasAnyRole("ADMIN", "MANAGER")


                        // Zone needs
                        .requestMatchers(HttpMethod.GET,
                                "/api/zone-needs", "/api/zone-needs/**")
                        .hasAnyRole("ADMIN", "MANAGER", "OBSERVER", "PATROL_AGENT")


                        // Severities
                        .requestMatchers(HttpMethod.GET,
                                "/api/severities", "/api/severities/**")
                        .hasAnyRole("ADMIN", "OBSERVER")


                        // Incident types
                        .requestMatchers(HttpMethod.GET,
                                "/api/incident-types", "/api/incident-types/**")
                        .hasAnyRole("ADMIN", "OBSERVER")


                        // Observation types
                        .requestMatchers(HttpMethod.GET,
                                "/api/observation-types", "/api/observation-types/**")
                        .hasAnyRole("ADMIN", "MANAGER")


                        // Patrol groups
                        .requestMatchers(HttpMethod.GET,
                                "/api/patrol-groups", "/api/patrol-groups/**")
                        .hasAnyRole("ADMIN", "MANAGER", "OBSERVER", "PATROL_AGENT")


                        // Sites
                        .requestMatchers(HttpMethod.GET,
                                "/api/sites", "/api/sites/**")
                        .hasAnyRole("ADMIN", "OBSERVER")


                        // Zones
                        .requestMatchers(HttpMethod.GET,
                                "/api/zones", "/api/zones/**")
                        .hasAnyRole("ADMIN", "OBSERVER")




                        // =========================
                        // POST - CREATE
                        // =========================


                        // ADMIN uniquement
                        .requestMatchers(HttpMethod.POST,
                                "/api/users", "/api/users/**",
                                "/api/persons", "/api/persons/**",
                                "/api/sites", "/api/sites/**",
                                "/api/zones", "/api/zones/**")
                        .hasRole("ADMIN")


                        // ADMIN et MANAGER : données de référence
                        .requestMatchers(HttpMethod.POST,
                                "/api/categories", "/api/categories/**",
                                "/api/species-types", "/api/species-types/**",
                                "/api/species", "/api/species/**",
                                "/api/zone-types", "/api/zone-types/**",
                                "/api/zone-needs", "/api/zone-needs/**",
                                "/api/severities", "/api/severities/**",
                                "/api/incident-types", "/api/incident-types/**",
                                "/api/observation-types", "/api/observation-types/**",
                                "/api/patrol-groups", "/api/patrol-groups/**")
                        .hasAnyRole("ADMIN", "MANAGER")




                        // =========================
                        // PUT - UPDATE
                        // =========================


                        // ADMIN uniquement
                        .requestMatchers(HttpMethod.PUT,
                                "/api/users", "/api/users/**",
                                "/api/persons", "/api/persons/**",
                                "/api/sites", "/api/sites/**",
                                "/api/zones", "/api/zones/**")
                        .hasRole("ADMIN")


                        // ADMIN et MANAGER : données de référence
                        .requestMatchers(HttpMethod.PUT,
                                "/api/categories", "/api/categories/**",
                                "/api/species-types", "/api/species-types/**",
                                "/api/species", "/api/species/**",
                                "/api/zone-types", "/api/zone-types/**",
                                "/api/zone-needs", "/api/zone-needs/**",
                                "/api/severities", "/api/severities/**",
                                "/api/incident-types", "/api/incident-types/**",
                                "/api/observation-types", "/api/observation-types/**",
                                "/api/patrol-groups", "/api/patrol-groups/**")
                        .hasAnyRole("ADMIN", "MANAGER")




                        // =========================
                        // DELETE - DELETE
                        // =========================


                        // ADMIN uniquement
                        .requestMatchers(HttpMethod.DELETE,
                                "/api/users", "/api/users/**",
                                "/api/persons", "/api/persons/**",
                                "/api/sites", "/api/sites/**",
                                "/api/zones", "/api/zones/**")
                        .hasRole("ADMIN")


                        // ADMIN et MANAGER : données de référence
                        .requestMatchers(HttpMethod.DELETE,
                                "/api/categories", "/api/categories/**",
                                "/api/species-types", "/api/species-types/**",
                                "/api/species", "/api/species/**",
                                "/api/zone-types", "/api/zone-types/**",
                                "/api/zone-needs", "/api/zone-needs/**",
                                "/api/severities", "/api/severities/**",
                                "/api/incident-types", "/api/incident-types/**",
                                "/api/observation-types", "/api/observation-types/**",
                                "/api/patrol-groups", "/api/patrol-groups/**")
                        .hasAnyRole("ADMIN", "MANAGER")




                        // =========================
                        // OTHER AUTHENTICATED ROUTES
                        // =========================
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



