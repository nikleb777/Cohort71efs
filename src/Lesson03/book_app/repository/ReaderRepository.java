package Lesson03.book_app.repository;

import Lesson02.book_app.domain.Book;
import Lesson03.book_app.domain.Reader;

import java.util.ArrayList;
import java.util.List;

public class ReaderRepository {

    private List<Reader> readers = new ArrayList<>();

    public Reader save(Reader reader) {
        readers.add(reader);
        return reader;
    }

    public Reader findByReaderId(int id) {
        return readers.stream()
                .filter(r -> r.getUser().getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Reader> findAll() {
        return new ArrayList<>(readers);
    }

    public Reader deleteById(int id) {
        Reader reader = readers.stream()
                .filter(r -> r.getUser().getId() == id)
                .findFirst()
                .orElse(null);

        if (reader != null) {
            readers.remove(reader);
        }
        return reader;
    }

    public void update(Reader reader) {
        int id = reader.getUser().getId();
        String newAdress = reader.getUser().getAddress();
        String newEmail = reader.getUser().getEmail();
        List<Book> newbook = reader.getBooks();
        readers.stream()
                .filter(r -> r.getUser().getId() == id)
                .forEach(r -> {
                    r.setBooks(newbook);
                    r.getUser().setEmail(newEmail);
                    r.getUser().setAddress(newAdress);
                });

    }

}
