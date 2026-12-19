/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.airlinereservationsystem;



/**
 *
 * @author fareha
 */


import java.lang.reflect.Method;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.StringConverter;

public class AirLineGUI {

    private final ReservationSystem system;
    private Stage primaryStage;
    private Passenger currentPassenger;
    private String activeSortLabel = "Default";

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("dd MMM, HH:mm");

    public AirLineGUI(ReservationSystem system) {
        this.system = system;
    }

    public void start(Stage stage) {
        this.primaryStage = stage;
        stage.setTitle(Assets.APP_TITLE);
        showWelcomeScene();
        stage.setMinWidth(920);
        stage.setMinHeight(640);
        stage.setWidth(1060);
        stage.setHeight(700);
        stage.show();
    }

    private String formatPassengerHeader(Passenger p) {
        return Assets.ICON_PASSENGER + "  " + p.getName()
                + "   •   ID: " + p.getPersonId()
                + "   •   " + Assets.ICON_STAR + " " + p.getFrequentFlyerPoints() + " pts"
                + "   •   Tier: " + p.getTier();
    }

    // ==================== 1. WELCOME SCREEN ====================
    private void showWelcomeScene() {
        BorderPane root = new BorderPane();
        applyBackground(root);

        VBox content = new VBox(24);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(38, 28, 38, 28));

        VBox header = new VBox(9);
        header.setAlignment(Pos.CENTER);

        ImageView logoView = Assets.view(Assets.IMG_LOGO, 72);
        if (logoView != null) {
            header.getChildren().add(logoView);
        } else {
            Label iconLbl = new Label(Assets.ICON_LOGO);
            iconLbl.setStyle(
                    "-fx-font-size: 36px;"
                    + "-fx-text-fill: #fbbf24;"
                    + "-fx-background-color: rgba(15, 23, 42, 0.82);"
                    + "-fx-padding: 12 20;"
                    + "-fx-background-radius: 18;"
            );
            header.getChildren().add(iconLbl);
        }

        Label titleLbl = new Label("Welcome Aboard");
        titleLbl.setStyle("-fx-font-size: 34px; -fx-font-weight: bold; -fx-text-fill: #ffffff;");

        Label brandLbl = new Label(Assets.APP_TITLE.toUpperCase());
        brandLbl.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #fbbf24;");

        Label tagLbl = new Label(Assets.APP_TAGLINE);
        tagLbl.setStyle("-fx-font-size: 15px; -fx-text-fill: #e2e8f0;");

        Label promptLbl = new Label("Choose how you would like to continue");
        promptLbl.setStyle(
                "-fx-font-size: 12px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: #fbbf24;"
                + "-fx-background-color: rgba(15, 23, 42, 0.82);"
                + "-fx-padding: 7 16;"
                + "-fx-background-radius: 20;"
        );

        header.getChildren().addAll(titleLbl, brandLbl, tagLbl, promptLbl);

        VBox signInCard = createWelcomeCard(
                Assets.IMG_PASSENGER,
                Assets.ICON_PASSENGER,
                "Passenger Sign In",
                "Already have an account? Sign in with your passenger ID to search flights and manage bookings.",
                "Sign In",
                this::showPassengerLoginScene
        );

        VBox registerCard = createWelcomeCard(
                null,
                "＋",
                "Create Account",
                "New to SkyJet? Register as a passenger and start planning your journey.",
                "Create Account",
                this::showPassengerRegisterScene
        );

        VBox staffCard = createWelcomeCard(
                Assets.IMG_STAFF,
                Assets.ICON_STAFF,
                "Staff Portal",
                "Authorized staff can add flights and view system flights and bookings.",
                "Staff Login",
                this::showStaffLoginScene
        );

        HBox cardsBox = new HBox(20, signInCard, registerCard, staffCard);
        cardsBox.setAlignment(Pos.CENTER);
        cardsBox.setMaxWidth(1120);

        content.getChildren().addAll(header, cardsBox);
        root.setCenter(content);

        primaryStage.setScene(new Scene(root));
    }

    private VBox createWelcomeCard(String imgName, String fallbackIcon, String title,
            String desc, String ctaText, Runnable action) {
        VBox card = new VBox(15);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(25, 20, 25, 20));
        card.setPrefWidth(300);
        card.setMinWidth(245);
        card.setMaxWidth(340);
        card.setMinHeight(285);

        String baseStyle =
                "-fx-background-color: rgba(15, 23, 42, 0.91);"
                + "-fx-background-radius: 20;"
                + "-fx-border-color: rgba(234, 179, 8, 0.32);"
                + "-fx-border-radius: 20;"
                + "-fx-border-width: 1.1;";

        String hoverStyle =
                "-fx-background-color: rgba(15, 23, 42, 0.97);"
                + "-fx-background-radius: 20;"
                + "-fx-border-color: #fbbf24;"
                + "-fx-border-radius: 20;"
                + "-fx-border-width: 1.8;";

        card.setStyle(baseStyle);
        card.setOnMouseEntered(e -> card.setStyle(hoverStyle));
        card.setOnMouseExited(e -> card.setStyle(baseStyle));

        ImageView iv = imgName == null ? null : Assets.view(imgName, 72);
        if (iv != null) {
            card.getChildren().add(iv);
        } else {
            Label icon = new Label(fallbackIcon);
            icon.setAlignment(Pos.CENTER);
            icon.setMinSize(62, 62);
            icon.setStyle(
                    "-fx-font-size: 29px;"
                    + "-fx-text-fill: #fbbf24;"
                    + "-fx-background-color: rgba(251, 191, 36, 0.14);"
                    + "-fx-background-radius: 31;"
            );
            card.getChildren().add(icon);
        }

        Label titleLbl = new Label(title);
        titleLbl.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #ffffff;");

        Label descLbl = new Label(desc);
        descLbl.setStyle("-fx-font-size: 12px; -fx-text-fill: #cbd5e1; -fx-text-alignment: center;");
        descLbl.setWrapText(true);
        descLbl.setMaxWidth(245);
        descLbl.setMinHeight(58);

        Button btn = new Button(ctaText);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setStyle(
                "-fx-background-color: #eab308;"
                + "-fx-text-fill: #0f172a;"
                + "-fx-font-weight: bold;"
                + "-fx-font-size: 13px;"
                + "-fx-padding: 11 20;"
                + "-fx-background-radius: 10;"
                + "-fx-cursor: hand;"
        );
        btn.setOnAction(e -> action.run());

        card.getChildren().addAll(titleLbl, descLbl, btn);
        return card;
    }

    private VBox createRoleCard(String imgName, String fallbackIcon, String title, String desc, String ctaText, Runnable action) {
        VBox card = new VBox(14);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(28));
        card.setPrefWidth(365);
        card.setMaxWidth(385);

        String baseStyle =
                "-fx-background-color: rgba(15, 23, 42, 0.88);"
                + "-fx-background-radius: 20;"
                + "-fx-border-color: rgba(255, 255, 255, 0.14);"
                + "-fx-border-radius: 20;"
                + "-fx-border-width: 1;";

        String hoverStyle =
                "-fx-background-color: rgba(15, 23, 42, 0.95);"
                + "-fx-background-radius: 20;"
                + "-fx-border-color: rgba(251, 191, 36, 0.7);"
                + "-fx-border-radius: 20;"
                + "-fx-border-width: 1.5;";

        card.setStyle(baseStyle);
        card.setOnMouseEntered(e -> card.setStyle(hoverStyle));
        card.setOnMouseExited(e -> card.setStyle(baseStyle));

        ImageView iv = Assets.view(imgName, 76);
        if (iv != null) {
            card.getChildren().add(iv);
        } else {
            Label ic = new Label(fallbackIcon);
            ic.setAlignment(Pos.CENTER);
            ic.setMinSize(60, 60);
            ic.setStyle(
                    "-fx-font-size: 28px;"
                    + "-fx-text-fill: #fbbf24;"
                    + "-fx-background-color: rgba(251, 191, 36, 0.14);"
                    + "-fx-background-radius: 30;"
            );
            card.getChildren().add(ic);
        }

        Label t = new Label(title);
        t.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #ffffff;");

        Label d = new Label(desc);
        d.setStyle("-fx-font-size: 13px; -fx-text-fill: #cbd5e1; -fx-text-alignment: center;");
        d.setWrapText(true);
        d.setMaxWidth(300);

        Button btn = new Button(ctaText);
        btn.setMaxWidth(240);
        btn.setStyle(
                "-fx-background-color: #eab308;"
                + "-fx-text-fill: #0f172a;"
                + "-fx-font-weight: bold;"
                + "-fx-font-size: 13px;"
                + "-fx-padding: 10 22;"
                + "-fx-background-radius: 10;"
                + "-fx-cursor: hand;"
        );
        btn.setOnAction(e -> action.run());

        card.getChildren().addAll(t, d, btn);
        return card;
    }

    // ==================== 2. PASSENGER LOGIN / REGISTER ====================
    private void showPassengerLoginScene() {
        showPassengerAccessScene(false);
    }

    private void showPassengerRegisterScene() {
        showPassengerAccessScene(true);
    }

    private void showPassengerAccessScene(boolean registerMode) {
        BorderPane root = new BorderPane();
        applyBackground(root);

        VBox box = new VBox(12);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(32));
        box.setMaxWidth(450);
        box.setStyle(
                "-fx-background-color: rgba(15, 23, 42, 0.94);"
                + "-fx-background-radius: 20;"
                + "-fx-border-color: rgba(234, 179, 8, 0.35);"
                + "-fx-border-radius: 20;"
                + "-fx-border-width: 1.2;"
        );

        Label title = new Label(registerMode
                ? "＋  Create Passenger Account"
                : Assets.ICON_PASSENGER + "  Passenger Sign In");
        title.setStyle("-fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #ffffff;");

        Label subtitle = new Label(registerMode
                ? "Enter your details to create a new SkyJet passenger account."
                : "Enter your existing Passenger ID to access your bookings.");
        subtitle.setStyle("-fx-font-size: 12px; -fx-text-fill: #94a3b8;");
        subtitle.setWrapText(true);

        TextField idField = createDarkField("Passenger ID (e.g. P1001)");
        TextField nameField = createDarkField("Full Name");
        TextField passportField = createDarkField("Passport Number");
        TextField dobField = createDarkField("Date of Birth YYYY-MM-DD (default 2002-01-01)");

        Button continueBtn = new Button(registerMode
                ? Assets.ICON_CHECK + "  Create Account"
                : Assets.ICON_LOGIN + "  Sign In");
        continueBtn.setMaxWidth(Double.MAX_VALUE);
        continueBtn.setStyle(
                "-fx-background-color: #eab308;"
                + "-fx-text-fill: #0f172a;"
                + "-fx-font-weight: bold;"
                + "-fx-font-size: 13px;"
                + "-fx-padding: 10 16;"
                + "-fx-background-radius: 10;"
                + "-fx-cursor: hand;"
        );

        continueBtn.setOnAction(e -> {
            String id = idField.getText().trim();
            if (id.isEmpty()) {
                showError("Please enter a Passenger ID.");
                return;
            }

            if (!id.matches("P\\d{4}")) {
                showError("Passenger ID must follow format P followed by 4 digits (e.g. P1005).");
                return;
            }

            Passenger existing = system.findPassengerById(id);

            if (!registerMode) {
                if (existing == null) {
                    showError("Passenger ID not found. Please create an account first.");
                    return;
                }
                currentPassenger = existing;
                showPassengerDashboard();
                return;
            }

            if (existing != null) {
                showError("This Passenger ID is already registered. Please choose another ID.");
                return;
            }

            String name = nameField.getText().trim();
            String passport = passportField.getText().trim();
            String dobText = dobField.getText().trim();

            if (name.isEmpty() || passport.isEmpty()) {
                showError("Please enter your Full Name and Passport Number.");
                return;
            }

            LocalDate dob;
            try {
                dob = dobText.isEmpty() ? LocalDate.of(2002, 1, 1) : LocalDate.parse(dobText);
            } catch (DateTimeParseException dtpe) {
                showError("Invalid date format. Use YYYY-MM-DD (e.g. 2002-05-15).");
                return;
            }

            try {
                Passenger created = new Passenger(id, name, passport, dob, 0);
                system.registerPassenger(created);
                currentPassenger = created;
                showInfo("Account created for " + created.getName() + " (" + created.getPersonId() + ").");
                showPassengerDashboard();
            } catch (Exception ex) {
                showError(ex.getMessage());
            }
        });

        Button backBtn = new Button(Assets.ICON_BACK + "  Back to Welcome");
        backBtn.setMaxWidth(Double.MAX_VALUE);
        backBtn.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.08);"
                + "-fx-text-fill: #e2e8f0;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 9 16;"
                + "-fx-background-radius: 10;"
                + "-fx-cursor: hand;"
        );
        backBtn.setOnAction(e -> showWelcomeScene());

        box.getChildren().addAll(title, subtitle, idField);
        if (registerMode) {
            box.getChildren().addAll(nameField, passportField, dobField);
        }
        box.getChildren().addAll(continueBtn, backBtn);

        VBox centerWrapper = new VBox(box);
        centerWrapper.setAlignment(Pos.CENTER);
        centerWrapper.setPadding(new Insets(24));
        root.setCenter(centerWrapper);

        primaryStage.setScene(new Scene(root));
    }

    // ==================== 3. PASSENGER DASHBOARD ====================
    private void showPassengerDashboard() {
        BorderPane root = new BorderPane();
        applyBackground(root);

        Label infoLbl = new Label(formatPassengerHeader(currentPassenger));
        infoLbl.setStyle("-fx-text-fill: #f8fafc; -fx-font-size: 14px; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button logoutBtn = new Button(Assets.ICON_LOGOUT + "  Switch Mode");
        logoutBtn.setStyle(
                "-fx-background-color: rgba(251, 191, 36, 0.16);"
                + "-fx-text-fill: #fbbf24;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 7 14;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );
        logoutBtn.setOnAction(e -> {
            currentPassenger = null;
            showWelcomeScene();
        });

        HBox topBar = new HBox(12, infoLbl, spacer, logoutBtn);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(12, 22, 12, 22));
        topBar.setStyle("-fx-background-color: rgba(15, 23, 42, 0.94);");
        root.setTop(topBar);

        TabPane tabs = new TabPane();
        tabs.setTabClosingPolicy(TabPane.TabClosingPolicy.UNAVAILABLE);

        Tab searchTab = new Tab(Assets.ICON_SEARCH + "  Search & Book", createSearchAndBookPane(infoLbl));
        Tab bookingsTab = new Tab(Assets.ICON_BOOKINGS + "  My Bookings", createMyBookingsPane(infoLbl));

        tabs.getTabs().addAll(searchTab, bookingsTab);
        root.setCenter(tabs);

        primaryStage.setScene(new Scene(root));
    }

    private VBox createSearchAndBookPane(Label passengerHeaderLbl) {
        VBox pane = new VBox(14);
        pane.setPadding(new Insets(20));
        pane.setStyle("-fx-background-color: rgba(15, 23, 42, 0.78);");

        TextField fromField = createDarkField("From (Origin)");
        fromField.setPrefWidth(175);

        TextField toField = createDarkField("To (Destination)");
        toField.setPrefWidth(175);

        Button searchBtn = new Button(Assets.ICON_SEARCH + "  Search");
        searchBtn.setStyle(
                "-fx-background-color: #eab308;"
                + "-fx-text-fill: #0f172a;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 8 16;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );

        Button showAllBtn = new Button("All Flights");
        showAllBtn.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.12);"
                + "-fx-text-fill: #f8fafc;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 8 15;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label sortBadge = new Label("Sorted by: " + activeSortLabel);
        sortBadge.setStyle(
                "-fx-text-fill: #e2e8f0;"
                + "-fx-font-size: 12px;"
                + "-fx-font-weight: bold;"
                + "-fx-background-color: rgba(30, 41, 59, 0.92);"
                + "-fx-border-color: rgba(255, 255, 255, 0.14);"
                + "-fx-border-radius: 20;"
                + "-fx-background-radius: 20;"
                + "-fx-padding: 6 12;"
        );

        Button sortBtn = new Button("Sort");
        sortBtn.setStyle(
                "-fx-background-color: #1e293b;"
                + "-fx-text-fill: #fbbf24;"
                + "-fx-border-color: rgba(251, 191, 36, 0.45);"
                + "-fx-border-radius: 8;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 8 16;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );

        HBox filterBar = new HBox(10, fromField, toField, searchBtn, showAllBtn, spacer, sortBadge, sortBtn);
        filterBar.setAlignment(Pos.CENTER_LEFT);

        ListView<Flight> flightList = new ListView<>();
        flightList.getItems().setAll(system.getFlights());
        flightList.setPrefHeight(310);
        flightList.setStyle(
                "-fx-background-color: rgba(15, 23, 42, 0.90);"
                + "-fx-control-inner-background: rgba(15, 23, 42, 0.90);"
                + "-fx-background-radius: 14;"
                + "-fx-border-color: rgba(255, 255, 255, 0.12);"
                + "-fx-border-radius: 14;"
        );

        flightList.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Flight item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                    setStyle("-fx-background-color: transparent;");
                } else {
                    String depStr = item.getDepartureTime() != null ? item.getDepartureTime().format(TIME_FMT) : "N/A";
                    String arrStr = item.getArrivalTime() != null ? item.getArrivalTime().format(TIME_FMT) : "N/A";

                    Label mainLine = new Label("[" + item.getFlightType() + "]  " + item.getFlightNumber()
                            + "  •  " + item.getOrigin() + "  →  " + item.getDestination());
                    mainLine.setStyle("-fx-font-weight: bold; -fx-font-size: 13px; -fx-text-fill: #f8fafc;");

                    Label subLine = new Label("Dep: " + depStr + "   |   Arr: " + arrStr
                            + "   |   Status: " + item.getStatus()
                            + "   |   Fare: " + Assets.CURRENCY + String.format("%.2f", item.calculatePrice()));
                    subLine.setStyle("-fx-font-size: 11px; -fx-text-fill: #94a3b8;");

                    VBox cellBox = new VBox(3, mainLine, subLine);
                    cellBox.setPadding(new Insets(7, 10, 7, 10));
                    setGraphic(cellBox);
                    setStyle("-fx-background-color: transparent; -fx-border-color: rgba(255,255,255,0.06); -fx-border-width: 0 0 1 0;");
                }
            }
        });

        // Interactive seat map: every button represents the real Seat object.
        GridPane seatMap = new GridPane();
        seatMap.setAlignment(Pos.CENTER);
        seatMap.setHgap(10);
        seatMap.setVgap(10);
        seatMap.setPadding(new Insets(12));

        ScrollPane seatMapScroll = new ScrollPane(seatMap);
        seatMapScroll.setFitToWidth(true);
        seatMapScroll.setPrefViewportHeight(220);
        seatMapScroll.setMaxHeight(250);
        seatMapScroll.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        Label selectedSummaryLbl = new Label("Select a flight above to view its seats.");
        selectedSummaryLbl.setStyle("-fx-text-fill: #e2e8f0; -fx-font-weight: bold; -fx-font-size: 12px;");

        Label seatMapTitle = new Label("Choose Your Seat");
        seatMapTitle.setStyle("-fx-text-fill: #fbbf24; -fx-font-size: 16px; -fx-font-weight: bold;");

        Label frontLabel = new Label("✈  FRONT OF AIRCRAFT");
        frontLabel.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 10px; -fx-font-weight: bold;");

        HBox legend = new HBox(14,
                createSeatLegend("Economy", "#166534"),
                createSeatLegend("Business", "#1d4ed8"),
                createSeatLegend("First Class", "#7e22ce"),
                createSeatLegend("Booked", "#475569"));
        legend.setAlignment(Pos.CENTER);

        Label fareExplanationLbl = new Label(
                "Why do seats in the same class have different prices? "
                + "Economy: extra legroom (+500)  |  "
                + "Business: lounge access (+500)  |  "
                + "First Class: private suite (+1500)."
        );
        fareExplanationLbl.setWrapText(true);
        fareExplanationLbl.setMaxWidth(Double.MAX_VALUE);
        fareExplanationLbl.setStyle(
                "-fx-text-fill: #cbd5e1;"
                + "-fx-font-size: 11px;"
                + "-fx-background-color: rgba(251, 191, 36, 0.09);"
                + "-fx-padding: 9 11;"
                + "-fx-background-radius: 8;"
                + "-fx-border-color: rgba(251, 191, 36, 0.25);"
                + "-fx-border-radius: 8;"
        );

        Seat[] selectedSeat = new Seat[1];

        Runnable refreshSeatMap = () -> {
            seatMap.getChildren().clear();
            selectedSeat[0] = null;

            Flight selectedFlight = flightList.getSelectionModel().getSelectedItem();
            if (selectedFlight == null) {
                selectedSummaryLbl.setText("Select a flight above to view its seats.");
                return;
            }

            List<Seat> seats = selectedFlight.getSeats();
            if (seats == null || seats.isEmpty()) {
                selectedSummaryLbl.setText("This flight has no seats configured.");
                return;
            }

            int availableCount = 0;
            int maxLetterIndex = -1;
            for (Seat seat : seats) {
                if (seat.isAvailable()) {
                    availableCount++;
                }
                String letters = seat.getSeatNumber().replaceAll("[0-9]", "").toUpperCase();
                if (!letters.isEmpty() && letters.matches("[A-Z]+")) {
                    int value = 0;
                    for (int i = 0; i < letters.length(); i++) {
                        value = value * 26 + (letters.charAt(i) - 'A' + 1);
                    }
                    maxLetterIndex = Math.max(maxLetterIndex, value - 1);
                }
            }

            int fallbackIndex = 0;
            for (Seat seat : seats) {
                String seatNumber = seat.getSeatNumber();
                String digits = seatNumber.replaceAll("[^0-9]", "");
                String letters = seatNumber.replaceAll("[0-9]", "").toUpperCase();
                int rowIndex;
                int letterIndex;

                if (!digits.isEmpty() && !letters.isEmpty() && letters.matches("[A-Z]+")) {
                    rowIndex = Math.max(0, Integer.parseInt(digits) - 1);
                    letterIndex = 0;
                    for (int i = 0; i < letters.length(); i++) {
                        letterIndex = letterIndex * 26 + (letters.charAt(i) - 'A' + 1);
                    }
                    letterIndex--;
                } else {
                    rowIndex = fallbackIndex / 2;
                    letterIndex = fallbackIndex % 2;
                    fallbackIndex++;
                }

                // Keep an aisle between A/B for two-seat rows, or C/D for wider rows.
                int gridColumn = letterIndex;
                if (maxLetterIndex <= 1) {
                    if (letterIndex >= 1) gridColumn++;
                } else if (letterIndex >= 3) {
                    gridColumn++;
                }

                String seatType = seat.getSeatClass();
                String seatColor;
                if (seatType.equalsIgnoreCase("EconomySeat")) {
                    seatColor = "#166534";
                } else if (seatType.equalsIgnoreCase("BusinessSeat")) {
                    seatColor = "#1d4ed8";
                } else if (seatType.equalsIgnoreCase("FirstClassSeat")) {
                    seatColor = "#7e22ce";
                } else {
                    seatColor = "#475569";
                }

                Button seatButton = new Button(seatNumber);
                seatButton.setPrefSize(76, 54);
                seatButton.setMaxSize(76, 54);
                seatButton.setStyle(
                        "-fx-background-color: " + (seat.isAvailable() ? seatColor : "#475569") + ";"
                        + "-fx-text-fill: #ffffff;"
                        + "-fx-font-size: 12px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-background-radius: 10;"
                        + "-fx-border-radius: 10;"
                        + (seat.isAvailable() ? "-fx-cursor: hand;" : "-fx-opacity: 0.55;")
                );

                String readableType = seatType.replace("Seat", "");
                seatButton.setTooltip(new javafx.scene.control.Tooltip(
                        seatNumber + " | " + readableType + " | "
                        + Assets.CURRENCY + String.format("%.2f", seat.calculatePrice())
                        + (seat.isAvailable() ? " | Available" : " | Booked")));

                if (!seat.isAvailable()) {
                    seatButton.setDisable(true);
                } else {
                    seatButton.setOnAction(e -> {
                        selectedSeat[0] = seat;
                        for (javafx.scene.Node node : seatMap.getChildren()) {
                            if (node instanceof Button) {
                                Button b = (Button) node;
                                Seat representedSeat = (Seat) b.getUserData();
                                boolean isSelected = representedSeat == seat;
                                String baseColor;
                                String type = representedSeat.getSeatClass();
                                if (type.equalsIgnoreCase("EconomySeat")) baseColor = "#166534";
                                else if (type.equalsIgnoreCase("BusinessSeat")) baseColor = "#1d4ed8";
                                else if (type.equalsIgnoreCase("FirstClassSeat")) baseColor = "#7e22ce";
                                else baseColor = "#475569";
                                b.setStyle(
                                        "-fx-background-color: " + (isSelected ? "#eab308" : baseColor) + ";"
                                        + "-fx-text-fill: " + (isSelected ? "#0f172a" : "#ffffff") + ";"
                                        + "-fx-font-size: 12px; -fx-font-weight: bold;"
                                        + "-fx-background-radius: 10; -fx-border-radius: 10; -fx-cursor: hand;"
                                        + (isSelected ? "-fx-border-color: #fff7cc; -fx-border-width: 2;" : "")
                                );
                            }
                        }
                        selectedSummaryLbl.setText("Selected: " + seat.getSeatNumber()
                                + "  |  " + readableType
                                + "  |  Price: " + Assets.CURRENCY
                                + String.format("%.2f", seat.calculatePrice())
                                + "  |  " + getSeatPriceReason(seat));
                    });
                }

                seatButton.setUserData(seat);
                seatMap.add(seatButton, gridColumn, rowIndex);
            }

            selectedSummaryLbl.setText(selectedFlight.getFlightNumber()
                    + " (" + selectedFlight.getOrigin() + " → " + selectedFlight.getDestination() + ")"
                    + "  •  Available Seats: " + availableCount
                    + "  •  Select a seat to see its price.");
        };

        flightList.getSelectionModel().selectedItemProperty().addListener((obs, oldVal, newVal) -> refreshSeatMap.run());

        searchBtn.setOnAction(e -> {
            List<Flight> found = system.searchFlights(fromField.getText(), toField.getText());
            flightList.getItems().setAll(found);
        });

        showAllBtn.setOnAction(e -> flightList.getItems().setAll(system.getFlights()));
        sortBtn.setOnAction(e -> openSortMenu(flightList, sortBadge));

        Button bookBtn = new Button(Assets.ICON_CHECK + "  Book Selected Seat");
        bookBtn.setStyle(
                "-fx-background-color: #16a34a;"
                + "-fx-text-fill: #ffffff;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 9 18;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );
        bookBtn.setOnAction(e -> {
            Flight selectedFlight = flightList.getSelectionModel().getSelectedItem();
            Seat seatToBook = selectedSeat[0];
            if (selectedFlight == null || seatToBook == null) {
                showError("Please select a flight and then click an available seat.");
                return;
            }
            try {
                // Creating a booking now creates a PENDING booking. Payment confirms it.
                Booking bk = system.createBooking(currentPassenger, selectedFlight, seatToBook);
                showPaymentDialog(bk, () -> {
                    refreshSeatMap.run();
                    passengerHeaderLbl.setText(formatPassengerHeader(currentPassenger));
                });
            } catch (Exception ex) {
                showError(ex.getMessage() == null ? "Unable to create booking." : ex.getMessage());
            }
        });

        VBox bookingCard = new VBox(12);
        bookingCard.setPadding(new Insets(16));
        bookingCard.setStyle(
                "-fx-background-color: rgba(15, 23, 42, 0.92);"
                + "-fx-background-radius: 14;"
                + "-fx-border-color: rgba(255, 255, 255, 0.12);"
                + "-fx-border-radius: 14;"
        );

        bookingCard.getChildren().addAll(
                seatMapTitle,
                frontLabel,
                legend,
                fareExplanationLbl,
                seatMapScroll,
                selectedSummaryLbl,
                bookBtn
        );

        pane.getChildren().addAll(filterBar, flightList, bookingCard);
        return pane;
    }

    // ==================== SIMULATED PAYMENT ====================
    
private void showPaymentDialog(Booking booking, Runnable onPaymentSuccess) {
    Stage paymentStage = new Stage();
    paymentStage.initOwner(primaryStage);
    paymentStage.initModality(Modality.APPLICATION_MODAL);
    paymentStage.setTitle("Complete Payment");

    VBox card = new VBox(14);
    card.setPadding(new Insets(24));
    card.setPrefWidth(390);
    card.setStyle(
            "-fx-background-color: #0f172a;"
            + "-fx-background-radius: 16;"
            + "-fx-border-color: rgba(251, 191, 36, 0.55);"
            + "-fx-border-radius: 16;"
            + "-fx-border-width: 1.2;"
    );

    Label title = new Label("Complete Your Booking");
    title.setStyle("-fx-text-fill: #f8fafc; -fx-font-size: 20px; -fx-font-weight: bold;");

    Label bookingId = new Label("Booking ID: " + booking.getBookingId());
    bookingId.setStyle("-fx-text-fill: #cbd5e1; -fx-font-size: 12px;");

    Label total = new Label("Total Amount: " + Assets.CURRENCY
            + String.format("%.2f", booking.calculateTotal()));
    total.setStyle("-fx-text-fill: #fbbf24; -fx-font-size: 18px; -fx-font-weight: bold;");

    Label methodLabel = new Label("Select Payment Method");
    methodLabel.setStyle("-fx-text-fill: #e2e8f0; -fx-font-weight: bold;");

    ComboBox<PaymentMethod> methodBox = new ComboBox<>();
    methodBox.getItems().setAll(PaymentMethod.values());
    methodBox.setMaxWidth(Double.MAX_VALUE);
    methodBox.setPromptText("Choose a payment method");

    methodBox.setConverter(new StringConverter<PaymentMethod>() {
        @Override
        public String toString(PaymentMethod method) {
            return method == null ? "" : method.name().replace('_', ' ');
        }

        @Override
        public PaymentMethod fromString(String value) {
            return null;
        }
    });

    methodBox.setStyle(
            "-fx-background-color: #f8fafc;"
            + "-fx-border-color: #fbbf24;"
            + "-fx-border-width: 1.5;"
            + "-fx-border-radius: 7;"
            + "-fx-background-radius: 7;"
            + "-fx-font-size: 13px;"
    );

    methodBox.setButtonCell(new ListCell<PaymentMethod>() {
        @Override
        protected void updateItem(PaymentMethod method, boolean empty) {
            super.updateItem(method, empty);
            setText(empty || method == null
                    ? "Choose a payment method"
                    : method.name().replace('_', ' '));
            setTextFill(Color.web("#0f172a"));
            setStyle("-fx-background-color: #f8fafc; -fx-padding: 7 10;");
        }
    });

    methodBox.setCellFactory(listView -> new ListCell<PaymentMethod>() {
        @Override
        protected void updateItem(PaymentMethod method, boolean empty) {
            super.updateItem(method, empty);
            setText(empty || method == null
                    ? null : method.name().replace('_', ' '));
            setTextFill(Color.web("#f8fafc"));
            setStyle("-fx-background-color: #0f172a; -fx-padding: 9 10;");
        }
    });

    // Visa card information
    Label cardDetailsTitle = new Label("Visa Card Details");
    cardDetailsTitle.setStyle(
            "-fx-text-fill: #fbbf24;"
            + "-fx-font-size: 14px;"
            + "-fx-font-weight: bold;"
    );

    TextField cardholderField = createDarkField("Cardholder Name");
    TextField cardNumberField = createDarkField("Card Number");
    PasswordField cvvField = new PasswordField();
    cvvField.setPromptText("CVV");
    cvvField.setStyle(
            "-fx-background-color: #1e293b;"
            + "-fx-text-fill: #f8fafc;"
            + "-fx-prompt-text-fill: #94a3b8;"
            + "-fx-border-color: rgba(255, 255, 255, 0.14);"
            + "-fx-border-radius: 8;"
            + "-fx-background-radius: 8;"
            + "-fx-padding: 9 12;"
    );

    VBox cardFields = new VBox(10,
            cardDetailsTitle,
            cardholderField,
            cardNumberField,
            cvvField
    );

    // Show card fields only when Visa is selected
    cardFields.setVisible(false);
    cardFields.setManaged(false);

    methodBox.setOnAction(e -> {
        boolean visaSelected = methodBox.getValue() == PaymentMethod.VISA;
        cardFields.setVisible(visaSelected);
        cardFields.setManaged(visaSelected);
    });

    Label demoNote = new Label(
            "Demo payment only — no real card or money transaction."
    );
    demoNote.setWrapText(true);
    demoNote.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px;");

    Button payNowBtn = new Button("Pay Now");
    payNowBtn.setMaxWidth(Double.MAX_VALUE);
    payNowBtn.setStyle(
            "-fx-background-color: #eab308;"
            + "-fx-text-fill: #0f172a;"
            + "-fx-font-weight: bold;"
            + "-fx-padding: 11 18;"
            + "-fx-background-radius: 9;"
            + "-fx-cursor: hand;"
    );

    payNowBtn.setOnAction(e -> {
        PaymentMethod method = methodBox.getValue();

        if (method == null) {
            showError("Please select a payment method.");
            return;
        }

        // Validate Visa information
        if (method == PaymentMethod.VISA) {
            String cardholder = cardholderField.getText().trim();
            String cardNumber = cardNumberField.getText().replaceAll("\\s", "");
            String cvv = cvvField.getText().trim();

            if (cardholder.isEmpty()) {
                showError("Please enter the cardholder name.");
                return;
            }

            if (!cardNumber.matches("\\d{13,19}")) {
                showError("Card number must contain 13 to 19 digits.");
                return;
            }

            if (!cvv.matches("\\d{3}")) {
                showError("CVV must contain exactly 3 digits.");
                return;
            }
        }

        try {
            BookingResult result = system.payForBooking(
                    booking.getBookingId(), method
            );

            if (result.isSuccess()) {
                paymentStage.close();

                if (onPaymentSuccess != null) {
                    onPaymentSuccess.run();
                }

                showInfo(
                        "Payment successful!\n"
                        + "Booking ID: " + booking.getBookingId() + "\n"
                        + "Payment Method: " + method.name() + "\n"
                        + "Your seat is now confirmed."
                );
            } else {
                showError(result.getMessage());
            }

        } catch (Exception ex) {
            showError(ex.getMessage() == null
                    ? "Payment could not be completed."
                    : ex.getMessage());
        }
    });

    Button cancelBtn = new Button("Pay Later");
    cancelBtn.setMaxWidth(Double.MAX_VALUE);
    cancelBtn.setStyle(
            "-fx-background-color: rgba(255, 255, 255, 0.08);"
            + "-fx-text-fill: #e2e8f0;"
            + "-fx-font-weight: bold;"
            + "-fx-padding: 10 18;"
            + "-fx-background-radius: 9;"
            + "-fx-cursor: hand;"
    );
    cancelBtn.setOnAction(e -> paymentStage.close());

    card.getChildren().addAll(
            title,
            bookingId,
            total,
            methodLabel,
            methodBox,
            cardFields,
            demoNote,
            payNowBtn,
            cancelBtn
    );

    Scene scene = new Scene(card);
    scene.setFill(Color.TRANSPARENT);
    paymentStage.setScene(scene);
    paymentStage.showAndWait();
}


    private String getSeatPriceReason(Seat seat) {
        String seatType = seat.getSeatClass();

        if (seatType.equalsIgnoreCase("EconomySeat")) {
            return seat.calculatePrice() > 1000
                    ? "Includes extra legroom"
                    : "Standard Economy seat";
        }
        if (seatType.equalsIgnoreCase("BusinessSeat")) {
            return seat.calculatePrice() > 3000
                    ? "Includes lounge access"
                    : "Standard Business seat";
        }
        if (seatType.equalsIgnoreCase("FirstClassSeat")) {
            return seat.calculatePrice() > 5000
                    ? "Includes a private suite"
                    : "Standard First Class seat";
        }
        return "Price depends on seat features";
    }

    private HBox createSeatLegend(String text, String color) {
        Label square = new Label(" ");
        square.setMinSize(12, 12);
        square.setStyle("-fx-background-color: " + color + "; -fx-background-radius: 3;");
        Label name = new Label(text);
        name.setStyle("-fx-text-fill: #cbd5e1; -fx-font-size: 10px;");
        HBox item = new HBox(5, square, name);
        item.setAlignment(Pos.CENTER_LEFT);
        return item;
    }

    // ==================== PROFESSIONAL SORT MENU ====================
    private void openSortMenu(ListView<Flight> targetList, Label sortBadge) {
        Stage menuStage = new Stage();
        menuStage.initOwner(primaryStage);
        menuStage.initModality(Modality.APPLICATION_MODAL);
        menuStage.initStyle(StageStyle.TRANSPARENT);

        VBox sheet = new VBox(8);
        sheet.setPadding(new Insets(20));
        sheet.setPrefWidth(375);
        sheet.setStyle(
                "-fx-background-color: #0f172a;"
                + "-fx-background-radius: 18;"
                + "-fx-border-color: rgba(251, 191, 36, 0.5);"
                + "-fx-border-radius: 18;"
                + "-fx-border-width: 1.2;"
        );

        Label title = new Label("Sort Flights");
        title.setStyle("-fx-text-fill: #ffffff; -fx-font-size: 17px; -fx-font-weight: bold;");

        Label subtitle = new Label("Choose how flights are ordered in the list");
        subtitle.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 12px;");

        VBox headerBox = new VBox(2, title, subtitle);
        headerBox.setPadding(new Insets(0, 0, 8, 4));

        Button defaultOpt = createSortOption(
                Assets.ICON_FLIGHTS,
                "Default",
                "Standard system order (compareTo)",
                "Default".equals(activeSortLabel),
                () -> {
                    activeSortLabel = "Default";
                    targetList.getItems().setAll(system.sortedFlights());
                    sortBadge.setText("Sorted by: " + activeSortLabel);
                    menuStage.close();
                }
        );

        Button lowToHighOpt = createSortOption(
                Assets.CURRENCY,
                "Price: Low to High",
                "Cheapest flights shown first",
                "Price: Low to High".equals(activeSortLabel),
                () -> {
                    activeSortLabel = "Price: Low to High";
                    targetList.getItems().setAll(
                            system.sortedFlights(Comparator.comparingDouble(Flight::calculatePrice))
                    );
                    sortBadge.setText("Sorted by: " + activeSortLabel);
                    menuStage.close();
                }
        );

        Button highToLowOpt = createSortOption(
                Assets.CURRENCY,
                "Price: High to Low",
                "Highest fare flights shown first",
                "Price: High to Low".equals(activeSortLabel),
                () -> {
                    activeSortLabel = "Price: High to Low";
                    targetList.getItems().setAll(
                            system.sortedFlights(Comparator.comparingDouble(Flight::calculatePrice).reversed())
                    );
                    sortBadge.setText("Sorted by: " + activeSortLabel);
                    menuStage.close();
                }
        );

        Button cancelBtn = new Button("Close");
        cancelBtn.setMaxWidth(Double.MAX_VALUE);
        cancelBtn.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.08);"
                + "-fx-text-fill: #e2e8f0;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 9;"
                + "-fx-background-radius: 10;"
                + "-fx-cursor: hand;"
        );
        cancelBtn.setOnAction(e -> menuStage.close());

        sheet.getChildren().addAll(headerBox, defaultOpt, lowToHighOpt, highToLowOpt, cancelBtn);

        Scene scene = new Scene(sheet);
        scene.setFill(Color.TRANSPARENT);
        menuStage.setScene(scene);
        menuStage.showAndWait();
    }

    private Button createSortOption(String iconStr, String labelStr, String descStr, boolean selected, Runnable action) {
        Label icon = new Label(iconStr);
        icon.setAlignment(Pos.CENTER);
        icon.setMinSize(36, 36);
        icon.setStyle(
                "-fx-background-color: rgba(251, 191, 36, 0.15);"
                + "-fx-text-fill: #fbbf24;"
                + "-fx-font-weight: bold;"
                + "-fx-font-size: 14px;"
                + "-fx-background-radius: 18;"
        );

        Label nameLbl = new Label(labelStr);
        nameLbl.setStyle("-fx-text-fill: #f8fafc; -fx-font-size: 13px; -fx-font-weight: bold;");

        Label descLbl = new Label(descStr);
        descLbl.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px;");

        VBox textCol = new VBox(2, nameLbl, descLbl);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label checkLbl = new Label(selected ? "✓" : "");
        checkLbl.setStyle("-fx-text-fill: #fbbf24; -fx-font-size: 15px; -fx-font-weight: bold;");

        HBox row = new HBox(12, icon, textCol, spacer, checkLbl);
        row.setAlignment(Pos.CENTER_LEFT);

        String normalBg = selected
                ? "-fx-background-color: rgba(251, 191, 36, 0.14); -fx-padding: 8 12; -fx-background-radius: 12; -fx-cursor: hand;"
                : "-fx-background-color: transparent; -fx-padding: 8 12; -fx-background-radius: 12; -fx-cursor: hand;";

        String hoverBg = "-fx-background-color: rgba(255, 255, 255, 0.08); -fx-padding: 8 12; -fx-background-radius: 12; -fx-cursor: hand;";

        Button btn = new Button();
        btn.setGraphic(row);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setAlignment(Pos.CENTER_LEFT);
        btn.setStyle(normalBg);
        btn.setOnMouseEntered(e -> btn.setStyle(hoverBg));
        btn.setOnMouseExited(e -> btn.setStyle(normalBg));
        btn.setOnAction(e -> action.run());

        return btn;
    }

    // ==================== MY BOOKINGS & CANCEL ====================
    private VBox createMyBookingsPane(Label passengerHeaderLbl) {
        VBox pane = new VBox(12);
        pane.setPadding(new Insets(20));
        pane.setStyle("-fx-background-color: rgba(15, 23, 42, 0.78);");

        ListView<Booking> bookingsView = new ListView<>();
        bookingsView.setStyle(
                "-fx-background-color: rgba(15, 23, 42, 0.90);"
                + "-fx-control-inner-background: rgba(15, 23, 42, 0.90);"
                + "-fx-background-radius: 14;"
                + "-fx-border-color: rgba(255, 255, 255, 0.12);"
                + "-fx-border-radius: 14;"
        );

        bookingsView.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Booking item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                    setStyle("-fx-background-color: transparent;");
                } else {
                    String bId = invokeString(item, "getBookingId", "getId", "N/A");
                    Object flObj = invokeObj(item, "getFlight");
                    Object stObj = invokeObj(item, "getSeat");
                    String flNum = flObj != null ? invokeString(flObj, "getFlightNumber", "toString", "N/A") : "N/A";
                    String seatNum = stObj != null ? invokeString(stObj, "getSeatNumber", "toString", "N/A") : "N/A";
                    String statusStr = invokeString(item, "getStatus", "getBookingStatus", "ACTIVE");
                    Object paymentObj = invokeObj(item, "getPayment");
                    String paymentStatus = paymentObj == null
                            ? "UNPAID"
                            : invokeString(paymentObj, "getPaymentStatus", "toString", "UNKNOWN");
                    double totalVal = invokeDouble(item, "calculateTotal", 0.0);

                    Label title = new Label("Booking #" + bId
                            + "  •  Flight: " + flNum
                            + "  •  Seat: " + seatNum);
                    title.setStyle("-fx-text-fill: #f8fafc; -fx-font-weight: bold; -fx-font-size: 13px;");

                    Label details = new Label("Status: " + statusStr
                            + "   |   Payment: " + paymentStatus
                            + "   |   Total: " + Assets.CURRENCY + String.format("%.2f", totalVal));
                    details.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 11px;");

                    VBox box = new VBox(3, title, details);
                    box.setPadding(new Insets(7, 10, 7, 10));
                    setGraphic(box);
                    setStyle("-fx-background-color: transparent; -fx-border-color: rgba(255,255,255,0.06); -fx-border-width: 0 0 1 0;");
                }
            }
        });

        Runnable refresh = () -> {
            List<Booking> list = new ArrayList<>();
            try {
                List<Booking> pBookings = currentPassenger.getBookings();
                if (pBookings != null && !pBookings.isEmpty()) {
                    list.addAll(pBookings);
                }
            } catch (Exception ignored) {
            }

            if (list.isEmpty()) {
                try {
                    for (Booking b : system.getBookings()) {
                        Object pObj = invokeObj(b, "getPassenger");
                        if (pObj != null) {
                            String pId = invokeString(pObj, "getPersonId", "getId", "");
                            if (pId.equals(currentPassenger.getPersonId())) {
                                list.add(b);
                            }
                        }
                    }
                } catch (Exception ignored) {
                }
            }

            bookingsView.getItems().setAll(list);
        };
        refresh.run();

        Button refreshBtn = new Button("Refresh");
        refreshBtn.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.12);"
                + "-fx-text-fill: #f8fafc;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 8 15;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );
        refreshBtn.setOnAction(e -> refresh.run());

        Button payBtn = new Button("$  Pay Selected Booking");
        payBtn.setStyle(
                "-fx-background-color: #eab308;"
                + "-fx-text-fill: #0f172a;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 8 16;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );
        payBtn.setOnAction(e -> {
            Booking selected = bookingsView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showError("Please select a booking to pay for.");
                return;
            }
            if (selected.getStatus() != BookingStatus.PENDING) {
                showError("Only pending bookings can be paid for.");
                return;
            }
            showPaymentDialog(selected, () -> {
                refresh.run();
                passengerHeaderLbl.setText(formatPassengerHeader(currentPassenger));
            });
        });

        Button cancelBtn = new Button(Assets.ICON_CANCEL + "  Cancel Selected Booking");
        cancelBtn.setStyle(
                "-fx-background-color: #dc2626;"
                + "-fx-text-fill: #ffffff;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 8 16;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );
        cancelBtn.setOnAction(e -> {
            Booking selected = bookingsView.getSelectionModel().getSelectedItem();
            if (selected == null) {
                showError("Please select a booking to cancel.");
                return;
            }
            String bId = invokeString(selected, "getBookingId", "getId", "");
            BookingResult res = system.cancelBooking(bId);
            if (res.isSuccess()) {
                refresh.run();
                passengerHeaderLbl.setText(formatPassengerHeader(currentPassenger));
                showInfo(res.getMessage());
            } else {
                showError(res.getMessage());
            }
        });

        HBox actions = new HBox(10, refreshBtn, payBtn, cancelBtn);
        pane.getChildren().addAll(actions, bookingsView);
        return pane;
    }

    // ==================== 4. STAFF LOGIN & DASHBOARD ====================
    private void showStaffLoginScene() {
        BorderPane root = new BorderPane();
        applyBackground(root);

        VBox box = new VBox(14);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(32));
        box.setMaxWidth(400);
        box.setStyle(
                "-fx-background-color: rgba(15, 23, 42, 0.92);"
                + "-fx-background-radius: 20;"
                + "-fx-border-color: rgba(255, 255, 255, 0.14);"
                + "-fx-border-radius: 20;"
                + "-fx-border-width: 1;"
        );

        Label title = new Label(Assets.ICON_STAFF + "  Staff / Admin Access");
        title.setStyle("-fx-font-size: 21px; -fx-font-weight: bold; -fx-text-fill: #ffffff;");

        Label subtitle = new Label("Enter your staff access code to manage flights and view system records.");
        subtitle.setStyle("-fx-font-size: 12px; -fx-text-fill: #94a3b8;");
        subtitle.setWrapText(true);

        PasswordField codeField = new PasswordField();
        codeField.setPromptText("Enter Staff Code");
        codeField.setStyle(
                "-fx-background-color: #1e293b;"
                + "-fx-text-fill: #f8fafc;"
                + "-fx-prompt-text-fill: #94a3b8;"
                + "-fx-border-color: rgba(255, 255, 255, 0.14);"
                + "-fx-border-radius: 8;"
                + "-fx-background-radius: 8;"
                + "-fx-padding: 9 12;"
        );

        Button enterBtn = new Button(Assets.ICON_LOGIN + "  Enter Dashboard");
        enterBtn.setMaxWidth(Double.MAX_VALUE);
        enterBtn.setStyle(
                "-fx-background-color: #eab308;"
                + "-fx-text-fill: #0f172a;"
                + "-fx-font-weight: bold;"
                + "-fx-font-size: 13px;"
                + "-fx-padding: 10 16;"
                + "-fx-background-radius: 10;"
                + "-fx-cursor: hand;"
        );
        enterBtn.setOnAction(e -> {
            if (Assets.STAFF_CODE.equals(codeField.getText())) {
                showStaffDashboard();
            } else {
                showError("Invalid staff code.");
            }
        });

        Button backBtn = new Button(Assets.ICON_BACK + "  Back to Welcome");
        backBtn.setMaxWidth(Double.MAX_VALUE);
        backBtn.setStyle(
                "-fx-background-color: rgba(255, 255, 255, 0.08);"
                + "-fx-text-fill: #e2e8f0;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 9 16;"
                + "-fx-background-radius: 10;"
                + "-fx-cursor: hand;"
        );
        backBtn.setOnAction(e -> showWelcomeScene());

        box.getChildren().addAll(title, subtitle, codeField, enterBtn, backBtn);

        VBox wrapper = new VBox(box);
        wrapper.setAlignment(Pos.CENTER);
        wrapper.setPadding(new Insets(24));
        root.setCenter(wrapper);

        primaryStage.setScene(new Scene(root));
    }

    

    private void showStaffDashboard() {
    StaffDashboard dashboard = new StaffDashboard(
            system,
            primaryStage,
            this::showWelcomeScene
    );

    dashboard.show();
}

    private VBox createAddFlightPane() {
        VBox container = new VBox(12);
        container.setPadding(new Insets(24));
        container.setStyle("-fx-background-color: rgba(15, 23, 42, 0.78);");

        VBox formCard = new VBox(11);
        formCard.setPadding(new Insets(22));
        formCard.setMaxWidth(460);
        formCard.setStyle(
                "-fx-background-color: rgba(15, 23, 42, 0.92);"
                + "-fx-background-radius: 16;"
                + "-fx-border-color: rgba(255, 255, 255, 0.14);"
                + "-fx-border-radius: 16;"
        );

        Label formTitle = new Label("Add Domestic Flight to Airline");
        formTitle.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #ffffff;");

        TextField airlineCodeField = createDarkField("Airline Code (e.g. SJ or NW)");
        TextField flightNumField = createDarkField("Flight Number (e.g. SJ501)");
        TextField originField = createDarkField("Origin City (e.g. Cairo)");
        TextField destField = createDarkField("Destination City (e.g. Aswan)");
        TextField priceField = createDarkField("Base Price (e.g. 250.0)");
        TextField taxField = createDarkField("Domestic Tax Rate e.g. 0.10 (default 0.10)");

        Button addBtn = new Button(Assets.ICON_ADD + "  Add Flight");
        addBtn.setMaxWidth(Double.MAX_VALUE);
        addBtn.setStyle(
                "-fx-background-color: #eab308;"
                + "-fx-text-fill: #0f172a;"
                + "-fx-font-weight: bold;"
                + "-fx-font-size: 13px;"
                + "-fx-padding: 10 16;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );
        addBtn.setOnAction(e -> {
            try {
                Airline airline = system.findAirlineByCode(airlineCodeField.getText());
                if (airline == null) {
                    showError("Airline not found for code: " + airlineCodeField.getText());
                    return;
                }
                String fn = flightNumField.getText().trim();
                String orig = originField.getText().trim();
                String dest = destField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                String taxText = taxField.getText().trim();
                double taxRate = taxText.isEmpty() ? 0.10 : Double.parseDouble(taxText);

                LocalDateTime dep = LocalDateTime.now().plusDays(1);
                LocalDateTime arr = dep.plusHours(2);

                Flight flight = new DomesticFlight(fn, orig, dest, dep, arr, price, FlightStatus.SCHEDULED, taxRate);
                Appp.populateSeatsForFlight(flight, new String[]{"1A", "1B", "2A", "2B"});
                system.addFlightToAirline(airline, flight);
                showInfo("Flight " + fn + " added to " + airline.getName() + ".");
                flightNumField.clear();
                originField.clear();
                destField.clear();
                priceField.clear();
                taxField.clear();
            } catch (NumberFormatException nfe) {
                showError("Please enter valid numeric values for price and tax rate.");
            } catch (Exception ex) {
                showError(ex.getMessage());
            }
        });

        formCard.getChildren().addAll(
                formTitle, airlineCodeField, flightNumField, originField, destField, priceField, taxField, addBtn
        );
        container.getChildren().add(formCard);
        return container;
    }

    private VBox createOverviewPane() {
        VBox pane = new VBox(12);
        pane.setPadding(new Insets(20));
        pane.setStyle("-fx-background-color: rgba(15, 23, 42, 0.78);");

        ListView<Flight> flightsView = new ListView<>();
        flightsView.getItems().setAll(system.getFlights());
        flightsView.setPrefHeight(210);
        flightsView.setStyle(
                "-fx-background-color: rgba(15, 23, 42, 0.90);"
                + "-fx-control-inner-background: rgba(15, 23, 42, 0.90);"
                + "-fx-background-radius: 12;"
        );

        ListView<Booking> bookingsView = new ListView<>();
        bookingsView.getItems().setAll(system.getBookings());
        bookingsView.setPrefHeight(210);
        bookingsView.setStyle(
                "-fx-background-color: rgba(15, 23, 42, 0.90);"
                + "-fx-control-inner-background: rgba(15, 23, 42, 0.90);"
                + "-fx-background-radius: 12;"
        );

        Button refreshBtn = new Button("Refresh Lists");
        refreshBtn.setStyle(
                "-fx-background-color: #eab308;"
                + "-fx-text-fill: #0f172a;"
                + "-fx-font-weight: bold;"
                + "-fx-padding: 8 16;"
                + "-fx-background-radius: 8;"
                + "-fx-cursor: hand;"
        );
        refreshBtn.setOnAction(e -> {
            flightsView.getItems().setAll(system.getFlights());
            bookingsView.getItems().setAll(system.getBookings());
        });

        Label flLbl = new Label(Assets.ICON_FLIGHTS + "  All Flights");
        flLbl.setStyle("-fx-font-weight: bold; -fx-text-fill: #f8fafc;");

        Label bkLbl = new Label(Assets.ICON_BOOKINGS + "  All Bookings");
        bkLbl.setStyle("-fx-font-weight: bold; -fx-text-fill: #f8fafc;");

        pane.getChildren().addAll(refreshBtn, flLbl, flightsView, bkLbl, bookingsView);
        return pane;
    }

    // ==================== SAFE HELPERS ====================
    private static Object invokeObj(Object target, String... methodNames) {
        if (target == null) {
            return null;
        }
        for (String name : methodNames) {
            try {
                Method m = target.getClass().getMethod(name);
                return m.invoke(target);
            } catch (Exception ignored) {
            }
        }
        return null;
    }

    private static String invokeString(Object target, String primary, String fallback, String defaultVal) {
        Object res = invokeObj(target, primary, fallback);
        return res != null ? String.valueOf(res) : defaultVal;
    }

    private static double invokeDouble(Object target, String methodName, double defaultVal) {
        Object res = invokeObj(target, methodName);
        if (res instanceof Number) {
            return ((Number) res).doubleValue();
        }
        return defaultVal;
    }

    private TextField createDarkField(String prompt) {
        TextField tf = new TextField();
        tf.setPromptText(prompt);
        tf.setStyle(
                "-fx-background-color: #1e293b;"
                + "-fx-text-fill: #f8fafc;"
                + "-fx-prompt-text-fill: #94a3b8;"
                + "-fx-border-color: rgba(255, 255, 255, 0.14);"
                + "-fx-border-radius: 8;"
                + "-fx-background-radius: 8;"
                + "-fx-padding: 8 12;"
        );
        return tf;
    }

    private void applyBackground(BorderPane pane) {
        Image bg = Assets.load(Assets.IMG_BACKGROUND);
        if (bg != null) {
            BackgroundImage bgImg = new BackgroundImage(
                    bg,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    new BackgroundSize(100, 100, true, true, true, true)
            );
            pane.setBackground(new Background(bgImg));
        } else {
            pane.setStyle("-fx-background-color: #0f172a;");
        }
    }

    private void showInfo(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(Assets.APP_TITLE);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(Assets.APP_TITLE);
        alert.setHeaderText(Assets.ICON_WARN + "  Error");
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
