package Models;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

public class Transaction implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private int transactionId;
    private int bookId;
    private int memberId;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private String status;

    public Transaction(int transactionId, int bookId, int memberId, LocalDate borrowDate) {
        this.transactionId = transactionId;
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowDate = borrowDate;
        this.status = "BORROWED";
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public void setBorrowDate(LocalDate borrowDate) {
        this.borrowDate = borrowDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
        this.status = "RETURNED";
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String toString(){
        return String.format("Transaction ID: %s | Book ID: %d | Member ID: %d | Borrow: %s | Return: %s | Status: %s",
                transactionId, bookId, memberId, borrowDate, returnDate != null ? returnDate : "Not Returned", status);
    }
}
