# Use the official Playwright image (Includes Python + Chromium + System Deps)
FROM mcr.microsoft.com/playwright/python:v1.40.0-jammy

# Set the working directory
WORKDIR /app

# Copy requirements and install them
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

# Copy the rest of the application code
COPY . .

# Install Chromium browsers explicitly to be safe
RUN playwright install chromium

# Expose port 7860 (Required by Hugging Face)
EXPOSE 7860

# Start command
# Make sure your python file is named 'app.py'
CMD ["gunicorn", "-b", "0.0.0.0:7860", "app:app"]