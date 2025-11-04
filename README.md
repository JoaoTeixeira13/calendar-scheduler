# 🗓️ Booking Calendar CLI

A simple Java command-line application that calculates available calendar slots based on predefined opening hours and existing appointments.

This tool can be used as a foundation for scheduling systems, appointment booking platforms, or personal time management utilities.

## 📖 Overview

The application reads a list of events—either OPENING or APPOINTMENT—and computes all available appointment slots within a specified date range.

It divides each available opening into smaller time slots (e.g., 30 minutes) and filters out those that overlap with existing appointments.

## ⚙️ Features

✅ Define calendar openings and booked appointments

🧮 Compute all available appointment slots within a date range

⏱️ Customizable slot duration (e.g., 15, 30, or 60 minutes)

📅 Group results by day

🖥️ Command-line execution with printed output



## Key Components

Main.java – Entry point; creates test data, runs the calendar logic, and prints available slots

BookingCalendar.java – Core logic for calculating openings and available appointment slots

Event.java – Represents a calendar event (either OPENING or APPOINTMENT)

🚀 Usage
1. Compile the Application

Make sure you have Java 17 or later installed.

javac Main.java BookingCalendar.java Event.java

2. Run the Application
   java Main

3. Example Output
   Available appointments are:
   {2025-10-10=[10:00, 10:30, 11:00, 13:00, 13:30, 14:00, 14:30, 15:00, 15:30, 16:00, 16:30, 17:00, 17:30],
   2025-10-11=[14:00, 14:30, 15:30],
   2025-10-15=[14:00, 14:30, 15:30]}
   for date 2025-10-10, following appointments available: [10:00, 10:30, 11:00, 13:00, ...]
   for date 2025-10-11, following appointments available: [14:00, 14:30, 15:30]
   for date 2025-10-15, following appointments available: [14:00, 14:30, 15:30]

## 🧠 How It Works

Openings define when new appointments can be scheduled.

Appointments mark time slots already booked.

For each opening:

It splits the time range into chunks (appointmentDuration minutes).

Removes any slots that overlap with existing appointments.

Returns a Map<LocalDate, List<LocalTime>> of available time slots grouped by day.

🧱 Example Configuration

Inside Main.java:

LocalDate startDate = LocalDate.of(2025, 10, 10);
int rangeInDays = 7;
int appointmentDuration = 30;


You can easily modify these parameters to compute different date ranges or slot durations.

🧪 Sample Data

The application uses test data to demonstrate functionality:

List<Event> eventListTestData = List.of(
new Event(LocalDateTime.of(2025, 10, 10, 9, 0), LocalDateTime.of(2025, 10, 10, 12, 0), Event.EventType.OPENING),
new Event(LocalDateTime.of(2025, 10, 10, 13, 0), LocalDateTime.of(2025, 10, 10, 18, 0), Event.EventType.OPENING),
new Event(LocalDateTime.of(2025, 10, 10, 9, 30), LocalDateTime.of(2025, 10, 10, 10, 0), Event.EventType.APPOINTMENT)
);

🧰 Requirements

Java 17 or higher

Command-line access (e.g., macOS Terminal, Windows CMD, or PowerShell)