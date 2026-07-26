# Générateur de PNJ – JDR

Générateur de personnages non-joueurs (PNJ) pour jeu de rôle sur table (type D&D), propulsé par l'API Claude (Anthropic). L'utilisateur décrit un personnage en langage naturel (apparence, background, forces, faiblesses, contexte), et l'application génère une fiche de personnage complète et cohérente (statistiques, compétences, capacités, équipement), exportée en PDF.

## Fonctionnement

```
Description (input utilisateur)
        ↓
PromptBuilder (construit le prompt à partir de la description)
        ↓
ClaudeApiClient (appel à l'API Anthropic)
        ↓
PNJParser (JSON brut → objet Java PNJ, via Jackson)
        ↓
PdfGenerator (objet PNJ → fiche PDF, via Apache PDFBox)
```

L'utilisateur ne saisit que quelques champs texte ; toute la génération des statistiques et du contenu narratif est déléguée au modèle Claude, avec un prompt structuré demandant une réponse JSON strictement typée.

## Stack technique

- **Java 21**
- **Maven** – gestion des dépendances
- **Jackson** (`jackson-databind`) – désérialisation JSON → objets Java (`@JsonCreator` / `@JsonProperty`)
- **Java HttpClient** (natif, Java 11+) – appel HTTP vers l'API Anthropic
- **Apache PDFBox 3** – génération du PDF de sortie
- **API Claude (Anthropic)** – génération du contenu du personnage

## Architecture du code

```
com.pnjgenerator
├── Description.java                # Données saisies par l'utilisateur (validation incluse)
├── Main.java                       # Point d'entrée : collecte Scanner + orchestration du pipeline
├── modelPNJ/
│   ├── PNJ.java                    # Modèle racine du personnage généré
│   ├── Caracteristiques.java       # Force, dextérité, constitution, intelligence, sagesse, charisme
│   ├── CaracteristiqueSecondaires.java  # PV, classe d'armure, initiative, vitesse
│   ├── Competences.java            # Les 18 compétences D&D
│   ├── Capacites.java              # Capacités spéciales (liste)
│   ├── Equipement.java             # Objets et équipement (liste)
│   └── FicheDescription.java       # Apparence, background, alliés, ennemis
└── services/
    ├── PromptBuilder.java          # Construit le prompt envoyé à Claude
    ├── ClaudeApiClient.java        # Appel HTTP à l'API Anthropic
    ├── PNJParser.java               # Parsing JSON → objet PNJ (Jackson)
    └── PdfGenerator.java            # Génération de la fiche PDF (PDFBox)
```

Chaque classe du modèle (`PNJ` et ses sous-objets) est annotée avec `@JsonCreator` / `@JsonProperty` pour permettre une désérialisation fiable et explicite du JSON renvoyé par l'API, plutôt que de dépendre d'un constructeur vide et de setters.

## Prérequis

- JDK 21 installé
- Maven installé (ou géré via IntelliJ)
- Une clé API Anthropic valide, avec des crédits disponibles sur le compte

## Configuration

La clé API n'est jamais stockée en dur dans le code. Elle est lue depuis une variable d'environnement :

```
ANTHROPIC_API_KEY=votre_cle_ici
```

**Sous IntelliJ** : Run → Edit Configurations → sélectionner la configuration `Main` → onglet "Modify options" → activer "Environment variables" → ajouter `ANTHROPIC_API_KEY`.

**En ligne de commande** :
```bash
export ANTHROPIC_API_KEY=votre_cle_ici   # Linux/Mac
set ANTHROPIC_API_KEY=votre_cle_ici      # Windows (cmd)
```

## Lancer le projet

```bash
mvn clean install
mvn exec:java -Dexec.mainClass="com.pnjgenerator.Main"
```

Ou directement depuis IntelliJ, en lançant la classe `Main`.

Le programme demande successivement :
- Apparence physique (obligatoire)
- Forces (optionnel)
- Faiblesses (optionnel)
- Background (obligatoire)
- Contexte d'apparition (optionnel)

Puis génère le fichier `fiche-pnj.pdf` à la racine du projet.

## Exemple de prompt généré

Le `PromptBuilder` demande explicitement à Claude de répondre avec un JSON structuré respectant le modèle de données Java (voir `PNJ.java` et ses sous-classes), avec des listes pour les capacités et l'équipement (plusieurs entrées possibles). Aucun texte ni balise Markdown n'est attendu autour du JSON — un nettoyage défensif est tout de même appliqué dans `PNJParser` au cas où l'API en ajouterait malgré l'instruction.

## Pistes d'amélioration

- Ajout d'un `StatsProcessor` pour filtrer les compétences à 0 avant génération du PDF
- Interface graphique (remplacement du `Scanner` par une UI)
- Gestion multi-page si le contenu dépasse une page A4
- Mise en page PDF plus riche (mise en forme visuelle type fiche de personnage)
- Tests unitaires sur la validation de `Description` et le parsing JSON

## Auteur

Projet personnel réalisé dans le cadre d'une reconversion vers le développement fullstack (Java/Spring Boot, JavaScript/Node.js).
