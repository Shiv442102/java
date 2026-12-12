# AMC College - Event Management System (CEMS)

> A modern, colorful, and premium desktop GUI application built exclusively using **Java Swing and AWT**, featuring custom `Graphics2D` rendering, gradient aesthetics, rounded components, in-memory data structures, and role-based student and admin portals.

---

## 1. Technology Compliance & Restrictions

This application strictly follows all project constraints:
- **Programming Language:** 100% Java (JDK 8 / 11 / 17 / 21 / 25 compatible).
- **GUI Framework:** Pure Java Swing (`javax.swing.*`) and AWT (`java.awt.*`).
- **No External Technologies:** Zero HTML, CSS, JavaScript, PHP, Python, or React.
- **No External Database:** Zero MySQL, SQLite, or external DBs. All state, events, registrations, users, and feedbacks are managed in-memory using Java `ArrayList`s and typed object models via `EventManager.java`.
- **Application Type:** Native Desktop GUI Application with custom window icons, responsive layouts, and antialiased typography.

---

## 2. Design System & Color Palette

The user interface adheres strictly to the modern, vibrant color palette:

| Color Role | Hex Code | Visual Sample / Usage |
| :--- | :--- | :--- |
| **Deep Purple** | `#241044` | Sidebar background, primary brand headers, shields, academic category |
| **Violet** | `#7138C8` | Primary button gradients, active nav pills, focus glows, workshop category |
| **Pink** | `#F05BAA` | Button accent gradients, cultural event category badge, action highlights |
| **Turquoise** | `#20B9C8` | Success badges, technical category badge, metric stat cards |
| **Gold** | `#F5B942` | Featured fest banners, college crest accents, star ratings, sports category |
| **Light Lavender** | `#F7F5FC` | Smooth, low-glare application container background |
| **Card Surface** | `#FFFFFF` | Rounded cards with subtle double-drop shadows and borders |

### Key Visual & Architectural Features:
1. **Custom `Graphics2D` Painting:** Antialiased text rendering (`RenderingHints.VALUE_TEXT_ANTIALIAS_ON`), vector icons, and smooth rounded corners.
2. **Pure Vector Icons:** Calendar, clock, map pin, user, ticket, search, trophy, checkmark, trash, edit, star, code, and collegiate crests drawn mathematically via code (no external image assets required).
3. **Responsive Layout Management:** Combination of `BorderLayout`, `CardLayout`, `GridLayout`, and `BoxLayout` with structured empty borders to avoid component overlapping on all window resolutions.
4. **Custom Modern Scrollbars:** Thin, rounded lavender scrollbar thumbs with smooth inertia.
5. **Dynamic Observer Pattern:** `EventManager.DataChangeListener` propagates updates in real-time across all dashboard cards, tables, event lists, and charts immediately upon any creation, update, or cancellation.

---

## 3. Demo Credentials

The login screen includes interactive **1-Click Quick Demo Autofill Chips** for seamless presentation:

| Role | Username | Password | Full Name / Details |
| :--- | :--- | :--- | :--- |
| **Student** | `student` | `student123` | Alex Parker (ID: `STU-2024-001`, CS Dept, 3rd Year) |
| **Student (Alt)** | `sarah` | `student123` | Sarah Connor (ID: `STU-2024-042`, IT Dept, 2nd Year) |
| **Student (Alt)** | `ryan` | `student123` | Ryan Howard (ID: `STU-2024-108`, ECE Dept, 4th Year) |
| **Admin** | `admin` | `admin123` | Campus Event Administrator |

---

## 4. Application Screens & Features

### A. Welcome / Login Screen (`LoginPage.java`)
- **Split Hero Visual:** Left hero banner showcasing the gold-crested college emblem, fest tagline, and campus highlights; right white card housing the authentication forms.
- **Role Switcher:** Segmented controls to toggle between **Student Portal** and **Admin Portal**.
- **Input Validation:** Real-time error banners for missing username, missing password, or invalid credentials.
- **Autofill Chips:** Single click to pre-fill valid student or admin credentials.

### B. Student Dashboard (`StudentDashboard.java`)
- **Personalized Header:** Welcomes the logged-in student by name with department and study year.
- **4 Dynamic KPI Stat Cards:** Available Events, My Active Registrations, Open Seats, and Featured Fests.
- **Hero Featured Event Banner:** Highlighting major college fests with 1-click direct registration.
- **Quick Action Cards:** Instant shortcuts to explore events, register, view tickets, and helpdesk.
- **Upcoming Events Spotlight:** 3 compact spotlight cards displaying countdowns, seats, and quick register buttons.

### C. Events Page (`EventPage.java`)
- **Category Filters:** Filter tabs for **All**, **Technical**, **Cultural**, **Sports**, **Workshops**, and **Academic**.
- **Real-Time Live Search:** Instant search filter across event titles, venues, categories, and coordinators.
- **Rich Event Cards:** Custom-painted gradient poster banners with category icons, date, venue, capacity progress bar, seats remaining indicator, and action buttons.
- **"View Details" Modal:** Comprehensive popup window showing prerequisites, rules, guidelines, prizes, and faculty contact info.
- **"Register Now" Action:** Directly pre-selects the event and navigates to the registration form.

### D. Event Registration Page (`RegistrationPage.java`)
- **Smart Two-Column Form:**
  - **Left Form:** Student Name, Student ID, Department dropdown, Year dropdown, Email, Phone number, and Event selection dropdown. Automatically prefills data for logged-in students.
  - **Right Live Event Preview Card:** Dynamically updates to display the date, time, venue, remaining seats, and coordinator of whatever event is selected in the dropdown.
- **Strict Validation Rules:**
  - Mandatory fields check.
  - Email format regex validation (`user@domain.com`).
  - 10-digit phone number regex validation.
  - Duplicate registration prevention (blocks multiple passes for the same student).
  - Event capacity cap check (prevents overbooking).
- **Digital Pass Modal Confirmation:** On successful registration, generates an official college pass with Pass ID (e.g. `REG-2026-1053`) and ticket graphics.

### E. My Registrations Page (`MyRegistrations.java`)
- Displays all passes booked by the logged-in student.
- Each pass card displays Event Title, Category, Date, Venue, Booking Timestamp, and a **"CONFIRMED"** status badge.
- **"View Pass" Modal:** Pops up a printable digital event ticket.
- **"Cancel Registration" Action:** Displays a confirmation prompt; upon cancellation, immediately updates the student's pass list, restores the available seat count in the event, and recalculates dashboard metrics.
- **Empty State Illustration:** Displays when no passes exist, complete with an **"Explore Events"** shortcut.

### F. Admin Dashboard (`AdminDashboard.java`)
- **Top Metrics Row:** Total Events, Total Registrations, Open Capacity, and Most Popular Category.
- **Tab 1: Event Management:**
  - Searchable table of all college events.
  - **Add Event Dialog:** Form with Title, Category, Date, Time, Venue, Capacity, Coordinator, Description, and "Featured Fest" flag.
  - **Edit Event Dialog:** Modifies existing event details with validation.
  - **Delete Event:** Confirmation dialog with automatic cascade cleanup of related registrations.
- **Tab 2: Student Registrations:**
  - Full participant roster table.
  - Filter registrations by specific event dropdown or search by student name/ID.
  - Admin cancellation action with seat restoration.
  - **"Export Report" Preview:** Generates a formatted college attendance summary with 1-click copy to clipboard.
- **Tab 3: Analytics & Visual Charts:**
  - **Category Bar Chart:** Custom-painted bar chart showing registration volume per event category with proportional scaling and category color themes.
  - **Department Participation:** Breakdown bars showing student engagement by department.

### G. About Us / Contact Page (`AboutPage.java`)
- **Collegiate Showcase:** History, NAAC accreditation, campus facilities, and event vision.
- **Helpline Directory:** Campus address, contact phones, email, and operating hours.
- **Technical Architecture Summary:** Explaining the pure Java Swing & AWT implementation.
- **Interactive Feedback Form:** Name, Email, Category (Suggestion, Request, Bug, Inquiry), interactive **1 to 5 Star Rating Selector**, and message input with confirmation dialog.

---

## 5. Project Class Structure

```
├── CEMS.java                # Complete merged application source and entry point
├── compile.bat              # Windows batch script to compile all .java files
├── run.bat                  # Windows batch script to launch the application
├── compile_and_run.bat      # 1-click batch script to compile and launch
└── README.md                # Project documentation
```

---

## 6. How to Compile and Run

### Method 1: Using the Included Batch Scripts (Easiest on Windows)
Simply double-click:
- **`compile_and_run.bat`**: Compiles all `.java` files and immediately launches the desktop application.
- Or double-click **`run.bat`** if the classes are already compiled.

*(Note: The batch scripts automatically search for `javac`/`java` in both your system `PATH` and common JDK directories like `C:\Program Files\Java` or JetBrains JBR).*

---

### Method 2: From PowerShell or Command Prompt

1. Open PowerShell or Command Prompt in this project folder:
   ```cmd
   cd "c:\Users\Asus\OneDrive\Documents\java asssignment"
   ```

2. Compile all Java source files:
   ```cmd
   javac -encoding UTF-8 *.java
   ```

3. Run the application:
   ```cmd
   java CEMS
   ```

---

### Method 3: In Any Java IDE (IntelliJ IDEA, Eclipse, NetBeans, VS Code)
1. Open this folder as a Java Project.
2. Ensure Project SDK is set to JDK 8 or higher.
3. Open `CEMS.java` and click **Run** (or press `Shift + F10` / `Ctrl + F5`).

---

## 7. Verification Checklist

- [x] Java as the only programming language.
- [x] Java Swing and AWT for graphical user interface.
- [x] No HTML, CSS, JavaScript, PHP, Python, or React.
- [x] No MySQL or external database.
- [x] Temporary storage using Java `ArrayList`s and objects.
- [x] Runs as a desktop GUI application.
- [x] Color palette applied: Deep Purple `#241044`, Violet `#7138C8`, Pink `#F05BAA`, Turquoise `#20B9C8`, Gold `#F5B942`, White and Light Lavender.
- [x] Modern gradient backgrounds, rounded buttons, and cards.
- [x] Attractive typography and custom vector icons.
- [x] All 7 screens fully implemented and functional.
- [x] Every button has an active listener and performs its intended action.
- [x] Dynamic dashboard metrics update immediately on changes.
- [x] Sample credentials provided and working.
