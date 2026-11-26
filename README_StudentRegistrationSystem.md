# Student Registration System

A simple desktop application built with **Java Swing** that lets users register students, view them in a table, update or delete records, and validates all input. The project is designed to demonstrate **event handling in Java** using an **Event Manager** class and several **event listeners**.

> B.Tech Mini Project | Language: Java | GUI Toolkit: Swing / AWT

---

## Table of Contents
1. [Features](#features)
2. [Technologies Used](#technologies-used)
3. [Project Structure](#project-structure)
4. [How to Run](#how-to-run)
5. [How to Use](#how-to-use)
6. [Event Handling Concept](#event-handling-concept)
7. [Validation Rules](#validation-rules)
8. [Swing Components Used](#swing-components-used)
9. [Screenshots](#screenshots)
10. [Future Enhancements](#future-enhancements)
11. [Author](#author)

---

## Features

- Registration form with: Roll No, Full Name, Email, Phone, Gender, Course, Hobbies and Address
- **Register** a new student and show them in a table
- **Update** an existing student's details
- **Delete** a selected student (with confirmation)
- **Clear** the form with one click
- Click on any table row to load that student's data back into the form
- Live status bar showing the latest action, and a counter of total registered students
- Input validation with clear error messages
- Confirmation dialog before closing the application

---

## Technologies Used

| Item | Details |
|---|---|
| Language | Java (JDK 8 or higher) |
| GUI | Java Swing, AWT |
| Event Handling | `java.awt.event` package |
| IDE (any) | NetBeans, Eclipse, IntelliJ IDEA, VS Code, or plain terminal |

---

## Project Structure

```
StudentRegistrationSystem/
|-- StudentRegistrationSystem.java   # Complete source code (single file)
|-- README.md                        # Project documentation
```

The whole application is written in one class, `StudentRegistrationSystem`, which contains an inner class `EventManager` that handles all events.

---

## How to Run

### Using the command line
```bash
javac StudentRegistrationSystem.java
java StudentRegistrationSystem
```

### Using an IDE
1. Create a new Java project.
2. Copy `StudentRegistrationSystem.java` into the `src` folder.
3. Right-click the file and select **Run**.

> Make sure JDK 8 or higher is installed. Check with `java -version`.

---

## How to Use

1. Fill in all the fields in the **Student Details** form.
2. Click **Register**. The student appears in the **Registered Students** table.
3. To edit a record, click its row in the table. The data loads into the form. Change what you need and click **Update**. Do not change the Roll No, because it identifies the record.
4. To remove a record, select its row and click **Delete**.
5. Click **Clear** to reset the form, or **Exit** to close the application.

---

## Event Handling Concept

In Java, event handling works in three parts:

1. **Event Source**: the component the user interacts with (button, text field, window, etc.)
2. **Event Listener**: an interface or adapter attached to the source, for example `ActionListener`
3. **Event Handler**: the method that runs when the event occurs, for example `actionPerformed()`

This project uses a central **`EventManager`** class. Its `registerListeners()` method attaches every listener, and its handler methods contain the response to each event.

| Listener | Event Source | Purpose |
|---|---|---|
| `ActionListener` | Register, Update, Delete, Clear, Exit buttons | Performs the button's operation |
| `ItemListener` | Course combo box and hobby check boxes | Shows the selection change in the status bar |
| `KeyListener` (`KeyAdapter`) | Phone text field | Allows only digits, maximum 10 characters |
| `MouseListener` (`MouseAdapter`) | Students table | Loads the clicked row into the form |
| `WindowListener` (`WindowAdapter`) | Main window | Asks for confirmation before closing |

### Example: registering and handling a button event
```java
btnRegister.addActionListener(this);          // register the listener

@Override
public void actionPerformed(ActionEvent e) {  // handle the event
    if (e.getSource() == btnRegister) {
        registerStudent();
    }
}
```

---

## Validation Rules

| Field | Rule |
|---|---|
| Roll No | Required and must be unique |
| Name | Required, letters and spaces only |
| Email | Must be a valid email format (e.g., `name@example.com`) |
| Phone | Exactly 10 digits (non-digit keys are blocked while typing) |
| Gender | One option must be selected |
| Course | A course must be selected |
| Address | Required |

---

## Swing Components Used

`JFrame`, `JPanel`, `JLabel`, `JTextField`, `JTextArea`, `JScrollPane`, `JRadioButton`, `ButtonGroup`, `JComboBox`, `JCheckBox`, `JButton`, `JTable`, `DefaultTableModel`, `JOptionPane`

Layout managers: `BorderLayout`, `GridBagLayout`, `FlowLayout`, `GridLayout`

---

## Screenshots

> Add your screenshots here after running the application.

```
![Main Window](screenshots/main.png)
![Registered Students](screenshots/table.png)
```

---

## Future Enhancements

- Store student records permanently in a file or a MySQL database using JDBC
- Add a search and filter box for the table
- Add a login screen for the administrator
- Export the student list to a CSV or PDF file
- Add a profile photo for each student

---

## Author

**Name:** Your Name
**Class / Branch:** B.Tech (Your Branch), Year
**College:** Your College Name
**Guide:** Guide's Name
