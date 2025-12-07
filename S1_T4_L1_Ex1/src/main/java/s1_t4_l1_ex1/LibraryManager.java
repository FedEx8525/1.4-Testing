package s1_t4_l1_ex1;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class LibraryManager {
    private List<Book> books;

    public LibraryManager() {
        this.books = new ArrayList<>();
    }

    public List<Book> getBooks() {
        return books;
    }

    public boolean addBook(Book newBook){

        if (books.contains(newBook)) {
          return false;
        }
        books.add(newBook);
        Collections.sort(books);

        return true;
    }

    public boolean addBookAtPosition(int position, Book newBook) {
        if (books.contains(newBook)) {
            return false;
        }
        if (position >= 0 && position <= books.size()) {
            books.add(position, newBook);
            return true;
        }
        return false;
    }

    public String getBookByPosition(int position) {
        if (position >= 0 && position < books.size()) {
            return books.get(position).getTitle();
        }
        return null;
    }

   public boolean removeBookByTitle(String bookTitle) {
        Iterator<Book> it = books.iterator();
        while (it.hasNext()) {
            Book newBook = it.next();

            if (newBook.getTitle().equalsIgnoreCase(bookTitle)) {
                it.remove();
                Collections.sort(books);
                return true;
            }
        }
        return false;
   }

}
