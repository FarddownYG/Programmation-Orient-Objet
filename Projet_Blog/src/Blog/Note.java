package Blog;

public class Note {
	private float moyenne;

	// ===== Ajouts pour la base de données =====
	public Note(float moyenne) {
		this.moyenne = moyenne;
	}

	public float getMoyenne() { return moyenne; }
}
