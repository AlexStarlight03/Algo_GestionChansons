package ca.qc.cmaisonneuve.amp.tp1;

import java.util.Random;
import java.util.Scanner;

import ca.qc.cmaisonneuve.amp.tp1.catalogue.Catalogue;
import ca.qc.cmaisonneuve.amp.tp1.catalogue.Chanson;
import ca.qc.cmaisonneuve.amp.tp1.catalogue.Ordre;
import ca.qc.cmaisonneuve.amp.tp1.catalogue.arbre.CatalogueBST;
import ca.qc.cmaisonneuve.amp.tp1.catalogue.liste.CatalogueListeDoublementChainee;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Catalogue catalogue = choisirImplémentation(scanner);

        int choix;
        do {
            afficherMenu();
            choix = scanner.nextInt();
            scanner.nextLine(); // Consommer le retour

            switch (choix) {
                case 1 -> ajouterChanson(scanner, catalogue);
                case 2 -> supprimerParDuree(scanner, catalogue);
                case 3 -> afficherCatalogue(scanner, catalogue);
                case 4 -> rechercherParDuree(scanner, catalogue);
                case 9 -> ajouterChansonsAleatoires(scanner, catalogue);
                case 0 -> System.out.println("Au revoir !");
                default -> System.out.println("Choix invalide.");
            }

        } while (choix != 0);
    }

    private static Catalogue choisirImplémentation(Scanner scanner) {
        System.out.println("Bienvenue dans le gestionnaire musical du DJ du Centre Bell !");
        System.out.println("Choisissez l'implémentation à utiliser :");
        System.out.println("1. Liste doublement chaînée");
        System.out.println("2. Arbre binaire de recherche (BST)");
        System.out.print("Votre choix : ");
        int choix = scanner.nextInt();
        scanner.nextLine(); // Consommer le retour

        return (choix == 1) ? new CatalogueListeDoublementChainee() : new CatalogueBST();
    }

    private static void afficherMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Ajouter une chanson");
        System.out.println("2. Supprimer une chanson d'une durée spécifique");
        System.out.println("3. Afficher les chansons (ordre croissant ou décroissant)");
        System.out.println("4. Rechercher une chanson par durée");
        System.out.println("9. Ajouter des chansons aléatoires");
        System.out.println("0. Quitter");
        System.out.print("Votre choix : ");
    }

    private static void ajouterChanson(Scanner scanner, Catalogue catalogue) {
        System.out.print("Titre : ");
        String titre = scanner.nextLine();
        System.out.print("Artiste : ");
        String artiste = scanner.nextLine();
        System.out.print("Durée (en secondes) : ");
        int duree = scanner.nextInt();
        scanner.nextLine();
        catalogue.ajouter(new Chanson(titre, artiste, duree));
    }

    private static void supprimerParDuree(Scanner scanner, Catalogue catalogue) {
        System.out.print("Durée à supprimer : ");
        int duree = scanner.nextInt();
        scanner.nextLine();
        catalogue.supprimer(duree);
    }

    private static void afficherCatalogue(Scanner scanner, Catalogue catalogue) {
        System.out.print("Ordre (1 = croissant, 2 = décroissant) : ");
        int ordre = scanner.nextInt();
        scanner.nextLine();
        if (ordre == 1) {
            catalogue.afficher(Ordre.CROISSANT);
        } else {
            catalogue.afficher(Ordre.DECROISSANT);
        }
    }

    private static void rechercherParDuree(Scanner scanner, Catalogue catalogue) {
        System.out.print("Durée de la chanson (en secondes) ? ");
        int duree = scanner.nextInt();
        scanner.nextLine();

        Chanson chanson = catalogue.rechercher(duree);

        System.out.println(chanson != null
                ? "Chanson trouvée : %s par %s (%d secondes)".formatted(chanson.titre(), chanson.artiste(),
                        chanson.duree())
                : "Aucune chanson trouvée!");
    }

    private static void ajouterChansonsAleatoires(Scanner scanner, Catalogue catalogue) {
        String[] titres = { "Beat Drop", "Goal Anthem", "Power Play", "Victory Lap", "Timeout Jam" };
        String[] artistes = { "DJ Habs", "Montreal Mix", "Ice Beats", "Stadium Sound", "Puck Masters" };
        Random rand = new Random();

        System.out.print("Combien de chansons aléatoires ? ");
        int nb = scanner.nextInt();
        scanner.nextLine();

        for (int i = 0; i < nb; i++) {
            String titre = titres[rand.nextInt(titres.length)] + " " + (i + 1);
            String artiste = artistes[rand.nextInt(artistes.length)];
            int duree = 30 + rand.nextInt(180); // Durée entre 30 et 210 secondes
            catalogue.ajouter(new Chanson(titre, artiste, duree));
        }

        System.out.println(nb + " chansons aléatoires ajoutées.");
    }
}