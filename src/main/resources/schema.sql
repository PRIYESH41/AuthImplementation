
--Create database
--CREATE database auth_db;

--Create the 'users' table
CREATE TABLE users (
    username VARCHAR(50) NOT NULL PRIMARY KEY, 
    password VARCHAR(500) NOT NULL,           
    enabled TINYINT NOT NULL DEFAULT 1         
);
--Create the 'authorities' table
CREATE TABLE authorities (
    id INT AUTO_INCREMENT PRIMARY KEY,       
    username VARCHAR(50) NOT NULL,           
    authority VARCHAR(50) NOT NULL,           
FOREIGN KEY (username) REFERENCES users(username) ON DELETE CASCADE 
);

--Add an index to optimize lookups in the 'authorities' table
CREATE INDEX idx_username ON authorities (username);