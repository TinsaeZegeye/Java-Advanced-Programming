package Services;

import Models.Book;
import Models.Member;
import Models.Transaction;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileService implements Serializable {

    private static final String BOOKS_FILE = "data/books.txt";
    private static final String MEMBERS_FILE = "data/members.txt";
    private static final String TRANSACTION_FILE = "data/transaction.txt";

    public void saveBooks(List<Book> books) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(BOOKS_FILE);
             ObjectOutputStream oos  = new ObjectOutputStream(fos) ) {

            oos.writeObject(books);

            oos.flush();
            System.out.println("Books successfully written to " + BOOKS_FILE);
        } catch(IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Book> loadBooks() throws IOException {
        File file = new File(BOOKS_FILE);
        List<Book> books = new ArrayList<>();

        if (!file.exists()) return new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(BOOKS_FILE);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            books = (List<Book>) ois.readObject();
        } catch(IOException | ClassNotFoundException e){
            throw new RuntimeException(e);
        }

        return books;
    }

    public void saveMember(List<Member> member) throws IOException {
        try(
                FileOutputStream fos = new FileOutputStream(MEMBERS_FILE);
                ObjectOutputStream oos = new ObjectOutputStream(fos) ) {

            oos.writeObject(member);

            oos.flush();
            System.out.println("Member successfully added to " + MEMBERS_FILE);
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public List<Member> loadMember() throws IOException, ClassNotFoundException {
        File file = new File(MEMBERS_FILE);
        List<Member> members = new ArrayList<>();

        if(!file.exists()) return new ArrayList<>();

        try(FileInputStream fis = new FileInputStream(MEMBERS_FILE);
            ObjectInputStream ois = new ObjectInputStream(fis)
        ) {
           members = (List<Member>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        return members;
    }

    public void saveTransaction(List<Transaction> transaction) throws IOException {
        try( FileOutputStream fos = new FileOutputStream(TRANSACTION_FILE);
             ObjectOutputStream  oos  =  new ObjectOutputStream(fos)
        ) {
            oos.writeObject(transaction);

            oos.flush();
            System.out.println("Transaction Saved Successfully to " + TRANSACTION_FILE);
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public List<Transaction> loadTransaction() throws IOException, ClassNotFoundException {
        File file = new File(TRANSACTION_FILE);
        List<Transaction> transactions = new ArrayList<>();

        if(!file.exists()) return new ArrayList<>();
        try(FileInputStream fis = new FileInputStream(TRANSACTION_FILE);
            ObjectInputStream ois = new ObjectInputStream(fis)
        ) {
            transactions = (List<Transaction>) ois.readObject();
        } catch(IOException | ClassNotFoundException e){
            throw new RuntimeException(e);
        }

        return transactions;
    }
}
