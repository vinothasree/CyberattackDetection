
import streamlit as st
import pandas as pd
import mysql.connector
import os

# Page configuration
st.set_page_config(
    page_title="Cyber Attack Detection",
    page_icon="🛡️",
    layout="wide"
)

# Dashboard title
st.title("🛡️ Cyber Attack Detection Dashboard")
st.write("Monitoring simulated security events and alerts")

# Load data from MySQL
@st.cache_data(ttl=5)
def load_data():

    connection = mysql.connector.connect(
        host="localhost",
        user="cyberuser",
        password=os.getenv("DB_PASSWORD"),
        database="cyber_security_db"
    )

    query = """
        SELECT alert_id, username, alert_type,
               failed_attempts, description, alert_time
        FROM security_alerts
        ORDER BY alert_time DESC
    """

    df = pd.read_sql(query, connection)
    connection.close()

    return df


# Main dashboard
try:

    if not os.getenv("DB_PASSWORD"):
        st.error("DB_PASSWORD environment variable is not set.")
        st.stop()

    df = load_data()

    # Calculate dashboard metrics
    total_alerts = len(df)

    total_failed = (
        int(df["failed_attempts"].sum())
        if not df.empty else 0
    )

    # Display metrics
    col1, col2, col3 = st.columns(3)

    col1.metric(
        "Total Security Alerts",
        total_alerts
    )

    col2.metric(
        "Failed Login Attempts",
        total_failed
    )

    status = "Detected" if total_alerts > 0 else "Safe"

    col3.metric(
        "Threat Status",
        status
    )

    # Recent alerts table
    st.subheader("Recent Security Alerts")

    if not df.empty:

        st.dataframe(
            df,
            use_container_width=True
        )

        # Alert chart
        st.subheader("Alerts by Type")

        chart_data = df["alert_type"].value_counts()

        st.bar_chart(chart_data)

    else:

        st.info("No security alerts found.")

# Handle database errors
except mysql.connector.Error as error:

    st.error(f"MySQL connection error: {error}")

except Exception as error:

    st.error(f"Dashboard error: {error}")
