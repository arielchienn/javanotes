public class Library_53 {

    String name;
    Book_53[] books;

    //接收&使用做好的books array
    Library_53(String name, Book_53[] books){
        this.name = name;
        this.books = books;
    }

    void displayInfo(){
        for(Book_53 book : books){
            System.out.println("Book title: " + book.title + "pages: " + book.pages);
        }
    }

}
