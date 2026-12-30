package level1.exercise1.services;

import level1.exercise1.model.Book;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class LibraryService {

    private final List<Book> bookList = new ArrayList<>();

    public boolean existsByTitle(String title){
        for (Book book : bookList){
            if (book.getTitle().equals(title)) return  true;
        }
        return  false;
    }

    public void addBook(Book book){
        if (!(existsByTitle(book.getTitle()))){
            bookList.add(book);
        }
    }

    public List<Book> getBookList() {
        return bookList;
    }

    public String getTitleAt(int position ){
        return  bookList.get(position).getTitle();

    }

    public void  addBookAt(int position, Book book){
      if (!(existsByTitle(book.getTitle()))){
          bookList.add(position, book);
      }
    }

    public void  removeByTitle(String title){
        for (Book book : bookList){
            if (book.getTitle().equals(title)){
                bookList.remove(book);
                return;
            }
        }
    }

    public List<Book>getSortedBooks(){
        List<Book> sortedBooks = new ArrayList<>(bookList);
        Comparator<Book> order = Comparator.comparing(Book::getTitle);
        sortedBooks.sort(order);
        return sortedBooks;
    }



}
