package ca.qc.cmaisonneuve.amp.tp1.catalogue.arbre;

import ca.qc.cmaisonneuve.amp.tp1.catalogue.Catalogue;
import ca.qc.cmaisonneuve.amp.tp1.catalogue.Chanson;
import ca.qc.cmaisonneuve.amp.tp1.catalogue.Ordre;

/**
 * Implémentation du Catalogue qui utilise un arbre de recherche binaire (Binary
 * Search Tree - BST) comme structure sous-jacente.
 */
public class CatalogueBST implements Catalogue {

    /* Noeud à la racine de l'arbre */
    private Noeud racine;

    @Override
    public void ajouter(Chanson chanson) {
        // TODO Implémenter cette méthode.
        // Dans un BST, il s'agira d'une opération d'insertion, car la nouvelle chanson
        // devra être ajoutée selon les règles d'insertion d'un BST.
        throw new UnsupportedOperationException("Unimplemented method 'inserer'");
    }

    @Override
    public Chanson rechercher(int duree) {
        // TODO Implémenter cette méthode.
        throw new UnsupportedOperationException("Unimplemented method 'rechercherParDuree'");
    }

    @Override
    public void supprimer(int duree) {
        // TODO Implémenter cette méthode.
        throw new UnsupportedOperationException("Unimplemented method 'supprimerParDuree'");
    }

    @Override
    public void afficher(Ordre ordre) {
        // TODO Implémenter cette méthode.
        // Dans un BST, ceci correspond à parcourir l'arbre de l'une des façons standard
        // de parcours d'un BST (et son inverse, pour l'ordre décroissant).
        throw new UnsupportedOperationException("Unimplemented method 'afficherCatalogue'");
    }
}
