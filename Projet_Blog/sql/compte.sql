-- À lancer une seule fois (en root) : le compte utilisé par le programme Java
CREATE USER IF NOT EXISTS 'blog_user'@'localhost' IDENTIFIED BY 'Blog_7f53a1327a18';
GRANT SELECT, INSERT, UPDATE, DELETE ON blog.* TO 'blog_user'@'localhost';
