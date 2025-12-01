package Lesson03.book_app;

import Lesson03.book_app.controller.MainController;
import Lesson03.book_app.repository.ReaderRepository;
import Lesson03.book_app.service.ReaderService;

public class BookApp {
    public static void main(String[] args) {

        ReaderRepository readerRepository = new ReaderRepository();
        ReaderService readerService = new ReaderService(readerRepository);
        MainController mainController = new MainController(readerService);



    }
}
