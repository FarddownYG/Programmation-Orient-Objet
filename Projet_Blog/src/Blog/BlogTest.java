package Blog;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

// Tests unitaires : on vérifie que nos classes font bien ce qu'on attend.
// Ces tests n'utilisent pas la base de données.
public class BlogTest {

	@Test
	public void commenterAjouteLeCommentaireALArticle() {
		Article a = new Article(1, "Titre", "Contenu", 20261217, true, "Ruben");
		Visiteur v = new Visiteur();
		Commentaire c = new Commentaire("Ines", "Bravo !", 20261217);

		v.commenter(a, c);

		assertEquals(1, a.getCommentaires().size());
		assertEquals("Ines", a.getCommentaires().get(0).getPseudo());
	}

	@Test
	public void noterAjouteLaNoteALArticle() {
		Article a = new Article(1, "Titre", "Contenu", 20261217, true, "Ruben");
		Visiteur v = new Visiteur();

		v.noter(a, new Note(4));

		assertEquals(1, a.getNotes().size());
		assertEquals(4, a.getNotes().get(0).getMoyenne());
	}

	@Test
	public void administrateurPublieUnArticle() {
		Article a = new Article(3, "Brouillon", "Pas encore publié", 20261215, false, "Yanis");
		Administrateur admin = new Administrateur();

		assertFalse(a.getPublication());
		admin.publier(a);
		assertTrue(a.getPublication());
	}

	@Test
	public void administrateurPeutCommenterCommeUnVisiteur() {
		// Héritage : commenter() vient de la classe Visiteur
		Article a = new Article(1, "Titre", "Contenu", 20261217, true, "Ruben");
		Administrateur admin = new Administrateur();

		admin.commenter(a, new Commentaire("Admin", "Article validé", 20261217));

		assertEquals(1, a.getCommentaires().size());
	}
}
