# Fitness Tracker

## About

A desktop application that collects health and activity data.
Data is stored in a text file, and the charts display only the
last 7 entries. A progress bar fills up based on the goals
set by the user.

## Features
- User accounts: sign-up (with input validation), login, logout, account deletion
- Daily entries for steps, calories and sleep hours
- Color-coded progress bars (red / yellow / green) based on user goals
- 7-day bar charts for each metric
- Editable goals (Change Goals)
- Data stored per user and per day in text files ('registries.txt', 'daily.txt')

## Known issues
If you change your goals you must log out and log in again to change the status of the bar.

## Requirements

Java 21 or newer

## How to run
1. Download the latest release from the Releases page and extract the zip.
2. Run 'run.bat'.
3. The application opens with a login screen. Enter your username and password.
4. If you don't have an account, create one first (using a valid email format e.g. example@example.com) , then log in.

## Notes
Your entries for today are saved when you press logout. Otherwise the data will not be saved.
The 'registries.txt' and 'daily.txt' files must be in the same folder as
the 'run.bat' file




