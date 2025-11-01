package ca.qc.cmaisonneuve.amp.tp1.catalogue.arbre;

import ca.qc.cmaisonneuve.amp.tp1.catalogue.Chanson;

class Noeud {
    private Chanson chanson;
    private Noeud gauche;
    private Noeud droite;

    public Noeud(Chanson chanson) {
        this.chanson = chanson;
    }

    public Chanson getChanson() {
        return chanson;
    }

    public Noeud getGauche() {
        return gauche;
    }

    public Noeud getDroite() {
        return droite;
    }

    public void setChanson(Chanson chanson) {
        this.chanson = chanson;
    }

    public void setGauche(Noeud gauche) {
        this.gauche = gauche;
    }

    public void setDroite(Noeud droite) {
        this.droite = droite;
    }
}
