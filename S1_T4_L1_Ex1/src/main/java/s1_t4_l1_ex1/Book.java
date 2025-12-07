package s1_t4_l1_ex1;

import java.util.Objects;

public class Book implements Comparable<Book>{
    private String title = "";


    public Book(String title) {
        if(title == null) throw new IllegalArgumentException("Enter the title of the book");
        this.title = title;
    }

    public String getTitle() {
        return this.title;
    }

    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return this.title.equalsIgnoreCase(book.title);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(title.toLowerCase());
    }

    @Override
    public int compareTo(Book o) {
        return this.title.compareToIgnoreCase(o.title);
    }


    @Override
    public String toString() {
        return "The book is " +this.getTitle();
    }

}
