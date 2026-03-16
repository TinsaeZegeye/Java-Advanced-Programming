package Services;

import Models.Book;
import Models.Member;
import Models.Transaction;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileService implements Serializable {

    private static final String BOOKS_FILE = "src/Data/books.txt";
    private static final String MEMBERS_FILE = "src/Data/members.txt";
    private static final String TRANSACTION_FILE = "src/Data/transaction.txt";

    public void saveBooks(List<Book> books) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(BOOKS_FILE);
             ObjectOutputStream oos  = new ObjectOutputStream(fos) ) {

            oos.writeObject(books);
            oos.flush();
        } catch(IOException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Book> loadBooks() {
        File file = new File(BOOKS_FILE);

        if (!file.exists() || file.length() == 0) {
            return new ArrayList<>();
        }

        try (FileInputStream fis = new FileInputStream(BOOKS_FILE);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            return (List<Book>) ois.readObject();

        } catch(EOFException e) {
            return new ArrayList<>();
        } catch(IOException | ClassNotFoundException e){
            throw new RuntimeException("Error loading books: " + e.getMessage(), e);
        }
    }

    public void saveMember(List<Member> member) throws IOException {
        try (FileOutputStream fos = new FileOutputStream(MEMBERS_FILE);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(member);
            oos.flush();
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public List<Member> loadMember() {
        File file = new File(MEMBERS_FILE);

        if(!file.exists() || file.length() == 0) {
            return new ArrayList<>();
        }

        try(FileInputStream fis = new FileInputStream(MEMBERS_FILE);
            ObjectInputStream ois = new ObjectInputStream(fis)) {

            return (List<Member>) ois.readObject();

        } catch(EOFException e) {
            return new ArrayList<>();
        } catch(IOException | ClassNotFoundException e) {
            throw new RuntimeException("Error loading members: " + e.getMessage(), e);
        }
    }

    public void saveTransaction(List<Transaction> transaction) throws IOException {
        try(FileOutputStream fos = new FileOutputStream(TRANSACTION_FILE);
            ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(transaction);
            oos.flush();
        } catch (IOException e){
            throw new RuntimeException(e);
        }
    }

    public List<Transaction> loadTransaction() {
        File file = new File(TRANSACTION_FILE);

        if(!file.exists() || file.length() == 0) {
            return new ArrayList<>();
        }

        try(FileInputStream fis = new FileInputStream(TRANSACTION_FILE);
            ObjectInputStream ois = new ObjectInputStream(fis)) {

            return (List<Transaction>) ois.readObject();

        } catch(EOFException e) {
            return new ArrayList<>();
        } catch(IOException | ClassNotFoundException e){
            throw new RuntimeException("Error loading transactions: " + e.getMessage(), e);
        }
    }
}