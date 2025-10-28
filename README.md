# 🔐 Google, Facebook & GitHub OAuth2 Login with JWT – Spring Boot 3

This project demonstrates **OAuth2 authentication** using **Google**, **Facebook**, and **GitHub** integrated with **Spring Boot 3** and **Spring Security**.  
After successful social login, a **JWT token** is generated for secure communication between client and server.

---

## 🚀 Features
- OAuth2 login using **Google**, **Facebook**, and **GitHub**
- **JWT-based authentication** and authorization for secured APIs
- Built with **Spring Boot 3** and **Spring Security 6**
- **Thymeleaf UI** for login and redirection
- **Spring Data JPA + Hibernate** for persistence
- Integrated **Lombok** for boilerplate reduction
- Configurable via **application.yml**

---

## 🧩 Tech Stack
- **Backend:** Spring Boot 3, Spring Security, OAuth2 Client, JWT, Spring Data JPA, Hibernate  
- **Frontend:** Thymeleaf  
- **Database:** MySQL  
- **Build Tool:** Maven  
- **Language:** Java 17  

---

## ⚙️ Configuration

### 1️⃣ Register Your App
Register your app on:
- [Google Cloud Console](https://console.cloud.google.com/)
- [Facebook Developers](https://developers.facebook.com/)
- [GitHub Developer Settings](https://github.com/settings/developers)

### 2️⃣ Add Credentials in `application.yml`
```yaml
spring:
  security:
    oauth2:
      client:
        registration:
          google:
            client-id: YOUR_GOOGLE_CLIENT_ID
            client-secret: YOUR_GOOGLE_CLIENT_SECRET
          facebook:
            client-id: YOUR_FACEBOOK_CLIENT_ID
            client-secret: YOUR_FACEBOOK_CLIENT_SECRET
          github:
            client-id: YOUR_GITHUB_CLIENT_ID
            client-secret: YOUR_GITHUB_CLIENT_SECRET
```
### 3️⃣ Run the Application
mvn spring-boot:run

### 4️⃣ Access the App
mvn spring-boot:run

---

## 🔑 JWT Integration
- Generates a **JWT** after successful OAuth2 login.  
- Validates token for secure access to protected APIs.  
- Uses **io.jsonwebtoken (JJWT)** for signing and verifying tokens.

---

## 📦 Dependencies
- spring-boot-starter-oauth2-client  
- spring-boot-starter-security  
- spring-boot-starter-thymeleaf  
- spring-boot-starter-web  
- spring-boot-starter-data-jpa  
- io.jsonwebtoken (jjwt-api, jjwt-impl, jjwt-jackson)  
- lombok  

---

## 🧑‍💻 Author
**Developed by:** *Rumaesa*  
**Role:** Java Spring Boot & Angular Fullstack Developer  


