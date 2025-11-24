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
        Noeud toAdd = new Noeud(chanson);
        if (tete == null && queue == null) {
            tete = toAdd;
            queue = toAdd;
            return;
        }
        queue.setSuivant(toAdd);
        toAdd.setPrecedent(queue);
        queue = toAdd;
    }

    @Override
    public Chanson rechercher(int duree) {
        if (tete == null)
            return null;
        Noeud search = tete;
        while (search.getSuivant() != null) {
            if (search.getChanson().duree() == duree) {
                return search.getChanson();
            }
            search = search.getSuivant();
        }
        return null;
    }

    @Override
    public void supprimer(int duree) {
        if (tete == null)
            return ;
        Noeud search = tete;
        while (search != null) {
            if (search.getChanson().duree() == duree) {
                if (search.getPrecedent() != null)
                    search.getPrecedent().setSuivant(search.getSuivant());
                else {
                    tete = search.getSuivant();
                }
                if (search.getSuivant() != null)
                    search.getSuivant().setPrecedent(search.getPrecedent());
                else {
                    queue = search.getPrecedent();
                }
                search.setSuivant(null);
                search.setPrecedent(null);
                return ;
            }
            search = search.getSuivant();
        }
    }

    @Override
    public void afficher(Ordre ordre) {
        if (tete == null)
            return ;
        Noeud inOrder = sort_list(ordre, tete.clone());
        while (inOrder != null) {
            System.out.println(inOrder.getChanson().titre() + " by " + inOrder.getChanson().artiste() + " | " + inOrder.getChanson().duree() + " seconds");
            inOrder = inOrder.getSuivant();
        }
    }

    private Noeud sort_list(Ordre ordre, Noeud tete) {
        if (tete == null || tete.getSuivant() == null) return tete;
        Noeud slowCount = tete;
        Noeud fastCount = tete;
        while (fastCount.getSuivant() != null && fastCount.getSuivant().getSuivant() != null) {
            slowCount = slowCount.getSuivant();
            fastCount = fastCount.getSuivant().getSuivant();
        }
        Noeud secondHalf = slowCount.getSuivant();
        secondHalf.setPrecedent(null);
        slowCount.setSuivant(null);

        Noeud left = sort_list(ordre, tete);
        Noeud right = sort_list(ordre, secondHalf);
        return merge(left, right, ordre);

    }

    private Noeud merge(Noeud left, Noeud right, Ordre ordre) {
        if (ordre == null) ordre = Ordre.CROISSANT;
        if (left == null) return right;
        if (right == null) return left;
        if ((ordre == Ordre.CROISSANT && left.getChanson().duree() < right.getChanson().duree()) || (ordre == Ordre.DECROISSANT && left.getChanson().duree() > right.getChanson().duree())) {
            left.setSuivant(merge(left.getSuivant(), right, ordre));
            left.getSuivant().setPrecedent(left);
            left.setPrecedent(null);
            return left;
        } else {
            right.setSuivant(merge(right.getSuivant(), left, ordre));
            right.getSuivant().setPrecedent(right);
            right.setPrecedent(null);
            return right;
        }
    }
}
