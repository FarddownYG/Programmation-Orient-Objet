-- Base de données du blog
DROP DATABASE IF EXISTS blog;
CREATE DATABASE blog;
USE blog;

-- Une table par classe
CREATE TABLE article (
    id_article  INT PRIMARY KEY AUTO_INCREMENT,
    titre       VARCHAR(100),
    contenu     TEXT,
    date        INT,
    publication BOOLEAN,
    auteur      VARCHAR(50)
);

CREATE TABLE commentaire (
    id_commentaire INT PRIMARY KEY AUTO_INCREMENT,
    pseudo         VARCHAR(50),
    texte          TEXT,
    date           INT,
    id_article     INT,
    FOREIGN KEY (id_article) REFERENCES article(id_article)
);

CREATE TABLE note (
    id_note    INT PRIMARY KEY AUTO_INCREMENT,
    moyenne    FLOAT,
    id_article INT,
    FOREIGN KEY (id_article) REFERENCES article(id_article)
);

-- Des données pour tester
INSERT INTO article (titre, contenu, date, publication, auteur) VALUES
('Bienvenue sur le blog', 'Premier article : présentation du blog.', 20261201, TRUE, 'Ruben'),
('Apprendre Java en 5 étapes', 'Variables, conditions, boucles, fonctions et classes.', 20261208, TRUE, 'Yanis'),
('Brouillon : les bases de données', 'Article pas encore publié.', 20261215, FALSE, 'Yanis');

INSERT INTO commentaire (pseudo, texte, date, id_article) VALUES
('Lea', 'Super initiative !', 20261202, 1),
('Hugo', 'Très clair, merci.', 20261209, 2),
('Ines', 'Tu pourrais ajouter des exercices ?', 20261210, 2);

INSERT INTO note (moyenne, id_article) VALUES
(5, 1),
(4, 1),
(4, 2),
(3, 2);
