package Blog;

import java.sql.SQLException;
import java.util.List;

public class Main {

	public static void main(String[] args) throws SQLException {
		// 1. On lit les articles dans la base
		List<Article> articles = BaseDeDonnees.lireArticles();
		Article premier = articles.get(0);
		Visiteur visiteur = new Visiteur();

		// 2. Le visiteur commente le premier article
		Commentaire c = new Commentaire("Ines", "Merci pour ce blog !", 20261217);
		visiteur.commenter(premier, c);
		BaseDeDonnees.ajouterCommentaire(premier, c);

		// 3. Le visiteur note le premier article
		Note n = new Note(5);
		visiteur.noter(premier, n);
		BaseDeDonnees.ajouterNote(premier, n);

		// 4. Le visiteur consulte les articles
		for (Article a : articles) {
			visiteur.consulter(a);
			for (Commentaire com : a.getCommentaires()) {
				System.out.println("  - " + com.getPseudo() + " : " + com.getTexte());
			}
			System.out.println("  " + a.getNotes().size() + " note(s)\n");
		}
	}
}
