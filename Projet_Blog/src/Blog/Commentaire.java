package Blog;

public class Commentaire {
	private String pseudo;
	private String texte;
	private int date;

	// ===== Ajouts pour la base de données =====
	public Commentaire(String pseudo, String texte, int date) {
		this.pseudo = pseudo;
		this.texte = texte;
		this.date = date;
	}

	public String getPseudo() { return pseudo; }
	public String getTexte() { return texte; }
	public int getDate() { return date; }
}
