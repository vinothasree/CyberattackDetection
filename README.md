
# Cyber Attack Detection System

## Project Overview

The Cyber Attack Detection System is an educational project that detects simulated suspicious login activities using Apache Kafka, Java, MySQL and Python Streamlit.

It identifies repeated failed login attempts and stores security alerts in a MySQL database.

## Project Architecture

Java Producer
     |
     v
Apache Kafka
     |
     v
Java Consumer
     |
     v
Threat Detection Engine
     |
     v
MySQL Database
     |
     v
Python Streamlit Dashboard

## Technologies Used

- Java 17
- Apache Kafka 3.9.2
- Apache ZooKeeper
- Maven
- MySQL 8
- Python 3
- Streamlit
- Pandas
- MySQL Connector

## Project Features

- Sends simulated security events.
- Processes events using Kafka.
- Detects repeated failed login attempts.
- Stores detected alerts in MySQL.
- Displays security alerts on a Streamlit dashboard.
- Shows alert metrics and charts.

## Project Structure

CyberattackDetection/
- cyberattack-detection/
  - src/
  - pom.xml
- dashboard/
  - dashboard.py
  - requirements.txt
- README.md
- .gitignore

## Dashboard Setup

Navigate to the dashboard folder:

    cd dashboard

Create a virtual environment:

    python3 -m venv .venv

Activate it:

    source .venv/bin/activate

Install dependencies:

    pip install -r requirements.txt

Set the database password as an environment variable:

    export DB_PASSWORD='YOUR_DATABASE_PASSWORD'

Run the dashboard:

    streamlit run dashboard.py

Open in your browser:

    http://localhost:8501

## Security Note

Database credentials must be stored securely in environment variables and must never be committed to GitHub.

## Project Type

Educational project using simulated security events.

