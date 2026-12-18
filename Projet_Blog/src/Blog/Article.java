package Blog;

import java.util.ArrayList;
import java.util.List;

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

	private List<Commentaire> commentaires = new ArrayList<>();
	private List<Note> notes = new ArrayList<>();

	public void ajouterCommentaire(Commentaire c) {
		commentaires.add(c);
	}

	public void ajouterNote(Note n) {
		notes.add(n);
	}

	// ===== Ajouts pour la base de données =====
	private int id; // numéro de l'article dans la base

	public Article(int id, String titre, String contenu, int date, Boolean publication, String auteur) {
		this.id = id;
		this.titre = titre;
		this.contenu = contenu;
		this.date = date;
		this.publication = publication;
		this.auteur = auteur;
	}

	public int getId() { return id; }
	public String getTitre() { return titre; }
	public String getContenu() { return contenu; }
	public int getDate() { return date; }
	public Boolean getPublication() { return publication; }
	public String getAuteur() { return auteur; }
	public List<Commentaire> getCommentaires() { return commentaires; }
	public List<Note> getNotes() { return notes; }
	public void setPublication(Boolean publication) { this.publication = publication; }
}
