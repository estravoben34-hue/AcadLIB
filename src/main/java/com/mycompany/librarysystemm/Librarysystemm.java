/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.librarysystemm;

import java.util.*;
import java.time.*;
import java.time.format.*;
import java.util.Locale;

public class Librarysystemm {
static final Scanner scanner = new Scanner(System.in);
static final ArrayList<User> users = new ArrayList<>();
static final ArrayList<Book> books = new ArrayList<>();
static final ArrayList<Reservation> reservations = new ArrayList<>();
static final ArrayList<Bookmark> bookmarks = new ArrayList<>();
static final ArrayList<Message> messages = new ArrayList<>();
static final ArrayList<Notification> notifications = new ArrayList<>();
static final String[] libraryCards = {
"LIB-2026-00000-MN-0", "LIB-2026-11111-MN-0", "LIB-2026-22222-MN-0"
};
static User currentUser;
static int nextBookId = 1, nextMessageId = 1, nextNotificationId = 1;
static int totalTransactions = 12;
public static void main(String[] args) {
initializeUsers();
initializeBooks();
firstMenu();
System.out.println("Thank you for using AcadLib!");
scanner.close();
}
// DATA MODELS
static class User {
String category, name, idNumber, programYear, email, password;
int age;
User(String category, String name, String idNumber, int age,
String programYear, String email, String password) {
this.category = category; this.name = name; this.idNumber = idNumber;
this.age = age; this.programYear = programYear;
this.email = email; this.password = password;
}
}
//CHOICES
static class Book {
int id;
String title, category, type, author;
boolean available;
Book(int id, String title, String category, String type, String author) {
this.id = id; this.title = title; this.category = category;
this.type = type; this.author = author; this.available = true;
}
}
static class Reservation {
Book book; User borrower;
String date, time, status = "Pending";
Reservation(Book book, User borrower, String date, String time) {
this.book = book; this.borrower = borrower;
this.date = date; this.time = time;
}
}
static class Bookmark {
Book book; User owner;
Bookmark(Book book, User owner) { this.book = book; this.owner = owner; }
}
static class Message {
User sender, receiver;
String content, dateTime;
boolean read;
Message(User sender, User receiver, String content) {
this.sender = sender; this.receiver = receiver; this.content = content;
this.dateTime = LocalDateTime.now().format(
DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm a"));
}
}
static class Notification {
User recipient;
String content, dateTime;
boolean read;
Notification(User recipient, String content) {
this.recipient = recipient; this.content = content;
this.dateTime = LocalDateTime.now().format(
DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm a"));
}
}
// INITIALIZED ACCOUNTS AND BOOKS
static void initializeUsers() {
users.add(new User("student", "Mariaane Maglalang", "2026-00000-MN-0",
19, "BS Information Technology - 1", "mariaane@gmail.com", "12345"));
users.add(new User("student", "Micaela Amit", "2026-11111-MN-0",
19, "BS Information Technology - 1", "micaela@gmail.com", "67890"));
users.add(new User("admin", "Natalia Superal", "2026-22222-MN-0",
19, "BS Information Technology - 1", "natalia@gmail.com", "54321"));
users.add(new User("admin", "Library Administrator", "ADMIN-001",
25, "Library Administration", "admin@pup.edu.ph", "admin123"));
}
static void initializeBooks() {
addBook("Database Management Systems", "Books", "Computer Science", "RaghuRamakrishnan");
addBook("Introduction to Java Programming", "Books", "Programming", "Y. Daniel Liang");
addBook("Computer Networks", "Books", "Networking", "Andrew S. Tanenbaum");
addBook("Research Methods in Information Technology", "Research", "Research Methodology", "John W. Creswell");
addBook("Fundamentals of Academic Research", "Research", "Academic Research",
"Wayne C. Booth");
addBook("Research Design", "Research", "Research Methodology", "John W. Creswell");
addBook("Web Development Fundamentals", "Capstone", "Web Development", "John Smith");
addBook("Software Engineering Project", "Capstone", "Software Engineering", "Ian Sommerville");
addBook("System Analysis and Design", "Capstone", "System Development", "Kenneth E. Kendall");
}
static void addBook(String title, String category, String type, String author) {
books.add(new Book(nextBookId++, title, category, type, author));
}
// LOGIN, REGISTRATION, AND MAIN MENUS
static void firstMenu() {
while (true) {
System.out.println("\n========== ACADLIB LIBRARY SYSTEM ==========");
System.out.println("1. Sign In\n2. Register as Student\n0. Exit");
int choice = number("Enter your choice: ");
if (choice == 0) return;
if (choice == 1 && login()) mainMenu();
else if (choice == 2) register();
else if (choice != 1) System.out.println("Invalid choice.");
}
}
static boolean login() {
for (int attempts = 3; attempts > 0; attempts--) {
System.out.println("\n--------------- SIGN IN ---------------");
String email = input("Email: ");
String password = input("Password: ");
String type = input("Account Type (student/admin): ").toLowerCase();
for (User u : users) {
if (u.email.equalsIgnoreCase(email) && u.password.equals(password)
&& u.category.equalsIgnoreCase(type)) {
currentUser = u;
System.out.println("Login successful. Welcome, " + u.name + "!");
return true;
}
}
System.out.println("Incorrect email, password, or account type. Attempts left: " +
(attempts - 1));
}
System.out.println("Access denied.");
return false;
}
static void register() {
System.out.println("\n--------------- STUDENT REGISTRATION ---------------");
String name = required("Name: ");
String id = required("ID Number: ");
while (idExists(id)) { System.out.println("ID already registered."); id = required("ID Number:"); }
int age = number("Age: ");
while (age < 1 || age > 100) { System.out.println("Enter a valid age."); age = number("Age:"); }
String program = required("Program and year: ");
String email = required("Email: ");
while (emailExists(email) || !email.contains("@")) {
System.out.println("Email is invalid or already registered."); email = required("Email: ");
}
String password = required("Password: ");
users.add(new User("student", name, id, age, program, email, password));
System.out.println("Registration successful. You may now sign in.");
}
static boolean emailExists(String email) {
for (User u : users) if (u.email.equalsIgnoreCase(email)) return true;
return false;
}
static boolean idExists(String id) {
for (User u : users) if (u.idNumber.equalsIgnoreCase(id)) return true;
return false;
}
//MENUS
static void mainMenu() {
if (currentUser.category.equals("admin")) adminMenu(); else studentMenu();
}
static void adminMenu() {
while (currentUser != null) {
menuHeader();
System.out.println("1. Manage Reservations\n2. Manage Contents\n3. Messages\n4.Notifications");
System.out.println("5. Account Details\n6. Add Admin Account\n7. Log Out");
switch (number("Enter your choice: ")) {
case 1: manageReservations(); break;
case 2: manageCategories(); break;
case 3: messagesMenu(); break;
case 4: notificationsMenu(); break;
case 5: accountDetails(); break;
case 6: addAdminAccount(); break;
case 7: logout(); break;
default: System.out.println("Invalid choice.");
}
}
}
static void studentMenu() {
while (currentUser != null) {
menuHeader();
System.out.println("1. Library Guidelines\n2. Repository\n3. Transactions");
System.out.println("4. Bookmarks\n5. Virtual Library Card\n6. Messages");
System.out.println("7. Notifications\n8. Account Details\n9. Log Out");
switch (number("Enter your choice: ")) {
case 1: libraryGuidelines(); break;
case 2: categories(); break;
case 3: transactions(); break;
case 4: showBookmarks(); break;
case 5: showLibraryCard(); break;
case 6: messagesMenu(); break;
case 7: notificationsMenu(); break;
case 8: accountDetails(); break;
case 9: logout(); break;
default: System.out.println("Invalid choice.");
}
}
}
static void menuHeader() {
System.out.println("\n========== ACADLIB - " + currentUser.category.toUpperCase() + "==========");
System.out.println("Welcome, " + currentUser.name);
System.out.println("Unread messages: " + unreadMessages()
+ " | Unread notifications: " + unreadNotifications());
System.out.println("------------------------------------------");
}
static void logout() { System.out.println("Logging out..."); currentUser = null; }
// ACCOUNT DETAILS AND ADD ADMIN
static void accountDetails() {
System.out.println("\n--------------- MY ACCOUNT ---------------");
System.out.println("Name: " + currentUser.name + "\nType: " + currentUser.category);
System.out.println("ID: " + currentUser.idNumber + "\nAge: " + currentUser.age);
System.out.println("Program/Year: " + currentUser.programYear + "\nEmail: " +
currentUser.email);
if (yesNo("Update editable account details? (Y/N): ")) {
currentUser.name = required("New name: ");
currentUser.age = number("New age: ");
currentUser.programYear = required("New program/year: ");
String email = required("New email: ");
while ((!email.equalsIgnoreCase(currentUser.email) && emailExists(email)) || !
email.contains("@")) {
System.out.println("Invalid or duplicate email."); email = required("New email: ");
}
currentUser.email = email;
if (yesNo("Change password? (Y/N): ")) currentUser.password = required("New Password: ");
System.out.println("Account updated.");
}
}
static void addAdminAccount() {
String name = required("Admin name: ");
String id = required("Admin ID: ");
while (idExists(id)) { System.out.println("ID already exists."); id = required("Admin ID: "); }
int age = number("Age: ");
String email = required("Email: ");
while (emailExists(email) || !email.contains("@")) {
System.out.println("Invalid or duplicate email."); email = required("Email: ");
}
users.add(new User("admin", name, id, age, "Library Administration",
email, required("Password: ")));
System.out.println("Admin account created.");
}
// NOTIFICATIONS: EACH ACCOUNT HAS ITS OWN RECIPIENT-TARGETED NOTIFICATIONS
static void notifyUser(User recipient, String text) {
if (recipient != null) notifications.add(new Notification(recipient, text));
}
static int unreadNotifications() {
int count = 0;
for (Notification n : notifications) if (n.recipient == currentUser && !n.read) count++;
return count;
}
static void notificationsMenu() {
while (true) {
System.out.println("\n--------------- NOTIFICATIONS ---------------");
boolean found = false;
for (Notification n : notifications) if (n.recipient == currentUser) {
found = true;
System.out.println((n.read ? "[READ] " : "[NEW] ") + n.dateTime + " - " + n.content);
}
if (!found) System.out.println("You have no notifications.");
System.out.println("1. Mark all as read\n0. Back");
int choice = number("Choose: ");
if (choice == 0) return;
if (choice == 1) {
for (Notification n : notifications) if (n.recipient == currentUser) n.read = true;
System.out.println("Notifications marked as read.");
} else System.out.println("Invalid choice.");
}
}
// PRIVATE MESSENGER: USER LIST, INDIVIDUAL CHAT THREADS, UNREAD COUNTS
static int unreadMessages() {
int count = 0;
for (Message m : messages) if (m.receiver == currentUser && !m.read) count++;
return count;
}
static int unreadFrom(User sender) {
int count = 0;
for (Message m : messages) if (m.sender == sender && m.receiver == currentUser && !
m.read) count++;
return count;
}
static void messagesMenu() {
while (true) {
System.out.println("\n--------------- CONVERSATIONS ---------------");
ArrayList<User> contacts = new ArrayList<>();
int index = 1;
for (User u : users) if (u != currentUser) {
contacts.add(u);
System.out.println(index++ + ". " + u.name + " (" + u.category + ")"
+ (unreadFrom(u) > 0 ? " - " + unreadFrom(u) + " unread" : ""));
}
System.out.println("0. Back");
int choice = number("Open conversation: ");
if (choice == 0) return;
if (choice < 1 || choice > contacts.size()) { System.out.println("Invalid selection.");
continue; }
openConversation(contacts.get(choice - 1));
}
}
static void openConversation(User contact) {
while (true) {
System.out.println("\n========== CHAT: " + contact.name + " ==========");
boolean found = false;
for (Message m : messages) {
if ((m.sender == currentUser && m.receiver == contact)
|| (m.sender == contact && m.receiver == currentUser)) {
found = true;
System.out.println("[" + m.dateTime + "] "
+ (m.sender == currentUser ? "You" : contact.name) + ": " + m.content);
if (m.receiver == currentUser) m.read = true;
}
}
if (!found) System.out.println("No messages yet. Start the conversation.");
System.out.println("1. Send Message\n0. Back to Conversations");
int choice = number("Choose: ");
if (choice == 0) return;
if (choice == 1) {
String text = required("Message: ");
messages.add(new Message(currentUser, contact, text));
notifyUser(contact, "New message from " + currentUser.name + ".");
System.out.println("Message sent.");
} else System.out.println("Invalid choice.");
}
}
// ADMIN RESERVATION MANAGEMENT
static void manageReservations() {
while (true) {
System.out.println("\n--------------- MANAGE RESERVATIONS ---------------");
if (reservations.isEmpty()) { System.out.println("No reservations yet."); return; }
for (int i = 0; i < reservations.size(); i++) {
Reservation r = reservations.get(i);
System.out.println("\nReservation #" + (i + 1) + " | " + r.status);
System.out.println("Student: " + r.borrower.name + " (" + r.borrower.idNumber + ")");
System.out.println("Book: " + r.book.title + " | ID: " + r.book.id);
System.out.println("Date/Time: " + r.date + " - " + r.time);
}
int n = number("\nReservation number to manage (0 to back): ");
if (n == 0) return;
if (n < 1 || n > reservations.size()) { System.out.println("Invalid number."); continue; }
Reservation r = reservations.get(n - 1);
System.out.println("1. Accepted\n2. Borrowed\n3. To Return\n4. Returned\n5.Rejected\n0. Cancel");
int status = number("Select status: ");
String[] statuses = {"", "Accepted", "Borrowed", "To Return", "Returned", "Rejected"};
if (status == 0) continue;
if (status < 1 || status > 5) { System.out.println("Invalid status."); continue; }
if (status == 2 && countBorrowed(r.borrower) >= 3
&& !r.status.equals("Borrowed") && !r.status.equals("To Return")) {
System.out.println("Student has reached the maximum of 3 borrowed books.");
continue;
}
r.status = statuses[status];
r.book.available = (status == 4 || status == 5) && !hasActiveReservation(r.book);
notifyUser(r.borrower, "Your reservation for \"" + r.book.title
+ "\" is now " + r.status + ".");
totalTransactions++;
System.out.println("Status updated. A notification was sent to " + r.borrower.name + ".");
}
}
static int countBorrowed(User user) {
int count = 0;
for (Reservation r : reservations) if (r.borrower == user
&& (r.status.equals("Borrowed") || r.status.equals("To Return"))) count++;
return count;
}
static boolean activeStatus(String status) {
return status.equals("Pending") || status.equals("Accepted")
|| status.equals("Borrowed") || status.equals("To Return");
}
static boolean hasActiveReservation(Book book) {
for (Reservation r : reservations) if (r.book == book && activeStatus(r.status)) return true;
return false;
}
// ADMIN CONTENT MANAGEMENT
static void manageCategories() {
while (true) {
System.out.println("\n--------------- MANAGE CONTENTS ---------------");
System.out.println("1. Manage Books\n2. Manage Scholarly Works\n0. Back");
int c = number("Choose: ");
if (c == 0) return;
if (c == 1) manageItems(false);
else if (c == 2) manageItems(true);
else System.out.println("Invalid choice.");
}
}
static boolean scholarly(String category) {
return category.equalsIgnoreCase("Capstone") || category.equalsIgnoreCase("Research")
|| category.equalsIgnoreCase("Case Study") || category.equalsIgnoreCase("Theses");
}
static void manageItems(boolean isScholarly) {
while (true) {
System.out.println("\n1. View Items\n2. Add Item\n3. Delete Item\n0. Back");
int c = number("Choose: ");
if (c == 0) return;
if (c == 1) listItems(isScholarly);
else if (c == 2) addItem(isScholarly);
else if (c == 3) deleteItem(isScholarly);
else System.out.println("Invalid choice.");
}
}
static void listItems(boolean isScholarly) {
boolean found = false;
for (Book b : books) if (isScholarly == scholarly(b.category)) { printBook(b); found = true; }
if (!found) System.out.println("No items found.");
}
static void addItem(boolean isScholarly) {
String category = "Books";
if (isScholarly) {
System.out.println("1. Capstone\n2. Research\n3. Case Study\n4. Theses");
int c = number("Category: ");
String[] options = {"", "Capstone", "Research", "Case Study", "Theses"};
if (c < 1 || c > 4) { System.out.println("Invalid category."); return; }
category = options[c];
}
addBook(required("Title: "), category, required("Type/Genre: "), required("Author: "));
System.out.println("Item added successfully. New item ID: " + (nextBookId - 1));
}
static void deleteItem(boolean isScholarly) {
listItems(isScholarly);
int id = number("Item ID to delete (0 to cancel): ");
if (id == 0) return;
Book b = findBook(id);
if (b == null || isScholarly != scholarly(b.category)) { System.out.println("Item not found.");
return; }
if (hasActiveReservation(b) || !b.available) { System.out.println("Cannot delete a reserved or borrowed item."); return; }
books.remove(b);
bookmarks.removeIf(mark -> mark.book == b);
System.out.println("Item deleted.");
}
// STUDENT REPOSITORY, SEARCH, BOOKMARKS
static void categories() {
while (true) {
System.out.println("\n--------------- REPOSITORY ---------------");
System.out.println("1. Books\n2. Scholarly Works\n3. Search\n0. Back");
int c = number("Choose: ");
if (c == 0) return;
if (c == 1) showCategory("Books");
else if (c == 2) scholarlyMenu();
else if (c == 3) searchBooks();
else System.out.println("Invalid choice.");
}
}
static void scholarlyMenu() {
String[] categories = {"Capstone", "Research", "Case Study", "Theses"};
while (true) {
System.out.println("\n1. Capstone\n2. Research\n3. Case Study\n4. Theses\n0. Back");
int c = number("Choose: ");
if (c == 0) return;
if (c < 1 || c > 4) { System.out.println("Invalid choice."); continue; }
showCategory(categories[c - 1]);
}
}
static void showCategory(String category) {
while (true) {
System.out.println("\n--------------- " + category.toUpperCase() + " ---------------");
boolean found = false;
for (Book b : books) if (b.category.equalsIgnoreCase(category)) { printBook(b); found =
true; }
if (!found) System.out.println("No items found.");
int id = number("Select item ID (0 to back): ");
if (id == 0) return;
Book b = findBook(id);
if (b == null || !b.category.equalsIgnoreCase(category)) { System.out.println("Item not found in this category."); continue; }
bookOptions(b);
}
}
static void searchBooks() {
String key = required("Search title, author, category, or genre: ").toLowerCase(Locale.ROOT);
boolean found = false;
for (Book b : books) if (b.title.toLowerCase(Locale.ROOT).contains(key)
|| b.author.toLowerCase(Locale.ROOT).contains(key)
|| b.category.toLowerCase(Locale.ROOT).contains(key)
|| b.type.toLowerCase(Locale.ROOT).contains(key)) { printBook(b); found = true; }
if (!found) System.out.println("No matching items found.");
}
static void printBook(Book b) {
System.out.println("\nID: " + b.id + "\nTitle: " + b.title + "\nCategory: " + b.category
+ "\nType/Genre: " + b.type + "\nAuthor: " + b.author
+ "\nAvailability: " + (b.available && !hasActiveReservation(b) ? "Available" :
"Unavailable"));
}
static Book findBook(int id) {
for (Book b : books) if (b.id == id) return b;
return null;
}
static void bookOptions(Book b) {
while (true) {
printBook(b);
System.out.println("1. Bookmark\n2. Reserve\n0. Back");
int c = number("Choose: ");
if (c == 0) return;
if (c == 1) bookmarkBook(b);
else if (c == 2) reserveBook(b);
else System.out.println("Invalid choice.");
}
}
static void bookmarkBook(Book b) {
for (Bookmark mark : bookmarks) if (mark.owner == currentUser && mark.book == b) {
System.out.println("Already bookmarked."); return;
}
bookmarks.add(new Bookmark(b, currentUser));
System.out.println("Added to bookmarks.");
}
static void showBookmarks() {
while (true) {
System.out.println("\n--------------- MY BOOKMARKS ---------------");
boolean found = false;
for (Bookmark mark : bookmarks) if (mark.owner == currentUser)
{ printBook(mark.book); found = true; }
if (!found) { System.out.println("No bookmarks yet."); return; }
System.out.println("1. Remove Bookmark\n0. Back");
int c = number("Choose: ");
if (c == 0) return;
if (c == 1) {
int id = number("Item ID to remove: ");
boolean removed = bookmarks.removeIf(mark -> mark.owner == currentUser &&
mark.book.id == id);
System.out.println(removed ? "Bookmark removed." : "Bookmark not found.");
} else System.out.println("Invalid choice.");
}
}
// STUDENT RESERVATIONS AND TRANSACTIONS
static void reserveBook(Book b) {
if (!b.available || hasActiveReservation(b)) { System.out.println("This item is unavailable.");
return; }
System.out.println("Reservations are allowed until 5:00 PM.");
String date = required("Date (DD/MM/YYYY): ");
DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
LocalDate d;
try { d = LocalDate.parse(date, df); }
catch (DateTimeParseException e) { System.out.println("Invalid date format."); return; }
if (d.isBefore(LocalDate.now())) { System.out.println("Date cannot be in the past."); return; }
String time = required("Time (example: 4:30 PM): ");
LocalTime t = parseTime(time);
if (t == null) { System.out.println("Invalid time format."); return; }
if (t.isAfter(LocalTime.of(17, 0))) { System.out.println("Reservation time must be 5:00 PM or earlier."); return; }
if (countBorrowed(currentUser) >= 3) { System.out.println("Maximum of 3 borrowed books reached."); return; }
reservations.add(new Reservation(b, currentUser, date, time));
b.available = false;
totalTransactions++;
notifyUser(currentUser, "Your reservation for \"" + b.title + "\" is pending Admin approval.");
System.out.println("Reservation submitted. Status: Pending.");
}
static LocalTime parseTime(String value) {
DateTimeFormatter[] formats = {
DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH),
DateTimeFormatter.ofPattern("hh:mm a", Locale.ENGLISH),
DateTimeFormatter.ofPattern("H:mm", Locale.ENGLISH)
};
for (DateTimeFormatter f : formats) try { return
LocalTime.parse(value.toUpperCase(Locale.ROOT), f); }
catch (DateTimeParseException ignored) { }
return null;
}
static void transactions() {
while (true) {
System.out.println("\n--------------- TRANSACTIONS ---------------");
System.out.println("1. Reservations\n2. History\n0. Back");
int c = number("Choose: ");
if (c == 0) return;
if (c == 1) showReservations();
else if (c == 2) showHistory();
else System.out.println("Invalid choice.");
}
}
static void showReservations() {
boolean found = false;
for (Reservation r : reservations) if (r.borrower == currentUser) {
System.out.println("\n" + r.book.title + " | " + r.date + " | " + r.time + " | " + r.status);
found = true;
}
if (!found) System.out.println("No reservations.");
}
static void showHistory() {
System.out.println("\n--------------- TRANSACTION HISTORY ---------------");
System.out.println("Borrowed / To Return: " + countBorrowed(currentUser));
boolean found = false;
for (Reservation r : reservations) if (r.borrower == currentUser) {
System.out.println(r.book.title + " | " + r.date + " | " + r.time + " | " + r.status);
found = true;
}
if (!found) System.out.println("No transaction history yet.");
}
// GUIDELINES AND LIBRARY CARD
static void libraryGuidelines() {
System.out.println("\n--------------- LIBRARY GUIDELINES ---------------");
System.out.println("1. Late, damaged, or lost books may result in a PHP 100+ penalty.");
System.out.println("2. Users are responsible for borrowed materials.");
System.out.println("3. Students may borrow a maximum of 3 books at a time.");
System.out.println("4. Reservations require a preferred date and time.");
System.out.println("5. Reservations are allowed until 5:00 PM.");
System.out.println("6. Items with active reservations are unavailable to others.");
System.out.println("7. Students should present their virtual library card.");
}
static void showLibraryCard() {
System.out.println("\n========== VIRTUAL LIBRARY CARD ==========");
System.out.println("ACADLIB - Polytechnic University of the Philippines");
System.out.println("Name: " + currentUser.name + "\nType: " + currentUser.category);
System.out.println("ID: " + currentUser.idNumber + "\nStatus: Active");
int index = users.indexOf(currentUser);
System.out.println("Card Number: " + (index < libraryCards.length ? libraryCards[index] :
"Not assigned"));
}
// INPUT HELPERS
static int number(String prompt) {
while (true) {
System.out.print(prompt);
try { return Integer.parseInt(scanner.nextLine().trim()); }
catch (NumberFormatException e) { System.out.println("Please enter a valid number."); }
}
}
static String input(String prompt) {
System.out.print(prompt);
return scanner.nextLine().trim();
}
static String required(String prompt) {
while (true) {
String value = input(prompt);
if (!value.isEmpty()) return value;
System.out.println("This field cannot be empty.");
}
}
static boolean yesNo(String prompt) {
while (true) {
String answer = input(prompt);
if (answer.equalsIgnoreCase("Y")) return true;
if (answer.equalsIgnoreCase("N")) return false;
System.out.println("Enter Y or N.");
}
}
}
