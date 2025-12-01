\# MAD204 – Assignment 2  

\### Multi-Activity Android Application  

Student: Nithin Amin  

Student ID: A00194332  

Course: MAD204 – Java Development for Mobile Apps  

Semester: Fall 2025  



---



\## 📌 Project Overview



This Android application demonstrates the implementation of a multi-activity, data-persistent, user-interactive mobile app using Kotlin and Android Studio  

It includes form validation, navigation, RecyclerView usage, SharedPreferences persistence, and settings management with switches and checkboxes



The app follows all requirements defined in Assignment 2:



\- Multiple screens (Login, Registration, Dashboard, Profile, Countries List, Settings)

\- Activity lifecycle logging (Dashboard + Profile)

\- SharedPreferences for login, profile, and settings

\- RecyclerView with interactions (click, long press delete, swipe to delete, undo)

\- Custom UI using styles, colors, ConstraintLayout

\- Professional GitHub workflow with commits \& PRs



---



\## 🧭 Features \& Screens



\### 1 Login Screen (MainActivity)

✔ Email + Password validation  

✔ Email must contain “@”  

✔ Password must be at least 4 characters  

✔ Successful login → store email in SharedPreferences  

✔ Auto-login if user already logged in  

✔ Button to open RegistrationActivity  



---



\### 2 Registration Screen

✔ Input fields: Name, Email, Age, Program  

✔ Validation on all fields  

✔ Age must be > 0  

✔ Saves user data into SharedPreferences  

✔ Returns to Login screen  



---



\### 3 Dashboard Screen

✔ Displays: `Welcome, \[Name or Email]`  

✔ Buttons to navigate to:

\- Profile

\- Countries List

\- Settings  

✔ Logout button (clears SharedPreferences)  

✔ Full lifecycle logging in Logcat  

(onCreate, onStart, onResume, onPause, onStop, onDestroy)



---



\### 4 Profile Screen

✔ Shows stored user data: Name, Email, Age, Program  

✔ Allows editing profile  

✔ Saves updates back to SharedPreferences  

✔ Fully editable \& persistent



---



\### 5 Countries List Screen (RecyclerView)

✔ Displays list of 10 countries with flag images  

✔ Click → shows Toast (`You selected `)  

✔ Long press → delete + Snackbar Undo  

✔ Swipe left/right → delete  

✔ Sort button (A–Z)  

✔ Shows “No items available” when list is empty  



---



\### 6 Settings Screen

✔ Dark Mode toggle switch  

✔ Notifications checkbox  

✔ Saves preferences using SharedPreferences  

✔ Settings persist after app restart  

✔ Automatically applies dark mode theme  



---







