import streamlit as st
import requests

# Define the API endpoint URL
url = "http://localhost:8080/expense/view_all/"

st.title("Expense Tracker")
st.write("This is a simple expense tracker app.")

# Make a GET request to the API endpoint
response = requests.get(url=url,timeout=60)
data = response.json()

st.subheader("All Expenses")
for data1 in data:
    st.write(data1["amount"])