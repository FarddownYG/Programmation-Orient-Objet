package Blog;

import java.util.ArrayList;
import java.util.List;

public class Visiteur {
	private List<Commentaire> commentaire = new ArrayList<>();
	private List<Note> note = new ArrayList<>();

	public void consulter(Article a) {
		a.afficher();
	}

	public void commenter(Article a, Commentaire c) {
		commentaire.add(c);
		a.ajouterCommentaire(c);
	}

	public void noter(Article a, Note n) {
		note.add(n);
		a.ajouterNote(n);
	}
}
