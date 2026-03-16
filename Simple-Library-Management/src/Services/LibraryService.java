package Services;

import Exceptions.LibraryException;
import Models.Book;
import Models.Member;
import Models.Transaction;

import java.io.IOException;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LibraryService implements Serializable {
    private List<Book> books;
    private List<Member> members;
    private List<Transaction> transactions;
    private final FileService fileService;

   public LibraryService() {
       this.books = new ArrayList<>();
       this.members = new ArrayList<>();
       this.transactions = new ArrayList<>();
       this.fileService = new FileService();
       loadData();
   }

   private void loadData() {
       books = fileService.loadBooks();
       members = fileService.loadMember();
       transactions = fileService.loadTransaction();

   }

   private void saveData(){
       try {
           fileService.saveBooks(books);
           fileService.saveMember(members);
           fileService.saveTransaction(transactions);
       } catch (IOException e) {
           throw new RuntimeException(e);
       }
   }

   public void addBook(Book book){
       books.add(book);
       saveData();
       System.out.println("Book Successfully Saved!");
   }

   public List<Book> getAllBooks() {
       return new ArrayList<>(books);
   }

   public Book findBookById(int id) throws LibraryException {
       return books.stream().filter(book -> book.getId() == id).findFirst().orElseThrow(()-> new LibraryException("Books not found with ID "+ id));
   }

   public List<Book> searchBooks(String keyWord) {
       return books.stream().filter(b-> b.getTitle().toLowerCase().contains(keyWord.toLowerCase()) || b.getAuthor().toLowerCase().contains(keyWord.toLowerCase())).collect(Collectors.toList());
   }

   public void updateBook(Book updatedBook) throws LibraryException {
       Book book = findBookById(updatedBook.getId());
       book.setTitle(updatedBook.getTitle());
       book.setAuthor(updatedBook.getAuthor());
       book.setIsbn(updatedBook.getIsbn());
       book.setQuantity(updatedBook.getQuantity());
       saveData();
   }

   public void deleteBook(int id) throws LibraryException {
       Book book = findBookById(id);
       books.remove(book);
       saveData();
       System.out.println("Book Deleted Successfully!");
   }

   public void addMember(Member member) {
       members.add(member);
       saveData();
       System.out.println("Member Added Successfully!");
   }

   public List<Member> getAllMembers() {
       return new ArrayList<>(members);
   }

   public Member findMemberById(int id) throws LibraryException {
       return members.stream().filter(member -> member.getId() == id).findFirst().orElseThrow(() -> new LibraryException("Member not found with Id " + id));
   }

   public void updateMember(Member updatedMember) throws LibraryException {
       Member member = findMemberById(updatedMember.getId());
       member.setName(updatedMember.getName());
       member.setEmail(updatedMember.getEmail());
       member.setPhone(updatedMember.getPhone());
       saveData();
   }

   public void deleteMember(int id) throws LibraryException {
       Member member = findMemberById(id);
       if(!member.getBorrowedBooks().isEmpty()) {
           throw new LibraryException("Cannot delete member with borrowed books");
       }

       members.remove(member);
       saveData();
       System.out.println("Member Removed Successfully!");
   }

   public void borrowBook(int bookId, int memberId) throws LibraryException {
       Book book = findBookById(bookId);
       Member member = findMemberById(memberId);

       if(book.getAvailableQuantity() <= 0){
           throw new LibraryException("Book is not available");
       }

       if(member.getBorrowedBooks().size() >= 5){
           throw new LibraryException("Memer has reached maximum borrowing limit");
       }

       book.setAvailableQuantity(book.getAvailableQuantity() - 1);
       member.borrowBook(bookId);

       int transactionId = transactions.size() + 1;
       Transaction transaction = new Transaction(transactionId, bookId, memberId, LocalDate.now());
       transactions.add(transaction);

       saveData();
       System.out.println("Transaction Saved Successfully!");
   }

   public void returnBook(int bookId, int memberId) throws LibraryException {
       Book book = findBookById(bookId);
       Member member = findMemberById(memberId);

       Transaction transaction = transactions.stream().filter(t -> t.getBookId() == bookId && t.getMemberId() == memberId && t.getStatus().equals("BORROWED")).findFirst().orElseThrow(() -> new LibraryException("No Active Borrowing Found"));

       book.setAvailableQuantity(book.getAvailableQuantity() + 1);
       member.returnBook(bookId);
       transaction.setReturnDate(LocalDate.now());

       saveData();
       System.out.println("Book Successfully Returned!");
   }

   public List<Transaction> getAllTransactions() {
       return new ArrayList<>(transactions);
   }

   public List<Transaction> getMemberTransactions(int memberId) {
       return transactions.stream().filter(t -> t.getMemberId() == memberId).collect(Collectors.toList());
   }
}
