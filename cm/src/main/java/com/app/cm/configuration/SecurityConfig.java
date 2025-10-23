package com.app.cm.configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import com.app.cm.services.impl.SecurityCustomUserDetailsService;

@Configuration
public class SecurityConfig {

     @Autowired
     private SecurityCustomUserDetailsService userDetailsService;

     @Bean
     public AuthenticationProvider authenticationProvider() {
          DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider();
          daoAuthenticationProvider.setUserDetailsService(userDetailsService);
          daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());

          return daoAuthenticationProvider;

     }

     @Bean
     public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
         // CONFIGURING URLS
          httpSecurity.authorizeHttpRequests(
                    authorize -> {
                         // authorize.requestMatchers("/home", "/signup", "/login", "/do-signup").permitAll();

                         //AUTHENTICATE ALL ROUTES STARTS WITH /USER
                         authorize.requestMatchers("/user/**").authenticated();
                         // PERMIT ACESS TO ALL OTHER ROUTES
                         authorize.anyRequest().permitAll();
                         
                    });

          // DEFAULT LOGIN
          // TO CHANGE ANYTHING REGARDING FORM LOGIN
          httpSecurity.formLogin(
               formLogin ->
               {
                    formLogin.loginPage("/login");
                    formLogin.loginProcessingUrl("/do-login");
                    formLogin.successForwardUrl("/user/dashboard");
                    formLogin.failureForwardUrl("/login?error=true");
                    formLogin.usernameParameter("email");
                    formLogin .passwordParameter("password");
               }
          );


          httpSecurity.csrf(AbstractHttpConfigurer::disable); // OR USE A POST METHOD HANDELLER FOR  /LOGOUT IN USER CONTROLLER
          httpSecurity.logout(
               FormLogOut ->{
                    FormLogOut
                    .logoutUrl("/logout")
                    .logoutSuccessUrl("/login?logout=true");
                    
               }
          );

          return httpSecurity.build();
     }

     @Bean
     public PasswordEncoder passwordEncoder() {
          return new BCryptPasswordEncoder();
     }

}
