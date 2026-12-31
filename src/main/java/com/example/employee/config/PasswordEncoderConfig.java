package com.example.employee.config;

import org.jspecify.annotations.Nullable;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordEncoderConfig {

	@Bean
	public PasswordEncoder passwordEncoder() {
		BCryptPasswordEncoder delegate = new BCryptPasswordEncoder();

		return new PasswordEncoder() {
			@Override
			public @Nullable String encode(@Nullable CharSequence rawPassword) {
				if (rawPassword == null) {
					return null;
				}
				return delegate.encode(rawPassword);
			}

			@Override
			public boolean matches(@Nullable CharSequence rawPassword, @Nullable String encodedPassword) {
				if (rawPassword == null || encodedPassword == null
						|| rawPassword.isEmpty() || encodedPassword.isEmpty()) {
					return false;
				}
				return delegate.matches(rawPassword, encodedPassword);
			}
		};
	}
}
