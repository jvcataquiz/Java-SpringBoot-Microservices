CREATE TABLE IF NOT EXISTS drone_data (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    serial_number VARCHAR(255) NOT NULL,
    model VARCHAR(255) NOT NULL,
    weight FLOAT NOT NULL,
    battery_capacity DECIMAL(10, 2) NOT NULL,
    status VARCHAR(255) NOT NULL,
    create_dt DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS medication (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    weight FLOAT NOT NULL,
    code VARCHAR(255) NOT NULL,
    image VARCHAR(255),
    drone_id BIGINT,
    create_dt DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (drone_id) REFERENCES drone_data(id)
);

INSERT INTO drone_data (serial_number, model, weight, battery_capacity, status)
VALUES
    ('DRONE001', 'LIGHTWEIGHT', 250.0, 100.00, 'LOADING'),
    ('DRONE002', 'MIDDLEWEIGHT',500.0, 90, 'IDLE'),
    ('DRONE003', 'CRUISERWEIGHT', 750.0 , 100.00, 'LOADING'),
    ('DRONE004', 'HEAVYWEIGHT',1000.0, 80, 'DELIVERING');

INSERT INTO medication (name, weight, code, image, drone_id)
VALUES
    ('drone-1.0', 100.0, 'P001', 'drone-1.0.png', 1),
    ('drone-2.0', 200.0, 'A001', 'drone-2.0.png', 2),
    ('drone-3.0', 150.0, 'V001', 'drone-3.0.png', 3),
    ('drone-4.0', 150.0, 'B001', 'drone-4.0.png', 4);