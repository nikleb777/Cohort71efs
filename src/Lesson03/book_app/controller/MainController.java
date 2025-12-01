package Lesson03.book_app.controller;

import Lesson03.book_app.service.ReaderService;

public class MainController {
    private ReaderService readerService;    // <- зависимость
    //private UserService userServiceervice;

    public MainController(ReaderService readerService) {
        this.readerService = readerService;
    }
}
