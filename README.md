# ProductivityCraft

A Java Swing desktop app that puts a task list, a Pomodoro timer and a budget tracker behind a login screen.

![The login window and the dashboard's task list](docs/screenshot.png)

## Features

- **Login and sign-up.** Accounts are stored in `users.txt` as `user:salt:hash`, a salted PBKDF2 (HMAC-SHA256) hash. Plain-text passwords are never written to disk.
- **Task management.** Add and delete tasks with a time, a date and an estimated length in minutes. The table shows the time remaining and can be sorted by time.
- **Pomodoro timer.** Set the work and break lengths, then start, pause and reset the timer.
- **Budget tracking.** Income and expense tables with editable entries and running totals.

The app keeps all data in plain text files (`users.txt`, `tasks.txt`, `income.txt`, `expenses.txt`). There is no database. It creates empty files in the folder you run it from the first time it starts.

> **Note:** Before password hashing was added, `users.txt` stored passwords in plain text. Those older `user:password` lines can no longer log in. Sign up again to create a hashed account.

## How to run

You need Java 11 or newer.

**Download:** get `ProductivityCraft.jar` from the [Releases](https://github.com/emon210234/ProductivityCraft/releases) page and run:

```sh
java -jar ProductivityCraft.jar
```

**Build from source:** you need a JDK 11 or newer, with `javac` and `jar` on your PATH.

```sh
./build.sh        # macOS / Linux
build.bat         # Windows
java -jar dist/ProductivityCraft.jar
```

**NetBeans:** open the folder as a project and press Run. The main class is `interfaceWindows.logInFrame`. The JUnit 4 tests in `test/` run with *Test Project*.

## Project structure

```
src/
  interfaceWindows/   Login and sign-up windows (NetBeans GUI forms), UI helpers
  mainWindow/         Dashboard with the menu bar that switches between modules
  coreFunctions/      Task management, Pomodoro timer, budget tracker
  dataAccess/         Reading and writing the .txt data files, password hashing
  userAuth/           Login and sign-up controllers
  homeIcons/          Menu icons
test/                 JUnit 4 tests
Architecture_Design/  Architecture design document
Code Review/          Our code review of another team's project
build.sh, build.bat   Build a runnable jar without an IDE
```

## Built with

Java 11 and Swing, NetBeans (Ant project), JUnit 4.

## Credits

A team project for a course at CSE, Khulna University (2024), built by:

- M. M. Emon Hossain ([@emon210234](https://github.com/emon210234))
- Sandesh Sapkota (Sun-Desh)

The menu icons in `src/homeIcons` are from [Icons8](https://icons8.com).
<!-- TODO(owner): confirm the menu icons are Icons8 and say where the hourglass logo (src/userAuth/logo.png) comes from. -->

## Licence

The code is released under the [MIT Licence](LICENSE). Third-party icons keep their own licences.
