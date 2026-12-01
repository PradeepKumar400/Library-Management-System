import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;


//book class
class Book {
    private int bookId;
    private String bookName;
    private String author;
    private String category;
    private int totalCopies;
    private int availableCopies;

    Book(int bookId, String bookName, String author,String category,int totalCopies) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.category=category;
        this.totalCopies=totalCopies;
        this.availableCopies=totalCopies;
    }

    public String getAuthor() {
        return author;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

   public int getAvailableCopies() {
       return availableCopies;
   }
   public String getCategory() {
       return category;
   }
   public int getTotalCopies() {
       return totalCopies;
   }


   public void updateBook(String bookName,String author,String category,int totalCopies){
      int issuedCopies=this.totalCopies-this.availableCopies;
      this.bookName=bookName;
      this.author=author;
      this.category=category;
      this.totalCopies=totalCopies;
      this.availableCopies = totalCopies - issuedCopies;

   }

     public void issueBook(){
        availableCopies--;
     } 
     public void returnBook(){
        availableCopies++;
     }

    public void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Category: " + category);
        System.out.println("Total Copies: " + totalCopies);
        System.out.println("Available Copies: " + availableCopies);
    }
}


//user class
class User{
    private int userId;
    private String userName;
    private String email;
    private String phone;

    public User(int userId,String userName,String email,String phone){
        this.userId=userId;
        this.userName=userName;
       this.email=email;
       this.phone=phone;
    }

    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return phone;
    }
    public int getUserId() {
        return userId;
    }
    public String getUserName() {
        return userName;
    }

    public void updateUser(String userName,String email,String phone){
      this.userName=userName;
      this.email=email;
      this.phone=phone;
    }

    public void displayUser(){

        System.out.println("userId :" +userId);
        System.out.println("Name :" +userName);
        System.out.println("Email :" +email);
        System.out.println("Phone :" +phone);
    }

}


//issue record class
class IssueRecord{
    private int issueId;
    private int bookId;
    private int userId;
    private LocalDate issueDate;
    private LocalDate returnDate;

    public IssueRecord(int issueId,int bookId,int userId){
        this.issueId=issueId;
        this.bookId=bookId;
        this.userId=userId;
        this.issueDate=LocalDate.now();
        this.returnDate=null;
    }
    public int getBookId() {
        return bookId;
    }
    public LocalDate getIssueDate() {
        return issueDate;
    }
    public int getIssueId() {
        return issueId;
    }
    public LocalDate getReturnDate() {
        return returnDate;
    }
    public int getUserId() {
        return userId;
    }

    public boolean isIssued(){
        return returnDate==null;
    }
    
    public void returnBook(){
        returnDate=LocalDate.now();
    }

    public void displayHistory() {

        System.out.println("Issue ID: " + issueId);
        System.out.println("Book ID: " + bookId);
        System.out.println("User ID: " + userId);
        System.out.println("Issue Date: " + issueDate);

        if (returnDate == null) {
            System.out.println("Return Date: Not returned");
            System.out.println("Status: ISSUED");
        } else {
            System.out.println("Return Date: " + returnDate);
            System.out.println("Status: RETURNED");
        }
 
}
}


//library class
class Library {
   private  ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<IssueRecord> history = new ArrayList<>();

     private int nextIssueId = 1;


    //helper methods
    //find book using book id
   private Book findBook(int bookId) {
        for(Book book:books){
            if(book.getBookId() == bookId){
                return book;
            }
        }
       return null;
    }
    //find user using by Id

     private User findUser(int userId) {
        for(User user:users){
            if(user.getUserId() == userId){
                return user;
            }
        }
       return null;
    }

    //find issue record using issueId

     private IssueRecord findIssueRecord(int issueId) {
        for(IssueRecord issueRecord:history){
            if(issueRecord.getIssueId() == issueId){
                return issueRecord;
            }
        }
       return null;
    }

    //CURD Operations for all users,books,issue Records
    
    //addBook
    public void addBook(Book book){
       if(findBook(book.getBookId()) !=null){
      System.out.println("Book Id already Exists");
      return ;
       }
       if(book.getTotalCopies()<=0){
     System.out.println("Copies must be greater than zero.");
    }
        books.add(book);
        System.out.println("Book added successfully.");
    }

    // View all books
    public void viewBooks(){
        if(books.isEmpty()){
            System.out.println("Books not available");
            return ;
        }
        for(Book book:books){
            book.displayBook();
        }
    }
    //search book
    public void searchBook(int bookId){
        Book book=findBook(bookId);
        if(book== null){
            System.out.println("Book not found");
        }else{
        book.displayBook();
    }
}

// Update book
    public void updateBook(int bookId, String name,
                           String author, String category, int copies) {

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        int issuedCopies = book.getTotalCopies()
                - book.getAvailableCopies();

        if (copies <= 0 || copies < issuedCopies) {
            System.out.println("Invalid quantity. Check issued copies.");
            return;
        }

        book.updateBook(name, author, category, copies);

        System.out.println("Book updated successfully.");
    }

     // Delete book
    public void deleteBook(int bookId) {

        Book book = findBook(bookId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (book.getAvailableCopies() != book.getTotalCopies()) {
            System.out.println("Cannot delete. Some copies are issued.");
            return;
        }

        books.remove(book);
        System.out.println("Book deleted successfully.");
    }

    // CURD operations for user,
    //addUser
    public void addUser(User user){
         if(findUser(user.getUserId()) !=null){
      System.out.println("User Id already Exists");
      return ;
       }
         users.add(user);
        System.out.println("User added successfully.");
    }

    // View all users
    public void viewUser(){
        if(users.isEmpty()){
            System.out.println("User not available");
            return;
        }
        for(User user:users){
            user.displayUser();
        }
    }


    //search user

    public void searchUser(int userId){
        User user=findUser(userId);
        if(user == null){
            System.out.println("User Not found");
        }
       user.displayUser();
    }
    
    // Update user
    public void updateUser(int userId, String name,
                           String email, String phone) {

        User user = findUser(userId);

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        user.updateUser(name, email, phone);
        System.out.println("User updated successfully.");
    }

    // Delete user
    public void deleteUser(int userId) {

        User user = findUser(userId);

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        for (IssueRecord record : history) {

            if (record.getUserId() == userId && record.isIssued()) {
                System.out.println("Cannot delete user. Return the book first.");
                return;
            }
        }

        users.remove(user);
        System.out.println("User deleted successfully.");
    }

 //issue book

    public void issueBook(int bookId, int userId) {

        Book book = findBook(bookId);
        User user = findUser(userId);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("Book is not available.");
            return;
        }

        book.issueBook();

        IssueRecord record =
                new IssueRecord(nextIssueId++, bookId, userId);

        history.add(record);

        System.out.println("Book issued successfully.");
        System.out.println("Your Issue ID is: " + record.getIssueId());
    }

    //Return book

    public void returnBook(int issueId) {

        IssueRecord record = findIssueRecord(issueId);

        if (record == null) {
            System.out.println("Invalid Issue ID.");
            return;
        }

        if (!record.isIssued()) {
            System.out.println("Book already returned.");
            return;
        }

        Book book = findBook(record.getBookId());

        if (book == null) {
            System.out.println("Book record not found.");
            return;
        }

        book.returnBook();
        record.returnBook();

        System.out.println("Book returned successfully.");
    }

    //  issue history 

    public void viewHistory() {

        if (history.isEmpty()) {
            System.out.println("No issue history available.");
            return;
        }

        for (IssueRecord record : history) {
            record.displayHistory();
        }
    }
}
   
public class LibraryManagementSystem {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        while (true) {

            System.out.println("LIBRARY MANAGEMENT SYSTEM");

            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Update Book");
            System.out.println("5. Delete Book");

            System.out.println("6. Register User");
            System.out.println("7. View Users");
            System.out.println("8. Search User");
            System.out.println("9. Update User");
            System.out.println("10. Delete User");

            System.out.println("11. Issue Book");
            System.out.println("12. Return Book");
            System.out.println("13. View Issue History");

            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID: ");
                    int bookId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter Book Name: ");
                    String bookName = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Total Copies: ");
                    int copies = Integer.parseInt(sc.nextLine());

                    Book book = new Book(bookId, bookName,
                            author, category, copies);

                    library.addBook(book);
                    break;

                case 2:

                    library.viewBooks();
                    break;

                case 3:

                    System.out.print("Enter Book ID: ");
                    library.searchBook(Integer.parseInt(sc.nextLine()));
                    break;

                case 4:

                    System.out.print("Enter Book ID: ");
                    int updateBookId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Book Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Author: ");
                    String newAuthor = sc.nextLine();

                    System.out.print("Enter New Category: ");
                    String newCategory = sc.nextLine();

                    System.out.print("Enter New Total Copies: ");
                    int newCopies = Integer.parseInt(sc.nextLine());

                    library.updateBook(updateBookId, newName,
                            newAuthor, newCategory, newCopies);
                    break;

                case 5:

                    System.out.print("Enter Book ID: ");
                    library.deleteBook(Integer.parseInt(sc.nextLine()));
                    break;

                case 6:

                    System.out.print("Enter User ID: ");
                    int userId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter User Name: ");
                    String userName = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    User user = new User(userId, userName, email, phone);

                    library.addUser(user);
                    break;

                case 7:

                    library.viewUser();
                    break;

                case 8:

                    System.out.print("Enter User ID: ");
                    library.searchUser(Integer.parseInt(sc.nextLine()));
                    break;

                case 9:

                    System.out.print("Enter User ID: ");
                    int updateUserId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Name: ");
                    String updatedName = sc.nextLine();

                    System.out.print("Enter New Email: ");
                    String updatedEmail = sc.nextLine();

                    System.out.print("Enter New Phone: ");
                    String updatedPhone = sc.nextLine();

                    library.updateUser(updateUserId, updatedName,
                            updatedEmail, updatedPhone);
                    break;

                case 10:

                    System.out.print("Enter User ID: ");
                    library.deleteUser(Integer.parseInt(sc.nextLine()));
                    break;

                case 11:

                    System.out.print("Enter Book ID: ");
                    int issueBookId = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter User ID: ");
                    int issueUserId = Integer.parseInt(sc.nextLine());

                    library.issueBook(issueBookId, issueUserId);
                    break;

                case 12:

                    System.out.print("Enter Issue ID: ");
                    int issueId = Integer.parseInt(sc.nextLine());

                    library.returnBook(issueId);
                    break;

                case 13:

                    library.viewHistory();
                    break;

                case 0:

                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid choice.");
            }
        }
    }
}
