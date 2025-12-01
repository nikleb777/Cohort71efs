package Lesson03.book_app.service;

import Lesson03.book_app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// Setter Injection (через сеттер)
// Setter Injection (через сеттер) - для опциональных зависимостей
@Service
public class UserService {
    private UserRepository userRepository;
    private EmailService emailService;  // опциональная зависимость

    @Autowired
    public void setRepository(UserRepository repository) {
        this.userRepository = repository;
    }

    @Autowired(required = false)
    public void setEmailService(EmailService emailService) {
        this.emailService = emailService;
    }
}