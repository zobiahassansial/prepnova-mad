# PrepNova — Academic Learning & Student Productivity Workspace

PrepNova is a comprehensive Android application designed to help university students organize their academic life, manage study schedules, build professional resumes, prepare for technical interviews, and collaborate efficiently—all in one secure mobile workspace.

---

## Project Overview

University students often juggle multiple courses, assignments, study plans, and career preparation materials across fragmented platforms. PrepNova solves this by providing a unified, lightweight, and responsive mobile application built natively for Android. It streamlines student productivity with real-time cloud synchronization, intuitive task management, and essential academic tools.

**Target Users:** University students, academic institutions, and student career advisors.

---

## Key Features

- **Secure Authentication:** Email and password registration and login backed by Firebase Authentication with automatic session persistence and role-based redirects.
- **Interactive Dashboard:** Fragment-based bottom navigation loading personalized student statistics, quick module access, and user profiles.
- **Study Planner (Full CRUD):** Complete task management allowing students to create, read, update, and delete study tasks with real-time Firestore synchronization (`addSnapshotListener`), search filtering, and confirmation alerts.
- **Resume Builder:** Form-based resume creator with tone selection, cover letter support, live document preview, and native A4 PDF export.
- **Flashcards:** Predefined Q&A flashcards and study decks with card-flipping mechanics.
- **Interview Preparation:** Categorized practice questions (Behavioral, Technical, Product, General) with suggested answer guidance.
- **Note Summarizer & Document Scanner:** Note-taking storage, file text extraction, image document previews, and document management.
- **Student Feedback:** In-app feedback rating system connected to Firebase Realtime Database.
- **Settings & Preferences:** Profile updating, secure password management, dark mode preference persistence via `SharedPreferences`, and Firebase sign-out.
- **Admin Dashboard:** Secure administrator role verification (`role == "admin"`), user statistics overview, and account management tools.

---

## Technology Stack

- **Language:** Java (JDK 11+)
- **UI & Layouts:** Native Android XML, Material Design 3 components, ConstraintLayout, RecyclerView, CardView, BottomNavigationView, FragmentManager
- **Database & Cloud:** Firebase Authentication, Cloud Firestore (Real-time synchronization), Firebase Realtime Database
- **Image Loading:** Glide (for online avatar and image loading)
- **Document Processing:** Android `PdfDocument` (Native PDF Export)
- **IDE & Tooling:** Android Studio, Gradle Build System

---

## Application Screens

1. **Splash Screen:** Animated launching screen featuring the PrepNova branding and custom launcher icon.
2. **Login / Register:** Secure credential entry, validation, and account creation.
3. **Student Dashboard:** Bottom navigation shell hosting Home, Planner, and Settings fragments with direct access to all study modules.
4. **Study Planner:** Real-time Firestore task list with search filtering, add/edit dialogs, and detail views.
5. **Resume Builder:** Professional form inputs and live structured document preview.
6. **Flashcards:** Interactive Q&A study cards.
7. **Interview Prep:** Question categories and evaluation guidance.
8. **Note Summarizer & Doc Scanner:** Text notes storage and document image preview.
9. **Settings:** User preferences, profile edits, password change, and feedback submission.
10. **Admin Dashboard:** Administrative user statistics and account oversight.

---

## Database Architecture (Firebase)

PrepNova utilizes a structured Firebase backend:
- **`users/{uid}`:** Stores student and administrator profile details, roles (`student` / `admin`), plans, and streak data.
- **`study_tasks/{taskId}`:** Stores user-specific tasks (`taskId`, `userId`, `title`, `subject`, `description`, `date`, `status`) with real-time Firestore listeners.
- **`resumes/{uid}`:** Stores user resume details and job targets.
- **`flashcards/{deckId}`:** Stores flashcard deck titles and metadata.
- **`summaries/{summaryId}`:** Stores saved student notes and summaries.
- **`student_feedback/{feedbackId}`:** Firebase Realtime Database node storing student satisfaction ratings and feedback comments.

---

## Installation and Setup

1. **Clone the Repository:**
   ```bash
   git clone https://github.com/zobiahassansial/prepnova-mad.git
   ```
2. **Open in Android Studio:**
   - Open Android Studio and select **Open an Existing Project**, choosing the cloned `PREPNOVAMAD` directory.
3. **Configure Firebase:**
   - Ensure your valid `google-services.json` file is placed in the `app/` root directory.
4. **Build and Run:**
   - Sync project with Gradle files.
   - Run the application on an Android Emulator or physical device (API 24+).

---

## Team Members

- **Zobia Hassan** (SAP ID: [Insert SAP ID])
- **[Team Member 2 Name]** (SAP ID: [Insert SAP ID])

---

## Future Enhancements

- Offline-first Room Database caching for uninterrupted study planning without active internet connectivity.
- Cloud storage integration for direct PDF and document attachments.
- Advanced analytics dashboard tracking weekly study hours and task completion trends.
- Integration of local or cloud-hosted AI inference models for automated study summarization and interview copilot assistance.