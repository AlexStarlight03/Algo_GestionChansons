package ca.qc.cmaisonneuve.amp.tp1.catalogue.liste;

import ca.qc.cmaisonneuve.amp.tp1.catalogue.Catalogue;
import ca.qc.cmaisonneuve.amp.tp1.catalogue.Chanson;
import ca.qc.cmaisonneuve.amp.tp1.catalogue.Ordre;

/**
 * Implémentation de Catalogue qui utilise une liste doublement chaînée comme
 * structure sous-jacente.
 */
public class CatalogueListeDoublementChainee implements Catalogue {

    /* Premier élément de la liste (tête de la liste) */
    private Noeud tete;

    /* Dernier élément de la liste (queue de la liste) */
    private Noeud queue;

    @Override
    public void ajouter(Chanson chanson) {
        // TODO Implémenter cette méthode
        // Comme notre interface ne permet pas l'ajout à une position précise, nous
        // assumerons ici que l'ajout se fait toujours à la fin de la liste
        throw new UnsupportedOperationException("Unimplemented method 'inserer'");
    }

    @Override
    public Chanson rechercher(int duree) {
        // TODO Implémenter cette méthode
        throw new UnsupportedOperationException("Unimplemented method 'rechercher'");
    }

    @Override
    public void supprimer(int duree) {
        // TODO Implémenter cette méthode
        throw new UnsupportedOperationException("Unimplemented method 'supprimer'");
    }

    @Override
    public void afficher(Ordre ordre) {
        // TODO Implémenter cette méthode
        // Comme notre liste conserve l'ordre d'ajout (on ajoute toujours à la fin),
        // elle n'est pas triée. L'appel de la méthode afficher() doit donc d'abord
        // effectuer un tri sur une copie de la liste (ne pas trier la liste originale),
        // puis afficher la liste dans l'ordre demandé (croissant ou décroissant)
        throw new UnsupportedOperationException("Unimplemented method 'afficher'");
    }
}
