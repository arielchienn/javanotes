public class Aggregation_53 {
    public static void main(String[] args) {

        // aggregation = represents a "has-a" relationship between objects
        // one object contains another object as part of its structure
        // but the contained object/s can exist independently

        // ex:圖書館可以包含書, 但圖書館和書也獨立存在
        // 比如建立了圖書館object, 刪除之後書object不會被影響

        Book_53 book1 = new Book_53("book1", 123);
        Book_53 book2 = new Book_53("book2", 456);

        Book_53[] books = {book1, book2};

        Library_53 library = new Library_53("NYC", books);
        library.displayInfo();

    }
}
