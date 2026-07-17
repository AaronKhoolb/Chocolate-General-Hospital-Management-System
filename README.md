<p align="center">
  <img src="src/assets/images/logo/logo(300x290).png" width="100" alt="Chocolate General Hospital Logo" />
</p>

<h1 align="center">Chocolate General Hospital Management System</h1>

<p align="center">
  A Java desktop application built for managing hospital operations across multiple user roles.<br/>
  Developed as a group diploma project applying Object-Oriented Programming principles. 
</p>

---

## Overview

The system simulates a real-world hospital management workflow — from public-facing guest pages to role-specific dashboards for admins, doctors, and patients. All data is persisted using plain `.txt` files (no database required).

---

## Screenshots

### Guest — Public Interface

| Homepage | Login |
|:---:|:---:|
| ![Homepage](screenshots/guest-homepage.png) | ![Login](screenshots/guest-login.png) |

| Services | Visitor Info |
|:---:|:---:|
| ![Services](screenshots/guest-services.png) | ![Visitor Info](screenshots/guest-visitor-info.png) |

| Healthcare Programs | About Us |
|:---:|:---:|
| ![Programs](screenshots/guest-programs.png) | ![About Us](screenshots/guest-about-us.png) |

---

### Admin

**Assistance**

| Prescription List | Prescription Detail |
|:---:|:---:|
| ![Assistance](screenshots/admin-assistance.png) | ![Prescription Detail](screenshots/admin-prescription-detail.png) |

**Inventory**

| Inventory List | Manage Item |
|:---:|:---:|
| ![Inventory](screenshots/admin-inventory.png) | ![Manage Item](screenshots/admin-inventory-manage.png) |

| Stock Report | |
|:---:|:---:|
| ![Stock Report](screenshots/admin-stock-report.png) | |

**User Management**

| Doctor List | Manage Doctor |
|:---:|:---:|
| ![User Management](screenshots/admin-user-management.png) | ![Manage Doctor](screenshots/admin-manage-doctor.png) |

**Healthcare Programs**

| Participants | Settings |
|:---:|:---:|
| ![Participants](screenshots/admin-healthcare-programs.png) | ![Settings](screenshots/admin-healthcare-programs-settings.png) |

**Hospital Info**

| General | Services |
|:---:|:---:|
| ![General](screenshots/admin-hospital-info.png) | ![Services](screenshots/admin-hospital-info-services.png) |

| Visitor Info | Awards |
|:---:|:---:|
| ![Visitor Info](screenshots/admin-hospital-info-visitor.png) | ![Awards](screenshots/admin-hospital-info-awards.png) |

| Reviews | |
|:---:|:---:|
| ![Reviews](screenshots/admin-hospital-info-reviews.png) | |

---

## Features

### Guest (Public)
- Browse hospital homepage, services, and doctors
- View visitor information (visiting hours, guidelines, safety measures)
- Explore healthcare programs and register for them
- View hospital awards and about us page

### Admin
- **Dashboard** — live stats: pending prescriptions, inventory alerts, user counts, activity log
- **Assistance** — view, dispense, and manage patient prescriptions
- **Inventory** — full CRUD for medicines, devices, and equipment; stock level alerts; expiry tracking; generate stock reports
- **User Management** — register, view, edit, and deactivate doctors and patients
- **Healthcare Programs** — manage programs, view and manage participant registrations
- **Hospital Info** — edit general info, services, amenities, awards, safety measures, guidelines, FAQs, and visitor reviews
- **My Profile** — view and update personal details, change profile picture

### Doctor
- **Dashboard** — appointment overview and patient summary
- **Patient Records** — view assigned patients, manage appointments
- **Medical Reports** — create and view medical reports per patient
- **Medication** — issue and track prescriptions
- **My Profile** — update profile and credentials

### Patient
- **Dashboard** — upcoming appointments and health summary
- **My Appointments** — view and manage appointment schedule
- **Billing** — view billing records and payment status
- **View Report** — access personal medical reports issued by doctors

### Superuser
- **Dashboard** — system-wide overview
- **Admin Management** — register, view, edit, and remove admin accounts

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java (JDK 8+) |
| UI Framework | Java Swing |
| Look & Feel | [FlatLaf 3.6](https://www.formdev.com/flatlaf/) — FlatMacLightLaf |
| Charts | [JFreeChart 1.0.19](https://www.jfree.org/jfreechart/) |
| Date Picker | [JCalendar 1.4](https://toedter.com/jcalendar/) |
| Data Storage | Plain `.txt` files (CSV-style, `~` delimiter) |
| IDE | Apache NetBeans |
| Build | Apache Ant (`build.xml`) |

---

## Getting Started

### Prerequisites
- Java JDK 8 or higher
- Apache NetBeans (recommended) **or** any IDE with Ant support

### Run via NetBeans
1. Clone or download this repository
2. Open NetBeans → **File → Open Project** → select the `OOP_Combined` folder
3. Click **Run Project** (F6)

### Run via Command Line
```bash
# From the project root, build first
ant jar

# Then run from the dist/ folder
cd dist
java -jar oop-group8.jar
```

> The app must be run from the `dist/` folder so relative paths to `src/assets/` resolve correctly.

---

## Default Credentials

| Role | Username | Password |
|---|---|---|
| Superuser | `superuser` | `superuser123` |
| Admin | `aaron` | `aaron123` |
| Doctor | `doctor` | `doctor123` |
| Patient | `patient` | `patient123` |

---

## Project Structure

```
OOP_Combined/
├── src/
│   ├── MainLauncher.java          # Entry point
│   ├── assets/
│   │   ├── data/                  # All .txt data files
│   │   └── images/                # All image assets
│   ├── backend/
│   │   ├── models/                # Business logic & data managers
│   │   └── utility/               # FileHelper, IconHelper, DateTime
│   └── frontend/
│       ├── guest/                 # Public-facing frames
│       ├── login/                 # Login & forgot password
│       ├── admin/                 # Admin dashboard & forms
│       ├── doctor/                # Doctor dashboard & forms
│       ├── patient/               # Patient dashboard & forms
│       └── superuser/             # Superuser dashboard & forms
├── lib/                           # External JAR dependencies
├── screenshots/                   # README screenshots
├── nbproject/                     # NetBeans project configuration
├── build.xml                      # Ant build script
└── manifest.mf
```

---

## Contributors

<a href="https://github.com/AaronKhoolb/Chocolate-General-Hospital-Management-System/graphs/contributors">
  <img src="https://contrib.rocks/image?repo=AaronKhoolb/Chocolate-General-Hospital-Management-System&v=1" alt="Contributors" />
</a>
