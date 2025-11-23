package oop.construct.ex;

public class Book {

    String title;
    String author;
    int page;

    Book(){
        this("","",0);
    } //생성자가 하나 있어서 자동으로 생성안된다

    Book(String title, String author) {
        this(title,author,0);
    }
    Book(String title, String author, int page) {
        this.title = title;
        this.author = author;
        this.page = page;
    }
        void displayInfo () {
            System.out.println("제목:" + title + "저자: " + author + "페이지: " + page);
        }
    }
