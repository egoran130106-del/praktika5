import java.util.Arrays;

public class РеализацияComparable {
    static class Book implements Comparable<Book> {
        final String title;
        final int pages;

        Book(String title, int pages) {
            this.title = title;
            this.pages = pages;
        }

        @Override
        public int compareTo(Book other) {
            int byPages = Integer.compare(pages, other.pages);
            if (byPages != 0) {
                return byPages;
            }
            return title.compareTo(other.title);
        }
    }

    public static void main(String[] args) {
        Book[] books = {
            new Book("Преступление и наказание", 560),
            new Book("Капитанская дочка", 160),
            new Book("Отцы и дети", 240),
            new Book("Дубровский", 160)
        };

        Arrays.sort(books);

        for (Book book : books) {
            System.out.println(book.title + " " + book.pages);
        }
    }
}
