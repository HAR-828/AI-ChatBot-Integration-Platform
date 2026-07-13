// // package com.examly.springapp.configuration;

// // import org.springframework.context.annotation.Bean;
// // import org.springframework.context.annotation.Configuration;
// // import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// // import org.springframework.security.web.SecurityFilterChain;

// // @Configuration
// // public class WebSecurityConfig {

// //     @Bean
// //     SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

// //         http
// //                 .csrf().disable()
// //                 .authorizeHttpRequests(auth ->
// //                         auth.anyRequest().permitAll());

// //         return http.build();
// //     }

// // }

// package com.examly.springapp.configuration;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.web.SecurityFilterChain;

// @Configuration
// public class WebSecurityConfig {

//     @Bean
//     public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

//         http
//             .csrf().disable()
//             .authorizeHttpRequests(auth -> auth
//                 .antMatchers(
//                     "/swagger-ui/**",
//                     "/swagger-ui.html",
//                     "/v3/api-docs/**"
//                 ).permitAll()
//                 .anyRequest().permitAll()
//             );

//         return http.build();
//     }
// }