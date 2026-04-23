INSERT INTO app_user (name,email,password) VALUES
('vansh','anythin@gmail.com','anything'),
('Vansh','vanshpal@gmail.com','jskdfjsdf'),
('Aarav','aarav123@gmail.com','password123'),
('Ishita','ishita.kapoor@yahoo.com','ishita@2025'),
('Rohan','rohan.sharma@hotmail.com','rohan#pass'),
('Priya','priya.mehta@gmail.com','mypassword!'),
('Karan','karan.verma@outlook.com','vermaK@123'),
('Neha','neha.singh@gmail.com','nehaSingh$1'),
('Aditya','aditya99@gmail.com','adi*pass2025'),
('Simran','simran.kaur@yahoo.com','simran!321'),
('Manav','manav.tiwari@gmail.com','manav@tiwari'),
('Ananya','ananya.patel@hotmail.com','ananya#2024');


INSERT INTO user_roles values (1,'Rider'),
                              (2,'Rider'),
                              (3,'Driver'),
                              (4,'Rider'),
                              (5,'Driver'),
                              (6,'Rider'),
                              (7,'Driver'),
                              (8,'Rider'),
                              (9,'Driver'),
                              (10,'Rider'),
                              (11,'Driver'),
                              (12,'Rider');
INSERT INTO driver (user_id, rating, available, current_location) VALUES
(1,4.7,true,ST_GeomFromText('POINT(77.1025 28.7041)',4326)),
(2,4.2,true,ST_GeomFromText('POINT(72.8777 19.0760)',4326)),
(3,3.9,false,ST_GeomFromText('POINT(88.3639 22.5726)',4326)),
(4,4.8,true,ST_GeomFromText('POINT(77.5946 12.9716)',4326)),
(5,4.5,true,ST_GeomFromText('POINT(78.4867 17.3850)',4326)),
(6,3.7,false,ST_GeomFromText('POINT(75.8577 25.2138)',4326)),
(7,4.1,true,ST_GeomFromText('POINT(76.7794 30.7333)',4326)),
(8,4.9,true,ST_GeomFromText('POINT(80.9462 26.8467)',4326)),
(9,3.8,false,ST_GeomFromText('POINT(73.8567 18.5204)',4326)),
(10,4.6,true,ST_GeomFromText('POINT(75.7139 11.2588)',4326)),
(11,4.3,true,ST_GeomFromText('POINT(85.1376 25.5941)',4326));

INSERT INTO rider(rating,user_id) values(4.9,1);

INSERT INTO wallet(balance,user_id) values(100,1),
                          (200,2);

