create database reservation_db;

\c reservation_db

create table reservations (
    id serial primary key ,
    customer_name varchar(255) not null ,
    phone_number varchar(50) not null ,
    email varchar(255) not null ,
    room_number integer not null ,
    room_description TEXT,
    reservation_date date not null ,
    created_at timestamp default CURRENT_TIMESTAMP
);