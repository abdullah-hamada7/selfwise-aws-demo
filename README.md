# 📚 Selfwise - Spring Boot Library Management System

This project is a **Spring Boot** application for managing books, students, and issues in a library system.  
It is deployed on an **AWS EC2 instance** using **Docker Compose**, with MySQL as the database.

---

📂 Project Structure
```bash
src/main/java/com/selfwise
├── controller    # MVC controllers
├── model         # Entity models
├── repository    # JPA repositories
└── service       # Business logic

src/main/resources
├── application.properties
├── templates/    # Thymeleaf HTML pages
└── static/       # CSS, JS
```


# 🚀 Features

- Manage books, students, and issues
- Issue & return books
- Search functionality

-   Overdue book tracking

 -   Dashboard statistics

## 📌 Architecture

The application follows a **two-container architecture**:
1. **Application Container** – Runs the Spring Boot application.
2. **Database Container** – Runs MySQL.

Both containers run on the same **Docker network** to communicate securely.

**Deployment Stack:**
- AWS EC2 (Amazon Linux 2)
- Docker & Docker Compose
- MySQL 8.0
- Spring Boot 3.x
- JPA/Hibernate
- Thymeleaf

---

## ⚙️ Setup Instructions

## 1. Clone the Repository

```bash
git clone https://github.com/<your-username>/selfwise.git
cd selfwise
```

## 2. Build & Push Docker Image
```bash
docker build -t <dockerhub-username>/selfwise:latest .

docker push <dockerhub-username>/selfwise:latest
```

## 3. Deploy on AWS EC2
### Install Docker & Docker Compose:
```bash
sudo yum update -y

sudo yum install docker -y

sudo systemctl start docker

sudo usermod -aG docker ec2-user

exit # then reconnect to your EC2

sudo curl -L "https://github.com/docker/compose/releases/latest/download/docker-compose-$(uname -s)-$(uname -m)" -o /usr/local/bin/docker-compose

sudo chmod +x /usr/local/bin/docker-compose
```

## 4. Create Docker Compose

```bash
services:
  db:
    image: mysql:8.0
    container_name: selfwise-mysql
    environment:
      MYSQL_ROOT_PASSWORD: self
      MYSQL_DATABASE: selfwise
      MYSQL_USER: self
      MYSQL_PASSWORD: self
    networks:
      - selfnet
    restart: always
    volumes:
      - mysql_data:/var/lib/mysql
    healthcheck:
      test: ["CMD", "mysqladmin", "ping", "-h", "localhost", "-uroot", "-pself"]
      interval: 10s
      timeout: 5s
      retries: 5

  app:
    image: <dockerhub-username>/selfwise:latest
    container_name: selfwise-app
    depends_on:
      db:
        condition: service_healthy
    ports:
      - "8080:8080"
    networks:
      - selfnet
    restart: always

networks:
  selfnet:
    driver: bridge

volumes:
  mysql_data:
```
## 5. Start the Application

```bash
docker-compose up -d
```
## 6.Access the App
```bash
http://<EC2-PUBLIC-IP>:8080
```
