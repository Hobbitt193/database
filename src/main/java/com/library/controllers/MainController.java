package com.library.controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.library.database.DBConnection;
import com.library.models.Book;
import com.library.models.Member;
import com.library.models.Rental;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {
    @FXML
    private TableView<Book> tableBook;
    @FXML
    private TableColumn<Book, Integer> colId;
    @FXML
    private TableColumn<Book, String> colTitle;
    @FXML
    private TableColumn<Book, String> colAuthor;
    @FXML
    private TableColumn<Book, String> colIsbn;
    @FXML
    private TableColumn<Book, String> colQuantity;
    @FXML
    private TableColumn<Book, String> colAv;


    @FXML
    private TableView<Member> tableburtgel;
    @FXML
    private TableColumn<Member, Integer> colmember_id;
    @FXML
    private TableColumn<Member, String> colSurname;
    @FXML
    private TableColumn<Member, String> colName;
    @FXML
    private TableColumn<Member, String> colPhone;
    @FXML
    private TableColumn<Member, String> colEmail;
    @FXML
    private TableColumn<Member, String> colreg_date;

    private ObservableList<Member> memberList = FXCollections.observableArrayList();

    @FXML private Button tureesleh;
@FXML private Button butsaah;
@FXML private RadioButton radiobugd;       
@FXML private RadioButton radiohetersen;   
@FXML private ToggleGroup filterGroup;



    @FXML private TableView<Rental> tablerental;
    @FXML private TableColumn<Rental, Integer> colRentid;
    @FXML private TableColumn<Rental, String> colRead;
    @FXML private TableColumn<Rental, String> colBookname;
    @FXML private TableColumn<Rental, String> colRentday;
    @FXML private TableColumn<Rental, String> colReturnday;
    @FXML private TableColumn<Rental, String> colReturnedday;
    @FXML private TableColumn<Rental, String> colTuluv;
    
    private ObservableList<Rental> rentalList = FXCollections.observableArrayList();
    private FilteredList<Rental> filteredRentals;
    private ObservableList<Book> bookList = FXCollections.observableArrayList();
    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colAuthor.setCellValueFactory(new PropertyValueFactory<>("author"));
        colIsbn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        colAv.setCellValueFactory(new PropertyValueFactory<>("availableQty"));
        loadBooksFromDatabase();
        colmember_id.setCellValueFactory(new PropertyValueFactory<>("id"));
        colSurname.setCellValueFactory(new PropertyValueFactory<>("surname"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colreg_date.setCellValueFactory(new PropertyValueFactory<>("regDate"));
        loadMembersFromDatabase();

        colRentid.setCellValueFactory(new PropertyValueFactory<>("recordId"));
        colRead.setCellValueFactory(new PropertyValueFactory<>("memberName"));
        colBookname.setCellValueFactory(new PropertyValueFactory<>("bookTitle"));
        colRentday.setCellValueFactory(new PropertyValueFactory<>("borrowDate"));
        colReturnday.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        colReturnedday.setCellValueFactory(new PropertyValueFactory<>("returnedDate"));
        colTuluv.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        filteredRentals = new FilteredList<>(rentalList, r -> true);
        tablerental.setItems(filteredRentals);
        loadRentalsFromDatabase();
        

            if (filterGroup != null){
            filterGroup.selectedToggleProperty().addListener((observable, oldToggle, newToggle) -> {
            if (newToggle == radiohetersen){
                filteredRentals.setPredicate(rental -> rental.getStatus().equalsIgnoreCase("hetersen"));
            } else {
                filteredRentals.setPredicate(rental -> true);
            }
        });
    }

        FilteredList<Book> filteredBooks = new FilteredList<>(bookList, b -> true);
        haih.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredBooks.setPredicate(book -> {
                if (newValue == null || newValue.isEmpty()) return true;
                String lowerCaseFilter = newValue.toLowerCase().trim();
                
                if (String.valueOf(book.getId()).contains(lowerCaseFilter)) return true;
                if (book.getTitle() != null && book.getTitle().toLowerCase().contains(lowerCaseFilter)) return true;
                if (book.getAuthor() != null && book.getAuthor().toLowerCase().contains(lowerCaseFilter)) return true;
                if (book.getIsbn() != null && book.getIsbn().toLowerCase().contains(lowerCaseFilter)) return true;
                return false;
            });
        });
        SortedList<Book> sortedBooks = new SortedList<>(filteredBooks);
        sortedBooks.comparatorProperty().bind(tableBook.comparatorProperty());
        tableBook.setItems(sortedBooks);

        // Б. Уншигч хайх логик (Одоо ID болон бусад бүх талбараар хайна)
        FilteredList<Member> filteredMembers = new FilteredList<>(memberList, m -> true);
        burtgelhaih.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredMembers.setPredicate(member -> {
                if (newValue == null || newValue.isEmpty()) return true;
                String lowerCaseFilter = newValue.toLowerCase().trim();
                
                if (String.valueOf(member.getMemberId()).contains(lowerCaseFilter)) return true;
                if (member.getSurname() != null && member.getSurname().toLowerCase().contains(lowerCaseFilter)) return true;
                if (member.getName() != null && member.getName().toLowerCase().contains(lowerCaseFilter)) return true;
                if (String.valueOf(member.getPhone()).contains(lowerCaseFilter)) return true;
                if (member.getEmail() != null && member.getEmail().toLowerCase().contains(lowerCaseFilter)) return true;
                return false;
            });
        });
        SortedList<Member> sortedMembers = new SortedList<>(filteredMembers);
        sortedMembers.comparatorProperty().bind(tableburtgel.comparatorProperty());
        tableburtgel.setItems(sortedMembers);


    }
    private void loadRentalsFromDatabase() {
        rentalList.clear();
        String query =  "SELECT br.record_id, m.name AS member_name, b.title AS book_title, " +
                        "br.borrow_date, br.due_date, br.return_date, br.status " +
                        "FROM borrow_record br " +
                        "INNER JOIN book b ON br.bookid = b.book_id " +
                        "INNER JOIN member m ON br.memberid = m.member_id ";
        try(Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next())
                {
                rentalList.add(new Rental(
                    rs.getInt("record_id"),
                    rs.getString("member_name"),
                    rs.getString("book_title"),
                    rs.getString("borrow_date"),
                    rs.getString("due_date"),
                    rs.getString("return_date"),
                    rs.getString("status")
                    ));
                }
            
        } catch (SQLException e){
            System.err.println("Turees aldaa! " + e.getMessage());
        }
    }

    private void loadBooksFromDatabase() {
        bookList.clear();
        String query = "SELECT * FROM book";
        try(Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next())
                {
                bookList.add(new Book(
                    rs.getInt("book_id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("isbn"),
                    rs.getInt("quantity"),
                    rs.getInt("available_qty")
                    ));
                }
            if (tableBook != null) {
                System.out.println("TableView-d amjilttai holboloo. Nomiin too: " + bookList.size());
            } else{
                System.err.println("Aldaa 'tableBook' java codetoi holbogdohgui bn. (null)!");
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
    }



    private void loadMembersFromDatabase() {
        memberList.clear();
        String query = "SELECT * FROM member";
        try(Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query)) {
            while (rs.next())
                {
                memberList.add(new Member(
                    rs.getInt("member_id"),
                    rs.getString("surname"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("email"),
                    rs.getString("reg_date")
                    ));
                }
            if (tableburtgel != null) {
                System.out.println("TableView-d amjilttai holboloo. Nomiin too: " + memberList.size());
            } else{
                System.err.println("Aldaa 'tableburtgel' java codetoi holbogdohgui bn. (null)!");
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    @FXML
    private TextField ISBN;

    @FXML
    private TextField Shirheg;

    @FXML
    private TextField haih;

    @FXML
    private TextField nomiinner;

    @FXML
    private TextField zohiolch;

    @FXML
    void NEMEHbutton(ActionEvent event) {

        
        String title = nomiinner.getText();
        String author = zohiolch.getText();
        String isbn = ISBN.getText();
        String qtyStr = Shirheg.getText();

        if (title.isEmpty() || author.isEmpty() || isbn.isEmpty() || qtyStr.isEmpty()) {
            showAlert("aldaa", "buh talbariig buglu", Alert.AlertType.ERROR);
            return;
        }

        String insertQuery = "INSERT INTO book (title, author, isbn, quantity, available_qty) VALUES (?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.setString(3, isbn);
            pstmt.setInt(4, Integer.parseInt(qtyStr));
            pstmt.setInt(5, Integer.parseInt(qtyStr));

            pstmt.executeUpdate();

            nomiinner.clear();
            zohiolch.clear();
            ISBN.clear();
            Shirheg.clear();
            loadBooksFromDatabase();
            showAlert("amjilttai", "shine nom nemegdlee", Alert.AlertType.INFORMATION);
        } catch (NumberFormatException e) {
            showAlert("aldaa", "Too shirheg talbart zaaval oruulna uu", Alert.AlertType.ERROR);
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("aldaa", "Ogogdliin sand hadgalahad aldaa garlaa", Alert.AlertType.ERROR);
        }
    }
    

    @FXML
    private TextField Utasniidugaar;

    @FXML
    private TextField Mail;

    @FXML
    private TextField burtgelhaih;

    @FXML
    private TextField ovogner;

    @FXML
    private TextField Nerrr;

    @FXML
    void buttonNEMEH(ActionEvent event) {
        String surname = ovogner.getText();
        String name = Nerrr.getText();
        String phone = Utasniidugaar.getText();
        String email = Mail.getText();

        if (surname.isEmpty() || name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            showAlert("aldaa", "buh talbariig buglu", Alert.AlertType.ERROR);
            return;
        }

        String insertQuery = "INSERT INTO member (surname, name, phone, email) VALUES (?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(insertQuery)) {
            pstmt.setString(1, surname);
            pstmt.setString(2, name);
            pstmt.setString(3, phone);
            pstmt.setString(4, email);

            pstmt.executeUpdate();

            ovogner.clear();
            Nerrr.clear();
            Utasniidugaar.clear();
            Mail.clear();
            loadMembersFromDatabase();
            showAlert("amjilttai", "shine gishuun nemegdlee", Alert.AlertType.INFORMATION);
        } catch (NumberFormatException e) {
            showAlert("aldaa", "Too shirheg talbart zaaval oruulna uu", Alert.AlertType.ERROR);
        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("aldaa", "Ogogdliin sand hadgalahad aldaa garlaa", Alert.AlertType.ERROR);
        }
    }
    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    @FXML
void tureesleh(ActionEvent event) {
    try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/library/dialog.fxml"));
        javafx.scene.Parent root = loader.load();

        RentController dialogController = loader.getController();

        javafx.stage.Stage stage = new javafx.stage.Stage();
        stage.setTitle("Номын шинэ түрээс бүртгэх");
        stage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
        stage.setScene(new javafx.scene.Scene(root));
        stage.showAndWait();

        // Цонх хаагдсан бол шинэчлэнэ
        if (dialogController.isSaved()) {
            loadRentalsFromDatabase();
            loadBooksFromDatabase();
        }

    } catch (java.io.IOException e) {
        System.err.println("Түрээслэх цонх нээхэд алдаа гарлаа: " + e.getMessage());
        e.printStackTrace();
    }
}
    @FXML
void butsaah(ActionEvent event) {
    Rental selectedRental = tablerental.getSelectionModel().getSelectedItem();

    if (selectedRental == null) {
        showAlert("Алдаа", "Буцаах бүртгэл сонгоно уу!", Alert.AlertType.ERROR);
        return;
    }
    if (selectedRental.getStatus().equalsIgnoreCase("hetersen")) {
        showAlert("Мэдээлэл", "Энэ ном аль хэдийн буцаагдсан байна!", Alert.AlertType.WARNING);
        return;
    }

    String updateRental =   "UPDATE borrow_record SET return_date = CURDATE(), status = 'hetersen' " +
                            "WHERE record_id = ?";
    String updateBook   =   "UPDATE book SET available_qty = available_qty + 1 " +
                            "WHERE book_id = (SELECT bookid FROM borrow_record WHERE record_id = ?)";

    try (Connection conn = DBConnection.getConnection()) {
        try (PreparedStatement ps1 = conn.prepareStatement(updateRental)) {
            ps1.setInt(1, selectedRental.getrecordId());
            ps1.executeUpdate();
        }
        try (PreparedStatement ps2 = conn.prepareStatement(updateBook)) {
            ps2.setInt(1, selectedRental.getrecordId());
            ps2.executeUpdate();
        }

        loadRentalsFromDatabase();
        loadBooksFromDatabase();
        showAlert("Амжилттай", "Ном буцаагдлаа!", Alert.AlertType.INFORMATION);

    } catch (SQLException e) {
        e.printStackTrace();
        showAlert("Алдаа", "Буцаахад алдаа гарлаа: " + e.getMessage(), Alert.AlertType.ERROR);
            }
    }
    

}