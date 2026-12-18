package Blog;

// Héritage : un Administrateur EST un Visiteur (extends).
// Il reçoit les méthodes de Visiteur : consulter, commenter et noter,
// et il a en plus sa propre méthode : publier.
public class Administrateur extends Visiteur {

	// Publie un article (il devient visible sur le blog)
	public void publier(Article a) {
		a.setPublication(true);
	}
}
