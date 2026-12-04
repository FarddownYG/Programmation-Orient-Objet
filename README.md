# Programmation Orientée Objet — Blog (Java) Yanis Gely - Ruben Cohen

Modélisation orientée objet d'un blog en Java : articles, commentaires, notes et visiteurs.

## Structure

```
Blog/
├── Article.java
├── Commentaire.java
├── Note.java
└── Visiteur.java
```

Package Java : `Blog`.

## Classes

### `Article`
| Attribut | Type |
|---|---|
| `titre` | `String` |
| `contenu` | `String` |
| `date` | `int` |
| `publication` | `Boolean` |
| `auteur` | `String` |

Méthodes :
- `afficher()`
- `ajouterCommentaire(Commentaire)`
- `ajouterNote(Note)`

### `Commentaire`
| Attribut | Type |
|---|---|
| `pseudo` | `String` |
| `texte` | `String` |
| `date` | `int` |

### `Note`
| Attribut | Type |
|---|---|
| `moyenne` | `float` |

### `Visiteur`
| Attribut | Type |
|---|---|
| `commentaire` | `List<Commentaire>` |
| `note` | `List<Note>` |

Méthodes :
- `consulter(Article)`
- `commenter(Article, Commentaire)`
- `noter(Article, Note)`

## Relations

- Un **Visiteur** consulte, commente et note des **Articles**.
- Un **Article** reçoit des **Commentaires** et des **Notes**.
