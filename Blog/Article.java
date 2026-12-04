package Blog;

public class Article {
	private String titre;
	private String contenu;
	private int date;
	private Boolean publication;
	private String auteur;

	public void afficher() {
		System.out.println(titre + "par" + auteur);
		System.out.println(contenu);
	}

	public void ajouterCommentaire(Commentaire c) {
		commentaire.add(c);
	}

	public void ajouterNote(Note n) {
		note.add(n);
	}
}
