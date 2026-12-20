# This is a sample Python script.

# Press Shift+F10 to execute it or replace it with your code.
# Press Double Shift to search everywhere for classes, files, tool windows, actions, and settings.

import pandas as pd
import pyodbc
from sqlalchemy import create_engine, text
import urllib

# ========================================
# CONFIGURATION - CHANGE THESE VALUES
# ========================================

# SQL Server connection details
SERVER = 'LAPTOP-DK0925IU\SQLEXPRESS'  # Your SQL Server name
DATABASE = 'TestDB'  # Database name (will be created if doesn't exist)
USERNAME = ''  # Leave empty for Windows Authentication
PASSWORD = ''  # Leave empty for Windows Authentication

# Excel file details
EXCEL_FILE = 'students.xlsx'  # Your Excel file name
TABLE_NAME = 'Students'  # Table name in database


# ========================================
# MAIN CODE
# ========================================

def create_database_if_not_exists():
    """Create database if it doesn't exist"""
    try:
        # Connect to master database
        conn_str = f'DRIVER={{ODBC Driver 17 for SQL Server}};SERVER={SERVER};DATABASE=master;Trusted_Connection=yes;'
        conn = pyodbc.connect(conn_str)
        conn.autocommit = True
        cursor = conn.cursor()

        # Check if database exists
        cursor.execute(
            f"IF NOT EXISTS(SELECT * FROM sys.databases WHERE name = '{DATABASE}') CREATE DATABASE {DATABASE}")
        print(f"✓ Database '{DATABASE}' is ready!")

        cursor.close()
        conn.close()
        return True
    except Exception as e:
        print(f"✗ Error creating database: {e}")
        return False


def read_excel_file():
    """Read data from Excel file"""
    try:
        df = pd.read_excel(EXCEL_FILE)
        print(f"\n✓ Excel file loaded successfully!")
        print(f"  Rows: {len(df)}")
        print(f"  Columns: {list(df.columns)}")
        print("\nFirst 5 rows:")
        print(df.head())
        return df
    except FileNotFoundError:
        print(f"✗ Error: File '{EXCEL_FILE}' not found!")
        print(f"  Make sure the file is in the same folder as this script.")
        return None
    except Exception as e:
        print(f"✗ Error reading Excel: {e}")
        return None


def create_sqlalchemy_engine():
    """Create SQLAlchemy engine for database connection"""
    try:
        # Create connection string for Windows Authentication
        params = urllib.parse.quote_plus(
            f'DRIVER={{ODBC Driver 17 for SQL Server}};'
            f'SERVER={SERVER};'
            f'DATABASE={DATABASE};'
            f'Trusted_Connection=yes;'
        )

        connection_string = f'mssql+pyodbc:///?odbc_connect={params}'
        engine = create_engine(connection_string)

        # Test connection
        with engine.connect() as conn:
            conn.execute(text("SELECT 1"))

        print(f"✓ Connected to SQL Server database '{DATABASE}'")
        return engine
    except Exception as e:
        print(f"✗ Error connecting to database: {e}")
        print("\nTroubleshooting tips:")
        print("1. Make sure SQL Server is running")
        print("2. Check if 'ODBC Driver 17 for SQL Server' is installed")
        print("3. Verify your SERVER name (usually 'localhost\\SQLEXPRESS')")
        return None


def upload_to_database(df, engine):
    """Upload DataFrame to SQL Server table"""
    try:
        # Upload data (if_exists='replace' will drop and recreate table)
        df.to_sql(
            name=TABLE_NAME,
            con=engine,
            if_exists='replace',  # Options: 'fail', 'replace', 'append'
            index=False,
            chunksize=1000
        )

        print(f"\n✓ SUCCESS! Data uploaded to table '{TABLE_NAME}'")
        print(f"  Total rows inserted: {len(df)}")

        # Verify data
        with engine.connect() as conn:
            result = conn.execute(text(f"SELECT COUNT(*) FROM {TABLE_NAME}"))
            count = result.fetchone()[0]
            print(f"  Verified rows in database: {count}")

        return True
    except Exception as e:
        print(f"✗ Error uploading data: {e}")
        return False


def main():
    """Main function to run the entire process"""
    print("=" * 60)
    print("EXCEL TO SQL SERVER - AUTOMATED UPLOAD")
    print("=" * 60)

    # Step 1: Create database if needed
    print("\nStep 1: Checking/Creating Database...")
    if not create_database_if_not_exists():
        return

    # Step 2: Read Excel file
    print("\nStep 2: Reading Excel File...")
    df = read_excel_file()
    if df is None:
        return

    # Step 3: Connect to SQL Server
    print("\nStep 3: Connecting to SQL Server...")
    engine = create_sqlalchemy_engine()
    if engine is None:
        return

    # Step 4: Upload data
    print("\nStep 4: Uploading Data to Database...")
    if upload_to_database(df, engine):
        print("\n" + "=" * 60)
        print("✓ ALL DONE! Check your database in SQL Server Management Studio")
        print("=" * 60)
        print(f"\nTo view your data, run this SQL query:")
        print(f"SELECT * FROM {TABLE_NAME}")
    else:
        print("\n✗ Upload failed. Check errors above.")


if __name__ == "__main__":
    main()
