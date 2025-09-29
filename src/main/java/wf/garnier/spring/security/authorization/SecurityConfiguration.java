package wf.garnier.spring.security.authorization;

import java.util.List;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import wf.garnier.spring.security.authorization.user.DemoUser;
import wf.garnier.spring.security.authorization.user.DemoUserDetailsService;

@Configuration
@EnableWebSecurity
class SecurityConfiguration {

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http.authorizeHttpRequests(auth -> {


			auth.requestMatchers("/").permitAll();
			auth.requestMatchers("/css/*").permitAll();
			auth.requestMatchers("/favicon.ico").permitAll();
			auth.requestMatchers("/favicon.svg").permitAll();
			auth.requestMatchers("/error").permitAll();


      auth.requestMatchers("/admin").hasAuthority("ADMIN");


			auth.anyRequest().authenticated();
		}).formLogin(formLogin -> formLogin.defaultSuccessUrl("/private")).build();
	}

  @Bean
  UserDetailsService userDetailsService() {
    return new DemoUserDetailsService(List.of(
        new DemoUser("josh", "p", "josh@example.com", List.of("user", "admin")),
        new DemoUser("daniel", "p", "daniel@example.com", List.of("user")),
        new DemoUser("alice", "p", "alice@corp.example.com", List.of("user")),
        new DemoUser("bob", "p", "bob@ext.example.com", List.of("user"))
    ));
  }

}
