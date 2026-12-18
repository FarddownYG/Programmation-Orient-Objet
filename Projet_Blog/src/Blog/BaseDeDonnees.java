package Blog;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BaseDeDonnees {

	// Les informations pour se connecter à MySQL
	static String url = "jdbc:mysql://localhost:3306/blog";
	static String utilisateur = "blog_user";
	static String motDePasse = "Blog_7f53a1327a18";

	// Ouvre la connexion avec la base
	public static Connection connexion() throws SQLException {
		return DriverManager.getConnection(url, utilisateur, motDePasse);
	}

	// Lit les articles publiés, avec leurs commentaires et leurs notes
	public static List<Article> lireArticles() throws SQLException {
		List<Article> articles = new ArrayList<>();
		Connection cnx = connexion();

		// 1. Les articles
		PreparedStatement ps = cnx.prepareStatement("SELECT * FROM article WHERE publication = TRUE");
		ResultSet rs = ps.executeQuery();
		while (rs.next()) {
			Article a = new Article(rs.getInt("id_article"), rs.getString("titre"), rs.getString("contenu"),
					rs.getInt("date"), rs.getBoolean("publication"), rs.getString("auteur"));
			articles.add(a);
		}

		for (Article a : articles) {
			// 2. Les commentaires de l'article
			ps = cnx.prepareStatement("SELECT * FROM commentaire WHERE id_article = ?");
			ps.setInt(1, a.getId());
			rs = ps.executeQuery();
			while (rs.next()) {
				Commentaire c = new Commentaire(rs.getString("pseudo"), rs.getString("texte"), rs.getInt("date"));
				a.ajouterCommentaire(c);
			}

			// 3. Les notes de l'article
			ps = cnx.prepareStatement("SELECT * FROM note WHERE id_article = ?");
			ps.setInt(1, a.getId());
			rs = ps.executeQuery();
			while (rs.next()) {
				Note n = new Note(rs.getFloat("moyenne"));
				a.ajouterNote(n);
			}
		}

		cnx.close();
		return articles;
	}

	// Enregistre un commentaire dans la base
	public static void ajouterCommentaire(Article a, Commentaire c) throws SQLException {
		Connection cnx = connexion();
		PreparedStatement ps = cnx.prepareStatement(
				"INSERT INTO commentaire (pseudo, texte, date, id_article) VALUES (?, ?, ?, ?)");
		ps.setString(1, c.getPseudo());
		ps.setString(2, c.getTexte());
		ps.setInt(3, c.getDate());
		ps.setInt(4, a.getId());
		ps.executeUpdate();
		cnx.close();
	}

	// Enregistre une note dans la base
	public static void ajouterNote(Article a, Note n) throws SQLException {
		Connection cnx = connexion();
		PreparedStatement ps = cnx.prepareStatement("INSERT INTO note (moyenne, id_article) VALUES (?, ?)");
		ps.setFloat(1, n.getMoyenne());
		ps.setInt(2, a.getId());
		ps.executeUpdate();
		cnx.close();
	}
}
