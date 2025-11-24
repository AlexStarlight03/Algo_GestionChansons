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
        if (racine == null) {
            racine = new Noeud(chanson);
            return;
        }
        insert(racine, chanson);
    }

    private Noeud insert(Noeud current, Chanson chanson) {
        if (current == null) {
            return new Noeud(chanson);
        }

        if (chanson.duree() < current.getChanson().duree())
            current.setGauche(insert(current.getGauche(), chanson));
        else
            current.setDroite(insert(current.getDroite(), chanson));
        return current;
    }

    @Override
    public Chanson rechercher(int duree) {
        if (racine == null)
            return null;
        Noeud current = racine;
        Noeud search = bst_search(current, duree);
        if (search != null)
            return search.getChanson();
        return null;
    }

    private Noeud bst_search(Noeud current, int duree) {
        if (current == null)
            return null;
        if (current.getChanson().duree() == duree) {
            return current;
        }
        if (duree < current.getChanson().duree())
            return bst_search(current.getGauche(), duree);
        else
            return bst_search(current.getDroite(), duree);
    }

    @Override
    public void supprimer(int duree) {
        this.racine = supprimerRec(racine, duree);
    }

    private Noeud supprimerRec(Noeud current, int duree) {
        if (current == null) {
            return current;
        }
        if (duree < current.getChanson().duree()) {
            current.setGauche(supprimerRec(current.getGauche(), duree));
        }
        else if (duree > current.getChanson().duree()){
            current.setDroite(supprimerRec(current.getDroite(), duree));
        }
        else {
            if (current.getGauche() == null) {
                return current.getDroite();
            }
            else if (current.getDroite() == null) {
                return current.getGauche();
            }
            current.setChanson(getValeurMin(current.getDroite()));
            current.setDroite(supprimerRec(current.getDroite(), current.getChanson().duree()));
        }
        return current;

    }

    private Chanson getValeurMin(Noeud noeud) {
        Chanson minLenChanson = noeud.getChanson();
        while (noeud.getGauche() != null) {
            minLenChanson = noeud.getGauche().getChanson();
            noeud = noeud.getGauche();
        }
        return minLenChanson;
    }

    @Override
    public void afficher(Ordre ordre) {
        if (racine == null)
            return;
        if (ordre == Ordre.DECROISSANT)
            showDecroissant(racine);
        else
            showCroissant(racine);
    }

    private void showCroissant(Noeud current) {
        if (current.getGauche() != null)
            showCroissant(current.getGauche());
        System.out.println(current.getChanson().titre() + " by " + current.getChanson().artiste() + " | " + current.getChanson().duree() + " seconds");
        if (current.getDroite() != null)
            showCroissant(current.getDroite());
    }

    private void showDecroissant(Noeud current) {
        if (current.getDroite() != null)
            showDecroissant(current.getDroite());
        System.out.println(current.getChanson().titre() + " by " + current.getChanson().artiste() + " | " + current.getChanson().duree() + " seconds");
        if (current.getGauche() != null)
            showDecroissant(current.getGauche());
    }
}
