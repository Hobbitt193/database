package com.library.controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

import com.library.database.DBConnection;
import com.library.models.Book;
import com.library.models.Member;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.stage.Stage;

public class RentController {

    @FXML private ComboBox<Member> unshigchSongoh;
    @FXML private ComboBox<Book> nomSongoh;
    @FXML private DatePicker dpDueDate;

    private boolean isSaved = false;

    @FXML
    public void initialize() {
        // 14 хоногийн дараа буцаах өдөр автоматаар тавина
        dpDueDate.setValue(LocalDate.now().plusDays(14));
        loadMembers();
        loadBooks();
    }

    private void loadMembers() {
        String query = "SELECT * FROM member";
        try (Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                unshigchSongoh.getItems().add(new Member(
                    rs.getInt("member_id"),
                    rs.getString("surname"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("email"),
                    rs.getString("reg_date")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void loadBooks() {
        String query = "SELECT * FROM book WHERE available_qty > 0";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next()) {
                nomSongoh.getItems().add(new Book(
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("isbn"),
                    rs.getInt("quantity"),
                    rs.getInt("available_qty")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean isSaved() {
        return isSaved;
    }

    @FXML
    void onCancelClick(ActionEvent event) {
        getStage().close();
    }

    @FXML
    void onSaveClick(ActionEvent event) {
        Member selectedMember = unshigchSongoh.getValue();
        Book selectedBook = nomSongoh.getValue();
        LocalDate dueDate = dpDueDate.getValue();

        if (selectedMember == null || selectedBook == null || dueDate == null) {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.ERROR);
            alert.setTitle("Алдаа");
            alert.setHeaderText(null);
            alert.setContentText("Бүх талбарыг бөглөнө үү!");
            alert.showAndWait();
            return;
        }

        String insertRental =   "INSERT INTO borrow_record (bookid, memberid, borrow_date, due_date, status) " +
                                "VALUES (?, ?, CURDATE(), ?, 'active')";
        String updateBook   =   "UPDATE book SET available_qty = available_qty - 1 WHERE book_id = ?";

        try (Connection conn = DBConnection.getConnection()) {
            try (PreparedStatement ps1 = conn.prepareStatement(insertRental)) {
                ps1.setInt(1, selectedBook.getId());
                ps1.setInt(2, selectedMember.getMemberId());
                ps1.setDate(3, java.sql.Date.valueOf(dueDate));
                ps1.executeUpdate();
            }
            try (PreparedStatement ps2 = conn.prepareStatement(updateBook)) {
                ps2.setInt(1, selectedBook.getId());
                ps2.executeUpdate();
            }

            isSaved = true;
            getStage().close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Stage getStage() {
        return (Stage) nomSongoh.getScene().getWindow();
    }
}