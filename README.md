# PrepNova — University Mobile Application Development (MAD) Semester Project

PrepNova is a university academic learning workspace designed and implemented for the **CS02310 Mobile Application Development** semester project. Built entirely with **Java** and **native Android XML layouts**, the application strictly follows semester lab requirements (Lab 1 through Lab 12).

---

## Lab 1 to Lab 12 Coverage Audit

| Lab Number | Requirement / Concept | Implemented Component / File Name | Status |
| :--- | :--- | :--- | :---: |
| **Lab 1 & 2** | Basic Java OOP, Constructors, Getters/Setters, Collections (`ArrayList`, `HashMap`), Exception Handling | `StudyTask.java`, `TaskAdapter.java` | **EXISTING & VERIFIED** |
| **Lab 3** | XML Layouts (`LinearLayout`, `ScrollView`), `TextView`, `EditText`, `Button`, `findViewById`, Click Listeners, `Toast` | `activity_login.xml`, `activity_register.xml`, `MainActivity.java` | **EXISTING & VERIFIED** |
| **Lab 4** | `ImageView`, Local Images, Online Image Loading using **Glide**, `Intent` Navigation, Lifecycle Callbacks, Wave Background | `HomeFragment.java`, `bg_wave.xml` | **EXISTING & VERIFIED** |
| **Lab 5** | Animated Splash Screen, Custom Launcher Icon, Signup/Login Validation, `Intent` Data Passing (`putExtra` / `getStringExtra`) | `SplashActivity.java`, `activity_splash.xml`, `splash_fade_in.xml` | **NEWLY IMPLEMENTED** |
| **Lab 6** | `BottomNavigationView` with Vector Icons and at least 3 Fragments loaded using `FragmentManager` | `StudentDashboardActivity.java`, `bottom_nav_menu.xml`, `HomeFragment.java`, `PlannerFragment.java`, `SettingsFragment.java` | **NEWLY IMPLEMENTED** |
| **Lab 7** | `RecyclerView`, `Adapter`, `ViewHolder`, `CardView`, Item Click Listeners, `ScrollView` | `item_task.xml`, `TaskAdapter.java`, `StudyPlannerActivity.java` | **EXISTING & VERIFIED** |
| **Lab 8** | `SharedPreferences` for User Preference & `Intent` Data Passing | `SettingsActivity.java`, `StudyPlannerActivity.java` | **EXISTING & VERIFIED** |
| **Lab 9** | Firebase Realtime Database for Student Feedback Feature | `FeedbackDialog.java`, `SettingsActivity.java` | **NEWLY IMPLEMENTED** |
| **Lab 10** | Firestore Data Saving, Reading, and Live Updates using `addSnapshotListener()` | `StudyPlannerActivity.java`, `StudyTask.java` | **EXISTING & VERIFIED** |
| **Lab 11** | Firebase Authentication (State Checking, Registration, Login, Logout) & Firestore User Profiles | `MainActivity.java`, `RegisterActivity.java`, `SettingsActivity.java`, `Database.java` | **EXISTING & VERIFIED** |
| **Lab 12** | Complete Firestore CRUD (Create, Read, Update, Delete), Search/Filter, Delete Confirmation (`AlertDialog`) | `StudyPlannerActivity.java`, `TaskAdapter.java`, `item_task.xml` | **EXISTING & VERIFIED** |

---

## Architecture & Modules
- **Java & Native XML Only**: Clean, beginner-friendly architecture suitable for university vivas.
- **Six Modules**:
  1. Student Dashboard & Fragment Navigation
  2. Resume Builder (Form & Preview)
  3. Study Planner (Full CRUD + RecyclerView + Firestore Real-Time)
  4. Flashcards (Q&A Card Flipping)
  5. Interview Preparation (Category Questions & Guidance)
  6. Note Summarizer & Document Scanner (Notes Storage & Image Preview)
- **Settings & Admin Dashboard**: User preferences via `SharedPreferences`, feedback via Realtime DB, and role-verified admin management.
