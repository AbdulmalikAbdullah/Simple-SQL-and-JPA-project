INSERT INTO books (title, author, price)
VALUES ('Spring Boot Essentials', 'Jane Doe', 29.99)
    ON DUPLICATE KEY UPDATE price = VALUES(price);