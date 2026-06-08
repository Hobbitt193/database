package com.library.models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Rental {
    private final IntegerProperty recordId;
    private final StringProperty memberName;
    private final StringProperty bookTitle;
    private final StringProperty borrowDate;
    private final StringProperty returnDate;
    private final StringProperty returnedDate;
    private final StringProperty status;

    public Rental(int recordId, String memberName, String bookTitle, 
    String borrowDate, String returnDate, String returnedDate, String status) {
        this.recordId = new SimpleIntegerProperty(recordId);
        this.memberName = new SimpleStringProperty(memberName);
        this.bookTitle = new SimpleStringProperty(bookTitle);
        this.borrowDate = new SimpleStringProperty(borrowDate);
        this.returnDate = new SimpleStringProperty(returnDate);
        this.returnedDate = new SimpleStringProperty(returnedDate);
        this.status = new SimpleStringProperty(status);
    }

    public int getrecordId() { return recordId.get(); }
    public IntegerProperty recordIdProperty() { return recordId; }

    public String getMemberName() { return memberName.get(); }
    public StringProperty memberNameProperty() { return memberName; }

    public String getBookTitle() { return bookTitle.get(); }
    public StringProperty bookTitleProperty() { return bookTitle; }

    public String getBorrowDate() { return borrowDate.get(); }
    public StringProperty borrowDateProperty() { return borrowDate; }

    public String getReturnDate() { return returnDate.get(); }
    public StringProperty returnDateProperty() { return returnDate; }

    public String getReturnedDate() { return returnedDate.get(); }
    public StringProperty returnedDateProperty() { return returnedDate; }

    public String getStatus() { return status.get(); }
    public StringProperty statusProperty() { return status; }
}