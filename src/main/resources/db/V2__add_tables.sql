-- Create database (if not already created)
CREATE DATABASE IF NOT EXISTS vpnmanager;
USE vpnmanager;

-- User Table
CREATE TABLE user (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL
);

-- VPNServer Table
CREATE TABLE vpn_server (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    location VARCHAR(255),
    status VARCHAR(100)
);

-- VPNConfig Table
CREATE TABLE vpn_config (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    config_path VARCHAR(255),
    interface_name VARCHAR(255),
    server_id BIGINT UNIQUE,
    CONSTRAINT fk_server_config FOREIGN KEY (server_id)
        REFERENCES vpn_server(id) ON DELETE CASCADE
);
