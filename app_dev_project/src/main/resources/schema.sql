CREATE TABLE cartoons
(
    cartoon_id            INT PRIMARY KEY AUTO_INCREMENT,
    cartoon_name          VARCHAR(255) NOT NULL UNIQUE,
    first_appearance_year INT,
    studio_name           VARCHAR(255)
);