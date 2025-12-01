package Lesson03.book_app.service;

import Lesson03.book_app.domain.Reader;
import Lesson03.book_app.repository.ReaderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// Constructor Injection (через конструктор) - рекомендуемый вариант
@Service
public class ReaderService {
    private ReaderRepository readerRepository;  // <- зависимость

    @Autowired
    public ReaderService(ReaderRepository readerRepository) {
        this.readerRepository = readerRepository;
    }

    public Reader findReader(int id) {
        return readerRepository.findByReaderId(id);
    }
}
