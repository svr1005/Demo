import Data.Book;

import java.sql.SQLOutput;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class BookStoreChallenge {

    public static void main(String[] args) {

         List<Book> books = Arrays.asList(
                new Book("Fiction", 15.99, 2018, "The Silent Garden"),
                new Book("Science", 22.50, 2020, "Cosmic Wonders"),
                new Book("Fiction", 12.75, 2005, "Echoes in the Rain"),
                new Book("Biography", 18.00, 2022, "A Life in Code"),
                new Book("Technology", 35.90, 2023, "Java Stream Mastery"),
                new Book("Fiction", 14.50, 2018, "The Midnight Library"),
                new Book("Science", 25.99, 2015, "Quantum Realm"),
                new Book("Technology", 40.00, 2023, "Advanced Spring Boot"),
                new Book("Biography", 16.99, 2019, "The Innovator's Journey"),
                new Book("Fiction", 9.99, 1998, "Old Man and the Sea")
        );

        /*
        - Discounted Books: The bookstore is planning a sale.
            Identify all books that are priced over $20. Display these books.
        */
        System.out.println("Answer 1");
        books.stream().filter(book -> book.getPrice()>20).forEach(System.out::println);
         /*
        - Classics Collection: The bookstore is launching a classics collection.
            Identify and display books that were published before the year 2000.
         */
        System.out.println();
        System.out.println();

        System.out.println("Answer 2");
         books.stream().filter(book->book.getPublicationYear()<2000).forEach(System.out::println);
         /*
        - Upcoming Titles: Generate a list of future book titles for the next year
            by adding the suffix "(Coming Soon)" to all the current titles.
         */
        System.out.println();
        System.out.println();
        System.out.println("Answer 3");
         books.stream().filter(book -> book.getPublicationYear()==2023).map(book->book.getTitle()+"(Coming Soon)").forEach(System.out::println);
        /*
        - Sort by Price: The bookstore wants to print price tags for all the books.
            Display the books sorted by their prices in ascending order.
        */
        System.out.println();
        System.out.println();
        System.out.println("Answer 4");
        books.stream().sorted(Comparator.comparingDouble(Book::getPrice)).forEach(System.out::println);
        books.stream().sorted((a, b) -> Double.compare(b.getPrice(), a.getPrice())).forEach(System.out::println);
        /*
        - Rare Books: The bookstore believes there might be rare books in the
            collection. A rare book is one where the title has more than 20
            characters. Identify and display these books.
         */
        System.out.println();
        System.out.println();
        System.out.println("Answer 5");
        books.stream().filter(book -> book.getTitle().length()>20).forEach(System.out::println);

        Map<String, Integer> collect = books.stream().map(Book::getTitle).collect(Collectors.toMap(title -> title, String::length,
                Integer::sum));
        System.out.println(collect);
        System.out.println();
        System.out.println();

        try {
            extracted();
        }catch(RuntimeException e)
        {
            System.out.println("Exception is handeled continuing the program flow");
            e.printStackTrace();
        }
        System.out.println();
        System.out.println();
    }

    public static void extracted () {
        Optional<String> optionalString = Optional.ofNullable(null);
        optionalString.ifPresent(System.out::println);
        System.out.println(optionalString.isPresent());
        System.out.println(Optional.empty());
        System.out.println(optionalString.orElse("This is null"));
        String result = optionalString.orElseGet(() -> "Any Value");
        System.out.println(result);
        String notFound = optionalString.orElseThrow(() -> new RuntimeException("Not Found"));
        System.out.println(notFound);
    }


}
