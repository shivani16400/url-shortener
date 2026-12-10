# URL Shortener

A URL Shortener REST API built using **Java, Spring Boot, Spring Data JPA, and MySQL**. This application converts long URLs into shorter links and redirects users to the original URLs.

## Features

- Shorten long URLs into unique short codes.
- Store URLs in a MySQL database.
- Redirect users to the original URL.
- Validate URL formats.
- Handle duplicate URLs.
- Track the number of clicks on each shortened URL.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 3.5.5 | Backend framework |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| MySQL 8 | Database |
| Maven | Dependency management |
| IntelliJ IDEA | Development environment |
| Postman | API testing |

## Project Structure

```text
url-shortener/
├── src/
│   └── main/
│       ├── java/com/example/urlshortener/
│       │   ├── controller/
│       │   │   └── UrlController.java
│       │   ├── entity/
│       │   │   └── Url.java
│       │   ├── repository/
│       │   │   └── UrlRepository.java
│       │   ├── service/
│       │   │   └── UrlService.java
│       │   └── UrlShortenerApplication.java
│       └── resources/
│           └── application.properties
├── pom.xml
└── .gitignore
```

## API Endpoints

### 1. Shorten a URL

**Method:** POST

**Endpoint:** `/shorten`

Request body:

```json
{
  "originalUrl": "https://www.google.com"
}
```

Example response:

```json
{
  "shortUrl": "http://localhost:8080/abc123"
}
```

### 2. Redirect to Original URL

**Method:** GET

**Endpoint:** `/{shortCode}`

Example:

```text
http://localhost:8080/abc123
```

This redirects the user to the original URL and increments its click count.

## Database

The application uses MySQL with a database named `url_shortener`.

The `urls` table stores:

- ID
- Original URL
- Short code
- Click count

## How to Run Locally

1. Clone the repository:

```bash
git clone https://github.com/shivani16400/url-shortener.git
```

2. Open the project in IntelliJ IDEA.

3. Create a MySQL database:

```sql
CREATE DATABASE url_shortener;
```

4. Configure your MySQL username, password, and database URL in `application.properties`.

5. Run `UrlShortenerApplication.java`.

6. Test the APIs using Postman at:

```text
http://localhost:8080
```

## Future Enhancements

- URL expiration functionality.
- Detailed click analytics.
- Custom short URLs.
- Frontend interface.
- Cloud deployment.

## Author

**Shivani Meena**

GitHub: [shivani16400](https://github.com/shivani16400)
