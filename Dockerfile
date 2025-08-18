# Build stage
FROM maven:3.9.8-eclipse-temurin-21 AS builder
WORKDIR /app

# Copy pom.xml and download dependencies
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code and TestNG suite
COPY src ./src
COPY testng.xml .

# Compile and package without running tests
RUN mvn clean package -DskipTests

# Runtime stage
FROM maven:3.9.8-eclipse-temurin-21
WORKDIR /app
COPY --from=builder /app /app

# Install Chrome & ChromeDriver
RUN apt-get update && apt-get install -y wget unzip gnupg curl \
    && wget -q -O - https://dl.google.com/linux/linux_signing_key.pub | apt-key add - \
    && echo "deb [arch=amd64] http://dl.google.com/linux/chrome/deb/ stable main" \
       > /etc/apt/sources.list.d/google-chrome.list \
    && apt-get update && apt-get install -y google-chrome-stable \
    && DRIVER_VERSION=$(curl -sS https://chromedriver.storage.googleapis.com/LATEST_RELEASE) \
    && wget -O /tmp/chromedriver.zip "https://chromedriver.storage.googleapis.com/${DRIVER_VERSION}/chromedriver_linux64.zip" \
    && unzip /tmp/chromedriver.zip -d /usr/local/bin && rm /tmp/chromedriver.zip \
    && rm -rf /var/lib/apt/lists/*

ENV CHROME_OPTS="--no-sandbox --disable-dev-shm-usage"

# Default command
CMD ["mvn", "test"]


#command to run
#1 first go to file directory through cmd
#2 enter the cmd     docker build -t selenium-hybrid-bdd .   -->this is downloadinf all the dependencies
#3 to run the pjt    docker run --rm -it selenium-hybrid-bdd

