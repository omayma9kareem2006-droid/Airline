# SkyJet Airline Reservation System

SkyJet is a Java desktop airline reservation application built with JavaFX. It provides a graphical passenger portal for searching flights and booking seats, and a staff portal for managing flights and viewing operational records.

The application uses in-memory data only. Starting the application creates a fresh sample airline, flight, passenger, and seat dataset.

## Features

### Passenger portal

- Register as a passenger or sign in with a passenger ID.
- Search flights by origin and destination.
- Sort flights by the available flight criteria.
- View domestic and international flights.
- Choose First Class, Business, or Economy seats.
- Create pending bookings.
- Pay using a simulated payment method.
- View and cancel bookings.
- Earn frequent-flyer points after successful payment.
- Receive passenger-tier discounts based on points:
  - Standard: 0% discount
  - Silver: 5% discount at 1,000 points
  - Gold: 10% discount at 5,000 points

### Staff portal

- Access the management dashboard with the staff code.
- View summary statistics, recent bookings, and net revenue.
- Add, edit, and remove flights.
- View airlines, passengers, bookings, seats, and payments.
- Generate basic revenue and booking reports.
- Prevent removal of flights or airlines that have dependent booking or flight records.

### Booking rules

- A seat must be available before a booking can be created.
- Payment is simulated locally; no real money is transferred.
- A booking becomes `CONFIRMED` after successful payment and seat reservation.
- Successful bookings award points.
- A confirmed or pending booking can be cancelled while it is within the configured cancellation period.
- Confirmed bookings that are cancelled release their seat and refund a successful payment.

## Technology

- Java 25
- JavaFX 17.0.14
- Maven
- JavaFX controls
- Standard Java collections and time APIs

The Maven build compiles all top-level `*.java` source files in the project folder.

## Project structure

| File | Responsibility |
| --- | --- |
| `Appp.java` | JavaFX application entry point and sample-system setup |
| `AirLineGUI.java` | Passenger UI, login and registration screens, booking UI, and staff login |
| `StaffDashboard.java` | Staff management dashboard and administrative views |
| `ReservationSystem.java` | Central in-memory service for flights, passengers, bookings, payments, and searches |
| `Airline.java` | Airline name, code, and associated flights |
| `Flight.java` | Abstract flight model and shared flight, seat, and crew data |
| `DomesticFlight.java` | Domestic flight pricing and tax-rate behavior |
| `InternationalFlight.java` | International flight pricing, visa, and international-fee behavior |
| `Seat.java` | Abstract seat model and availability/reservation behavior |
| `EconomySeat.java` | Economy seat pricing |
| `BusinessSeat.java` | Business seat pricing |
| `FirstClassSeat.java` | First Class seat pricing |
| `Booking.java` | Booking lifecycle, confirmation, cancellation, and total calculation |
| `Payment.java` | Simulated payment processing, failure, and refund behavior |
| `Passenger.java` | Passenger identity, bookings, points, tier, and discount behavior |
| `Person.java` | Base person identity model |
| `Employee.java`, `Pilot.java`, `FlightAttendant.java` | Staff and crew hierarchy |
| `GenericSorter.java` | Generic list sorting and maximum-value helpers |
| `SampleData.java` | Alternate ready-to-use sample data factory |
| `Assets.java` | Application title, currency, icons, staff code, and image settings |
| `pom.xml` | Maven compiler and JavaFX configuration |

Supporting enums and classes include `FlightStatus`, `BookingStatus`, `PaymentStatus`, `PaymentMethod`, `BookingResult`, `Cancellable`, `Priceable`, and `SeatUnavailableException`.

## Requirements

- JDK 25
- Maven 3.9 or newer
- Internet access for Maven dependencies on the first run

Verify the tools with:

```powershell
java -version
mvn -version
```

## Run the application

From the project folder:

```powershell
mvn javafx:run
```

This is configured in `pom.xml` to launch `Appp`, which extends `javafx.application.Application`.

## Demo data

The application starts with two airlines:

- SkyJet Airlines (`SJ`)
- Nile Wings (`NW`)

It creates sample domestic and international flights, each with First Class, Business, and Economy seats.

The preloaded passenger IDs are:

- `P1001` - Kenzy Ahmed
- `P1002` - Mona Hassan
- `P1003` - Mariam Adel

Use any of these IDs on the passenger sign-in screen. New passengers must use an ID matching `P` followed by four digits, for example `P1005`.

The staff access code is defined in `Assets.java`:

```text
admin123
```

For a real deployment, move this code to secure authentication and do not keep it in source code.

## Main application flow

1. `Appp.main()` creates the sample `ReservationSystem`.
2. `Appp.start()` creates `AirLineGUI` and opens the welcome scene.
3. Passenger login or registration returns a `Passenger` object.
4. Flight searches use `ReservationSystem.searchFlights()`.
5. Seat booking creates a `PENDING` `Booking`.
6. Payment creates a simulated `Payment` and confirms the booking.
7. Confirmation calls `Seat.reserve()` and changes the status to `CONFIRMED`.
8. Cancellation checks the cancellation period, refunds payment when applicable, releases the seat, and changes the status to `CANCELLED`.
9. Staff actions access the same `ReservationSystem` instance through `StaffDashboard`.

## Pricing

The final booking total is calculated from:

```text
(seat price + flight price) × (1 - passenger discount)
```

Flight prices are calculated differently:

- Domestic flights: base price plus the domestic tax rate.
- International flights: base price plus an international fee.

Seat prices differ by cabin and extras:

- Economy: 1,000, or 1,500 with extra legroom
- Business: 3,000, or 3,500 with lounge access
- First Class: 5,000, or 6,500 with a private suite

## Build

Compile the project with:

```powershell
mvn clean compile
```

Create package output with:

```powershell
mvn clean package
```

Compiled classes are written beneath `target/classes` according to the Maven configuration.

## Persistence and limitations

This project is a UI and domain-model demonstration:

- Data is stored only in memory and resets when the application restarts.
- Payments are simulated and do not contact a payment provider.
- Staff authentication uses one constant demo code.
- Passenger registration does not use passwords.
- No database or external airline API is configured.
- The repository may contain generated `target/` output; source changes should normally be made to the top-level Java files.
