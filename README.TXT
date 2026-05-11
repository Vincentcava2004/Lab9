Name: Vincent Cavaliere
Course: CISC 190
Lab: Lab 11 - Sales Analysis

Description:
This program reads daily sales data from the file SalesData.txt.
Each line in the file represents one week of sales data for seven days.
The program calculates the following:

- Total sales for each week
- Average daily sales for each week
- Total sales for all four weeks
- Average weekly sales
- Which week had the highest total sales
- Which week had the lowest total sales

Files Included:
- SalesAnalysis.java
- SalesAnalysisDemo.java
- SalesData.txt
- README.TXT

How to Run:
1. Compile both Java files.
2. Run SalesAnalysisDemo.
3. When prompted, enter:
   SalesData.txt
4. The program will display all weekly and monthly sales statistics.

Exceptions Used:
- NumberFormatException (unchecked exception) may occur when converting text to numbers using Double.parseDouble().
- FileNotFoundException (checked exception) may occur when opening SalesData.txt if the file does not exist.
