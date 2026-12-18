-- Commandes MySQL du cours (pages 124 a 134), avec user -> student
-- Ouvrir MySQL dans le terminal / CMD :   mysql -u root -p

-- 1) Creer la base de donnees (page 125)
create database mydatabase;

-- 2) Afficher les bases de donnees (page 126)
show databases;

-- 3) Voir le port de MySQL (page 127)
show variables like 'port';

-- 4) Utiliser la base (page 129)
use mydatabase;

-- 5) Afficher les tables (page 130) : vide au debut
show tables;

-- >>> Maintenant lance l'application Spring Boot : la table student est creee automatiquement (page 131)

-- 6) Revoir les tables, puis la structure de la table (pages 130 et 132)
show tables;
describe student;

-- 7) La table est vide (page 133)
select * from student;

-- 8) Inserer des lignes (page 134)
insert into student (id, first_name, second_name, phone, email)
values
(13, 'Ali', 'Benali', '+155555555', 'a.benali@demo.com'),
(25, 'Amin', 'Hachmi', '+155555556', 'a.hachmi@demo.com'),
(31, 'Khaled', 'El-Masri', '+155555557', 'k.elmasri@demo.com'),
(41, 'Lina', 'Saidi', '+155555558', 'l.saidi@demo.com'),
(57, 'Hassan', 'Gharbi', '+155555559', 'h.gharbi@demo.com');

-- 9) Revoir les lignes (page 135)
select * from student;
