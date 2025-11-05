package com.example.tour;

import com.example.tour.model.Tour;
import com.example.tour.model.User;
import com.example.tour.repository.TourRepository;
import com.example.tour.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.time.LocalDate;

@SpringBootApplication
public class TourApplication {
	public static void main(String[] args) {
		SpringApplication.run(TourApplication.class, args);
	}

	@Bean
	public CommandLineRunner initData(UserRepository userRepository,
									  TourRepository tourRepository,
									  BCryptPasswordEncoder encoder) {
		return args -> {


			if (userRepository.findAll().isEmpty()) {
				User admin = new User();
				admin.setEmail("admin@example.com");
				admin.setPassword(encoder.encode("admin"));
				admin.setRole("ROLE_ADMIN");
				userRepository.save(admin);

				User user = new User();
				user.setEmail("user@example.com");
				user.setPassword(encoder.encode("user"));
				user.setRole("ROLE_USER");
				userRepository.save(user);
			}

			// Добавляем несколько туров, если их нет
			if (tourRepository.findAll().isEmpty()) {
				Tour paris = new Tour();
				paris.setDestination("Париж, Франция");
				paris.setPrice(1200.00);
				paris.setDepartureDate(LocalDate.of(2026, 6, 15));
				tourRepository.save(paris);

				Tour tokyo = new Tour();
				tokyo.setDestination("Токио, Япония");
				tokyo.setPrice(1800.50);
				tokyo.setDepartureDate(LocalDate.of(2026, 8, 5));
				tourRepository.save(tokyo);

				Tour rome = new Tour();
				rome.setDestination("Рим, Италия");
				rome.setPrice(950.00);
				rome.setDepartureDate(LocalDate.of(2026, 9, 10));
				tourRepository.save(rome);
			}
		};
	}
}
