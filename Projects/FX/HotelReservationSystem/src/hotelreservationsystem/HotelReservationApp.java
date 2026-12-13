package hotelreservationsystem;

import java.io.InputStream;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HotelReservationApp extends Application {

    private String currentStaffName = "Staff";

    @Override
    public void start(Stage primaryStage) {
        showLoginScene(primaryStage);
    }

    // -------------------------------------------------------------------------
    // Scene 1: Staff Login Scene (Sheet 1 & Sheet 2 Controls + Oracle Login)
    // -------------------------------------------------------------------------
    private void showLoginScene(Stage stage) {
        Label titleLbl = new Label("Grand Nile Hotel - Staff Login");
        titleLbl.getStyleClass().add("title-label");

        ImageView logoView = new ImageView();
        try (InputStream logoStream = getClass().getResourceAsStream("hotel_logo.png")) {
            if (logoStream != null) {
                Image logoImg = new Image(logoStream);
                logoView.setImage(logoImg);
                logoView.setFitWidth(220);
                logoView.setFitHeight(95);
            }
        } catch (Exception ex) {
            System.out.println("Logo image load skipped: " + ex.getMessage());
        }

        Label userLbl = new Label("Username:");
        TextField txtUser = new TextField();
        txtUser.setPromptText("e.g. admin");

        Label passLbl = new Label("Password:");
        PasswordField txtPass = new PasswordField();
        txtPass.setPromptText("Enter password");

        Button btnSignIn = new Button("Sign In");
        btnSignIn.getStyleClass().add("btn-success");
        Button btnSignUp = new Button("Sign Up");
        Button btnClear = new Button("Clear");
        btnClear.getStyleClass().add("btn-secondary");

        HBox btnBox = new HBox(10, btnSignIn, btnSignUp, btnClear);
        btnBox.setAlignment(Pos.CENTER);

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(25));
        grid.getStyleClass().add("card-box");

        grid.add(logoView, 0, 0, 2, 1);
        grid.add(titleLbl, 0, 1, 2, 1);
        grid.add(userLbl, 0, 2);
        grid.add(txtUser, 1, 2);
        grid.add(passLbl, 0, 3);
        grid.add(txtPass, 1, 3);
        grid.add(btnBox, 0, 4, 2, 1);

        VBox root = new VBox(grid);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        btnClear.setOnAction((ActionEvent e) -> {
            txtUser.clear();
            txtPass.clear();
        });

        btnSignUp.setOnAction((ActionEvent e) -> {
            showSignUpScene(stage);
        });

        btnSignIn.setOnAction((ActionEvent e) -> {
            String uname = txtUser.getText().trim();
            String pwd = txtPass.getText().trim();

            if (uname.isEmpty() || pwd.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Missing Data", "Please enter username and password.");
                return;
            }

            Connection conn = getOpenConnection();
            if (conn == null) {
                return;
            }

            String sql = "SELECT full_name FROM hotel_users WHERE username = ? AND password = ?";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setString(1, uname);
                pst.setString(2, pwd);
                try (ResultSet res = pst.executeQuery()) {
                    if (res.next()) {
                        currentStaffName = res.getString("full_name");
                        showAlert(Alert.AlertType.INFORMATION, "Signed In", "Welcome back, " + currentStaffName);
                        showDashboardScene(stage);
                    } else {
                        showAlert(Alert.AlertType.ERROR, "Invalid Login", "Wrong username or password.");
                    }
                }
            } catch (Exception ex) {
                showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
            } finally {
                closeQuietly(conn);
            }
        });

        Scene scene = new Scene(root, 680, 480);
        applyStyle(scene);
        stage.setTitle("Hotel System - Login");
        stage.setScene(scene);
        stage.show();
    }

    // -------------------------------------------------------------------------
    // Scene 2: Staff Sign Up Scene (Sheet 2 Controls + DB Insert)
    // -------------------------------------------------------------------------
    private void showSignUpScene(Stage stage) {
        Label titleLbl = new Label("Create New Staff Account");
        titleLbl.getStyleClass().add("title-label");

        Label lblId = new Label("Staff ID:");
        TextField tfId = new TextField();

        Label lblName = new Label("Full Name:");
        TextField tfName = new TextField();

        Label lblUser = new Label("Username:");
        TextField tfUser = new TextField();

        Label lblPass = new Label("Password:");
        PasswordField pfPass = new PasswordField();

        Label lblGender = new Label("Gender:");
        ToggleGroup genderGroup = new ToggleGroup();
        RadioButton rbMale = new RadioButton("Male");
        rbMale.setToggleGroup(genderGroup);
        rbMale.setSelected(true);
        RadioButton rbFemale = new RadioButton("Female");
        rbFemale.setToggleGroup(genderGroup);
        HBox genderBox = new HBox(15, rbMale, rbFemale);

        Label lblDate = new Label("Birth Date:");
        DatePicker dpBirth = new DatePicker();
        dpBirth.setPromptText("mm/dd/yyyy");

        CheckBox chkAgree = new CheckBox("I agree to the hotel staff system terms");

        Button btnRegister = new Button("Register");
        btnRegister.getStyleClass().add("btn-success");
        Button btnBack = new Button("Back to Login");
        btnBack.getStyleClass().add("btn-secondary");

        HBox actionBox = new HBox(12, btnRegister, btnBack);

        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(25));
        grid.getStyleClass().add("card-box");

        grid.add(titleLbl, 0, 0, 2, 1);
        grid.add(lblId, 0, 1);
        grid.add(tfId, 1, 1);
        grid.add(lblName, 0, 2);
        grid.add(tfName, 1, 2);
        grid.add(lblUser, 0, 3);
        grid.add(tfUser, 1, 3);
        grid.add(lblPass, 0, 4);
        grid.add(pfPass, 1, 4);
        grid.add(lblGender, 0, 5);
        grid.add(genderBox, 1, 5);
        grid.add(lblDate, 0, 6);
        grid.add(dpBirth, 1, 6);
        grid.add(chkAgree, 0, 7, 2, 1);
        grid.add(actionBox, 0, 8, 2, 1);

        VBox root = new VBox(grid);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));

        btnBack.setOnAction((ActionEvent e) -> {
            showLoginScene(stage);
        });

        btnRegister.setOnAction((ActionEvent e) -> {
            if (!chkAgree.isSelected()) {
                showAlert(Alert.AlertType.WARNING, "Agreement Required", "Please check the agreement box first.");
                return;
            }
            try {
                int id = Integer.parseInt(tfId.getText().trim());
                String fullName = tfName.getText().trim();
                String uname = tfUser.getText().trim();
                String pwd = pfPass.getText().trim();
                String gender = rbMale.isSelected() ? "Male" : "Female";
                LocalDate bDate = dpBirth.getValue();

                if (fullName.isEmpty() || uname.isEmpty() || pwd.isEmpty() || bDate == null) {
                    showAlert(Alert.AlertType.WARNING, "Incomplete Form", "Please fill in all fields and birth date.");
                    return;
                }

                Connection conn = getOpenConnection();
                if (conn == null) {
                    return;
                }

                String sql = "INSERT INTO hotel_users (user_id, full_name, username, password, gender, birth_date) VALUES (?, ?, ?, ?, ?, ?)";
                try (PreparedStatement pst = conn.prepareStatement(sql)) {
                    pst.setInt(1, id);
                    pst.setString(2, fullName);
                    pst.setString(3, uname);
                    pst.setString(4, pwd);
                    pst.setString(5, gender);
                    pst.setString(6, bDate.toString());
                    pst.executeUpdate();
                    showAlert(Alert.AlertType.INFORMATION, "Account Created", "Staff account registered successfully.");
                    showLoginScene(stage);
                } catch (Exception ex) {
                    showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
                } finally {
                    closeQuietly(conn);
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Staff ID must be a valid integer number.");
            }
        });

        Scene scene = new Scene(root, 680, 560);
        applyStyle(scene);
        stage.setTitle("Hotel System - Staff Sign Up");
        stage.setScene(scene);
    }

    // -------------------------------------------------------------------------
    // Scene 3: Main Navigation Dashboard Scene
    // -------------------------------------------------------------------------
    private void showDashboardScene(Stage stage) {
        Label titleLbl = new Label("Grand Nile Hotel - Main Dashboard");
        titleLbl.getStyleClass().add("title-label");

        Label staffLbl = new Label("Logged in as: " + currentStaffName);
        staffLbl.getStyleClass().add("section-label");

        Button btnRooms = new Button("1. Rooms Management");
        btnRooms.getStyleClass().add("nav-button");

        Button btnGuests = new Button("2. Guests Registration");
        btnGuests.getStyleClass().add("nav-button");

        Button btnBooking = new Button("3. New Reservation & Billing");
        btnBooking.getStyleClass().add("nav-button");

        Button btnHistory = new Button("4. Reservations & Check-Out");
        btnHistory.getStyleClass().add("nav-button");

        Button btnReports = new Button("5. Hotel Reports & Statistics");
        btnReports.getStyleClass().add("nav-button");

        Button btnLogout = new Button("Sign Out");
        btnLogout.getStyleClass().add("btn-danger");
        btnLogout.setMinWidth(240);
        btnLogout.setMinHeight(45);

        GridPane navGrid = new GridPane();
        navGrid.setHgap(20);
        navGrid.setVgap(18);
        navGrid.setAlignment(Pos.CENTER);
        navGrid.setPadding(new Insets(25));
        navGrid.getStyleClass().add("card-box");

        navGrid.add(btnRooms, 0, 0);
        navGrid.add(btnGuests, 1, 0);
        navGrid.add(btnBooking, 0, 1);
        navGrid.add(btnHistory, 1, 1);
        navGrid.add(btnReports, 0, 2);
        navGrid.add(btnLogout, 1, 2);

        VBox root = new VBox(15, titleLbl, staffLbl, navGrid);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));

        btnRooms.setOnAction((ActionEvent e) -> showRoomsScene(stage));
        btnGuests.setOnAction((ActionEvent e) -> showGuestsScene(stage));
        btnBooking.setOnAction((ActionEvent e) -> showBookingScene(stage));
        btnHistory.setOnAction((ActionEvent e) -> showReservationsScene(stage));
        btnReports.setOnAction((ActionEvent e) -> showReportsScene(stage));
        btnLogout.setOnAction((ActionEvent e) -> showLoginScene(stage));

        Scene scene = new Scene(root, 760, 500);
        applyStyle(scene);
        stage.setTitle("Hotel System - Dashboard");
        stage.setScene(scene);
    }

    // -------------------------------------------------------------------------
    // Scene 4: Rooms Management Scene (CRUD + TableView for hotel_rooms)
    // -------------------------------------------------------------------------
    private void showRoomsScene(Stage stage) {
        Label titleLbl = new Label("Rooms Management");
        titleLbl.getStyleClass().add("title-label");

        Label lblId = new Label("Room Number:");
        TextField tfRoomId = new TextField();

        Label lblType = new Label("Room Type:");
        ToggleGroup typeGroup = new ToggleGroup();
        RadioButton rbSingle = new RadioButton("Single");
        rbSingle.setToggleGroup(typeGroup);
        rbSingle.setSelected(true);
        RadioButton rbDouble = new RadioButton("Double");
        rbDouble.setToggleGroup(typeGroup);
        RadioButton rbSuite = new RadioButton("Suite");
        rbSuite.setToggleGroup(typeGroup);
        HBox typeBox = new HBox(10, rbSingle, rbDouble, rbSuite);

        Label lblPrice = new Label("Price / Night:");
        TextField tfPrice = new TextField();

        Label lblStatus = new Label("Status:");
        ToggleGroup statusGroup = new ToggleGroup();
        RadioButton rbAvail = new RadioButton("Available");
        rbAvail.setToggleGroup(statusGroup);
        rbAvail.setSelected(true);
        RadioButton rbOcc = new RadioButton("Occupied");
        rbOcc.setToggleGroup(statusGroup);
        HBox statusBox = new HBox(10, rbAvail, rbOcc);

        Button btnAdd = new Button("Add Room");
        btnAdd.getStyleClass().add("btn-success");
        Button btnUpdate = new Button("Update Price");
        Button btnDelete = new Button("Delete Room");
        btnDelete.getStyleClass().add("btn-danger");
        Button btnClear = new Button("Clear");
        btnClear.getStyleClass().add("btn-secondary");
        Button btnBack = new Button("Back to Dashboard");
        btnBack.getStyleClass().add("btn-secondary");

        HBox rowBtns1 = new HBox(10, btnAdd, btnUpdate);
        HBox rowBtns2 = new HBox(10, btnDelete, btnClear);

        GridPane formGrid = new GridPane();
        formGrid.setHgap(12);
        formGrid.setVgap(12);
        formGrid.setPadding(new Insets(20));
        formGrid.getStyleClass().add("card-box");

        formGrid.add(titleLbl, 0, 0, 2, 1);
        formGrid.add(lblId, 0, 1);
        formGrid.add(tfRoomId, 1, 1);
        formGrid.add(lblType, 0, 2);
        formGrid.add(typeBox, 1, 2);
        formGrid.add(lblPrice, 0, 3);
        formGrid.add(tfPrice, 1, 3);
        formGrid.add(lblStatus, 0, 4);
        formGrid.add(statusBox, 1, 4);
        formGrid.add(rowBtns1, 0, 5, 2, 1);
        formGrid.add(rowBtns2, 0, 6, 2, 1);
        formGrid.add(btnBack, 0, 7, 2, 1);

        ObservableList<Room> roomList = FXCollections.observableArrayList();
        TableView<Room> roomTable = new TableView<>();
        roomTable.setPrefWidth(430);
        roomTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        roomTable.setPlaceholder(new Label("No rooms found in database."));

        TableColumn<Room, Integer> colId = new TableColumn<>("Room ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("roomId"));
        TableColumn<Room, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(new PropertyValueFactory<>("roomType"));
        TableColumn<Room, Double> colPrice = new TableColumn<>("Price/Night");
        colPrice.setCellValueFactory(new PropertyValueFactory<>("pricePerNight"));
        TableColumn<Room, String> colStatus = new TableColumn<>("Status");
        colStatus.setCellValueFactory(new PropertyValueFactory<>("roomStatus"));

        roomTable.getColumns().add(colId);
        roomTable.getColumns().add(colType);
        roomTable.getColumns().add(colPrice);
        roomTable.getColumns().add(colStatus);
        roomTable.setItems(roomList);

        loadRooms(roomList, false);

        btnBack.setOnAction((ActionEvent e) -> showDashboardScene(stage));

        btnClear.setOnAction((ActionEvent e) -> {
            tfRoomId.clear();
            tfPrice.clear();
            rbSingle.setSelected(true);
            rbAvail.setSelected(true);
        });

        btnAdd.setOnAction((ActionEvent e) -> {
            try {
                int rId = Integer.parseInt(tfRoomId.getText().trim());
                double price = Double.parseDouble(tfPrice.getText().trim());
                if (price <= 0) {
                    showAlert(Alert.AlertType.WARNING, "Validation", "Price must be greater than zero.");
                    return;
                }
                String rType = rbSingle.isSelected() ? "Single" : (rbDouble.isSelected() ? "Double" : "Suite");
                String rStatus = rbAvail.isSelected() ? "Available" : "Occupied";

                Connection conn = getOpenConnection();
                if (conn == null) {
                    return;
                }
                String sql = "INSERT INTO hotel_rooms (room_id, room_type, price_per_night, room_status) VALUES (?, ?, ?, ?)";
                try (PreparedStatement pst = conn.prepareStatement(sql)) {
                    pst.setInt(1, rId);
                    pst.setString(2, rType);
                    pst.setDouble(3, price);
                    pst.setString(4, rStatus);
                    pst.executeUpdate();
                    loadRooms(roomList, false);
                    showAlert(Alert.AlertType.INFORMATION, "Added", "Room " + rId + " added successfully.");
                } catch (Exception ex) {
                    showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
                } finally {
                    closeQuietly(conn);
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Room Number must be integer and Price must be numeric.");
            }
        });

        btnUpdate.setOnAction((ActionEvent e) -> {
            try {
                int rId = Integer.parseInt(tfRoomId.getText().trim());
                double newPrice = Double.parseDouble(tfPrice.getText().trim());
                Connection conn = getOpenConnection();
                if (conn == null) {
                    return;
                }
                String sql = "UPDATE hotel_rooms SET price_per_night = ? WHERE room_id = ?";
                try (PreparedStatement pst = conn.prepareStatement(sql)) {
                    pst.setDouble(1, newPrice);
                    pst.setInt(2, rId);
                    int rows = pst.executeUpdate();
                    if (rows > 0) {
                        loadRooms(roomList, false);
                        showAlert(Alert.AlertType.INFORMATION, "Updated", "Room price updated.");
                    } else {
                        showAlert(Alert.AlertType.INFORMATION, "Not Found", "No room found with ID " + rId);
                    }
                } catch (Exception ex) {
                    showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
                } finally {
                    closeQuietly(conn);
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Enter valid Room Number and Price.");
            }
        });

        btnDelete.setOnAction((ActionEvent e) -> {
            try {
                int rId = Integer.parseInt(tfRoomId.getText().trim());
                Connection conn = getOpenConnection();
                if (conn == null) {
                    return;
                }
                String sql = "DELETE FROM hotel_rooms WHERE room_id = ?";
                try (PreparedStatement pst = conn.prepareStatement(sql)) {
                    pst.setInt(1, rId);
                    int rows = pst.executeUpdate();
                    if (rows > 0) {
                        loadRooms(roomList, false);
                        showAlert(Alert.AlertType.INFORMATION, "Deleted", "Room deleted.");
                    } else {
                        showAlert(Alert.AlertType.INFORMATION, "Not Found", "No room found with ID " + rId);
                    }
                } catch (Exception ex) {
                    showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
                } finally {
                    closeQuietly(conn);
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Enter valid Room Number.");
            }
        });

        HBox root = new HBox(20, formGrid, roomTable);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));

        Scene scene = new Scene(root, 920, 500);
        applyStyle(scene);
        stage.setTitle("Hotel System - Rooms Management");
        stage.setScene(scene);
    }

    // -------------------------------------------------------------------------
    // Scene 5: Guests Registration Scene (CRUD + TableView for hotel_guests)
    // -------------------------------------------------------------------------
    private void showGuestsScene(Stage stage) {
        Label titleLbl = new Label("Guests Registration");
        titleLbl.getStyleClass().add("title-label");

        Label lblId = new Label("Guest ID:");
        TextField tfGuestId = new TextField();

        Label lblName = new Label("Full Name:");
        TextField tfName = new TextField();

        Label lblPhone = new Label("Phone Number:");
        TextField tfPhone = new TextField();

        Label lblGender = new Label("Gender:");
        ToggleGroup gGroup = new ToggleGroup();
        RadioButton rbMale = new RadioButton("Male");
        rbMale.setToggleGroup(gGroup);
        rbMale.setSelected(true);
        RadioButton rbFemale = new RadioButton("Female");
        rbFemale.setToggleGroup(gGroup);
        HBox gBox = new HBox(12, rbMale, rbFemale);

        CheckBox chkVip = new CheckBox("VIP Member (Eligible for 10% Discount)");

        Button btnAdd = new Button("Add Guest");
        btnAdd.getStyleClass().add("btn-success");
        Button btnUpdate = new Button("Update Phone");
        Button btnDelete = new Button("Delete Guest");
        btnDelete.getStyleClass().add("btn-danger");
        Button btnClear = new Button("Clear");
        btnClear.getStyleClass().add("btn-secondary");
        Button btnBack = new Button("Back to Dashboard");
        btnBack.getStyleClass().add("btn-secondary");

        HBox row1 = new HBox(10, btnAdd, btnUpdate);
        HBox row2 = new HBox(10, btnDelete, btnClear);

        GridPane formGrid = new GridPane();
        formGrid.setHgap(12);
        formGrid.setVgap(12);
        formGrid.setPadding(new Insets(20));
        formGrid.getStyleClass().add("card-box");

        formGrid.add(titleLbl, 0, 0, 2, 1);
        formGrid.add(lblId, 0, 1);
        formGrid.add(tfGuestId, 1, 1);
        formGrid.add(lblName, 0, 2);
        formGrid.add(tfName, 1, 2);
        formGrid.add(lblPhone, 0, 3);
        formGrid.add(tfPhone, 1, 3);
        formGrid.add(lblGender, 0, 4);
        formGrid.add(gBox, 1, 4);
        formGrid.add(chkVip, 0, 5, 2, 1);
        formGrid.add(row1, 0, 6, 2, 1);
        formGrid.add(row2, 0, 7, 2, 1);
        formGrid.add(btnBack, 0, 8, 2, 1);

        ObservableList<Guest> guestList = FXCollections.observableArrayList();
        TableView<Guest> guestTable = new TableView<>();
        guestTable.setPrefWidth(470);
        guestTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        guestTable.setPlaceholder(new Label("No guests registered yet."));

        TableColumn<Guest, Integer> colId = new TableColumn<>("ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("guestId"));
        TableColumn<Guest, String> colName = new TableColumn<>("Name");
        colName.setCellValueFactory(new PropertyValueFactory<>("guestName"));
        TableColumn<Guest, String> colPhone = new TableColumn<>("Phone");
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        TableColumn<Guest, String> colGender = new TableColumn<>("Gender");
        colGender.setCellValueFactory(new PropertyValueFactory<>("gender"));
        TableColumn<Guest, String> colVip = new TableColumn<>("VIP");
        colVip.setCellValueFactory(new PropertyValueFactory<>("isVip"));

        guestTable.getColumns().add(colId);
        guestTable.getColumns().add(colName);
        guestTable.getColumns().add(colPhone);
        guestTable.getColumns().add(colGender);
        guestTable.getColumns().add(colVip);
        guestTable.setItems(guestList);

        loadGuests(guestList);

        btnBack.setOnAction((ActionEvent e) -> showDashboardScene(stage));

        btnClear.setOnAction((ActionEvent e) -> {
            tfGuestId.clear();
            tfName.clear();
            tfPhone.clear();
            rbMale.setSelected(true);
            chkVip.setSelected(false);
        });

        btnAdd.setOnAction((ActionEvent e) -> {
            try {
                int gId = Integer.parseInt(tfGuestId.getText().trim());
                String gName = tfName.getText().trim();
                String phone = tfPhone.getText().trim();
                if (gName.isEmpty() || phone.isEmpty()) {
                    showAlert(Alert.AlertType.WARNING, "Validation", "Name and Phone cannot be empty.");
                    return;
                }
                String gender = rbMale.isSelected() ? "Male" : "Female";
                String vip = chkVip.isSelected() ? "Yes" : "No";

                Connection conn = getOpenConnection();
                if (conn == null) {
                    return;
                }
                String sql = "INSERT INTO hotel_guests (guest_id, guest_name, phone, gender, is_vip) VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement pst = conn.prepareStatement(sql)) {
                    pst.setInt(1, gId);
                    pst.setString(2, gName);
                    pst.setString(3, phone);
                    pst.setString(4, gender);
                    pst.setString(5, vip);
                    pst.executeUpdate();
                    loadGuests(guestList);
                    showAlert(Alert.AlertType.INFORMATION, "Saved", "Guest added successfully.");
                } catch (Exception ex) {
                    showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
                } finally {
                    closeQuietly(conn);
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Guest ID must be an integer.");
            }
        });

        btnUpdate.setOnAction((ActionEvent e) -> {
            try {
                int gId = Integer.parseInt(tfGuestId.getText().trim());
                String phone = tfPhone.getText().trim();
                if (phone.isEmpty()) {
                    showAlert(Alert.AlertType.WARNING, "Validation", "Enter the new phone number.");
                    return;
                }
                Connection conn = getOpenConnection();
                if (conn == null) {
                    return;
                }
                String sql = "UPDATE hotel_guests SET phone = ? WHERE guest_id = ?";
                try (PreparedStatement pst = conn.prepareStatement(sql)) {
                    pst.setString(1, phone);
                    pst.setInt(2, gId);
                    int rows = pst.executeUpdate();
                    if (rows > 0) {
                        loadGuests(guestList);
                        showAlert(Alert.AlertType.INFORMATION, "Updated", "Guest phone updated.");
                    } else {
                        showAlert(Alert.AlertType.INFORMATION, "Not Found", "No guest found with ID " + gId);
                    }
                } catch (Exception ex) {
                    showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
                } finally {
                    closeQuietly(conn);
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Guest ID must be an integer.");
            }
        });

        btnDelete.setOnAction((ActionEvent e) -> {
            try {
                int gId = Integer.parseInt(tfGuestId.getText().trim());
                Connection conn = getOpenConnection();
                if (conn == null) {
                    return;
                }
                String sql = "DELETE FROM hotel_guests WHERE guest_id = ?";
                try (PreparedStatement pst = conn.prepareStatement(sql)) {
                    pst.setInt(1, gId);
                    int rows = pst.executeUpdate();
                    if (rows > 0) {
                        loadGuests(guestList);
                        showAlert(Alert.AlertType.INFORMATION, "Deleted", "Guest removed.");
                    } else {
                        showAlert(Alert.AlertType.INFORMATION, "Not Found", "No guest found with ID " + gId);
                    }
                } catch (Exception ex) {
                    showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
                } finally {
                    closeQuietly(conn);
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Guest ID must be an integer.");
            }
        });

        HBox root = new HBox(20, formGrid, guestTable);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));

        Scene scene = new Scene(root, 960, 520);
        applyStyle(scene);
        stage.setTitle("Hotel System - Guests Registration");
        stage.setScene(scene);
    }

    // -------------------------------------------------------------------------
    // Scene 6: New Reservation & Cost Calculator Scene (Multi-Table Logic)
    // -------------------------------------------------------------------------
    private void showBookingScene(Stage stage) {
        Label titleLbl = new Label("New Reservation & Billing");
        titleLbl.getStyleClass().add("title-label");

        Label lblResId = new Label("Reservation ID:");
        TextField tfResId = new TextField();

        Label lblGuestId = new Label("Guest ID:");
        TextField tfGuestId = new TextField();

        Label lblRoomId = new Label("Room ID:");
        TextField tfRoomId = new TextField();

        Label lblCheckIn = new Label("Check-In Date:");
        DatePicker dpCheckIn = new DatePicker();
        dpCheckIn.setPromptText("mm/dd/yyyy");

        Label lblCheckOut = new Label("Check-Out Date:");
        DatePicker dpCheckOut = new DatePicker();
        dpCheckOut.setPromptText("mm/dd/yyyy");

        CheckBox chkBreakfast = new CheckBox("Include Breakfast (+150 EGP / night)");

        Label lblPlan = new Label("Rate Plan:");
        ToggleGroup planGroup = new ToggleGroup();
        RadioButton rbStd = new RadioButton("Standard");
        rbStd.setToggleGroup(planGroup);
        rbStd.setSelected(true);
        RadioButton rbVip = new RadioButton("VIP (10% Off)");
        rbVip.setToggleGroup(planGroup);
        HBox planBox = new HBox(12, rbStd, rbVip);

        Label lblNightsTitle = new Label("Nights:");
        Label lblNightsVal = new Label("?");
        lblNightsVal.getStyleClass().add("result-label");

        Label lblTotalTitle = new Label("Total Cost (EGP):");
        Label lblTotalVal = new Label("?");
        lblTotalVal.getStyleClass().add("result-label");

        Button btnCalc = new Button("Calculate Cost");
        Button btnBook = new Button("Confirm Booking");
        btnBook.getStyleClass().add("btn-success");
        Button btnClear = new Button("Clear");
        btnClear.getStyleClass().add("btn-secondary");
        Button btnBack = new Button("Back to Dashboard");
        btnBack.getStyleClass().add("btn-secondary");

        HBox calcBtns = new HBox(10, btnCalc, btnBook);
        HBox utilBtns = new HBox(10, btnClear, btnBack);

        GridPane formGrid = new GridPane();
        formGrid.setHgap(12);
        formGrid.setVgap(10);
        formGrid.setPadding(new Insets(20));
        formGrid.getStyleClass().add("card-box");

        formGrid.add(titleLbl, 0, 0, 2, 1);
        formGrid.add(lblResId, 0, 1);
        formGrid.add(tfResId, 1, 1);
        formGrid.add(lblGuestId, 0, 2);
        formGrid.add(tfGuestId, 1, 2);
        formGrid.add(lblRoomId, 0, 3);
        formGrid.add(tfRoomId, 1, 3);
        formGrid.add(lblCheckIn, 0, 4);
        formGrid.add(dpCheckIn, 1, 4);
        formGrid.add(lblCheckOut, 0, 5);
        formGrid.add(dpCheckOut, 1, 5);
        formGrid.add(chkBreakfast, 0, 6, 2, 1);
        formGrid.add(lblPlan, 0, 7);
        formGrid.add(planBox, 1, 7);
        formGrid.add(lblNightsTitle, 0, 8);
        formGrid.add(lblNightsVal, 1, 8);
        formGrid.add(lblTotalTitle, 0, 9);
        formGrid.add(lblTotalVal, 1, 9);
        formGrid.add(calcBtns, 0, 10, 2, 1);
        formGrid.add(utilBtns, 0, 11, 2, 1);

        // Right panel: Available Rooms TableView
        Label availTitle = new Label("Currently Available Rooms");
        availTitle.getStyleClass().add("section-label");

        ObservableList<Room> availRooms = FXCollections.observableArrayList();
        TableView<Room> availTable = new TableView<>();
        availTable.setPrefWidth(360);
        availTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        availTable.setPlaceholder(new Label("No available rooms."));

        TableColumn<Room, Integer> colId = new TableColumn<>("Room ID");
        colId.setCellValueFactory(new PropertyValueFactory<>("roomId"));
        TableColumn<Room, String> colType = new TableColumn<>("Type");
        colType.setCellValueFactory(new PropertyValueFactory<>("roomType"));
        TableColumn<Room, Double> colPrice = new TableColumn<>("Price/Night");
        colPrice.setCellValueFactory(new PropertyValueFactory<>("pricePerNight"));

        availTable.getColumns().add(colId);
        availTable.getColumns().add(colType);
        availTable.getColumns().add(colPrice);
        availTable.setItems(availRooms);
        loadRooms(availRooms, true);

        VBox rightBox = new VBox(10, availTitle, availTable);
        rightBox.setAlignment(Pos.TOP_CENTER);

        btnBack.setOnAction((ActionEvent e) -> showDashboardScene(stage));

        btnClear.setOnAction((ActionEvent e) -> {
            tfResId.clear();
            tfGuestId.clear();
            tfRoomId.clear();
            dpCheckIn.setValue(null);
            dpCheckOut.setValue(null);
            chkBreakfast.setSelected(false);
            rbStd.setSelected(true);
            lblNightsVal.setText("?");
            lblTotalVal.setText("?");
        });

        btnCalc.setOnAction((ActionEvent e) -> {
            try {
                int rId = Integer.parseInt(tfRoomId.getText().trim());
                LocalDate inDate = dpCheckIn.getValue();
                LocalDate outDate = dpCheckOut.getValue();
                if (inDate == null || outDate == null || !outDate.isAfter(inDate)) {
                    showAlert(Alert.AlertType.WARNING, "Invalid Dates", "Check-Out date must be after Check-In date.");
                    return;
                }
                long nights = outDate.toEpochDay() - inDate.toEpochDay();

                Connection conn = getOpenConnection();
                if (conn == null) {
                    return;
                }
                String sql = "SELECT price_per_night FROM hotel_rooms WHERE room_id = ?";
                try (PreparedStatement pst = conn.prepareStatement(sql)) {
                    pst.setInt(1, rId);
                    try (ResultSet res = pst.executeQuery()) {
                        if (res.next()) {
                            double nightlyPrice = res.getDouble("price_per_night");
                            double breakfastFee = chkBreakfast.isSelected() ? 150.0 : 0.0;
                            double total = nights * (nightlyPrice + breakfastFee);
                            if (rbVip.isSelected()) {
                                total = total * 0.90;
                            }
                            lblNightsVal.setText(Long.toString(nights));
                            lblTotalVal.setText(String.format("%.2f", total));
                        } else {
                            showAlert(Alert.AlertType.ERROR, "Not Found", "Room ID " + rId + " does not exist.");
                        }
                    }
                } catch (Exception ex) {
                    showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
                } finally {
                    closeQuietly(conn);
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Enter a valid integer Room ID first.");
            }
        });

        btnBook.setOnAction((ActionEvent e) -> {
            try {
                int resId = Integer.parseInt(tfResId.getText().trim());
                int gId = Integer.parseInt(tfGuestId.getText().trim());
                int rId = Integer.parseInt(tfRoomId.getText().trim());
                LocalDate inDate = dpCheckIn.getValue();
                LocalDate outDate = dpCheckOut.getValue();

                if (inDate == null || outDate == null || !outDate.isAfter(inDate)) {
                    showAlert(Alert.AlertType.WARNING, "Invalid Dates", "Check-Out date must be after Check-In date.");
                    return;
                }
                int nights = (int) (outDate.toEpochDay() - inDate.toEpochDay());
                String breakfastStr = chkBreakfast.isSelected() ? "Yes" : "No";

                Connection conn = getOpenConnection();
                if (conn == null) {
                    return;
                }

                try {
                    // 1. Verify Guest exists
                    boolean guestExists = false;
                    try (PreparedStatement gPst = conn.prepareStatement("SELECT guest_id FROM hotel_guests WHERE guest_id = ?")) {
                        gPst.setInt(1, gId);
                        try (ResultSet gRes = gPst.executeQuery()) {
                            guestExists = gRes.next();
                        }
                    }
                    if (!guestExists) {
                        showAlert(Alert.AlertType.ERROR, "Guest Missing", "Guest ID " + gId + " is not registered.");
                        return;
                    }

                    // 2. Verify Room exists and is Available
                    double nightlyPrice = 0;
                    String currentStatus = "";
                    try (PreparedStatement rPst = conn.prepareStatement("SELECT price_per_night, room_status FROM hotel_rooms WHERE room_id = ?")) {
                        rPst.setInt(1, rId);
                        try (ResultSet rRes = rPst.executeQuery()) {
                            if (rRes.next()) {
                                nightlyPrice = rRes.getDouble("price_per_night");
                                currentStatus = rRes.getString("room_status");
                            } else {
                                showAlert(Alert.AlertType.ERROR, "Room Missing", "Room ID " + rId + " does not exist.");
                                return;
                            }
                        }
                    }

                    if (!"Available".equalsIgnoreCase(currentStatus)) {
                        showAlert(Alert.AlertType.WARNING, "Room Occupied", "Room " + rId + " is already occupied.");
                        return;
                    }

                    double totalCost = nights * (nightlyPrice + (chkBreakfast.isSelected() ? 150.0 : 0.0));
                    if (rbVip.isSelected()) {
                        totalCost = totalCost * 0.90;
                    }
                    lblNightsVal.setText(Integer.toString(nights));
                    lblTotalVal.setText(String.format("%.2f", totalCost));

                    // 3. Insert into hotel_reservations
                    String insSql = "INSERT INTO hotel_reservations (res_id, guest_id, room_id, check_in, check_out, nights, breakfast, total_cost, res_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                    try (PreparedStatement insPst = conn.prepareStatement(insSql)) {
                        insPst.setInt(1, resId);
                        insPst.setInt(2, gId);
                        insPst.setInt(3, rId);
                        insPst.setString(4, inDate.toString());
                        insPst.setString(5, outDate.toString());
                        insPst.setInt(6, nights);
                        insPst.setString(7, breakfastStr);
                        insPst.setDouble(8, totalCost);
                        insPst.setString(9, "Active");
                        insPst.executeUpdate();
                    }

                    // 4. Update room status to Occupied
                    try (PreparedStatement updPst = conn.prepareStatement("UPDATE hotel_rooms SET room_status = 'Occupied' WHERE room_id = ?")) {
                        updPst.setInt(1, rId);
                        updPst.executeUpdate();
                    }

                    loadRooms(availRooms, true);
                    showAlert(Alert.AlertType.INFORMATION, "Confirmed", "Reservation #" + resId + " confirmed! Total: " + String.format("%.2f EGP", totalCost));
                } catch (Exception ex) {
                    showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
                } finally {
                    closeQuietly(conn);
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Reservation ID, Guest ID, and Room ID must be integers.");
            }
        });

        HBox root = new HBox(25, formGrid, rightBox);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 960, 590);
        applyStyle(scene);
        stage.setTitle("Hotel System - New Reservation");
        stage.setScene(scene);
    }

    // -------------------------------------------------------------------------
    // Scene 7: Reservations History & Check-Out Scene (JOIN Query + Updates)
    // -------------------------------------------------------------------------
    private void showReservationsScene(Stage stage) {
        Label titleLbl = new Label("Reservations History & Check-Out");
        titleLbl.getStyleClass().add("title-label");

        ObservableList<Reservation> resList = FXCollections.observableArrayList();
        TableView<Reservation> resTable = new TableView<>();
        resTable.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        resTable.setPlaceholder(new Label("No reservations recorded yet."));

        TableColumn<Reservation, Integer> cResId = new TableColumn<>("Res ID");
        cResId.setCellValueFactory(new PropertyValueFactory<>("resId"));
        TableColumn<Reservation, Integer> cGuestId = new TableColumn<>("Guest ID");
        cGuestId.setCellValueFactory(new PropertyValueFactory<>("guestId"));
        TableColumn<Reservation, String> cGuestName = new TableColumn<>("Guest Name");
        cGuestName.setCellValueFactory(new PropertyValueFactory<>("guestName"));
        TableColumn<Reservation, Integer> cRoomId = new TableColumn<>("Room ID");
        cRoomId.setCellValueFactory(new PropertyValueFactory<>("roomId"));
        TableColumn<Reservation, String> cIn = new TableColumn<>("Check-In");
        cIn.setCellValueFactory(new PropertyValueFactory<>("checkIn"));
        TableColumn<Reservation, String> cOut = new TableColumn<>("Check-Out");
        cOut.setCellValueFactory(new PropertyValueFactory<>("checkOut"));
        TableColumn<Reservation, Integer> cNights = new TableColumn<>("Nights");
        cNights.setCellValueFactory(new PropertyValueFactory<>("nights"));
        TableColumn<Reservation, String> cBrk = new TableColumn<>("Breakfast");
        cBrk.setCellValueFactory(new PropertyValueFactory<>("breakfast"));
        TableColumn<Reservation, Double> cCost = new TableColumn<>("Total");
        cCost.setCellValueFactory(new PropertyValueFactory<>("totalCost"));
        TableColumn<Reservation, String> cStatus = new TableColumn<>("Status");
        cStatus.setCellValueFactory(new PropertyValueFactory<>("resStatus"));

        resTable.getColumns().add(cResId);
        resTable.getColumns().add(cGuestId);
        resTable.getColumns().add(cGuestName);
        resTable.getColumns().add(cRoomId);
        resTable.getColumns().add(cIn);
        resTable.getColumns().add(cOut);
        resTable.getColumns().add(cNights);
        resTable.getColumns().add(cBrk);
        resTable.getColumns().add(cCost);
        resTable.getColumns().add(cStatus);
        resTable.setItems(resList);

        loadReservations(resList);

        Label lblAction = new Label("Reservation ID:");
        TextField tfResId = new TextField();
        tfResId.setPrefWidth(110);

        Button btnCheckOut = new Button("Check Out");
        btnCheckOut.getStyleClass().add("btn-success");
        Button btnDelete = new Button("Delete Record");
        btnDelete.getStyleClass().add("btn-danger");
        Button btnRefresh = new Button("Refresh");
        Button btnBack = new Button("Back to Dashboard");
        btnBack.getStyleClass().add("btn-secondary");

        HBox actionBar = new HBox(12, lblAction, tfResId, btnCheckOut, btnDelete, btnRefresh, btnBack);
        actionBar.setAlignment(Pos.CENTER);
        actionBar.setPadding(new Insets(12));
        actionBar.getStyleClass().add("card-box");

        btnBack.setOnAction((ActionEvent e) -> showDashboardScene(stage));
        btnRefresh.setOnAction((ActionEvent e) -> loadReservations(resList));

        btnCheckOut.setOnAction((ActionEvent e) -> {
            try {
                int resId = Integer.parseInt(tfResId.getText().trim());
                Connection conn = getOpenConnection();
                if (conn == null) {
                    return;
                }
                try {
                    int roomId = -1;
                    try (PreparedStatement qPst = conn.prepareStatement("SELECT room_id FROM hotel_reservations WHERE res_id = ?")) {
                        qPst.setInt(1, resId);
                        try (ResultSet rs = qPst.executeQuery()) {
                            if (rs.next()) {
                                roomId = rs.getInt("room_id");
                            }
                        }
                    }
                    if (roomId == -1) {
                        showAlert(Alert.AlertType.INFORMATION, "Not Found", "Reservation ID " + resId + " not found.");
                        return;
                    }

                    try (PreparedStatement u1 = conn.prepareStatement("UPDATE hotel_reservations SET res_status = 'CheckedOut' WHERE res_id = ?")) {
                        u1.setInt(1, resId);
                        u1.executeUpdate();
                    }
                    try (PreparedStatement u2 = conn.prepareStatement("UPDATE hotel_rooms SET room_status = 'Available' WHERE room_id = ?")) {
                        u2.setInt(1, roomId);
                        u2.executeUpdate();
                    }
                    loadReservations(resList);
                    showAlert(Alert.AlertType.INFORMATION, "Checked Out", "Guest checked out and Room " + roomId + " is now Available.");
                } catch (Exception ex) {
                    showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
                } finally {
                    closeQuietly(conn);
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Reservation ID must be an integer.");
            }
        });

        btnDelete.setOnAction((ActionEvent e) -> {
            try {
                int resId = Integer.parseInt(tfResId.getText().trim());
                Connection conn = getOpenConnection();
                if (conn == null) {
                    return;
                }
                try {
                    int roomId = -1;
                    String status = "";
                    try (PreparedStatement qPst = conn.prepareStatement("SELECT room_id, res_status FROM hotel_reservations WHERE res_id = ?")) {
                        qPst.setInt(1, resId);
                        try (ResultSet rs = qPst.executeQuery()) {
                            if (rs.next()) {
                                roomId = rs.getInt("room_id");
                                status = rs.getString("res_status");
                            }
                        }
                    }
                    if (roomId == -1) {
                        showAlert(Alert.AlertType.INFORMATION, "Not Found", "Reservation ID " + resId + " not found.");
                        return;
                    }

                    try (PreparedStatement dPst = conn.prepareStatement("DELETE FROM hotel_reservations WHERE res_id = ?")) {
                        dPst.setInt(1, resId);
                        dPst.executeUpdate();
                    }
                    if ("Active".equalsIgnoreCase(status)) {
                        try (PreparedStatement uPst = conn.prepareStatement("UPDATE hotel_rooms SET room_status = 'Available' WHERE room_id = ?")) {
                            uPst.setInt(1, roomId);
                            uPst.executeUpdate();
                        }
                    }
                    loadReservations(resList);
                    showAlert(Alert.AlertType.INFORMATION, "Deleted", "Reservation record deleted.");
                } catch (Exception ex) {
                    showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
                } finally {
                    closeQuietly(conn);
                }
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input Error", "Reservation ID must be an integer.");
            }
        });

        VBox root = new VBox(15, titleLbl, resTable, actionBar);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 980, 550);
        applyStyle(scene);
        stage.setTitle("Hotel System - Reservations History");
        stage.setScene(scene);
    }

    // -------------------------------------------------------------------------
    // Scene 8: Hotel Reports & Aggregate Statistics Scene (Sheet 7 Pattern)
    // -------------------------------------------------------------------------
    private void showReportsScene(Stage stage) {
        Label titleLbl = new Label("Hotel Reports & Live Statistics");
        titleLbl.getStyleClass().add("title-label");

        Label l1 = new Label("Total Rooms:");
        Label vTotalRooms = new Label("0");
        vTotalRooms.getStyleClass().add("result-label");

        Label l2 = new Label("Available Rooms:");
        Label vAvailRooms = new Label("0");
        vAvailRooms.getStyleClass().add("result-label");

        Label l3 = new Label("Occupied Rooms:");
        Label vOccRooms = new Label("0");
        vOccRooms.getStyleClass().add("result-label");

        Label l4 = new Label("Registered Guests:");
        Label vGuests = new Label("0");
        vGuests.getStyleClass().add("result-label");

        Label l5 = new Label("Total Reservations:");
        Label vRes = new Label("0");
        vRes.getStyleClass().add("result-label");

        Label l6 = new Label("Total Revenue (EGP):");
        Label vRev = new Label("0.00");
        vRev.getStyleClass().add("result-label");

        Label l7 = new Label("Average Booking Cost (EGP):");
        Label vAvg = new Label("0.00");
        vAvg.getStyleClass().add("result-label");

        Label l8 = new Label("Highest Room Price (EGP):");
        Label vMax = new Label("0.00");
        vMax.getStyleClass().add("result-label");

        GridPane statsGrid = new GridPane();
        statsGrid.setHgap(25);
        statsGrid.setVgap(14);
        statsGrid.setAlignment(Pos.CENTER);
        statsGrid.setPadding(new Insets(25));
        statsGrid.getStyleClass().add("card-box");

        statsGrid.add(l1, 0, 0);
        statsGrid.add(vTotalRooms, 1, 0);
        statsGrid.add(l2, 0, 1);
        statsGrid.add(vAvailRooms, 1, 1);
        statsGrid.add(l3, 0, 2);
        statsGrid.add(vOccRooms, 1, 2);
        statsGrid.add(l4, 0, 3);
        statsGrid.add(vGuests, 1, 3);
        statsGrid.add(l5, 0, 4);
        statsGrid.add(vRes, 1, 4);
        statsGrid.add(l6, 0, 5);
        statsGrid.add(vRev, 1, 5);
        statsGrid.add(l7, 0, 6);
        statsGrid.add(vAvg, 1, 6);
        statsGrid.add(l8, 0, 7);
        statsGrid.add(vMax, 1, 7);

        Button btnRefresh = new Button("Load Statistics");
        btnRefresh.getStyleClass().add("btn-success");
        Button btnBack = new Button("Back to Dashboard");
        btnBack.getStyleClass().add("btn-secondary");

        HBox btns = new HBox(15, btnRefresh, btnBack);
        btns.setAlignment(Pos.CENTER);

        VBox root = new VBox(20, titleLbl, statsGrid, btns);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(25));

        loadStatistics(vTotalRooms, vAvailRooms, vOccRooms, vGuests, vRes, vRev, vAvg, vMax);

        btnRefresh.setOnAction((ActionEvent e) -> {
            loadStatistics(vTotalRooms, vAvailRooms, vOccRooms, vGuests, vRes, vRev, vAvg, vMax);
        });
        btnBack.setOnAction((ActionEvent e) -> showDashboardScene(stage));

        Scene scene = new Scene(root, 680, 540);
        applyStyle(scene);
        stage.setTitle("Hotel System - Reports & Statistics");
        stage.setScene(scene);
    }

    private void loadStatistics(Label vTotalRooms, Label vAvailRooms, Label vOccRooms,
            Label vGuests, Label vRes, Label vRev, Label vAvg, Label vMax) {
        Connection conn = dbConn.DBConnection();
        if (conn == null) {
            return;
        }
        try {
            vTotalRooms.setText(Integer.toString(querySingleInt(conn, "SELECT COUNT(*) FROM hotel_rooms")));
            vAvailRooms.setText(Integer.toString(querySingleInt(conn, "SELECT COUNT(*) FROM hotel_rooms WHERE room_status = 'Available'")));
            vOccRooms.setText(Integer.toString(querySingleInt(conn, "SELECT COUNT(*) FROM hotel_rooms WHERE room_status = 'Occupied'")));
            vGuests.setText(Integer.toString(querySingleInt(conn, "SELECT COUNT(*) FROM hotel_guests")));
            vRes.setText(Integer.toString(querySingleInt(conn, "SELECT COUNT(*) FROM hotel_reservations")));
            vRev.setText(String.format("%.2f", querySingleDouble(conn, "SELECT NVL(SUM(total_cost), 0) FROM hotel_reservations")));
            vAvg.setText(String.format("%.2f", querySingleDouble(conn, "SELECT NVL(AVG(total_cost), 0) FROM hotel_reservations")));
            vMax.setText(String.format("%.2f", querySingleDouble(conn, "SELECT NVL(MAX(price_per_night), 0) FROM hotel_rooms")));
        } catch (Exception ex) {
            showAlert(Alert.AlertType.ERROR, "Database Error", ex.getMessage());
        } finally {
            closeQuietly(conn);
        }
    }

    // -------------------------------------------------------------------------
    // Shared Database Loaders & Helper Methods
    // -------------------------------------------------------------------------
    private void loadRooms(ObservableList<Room> list, boolean onlyAvailable) {
        list.clear();
        Connection conn = dbConn.DBConnection();
        if (conn == null) {
            return;
        }
        String sql = onlyAvailable
                ? "SELECT * FROM hotel_rooms WHERE room_status = 'Available' ORDER BY room_id"
                : "SELECT * FROM hotel_rooms ORDER BY room_id";
        try (PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet res = pst.executeQuery()) {
            while (res.next()) {
                list.add(new Room(
                        res.getInt("room_id"),
                        res.getString("room_type"),
                        res.getDouble("price_per_night"),
                        res.getString("room_status")
                ));
            }
        } catch (Exception ex) {
            System.out.println("Error loading rooms: " + ex.getMessage());
        } finally {
            closeQuietly(conn);
        }
    }

    private void loadGuests(ObservableList<Guest> list) {
        list.clear();
        Connection conn = dbConn.DBConnection();
        if (conn == null) {
            return;
        }
        String sql = "SELECT * FROM hotel_guests ORDER BY guest_id";
        try (PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet res = pst.executeQuery()) {
            while (res.next()) {
                list.add(new Guest(
                        res.getInt("guest_id"),
                        res.getString("guest_name"),
                        res.getString("phone"),
                        res.getString("gender"),
                        res.getString("is_vip")
                ));
            }
        } catch (Exception ex) {
            System.out.println("Error loading guests: " + ex.getMessage());
        } finally {
            closeQuietly(conn);
        }
    }

    private void loadReservations(ObservableList<Reservation> list) {
        list.clear();
        Connection conn = dbConn.DBConnection();
        if (conn == null) {
            return;
        }
        String sql = "SELECT r.res_id, r.guest_id, g.guest_name, r.room_id, r.check_in, r.check_out, r.nights, r.breakfast, r.total_cost, r.res_status "
                + "FROM hotel_reservations r JOIN hotel_guests g ON r.guest_id = g.guest_id ORDER BY r.res_id";
        try (PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet res = pst.executeQuery()) {
            while (res.next()) {
                list.add(new Reservation(
                        res.getInt("res_id"),
                        res.getInt("guest_id"),
                        res.getString("guest_name"),
                        res.getInt("room_id"),
                        res.getString("check_in"),
                        res.getString("check_out"),
                        res.getInt("nights"),
                        res.getString("breakfast"),
                        res.getDouble("total_cost"),
                        res.getString("res_status")
                ));
            }
        } catch (Exception ex) {
            System.out.println("Error loading reservations: " + ex.getMessage());
        } finally {
            closeQuietly(conn);
        }
    }

    private int querySingleInt(Connection conn, String sql) throws Exception {
        try (PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet res = pst.executeQuery()) {
            if (res.next()) {
                return res.getInt(1);
            }
        }
        return 0;
    }

    private double querySingleDouble(Connection conn, String sql) throws Exception {
        try (PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet res = pst.executeQuery()) {
            if (res.next()) {
                return res.getDouble(1);
            }
        }
        return 0.0;
    }

    private Connection getOpenConnection() {
        Connection conn = dbConn.DBConnection();
        if (conn == null) {
            showAlert(Alert.AlertType.ERROR, "Connection Error",
                    "Could not connect to Oracle DB.\nMake sure Oracle XE is running and tables are created.");
        }
        return conn;
    }

    private void closeQuietly(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (Exception ex) {
                System.out.println(ex.toString());
            }
        }
    }

    private void applyStyle(Scene scene) {
        URL cssUrl = getClass().getResource("style.css");
        if (cssUrl != null) {
            scene.getStylesheets().add(cssUrl.toExternalForm());
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
