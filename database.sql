CREATE DATABASE hemolink_db;
USE hemolink_db;
SHOW DATABASES;

-- receiver
create table receivers(
receiver_id int primary key auto_increment,
name varchar(100) not null,
age int not null,
gender varchar(10),
blood_group varchar(5) not null,
phone_number varchar(15) not null,
location varchar(200) not null
);

-- donor
create table donors(
donor_id int primary key auto_increment,
name varchar(100) not null,
age int not null,
gender varchar(10),
blood_group varchar(5) not null,
phone_number varchar(15) not null,
location varchar(200) not null,
availability boolean not null default true,
last_donation_date date
);

-- blood request
create table blood_requests(
request_id int primary key auto_increment,
receiver_id int not null,
blood_group varchar(5) not null,
units_required int not null,
location varchar(200) not null,
urgency varchar(20) not null,
status varchar(20) not null default 'PENDING',
request_date_time datetime not null default current_timestamp,
foreign key(receiver_id) references receivers(receiver_id)
);

-- donations
create table donations(
donation_id int primary key auto_increment,
donor_id int not null,
request_id int not null,
units_donated int not null,
donation_date_time datetime not null default current_timestamp,
foreign key(donor_id) references donors(donor_id),
foreign key(request_id) references blood_requests(request_id)
);

SHOW TABLES;
SELECT * FROM receivers;
SELECT * FROM donors;
