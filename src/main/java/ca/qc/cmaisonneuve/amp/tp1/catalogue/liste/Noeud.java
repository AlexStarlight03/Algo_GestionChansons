package ca.qc.cmaisonneuve.amp.tp1.catalogue.liste;

import java.util.HashMap;
import java.util.Map;

import ca.qc.cmaisonneuve.amp.tp1.catalogue.Chanson;

class Noeud implements Cloneable {
    private Chanson chanson;
    private Noeud suivant;
    private Noeud precedent;

    public Noeud(Chanson chanson) {
        this.chanson = chanson;
    }

    public Chanson getChanson() {
        return chanson;
    }

    public Noeud getSuivant() {
        return suivant;
    }

    public Noeud getPrecedent() {
        return precedent;
    }

    public void setChanson(Chanson chanson) {
        this.chanson = chanson;
    }

    public void setSuivant(Noeud suivant) {
        this.suivant = suivant;
    }

    public void setPrecedent(Noeud precedent) {
        this.precedent = precedent;
    }

    @Override
    public Noeud clone() {
        Map<Noeud, Noeud> clones = new HashMap<>();
        return cloneRecursif(this, clones);
    }

    private Noeud cloneRecursif(Noeud noeudCourant, Map<Noeud, Noeud> clones) {
        if (noeudCourant == null) {
            return null;
        }

        if (clones.containsKey(noeudCourant)) {
            return clones.get(noeudCourant);
        }

        Noeud copie = new Noeud(noeudCourant.getChanson());
        clones.put(noeudCourant, copie);

        copie.setSuivant(cloneRecursif(noeudCourant.getSuivant(), clones));
        if (copie.getSuivant() != null) {
            copie.getSuivant().setPrecedent(copie);
        }

        return copie;
    }

}
