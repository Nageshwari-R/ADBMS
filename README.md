# Blood Donor and Donation Camp Management System

BDDCMS is a Java Swing desktop application for managing blood donors, donation camps, blood donations, allocations, and allocation transactions. It was created as an MCA Advanced Database Management System practical project and uses MySQL 8 with JDBC.

## What the project does

The application provides a small operations dashboard for a blood donation organization:

- Register and maintain donor information.
- Record donation camps and the donations collected at those camps.
- Track how donated units are allocated to recipients.
- Record transactions associated with allocations, such as issuing blood units.
- Run summary reports by blood group, camp, and allocation.
- Display the number of camps held by month and year in a simple bar chart.

The database contains five main entities: `DONOR`, `DONATION_CAMP`, `DONATION`, `ALLOCATION`, and `DONATION_TRANSACTION`.

## Technology stack

- Java 17
- Java Swing for the desktop user interface
- Maven for project build and dependency management
- MySQL 8.0 or later
- MySQL Connector/J 8.4.0 for JDBC connectivity

## Application flow

1. `com.bddcms.Main` starts Swing on the Event Dispatch Thread.
2. `LoginFrame` displays the login window.
3. A successful login opens `DashboardFrame`.
4. The dashboard creates six tabs: Donors, Camps, Donations, Allocations, Transactions, and Reports.
5. Each tab uses a DAO to read or write data through `DBConnection`.
6. SQL constraints and foreign keys protect the relationships in MySQL.

The login is currently an application-level demonstration login, not a database-backed authentication system:

| Username | Password |
| --- | --- |
| `admin` | `admin` |

## Project structure

```text
.
├── database/
│   └── database.sql                 # Schema, constraints, view, routines, and sample data
├── src/main/java/com/bddcms/
│   ├── Main.java                    # Packaged application entry point
│   ├── dao/                         # JDBC data-access classes
│   ├── model/                       # Immutable record types for database entities
│   ├── ui/                          # Swing frames, panels, theme, and chart
│   └── util/                        # Connection, validation, and date helpers
├── pom.xml                          # Maven configuration and MySQL dependency
├── Main.java                        # Compatibility entry point delegating to com.bddcms.Main
├── TestDB.java                      # Standalone database connectivity check
└── README.md
```

## Architecture

The code follows a simple layered structure:

### UI layer: `com.bddcms.ui`

- `LoginFrame` validates the demonstration credentials and opens the dashboard.
- `DashboardFrame` provides the main window, tab navigation, logout, and exit actions.
- `DonorPanel` is the most complete CRUD screen. It supports add, update, delete, search by name or blood group, row selection, and refresh.
- `DonationCampPanel`, `DonationPanel`, `AllocationPanel`, and `DonationTransactionPanel` use the reusable `EntityPanel` form/table pattern to save and refresh records.
- `ReportsPanel` executes aggregate queries and displays tabular results plus a camp-by-month chart.
- `UITheme` and `BloodBackdrop` provide the shared visual styling.

### Model layer: `com.bddcms.model`

The model classes are Java records. They hold immutable values passed between the UI and DAO layers:

- `Donor`
- `DonationCamp`
- `Donation`
- `Allocation`
- `DonationTransaction`

### DAO layer: `com.bddcms.dao`

DAO classes keep SQL operations separate from Swing code. They use `PreparedStatement` and try-with-resources so connections, statements, and result sets are closed correctly.

- `DonorDAO`: search, list, insert, update, and delete donors.
- `DonationCampDAO`: list, insert, update, and delete camps.
- `DonationDAO`: list joined donation data and insert donations.
- `AllocationDAO`: list and insert allocations; it also contains a transactional method that checks available units before inserting an allocation and its transaction together.
- `DonationTransactionDAO`: list and insert transactions.

`DBConnection` is the shared JDBC connection factory. `ValidationUtil` validates donor input, numbers, blood groups, names, email addresses, phone numbers, and dates. `DateUtil` exposes the ISO `YYYY-MM-DD` date format.

## Database design

The schema is created by `database/database.sql`.

| Table | Purpose | Important relationships |
| --- | --- | --- |
| `DONOR` | Donor identity, contact details, blood group, and eligibility | Parent of `DONATION` |
| `DONATION_CAMP` | Camp name, date, location, and organizer | Parent of `DONATION` |
| `DONATION` | Units donated and screening result | References a donor and camp; parent of `ALLOCATION` |
| `ALLOCATION` | Units assigned to a recipient and allocation status | References `DONATION`; parent of `DONATION_TRANSACTION` |
| `DONATION_TRANSACTION` | Operational movement or issue of allocated units | References `ALLOCATION` |

The schema also includes:

- Primary keys on every table.
- Foreign keys between the five entities.
- A unique constraint on donor email.
- `NOT NULL` and `CHECK` constraints for valid blood groups, statuses, and positive unit quantities.
- Indexes on foreign-key columns.
- `Donation_Allocation_Summary`, a view joining donations, donors, camps, allocations, and transactions.
- `GetDonorDonationCount`, a function that counts donations for one donor.
- `AllocateDonation`, a procedure that uses a transaction and row locking to prevent allocating more units than were donated.
- Sample rows for two donors, two camps, two donations, two allocations, and two transactions.

## Setup

### Prerequisites

Install:

1. JDK 17 or later.
2. Maven 3.9 or later.
3. MySQL Server 8.0 or later and a client such as MySQL Workbench.

### Create the database

From MySQL Workbench or the MySQL client, run the complete file:

```text
database/database.sql
```

The script creates or resets the `BDDCMS_DB` database objects and inserts demonstration data. Because it drops and recreates the tables, do not run it against data that must be preserved.

### Configure the JDBC connection

Open `src/main/java/com/bddcms/util/DBConnection.java` and set these constants to match the local MySQL account:

```java
private static final String URL = "jdbc:mysql://localhost:3306/BDDCMS_DB";
private static final String USER = "root";
private static final String PASSWORD = "root";
```

The default project configuration expects MySQL on `localhost:3306`, database `BDDCMS_DB`, user `root`, and password `root`. Change the username and password before running if your MySQL installation uses different credentials.

### Build and run

Run these commands from the project directory:

```bash
mvn clean compile
mvn exec:java
```

Alternatively, run `com.bddcms.Main` from VS Code after Maven has downloaded the MySQL Connector/J dependency.

Do not run `java com.bddcms.Main` directly from the project root after compiling. Java then searches the current directory for `com/bddcms/Main.class`, but Maven places compiled classes under `target/classes`. If a direct Java command is required on Windows, include the compiled output directory and dependencies in the classpath; `mvn exec:java` or the included VS Code launch configuration is the recommended option.

If the class still cannot be found, rebuild from the project root:

```bash
mvn clean compile
mvn exec:java
```

### Test the connection only

After updating the credentials, compile the project and run `TestDB` from the IDE. It opens a JDBC connection and prints the connection URL when successful. The class is a small diagnostic helper and is not the main application entry point.

## Using the application

Use the tabs in this order for a clean demonstration:

1. **Donors:** enter a positive donor ID, name, phone, optional email, blood group, and eligibility status. Use the search field to filter by name or blood group. Selecting a row fills the form for update or delete.
2. **Camps:** add a camp ID, name, date in `YYYY-MM-DD` format, location, and organizer.
3. **Donations:** add a donation using an existing donor ID and camp ID. Units must be greater than zero, and screening must be `Passed`, `Pending`, or `Rejected`.
4. **Allocations:** add an allocation using an existing donation ID. Units must be greater than zero and the status must satisfy the database constraint.
5. **Transactions:** add a transaction using an existing allocation ID, date, type, units, and optional remarks.
6. **Reports:** choose a report button to load aggregate data into the table. The camp chart groups camps by calendar month and year.

The database foreign keys mean that parent records must exist before child records are created. For example, a donation requires both a donor and a camp, and an allocation requires a donation.

## Verifying data

After saving a record, press **Refresh data** on the relevant screen. You can also verify persistence directly in MySQL:

```sql
USE BDDCMS_DB;
SELECT * FROM DONOR;
SELECT * FROM DONATION_CAMP;
SELECT * FROM DONATION;
SELECT * FROM ALLOCATION;
SELECT * FROM DONATION_TRANSACTION;
SELECT * FROM Donation_Allocation_Summary;
```

The application shows a friendly database-error dialog while technical error messages are written to the console. Common causes are duplicate IDs, invalid values, missing parent records, and incorrect MySQL credentials.

## Important implementation notes

- The current login credentials are hard-coded for demonstration and should not be treated as production authentication.
- The database script includes `AllocateDonation`, while the UI panels currently expose direct record-entry forms. The `AllocationDAO.allocateAndRecord` method provides Java-side transactional allocation plus transaction insertion for code that calls it.
- The database script is destructive because it drops existing tables before recreating them.
- The application uses manually entered numeric IDs; there is no auto-increment configuration.
- Maven is required because the MySQL Connector/J driver is declared in `pom.xml`.
DONATION_TRANSACTION
          ↓
      ALLOCATION
          ↓
       DONATION
          ↓
         DONOR
