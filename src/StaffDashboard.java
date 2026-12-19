
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class StaffDashboard {

    private static final String NAVY = "#0f172a";
    private static final String NAVY_LIGHT = "#1e293b";
    private static final String GOLD = "#eab308";
    private static final DateTimeFormatter INPUT_TIME = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final ReservationSystem system;
    private final Stage owner;
    private final Runnable onExit;
    private BorderPane root;
    private VBox content;
    private Label pageTitle;

    public StaffDashboard(ReservationSystem system, Stage owner, Runnable onExit) {
        if (system == null || owner == null) {
            throw new IllegalArgumentException("System and owner stage are required.");
        }
        this.system = system;
        this.owner = owner;
        this.onExit = onExit;
    }

    public void show() {
        root = new BorderPane();
        root.setStyle("-fx-background-color: #111c31;");

        VBox sidebar = new VBox(9);
        sidebar.setPadding(new Insets(22, 14, 18, 14));
        sidebar.setPrefWidth(205);
        sidebar.setStyle("-fx-background-color: " + NAVY + ";");

        Label brand = new Label("✈  SKYJET");
        brand.setStyle("-fx-text-fill: " + GOLD
                + "; -fx-font-size: 20px; -fx-font-weight: bold;");
        Label subtitle = new Label("STAFF MANAGEMENT");
        subtitle.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 9px;");
        sidebar.getChildren().addAll(brand, subtitle, separator());

        addNav(sidebar, "Dashboard", this::showDashboard);
        addNav(sidebar, "Flights", this::showFlights);
        addNav(sidebar, "Airlines", this::showAirlines);
        addNav(sidebar, "Passengers", this::showPassengers);
        addNav(sidebar, "Bookings", this::showBookings);
        addNav(sidebar, "Seats", this::showSeats);
        addNav(sidebar, "Payments", this::showPayments);
        addNav(sidebar, "Reports", this::showReports);

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);
        Button exit = navButton("←  Back to Welcome");
        exit.setOnAction(e -> {
            if (onExit != null) {
                onExit.run();
            }
        });
        sidebar.getChildren().addAll(spacer, exit);

        BorderPane main = new BorderPane();
        main.setStyle("-fx-background-color: #17243a;");

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(17, 24, 17, 24));
        header.setStyle("-fx-background-color: " + NAVY + ";");
        pageTitle = new Label("Dashboard");
        pageTitle.setStyle("-fx-text-fill: white; -fx-font-size: 19px; -fx-font-weight: bold;");
        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);
        Label access = new Label("STAFF ACCESS");
        access.setStyle("-fx-text-fill: " + GOLD + "; -fx-font-size: 10px; -fx-font-weight: bold;");
        header.getChildren().addAll(pageTitle, headerSpacer, access);

        content = new VBox(15);
        content.setPadding(new Insets(22));
        main.setTop(header);
        main.setCenter(content);

        root.setLeft(sidebar);
        root.setCenter(main);

        Scene scene = new Scene(root, 1100, 740);
        owner.setTitle("SkyJet Staff Management");
        owner.setMinWidth(950);
        owner.setMinHeight(650);
        owner.setScene(scene);
        showDashboard();
    }

    private Region separator() {
        Region line = new Region();
        line.setPrefHeight(1);
        line.setStyle("-fx-background-color: #334155;");
        return line;
    }

    private void addNav(VBox sidebar, String name, Runnable action) {
        Button button = navButton("   " + name);
        button.setOnAction(e -> action.run());
        sidebar.getChildren().add(button);
    }

    private Button navButton(String text) {
        Button button = new Button(text);
        button.setAlignment(Pos.CENTER_LEFT);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setStyle(
                "-fx-background-color: transparent;"
                        + "-fx-text-fill: #e2e8f0;"
                        + "-fx-font-size: 12px;"
                        + "-fx-padding: 11 10;"
                        + "-fx-background-radius: 8;"
                        + "-fx-cursor: hand;");
        button.setOnMouseEntered(e -> button.setStyle("-fx-background-color: #26364f; -fx-text-fill: " + GOLD
                + "; -fx-font-size: 12px; -fx-padding: 11 10; -fx-background-radius: 8;"));
        button.setOnMouseExited(e -> button.setStyle("-fx-background-color: transparent; -fx-text-fill: #e2e8f0;"
                + " -fx-font-size: 12px; -fx-padding: 11 10; -fx-background-radius: 8;"));
        return button;
    }

    private void openPage(String title) {
        pageTitle.setText(title);
        content.getChildren().clear();
    }

    private Label sectionLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold;");
        return label;
    }

    private Label muted(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: #aab8ca; -fx-font-size: 11px;");
        label.setWrapText(true);
        return label;
    }

    private VBox statCard(String title, String value, String detail) {
        VBox card = new VBox(7);
        card.setPadding(new Insets(17));
        card.setPrefWidth(205);
        card.setStyle("-fx-background-color: " + NAVY + ";"
                + "-fx-background-radius: 12;"
                + "-fx-border-color: #334155; -fx-border-radius: 12;");
        Label t = muted(title.toUpperCase());
        Label v = new Label(value);
        v.setStyle("-fx-text-fill: " + GOLD + "; -fx-font-size: 25px; -fx-font-weight: bold;");
        card.getChildren().addAll(t, v, muted(detail));
        return card;
    }

    private void showDashboard() {
        openPage("Dashboard");

        int confirmed = 0;
        int pending = 0;
        double revenue = 0;

        for (Booking booking : system.getBookings()) {
            if (booking.getStatus() == BookingStatus.CONFIRMED)
                confirmed++;
            if (booking.getStatus() == BookingStatus.PENDING)
                pending++;

            Payment payment = booking.getPayment();
            if (payment != null) {
                if (payment.getPaymentStatus() == PaymentStatus.SUCCESSFUL) {
                    revenue += payment.getAmount();
                } else if (payment.getPaymentStatus() == PaymentStatus.REFUNDED) {
                    revenue -= payment.getAmount();
                }
            }
        }

        HBox cards = new HBox(12,
                statCard("Flights", String.valueOf(system.getFlights().size()), "Registered flights"),
                statCard("Passengers", String.valueOf(system.getPassengers().size()), "Passenger accounts"),
                statCard("Bookings", String.valueOf(system.getBookings().size()),
                        confirmed + " confirmed · " + pending + " pending"),
                statCard("Net Revenue", String.format("%.2f", revenue), "After recorded refunds"));
        cards.setAlignment(Pos.CENTER_LEFT);

        ListView<String> recent = new ListView<>();
        for (int i = system.getBookings().size() - 1; i >= 0 && recent.getItems().size() < 6; i--) {
            Booking b = system.getBookings().get(i);
            recent.getItems().add(b.getBookingId() + "  |  "
                    + b.getPassenger().getName() + "  |  "
                    + b.getFlight().getFlightNumber() + "  |  " + b.getStatus());
        }
        styleList(recent);
        recent.setPrefHeight(230);

        content.getChildren().addAll(
                cards,
                sectionLabel("Recent Bookings"),
                recent,
                muted("Statistics are calculated from the current shared ReservationSystem data."));
    }

    private void showFlights() {
        openPage("Flights");
        ListView<Flight> list = new ListView<>(
                FXCollections.observableArrayList(system.getFlights()));
        styleList(list);
        list.setPrefHeight(420);
        list.setCellFactory(lv -> new ListCell<Flight>() {
            @Override
            protected void updateItem(Flight flight, boolean empty) {
                super.updateItem(flight, empty);
                if (empty || flight == null) {
                    setText(null);
                } else {
                    setText(flight.getFlightNumber() + "  |  "
                            + flight.getOrigin() + " → " + flight.getDestination()
                            + "  |  " + flight.getDepartureTime()
                            + "  |  " + flight.getStatus()
                            + "  |  " + String.format("%.2f", flight.calculatePrice()));
                }
            }
        });

        Button add = actionButton("＋ Add Flight");
        Button edit = actionButton("Edit Selected");
        Button delete = dangerButton("Delete Selected");
        Button refresh = actionButton("Refresh");

        add.setOnAction(e -> addFlight());
        edit.setOnAction(e -> {
            Flight selected = list.getSelectionModel().getSelectedItem();
            if (selected == null) {
                error("Select a flight first.");
                return;
            }
            editFlight(selected);
            list.getItems().setAll(system.getFlights());
        });
        delete.setOnAction(e -> {
            Flight selected = list.getSelectionModel().getSelectedItem();
            if (selected == null) {
                error("Select a flight first.");
                return;
            }
            if (confirm("Delete flight " + selected.getFlightNumber() + "?")) {
                try {
                    system.removeFlight(selected);
                    list.getItems().setAll(system.getFlights());
                    info("Flight deleted.");
                } catch (Exception ex) {
                    error(ex.getMessage());
                }
            }
        });
        refresh.setOnAction(e -> list.getItems().setAll(system.getFlights()));

        content.getChildren().addAll(
                sectionLabel("Flight Management"),
                muted("Edit flight details or add a new domestic flight. Flights with booking history cannot be deleted."),
                new HBox(9, add, edit, delete, refresh),
                list);
    }

    private void addFlight() {
        Dialog<ButtonType> dialog = formDialog("Add New Flight");
        GridPane grid = formGrid();

        ComboBox<String> flightType = new ComboBox<>(
                FXCollections.observableArrayList("Domestic", "International"));
        flightType.setValue("Domestic");
        flightType.setMaxWidth(Double.MAX_VALUE);

        TextField airlineCode = field("Airline code, e.g. SJ");
        TextField number = field("Flight number, e.g. SJ501");
        TextField origin = field("Origin");
        TextField destination = field("Destination");
        TextField price = field("Base price");

        TextField tax = field("Tax rate, e.g. 0.10");
        tax.setText("0.10");

        ComboBox<String> visaRequired = new ComboBox<>(
                FXCollections.observableArrayList("Yes", "No"));
        visaRequired.setValue("No");
        visaRequired.setMaxWidth(Double.MAX_VALUE);

        TextField internationalFee = field("International fee");
        internationalFee.setText("0");

        LocalDateTime defaultDeparture = LocalDateTime.now().plusDays(1).withSecond(0).withNano(0);

        TextField departure = field("yyyy-MM-dd HH:mm");
        departure.setText(defaultDeparture.format(INPUT_TIME));

        TextField arrival = field("yyyy-MM-dd HH:mm");
        arrival.setText(defaultDeparture.plusHours(2).format(INPUT_TIME));

        addRow(grid, 0, "Flight Type", flightType);
        addRow(grid, 1, "Airline Code", airlineCode);
        addRow(grid, 2, "Flight Number", number);
        addRow(grid, 3, "Origin", origin);
        addRow(grid, 4, "Destination", destination);
        addRow(grid, 5, "Base Price", price);
        addRow(grid, 6, "Tax Rate (Domestic)", tax);
        addRow(grid, 7, "Visa Required (International)", visaRequired);
        addRow(grid, 8, "International Fee", internationalFee);
        addRow(grid, 9, "Departure", departure);
        addRow(grid, 10, "Arrival", arrival);

        // Show only the fields relevant to the selected flight type.
        Runnable updateFields = () -> {
            boolean domestic = "Domestic".equals(flightType.getValue());

            tax.setDisable(!domestic);
            visaRequired.setDisable(domestic);
            internationalFee.setDisable(domestic);
        };

        flightType.setOnAction(e -> updateFields.run());
        updateFields.run();

        dialog.getDialogPane().setContent(grid);

        dialog.showAndWait().ifPresent(result -> {
            if (result == ButtonType.OK) {
                try {
                    Airline airline = system.findAirlineByCode(airlineCode.getText());

                    if (airline == null) {
                        throw new IllegalArgumentException(
                                "Airline code was not found.");
                    }

                    String fn = required(number, "Flight number");
                    String from = required(origin, "Origin");
                    String to = required(destination, "Destination");

                    double basePrice = positiveOrZero(price, "Base price");

                    LocalDateTime dep = parseDateTime(departure.getText());
                    LocalDateTime arr = parseDateTime(arrival.getText());

                    if (!arr.isAfter(dep)) {
                        throw new IllegalArgumentException(
                                "Arrival must be after departure.");
                    }

                    Flight flight;

                    if ("Domestic".equals(flightType.getValue())) {

                        double taxRate = Double.parseDouble(tax.getText().trim());

                        if (taxRate < 0) {
                            throw new IllegalArgumentException(
                                    "Tax rate cannot be negative.");
                        }

                        flight = new DomesticFlight(
                                fn, from, to, dep, arr,
                                basePrice,
                                FlightStatus.SCHEDULED,
                                taxRate);

                    } else {

                        double fee = positiveOrZero(
                                internationalFee, "International fee");

                        boolean visa = "Yes".equals(visaRequired.getValue());

                        flight = new InternationalFlight(
                                fn, from, to, dep, arr,
                                basePrice,
                                FlightStatus.SCHEDULED,
                                visa,
                                fee);
                    }

                    Appp.populateSeatsForFlight(
                            flight,
                            new String[] { "1A", "1B", "2A", "2B", "3A", "3B" });

                    system.addFlightToAirline(airline, flight);

                    info(flight.getFlightType()
                            + " flight " + fn + " was added successfully.");

                    showFlights();

                } catch (Exception ex) {
                    error(ex.getMessage() == null
                            ? "Could not add flight."
                            : ex.getMessage());
                }
            }
        });
    }

    private void editFlight(Flight flight) {
        Dialog<ButtonType> dialog = formDialog("Edit Flight " + flight.getFlightNumber());
        GridPane grid = formGrid();

        TextField number = field("Flight number");
        number.setText(flight.getFlightNumber());
        TextField origin = field("Origin");
        origin.setText(flight.getOrigin());
        TextField destination = field("Destination");
        destination.setText(flight.getDestination());
        TextField price = field("Base price");
        price.setText(String.valueOf(flight.getBasePrice()));
        TextField departure = field("yyyy-MM-dd HH:mm");
        departure.setText(flight.getDepartureTime().format(INPUT_TIME));
        TextField arrival = field("yyyy-MM-dd HH:mm");
        arrival.setText(flight.getArrivalTime().format(INPUT_TIME));
        ComboBox<FlightStatus> status = new ComboBox<>(
                FXCollections.observableArrayList(FlightStatus.values()));
        status.setValue(flight.getStatus());
        status.setMaxWidth(Double.MAX_VALUE);

        addRow(grid, 0, "Flight Number", number);
        addRow(grid, 1, "Origin", origin);
        addRow(grid, 2, "Destination", destination);
        addRow(grid, 3, "Base Price", price);
        addRow(grid, 4, "Departure", departure);
        addRow(grid, 5, "Arrival", arrival);
        addRow(grid, 6, "Status", status);
        dialog.getDialogPane().setContent(grid);

        dialog.showAndWait().ifPresent(result -> {
            if (result == ButtonType.OK) {
                try {
                    String newNumber = required(number, "Flight number");
                    Flight duplicate = system.findFlightByNumber(newNumber);
                    if (duplicate != null && duplicate != flight) {
                        throw new IllegalArgumentException("That flight number is already in use.");
                    }
                    LocalDateTime dep = parseDateTime(departure.getText());
                    LocalDateTime arr = parseDateTime(arrival.getText());
                    if (!arr.isAfter(dep))
                        throw new IllegalArgumentException("Arrival must be after departure.");

                    flight.setFlightNumber(newNumber);
                    flight.setOrigin(required(origin, "Origin"));
                    flight.setDestination(required(destination, "Destination"));
                    flight.setBasePrice(positiveOrZero(price, "Base price"));
                    flight.setDepartureTime(dep);
                    flight.setArrivalTime(arr);
                    flight.setStatus(status.getValue());
                    info("Flight updated.");
                    showFlights();
                } catch (Exception ex) {
                    error(ex.getMessage());
                }
            }
        });
    }

    private void showAirlines() {
        openPage("Airlines");
        ListView<Airline> list = new ListView<>(
                FXCollections.observableArrayList(system.getAirlines()));
        styleList(list);
        list.setPrefHeight(420);

        Button add = actionButton("＋ Add Airline");
        Button delete = dangerButton("Delete Selected");
        Button refresh = actionButton("Refresh");

        add.setOnAction(e -> {
            TextField name = field("Airline name");
            TextField code = field("Airline code");
            if (inputDialog("Add Airline", "Airline Name", name, "Airline Code", code)) {
                try {
                    Airline airline = new Airline(required(name, "Airline name"),
                            required(code, "Airline code"));
                    system.addAirline(airline);
                    list.getItems().setAll(system.getAirlines());
                    info("Airline added.");
                } catch (Exception ex) {
                    error(ex.getMessage());
                }
            }
        });

        delete.setOnAction(e -> {
            Airline selected = list.getSelectionModel().getSelectedItem();
            if (selected == null) {
                error("Select an airline first.");
                return;
            }
            if (confirm("Delete airline " + selected.getName() + "?")) {
                try {
                    system.removeAirline(selected);
                    list.getItems().setAll(system.getAirlines());
                    info("Airline deleted.");
                } catch (Exception ex) {
                    error(ex.getMessage());
                }
            }
        });
        refresh.setOnAction(e -> list.getItems().setAll(system.getAirlines()));

        content.getChildren().addAll(
                sectionLabel("Airline Management"),
                muted("Airlines can only be deleted when they have no flights."),
                new HBox(9, add, delete, refresh), list);
    }

    private void showPassengers() {
        openPage("Passengers");
        ListView<Passenger> list = new ListView<>(
                FXCollections.observableArrayList(system.getPassengers()));
        styleList(list);
        list.setPrefHeight(480);
        list.setCellFactory(lv -> new ListCell<Passenger>() {
            @Override
            protected void updateItem(Passenger p, boolean empty) {
                super.updateItem(p, empty);
                if (empty || p == null)
                    setText(null);
                else
                    setText(p.getPersonId() + "  |  " + p.getName()
                            + "  |  Passport: " + p.getPassportNumber()
                            + "  |  Points: " + p.getFrequentFlyerPoints()
                            + "  |  Tier: " + p.getTier()
                            + "  |  Bookings: " + p.getBookings().size());
            }
        });
        content.getChildren().addAll(
                sectionLabel("Registered Passengers"),
                muted("Passenger records are view-only in this portal to protect booking and identity history."),
                list);
    }

    private void showBookings() {
        openPage("Bookings");
        ListView<Booking> list = new ListView<>(
                FXCollections.observableArrayList(system.getBookings()));
        styleList(list);
        list.setPrefHeight(430);
        list.setCellFactory(lv -> new ListCell<Booking>() {
            @Override
            protected void updateItem(Booking b, boolean empty) {
                super.updateItem(b, empty);
                if (empty || b == null)
                    setText(null);
                else
                    setText(b.getBookingId() + "  |  " + b.getPassenger().getName()
                            + "  |  " + b.getFlight().getFlightNumber()
                            + "  |  Seat " + b.getSeat().getSeatNumber()
                            + "  |  " + b.getStatus()
                            + "  |  " + (b.getPayment() == null
                                    ? "UNPAID"
                                    : b.getPayment().getPaymentStatus()));
            }
        });

        Button cancel = dangerButton("Cancel Selected Booking");
        Button refresh = actionButton("Refresh");
        cancel.setOnAction(e -> {
            Booking selected = list.getSelectionModel().getSelectedItem();
            if (selected == null) {
                error("Select a booking first.");
                return;
            }
            if (confirm("Cancel booking " + selected.getBookingId() + "?")) {
                BookingResult result = system.cancelBooking(selected.getBookingId());
                if (result.isSuccess()) {
                    info(result.getMessage());
                    list.getItems().setAll(system.getBookings());
                } else {
                    error(result.getMessage());
                }
            }
        });
        refresh.setOnAction(e -> list.getItems().setAll(system.getBookings()));

        content.getChildren().addAll(
                sectionLabel("Booking Management"),
                muted("Cancellation uses your existing 72-hour rule and refund logic."),
                new HBox(9, cancel, refresh), list);
    }

    private void showSeats() {
        openPage("Seats");
        ListView<String> list = new ListView<>();
        for (Flight flight : system.getFlights()) {
            for (Seat seat : flight.getSeats()) {
                list.getItems().add(flight.getFlightNumber()
                        + "  |  " + seat.getSeatNumber()
                        + "  |  " + seat.getSeatClass()
                        + "  |  " + String.format("%.2f", seat.calculatePrice())
                        + "  |  " + (seat.isAvailable() ? "AVAILABLE" : "RESERVED"));
            }
        }
        styleList(list);
        list.setPrefHeight(480);
        content.getChildren().addAll(
                sectionLabel("Seat Inventory"),
                muted("Seat information is read-only. Availability changes through successful bookings and cancellations."),
                list);
    }

    private void showPayments() {
        openPage("Payments");
        ListView<String> list = new ListView<>();
        for (Payment payment : system.getPayments()) {
            list.getItems().add(payment.getPaymentId()
                    + "  |  " + String.format("%.2f", payment.getAmount())
                    + "  |  " + payment.getPaymentMethod()
                    + "  |  " + payment.getPaymentStatus()
                    + "  |  " + payment.getPaymentDate());
        }
        styleList(list);
        list.setPrefHeight(480);
        content.getChildren().addAll(
                sectionLabel("Payment Records"),
                muted("Payments are simulated by this project. No real money is transferred."),
                list);
    }

    private void showReports() {
        openPage("Reports");

        int confirmed = 0;
        int pending = 0;
        int cancelled = 0;
        double successful = 0;
        double refunded = 0;

        for (Booking booking : system.getBookings()) {
            if (booking.getStatus() == BookingStatus.CONFIRMED)
                confirmed++;
            else if (booking.getStatus() == BookingStatus.PENDING)
                pending++;
            else if (booking.getStatus() == BookingStatus.CANCELLED)
                cancelled++;

            Payment payment = booking.getPayment();
            if (payment != null) {
                if (payment.getPaymentStatus() == PaymentStatus.SUCCESSFUL) {
                    successful += payment.getAmount();
                } else if (payment.getPaymentStatus() == PaymentStatus.REFUNDED) {
                    refunded += payment.getAmount();
                }
            }
        }

        double net = successful - refunded;
        VBox report = new VBox(12);
        report.setPadding(new Insets(20));
        report.setStyle("-fx-background-color: " + NAVY
                + "; -fx-background-radius: 12; -fx-border-color: #334155; -fx-border-radius: 12;");
        report.getChildren().addAll(
                sectionLabel("System Summary"),
                reportLine("Total airlines", system.getAirlines().size()),
                reportLine("Total flights", system.getFlights().size()),
                reportLine("Total passengers", system.getPassengers().size()),
                reportLine("Total bookings", system.getBookings().size()),
                separator(),
                reportLine("Confirmed bookings", confirmed),
                reportLine("Pending bookings", pending),
                reportLine("Cancelled bookings", cancelled),
                separator(),
                reportLine("Successful payments", String.format("%.2f", successful)),
                reportLine("Refunded payments", String.format("%.2f", refunded)),
                reportLine("Net recorded revenue", String.format("%.2f", net)));
        content.getChildren().addAll(
                sectionLabel("Reports"),
                muted("Revenue is calculated from simulated successful payments minus recorded refunds."),
                report);
    }

    private HBox reportLine(String label, Object value) {
        Label left = new Label(label);
        left.setStyle("-fx-text-fill: #cbd5e1; -fx-font-size: 12px;");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label right = new Label(String.valueOf(value));
        right.setStyle("-fx-text-fill: " + GOLD + "; -fx-font-size: 12px; -fx-font-weight: bold;");
        HBox row = new HBox(left, spacer, right);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private void styleList(ListView<?> list) {
        list.setStyle("-fx-background-color: " + NAVY
                + "; -fx-control-inner-background: " + NAVY
                + "; -fx-background-radius: 10; -fx-border-color: #334155; -fx-border-radius: 10;"
                + " -fx-text-fill: white;");
    }

    private Button actionButton(String text) {
        Button button = new Button(text);
        button.setStyle("-fx-background-color: " + GOLD
                + "; -fx-text-fill: " + NAVY
                + "; -fx-font-weight: bold; -fx-padding: 9 14; -fx-background-radius: 8;");
        return button;
    }

    private Button dangerButton(String text) {
        Button button = new Button(text);
        button.setStyle("-fx-background-color: #b91c1c; -fx-text-fill: white;"
                + " -fx-font-weight: bold; -fx-padding: 9 14; -fx-background-radius: 8;");
        return button;
    }

    private Dialog<ButtonType> formDialog(String title) {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.initOwner(owner);
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle(title);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);
        dialog.getDialogPane().setStyle("-fx-background-color: #17243a;");
        return dialog;
    }

    private GridPane formGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        grid.setPadding(new Insets(16));
        return grid;
    }

    private void addRow(GridPane grid, int row, String label, javafx.scene.Node field) {
        Label text = new Label(label);
        text.setStyle("-fx-text-fill: #e2e8f0; -fx-font-size: 11px;");
        grid.add(text, 0, row);
        grid.add(field, 1, row);
        GridPane.setHgrow(field, Priority.ALWAYS);
    }

    private TextField field(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefWidth(270);
        field.setStyle("-fx-background-color: #26364f; -fx-text-fill: white;"
                + " -fx-prompt-text-fill: #9ca3af; -fx-background-radius: 6;");
        return field;
    }

    private String required(TextField field, String name) {
        String value = field.getText() == null ? "" : field.getText().trim();
        if (value.isEmpty())
            throw new IllegalArgumentException(name + " is required.");
        return value;
    }

    private double positiveOrZero(TextField field, String name) {
        double value = Double.parseDouble(required(field, name));
        if (value < 0)
            throw new IllegalArgumentException(name + " cannot be negative.");
        return value;
    }

    private LocalDateTime parseDateTime(String value) {
        try {
            return LocalDateTime.parse(value.trim(), INPUT_TIME);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException(
                    "Enter date/time as yyyy-MM-dd HH:mm, for example 2026-12-10 14:30.");
        }
    }

    private boolean inputDialog(String title, String label1, TextField field1,
            String label2, TextField field2) {
        Dialog<ButtonType> dialog = formDialog(title);
        GridPane grid = formGrid();
        addRow(grid, 0, label1, field1);
        addRow(grid, 1, label2, field2);
        dialog.getDialogPane().setContent(grid);
        return dialog.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    private boolean confirm(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.initOwner(owner);
        alert.setTitle("Confirm Action");
        alert.setHeaderText(null);
        alert.setContentText(message);
        return alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    private void info(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.initOwner(owner);
        alert.setTitle("SkyJet Staff Portal");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void error(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.initOwner(owner);
        alert.setTitle("SkyJet Staff Portal");
        alert.setHeaderText("Unable to complete action");
        alert.setContentText(message == null ? "Unexpected error." : message);
        alert.showAndWait();
    }
}
