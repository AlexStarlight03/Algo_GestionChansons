package ca.qc.cmaisonneuve.amp.tp1.catalogue;

/**
 * Interface qui représente le contrat d'un catalogue. Elle définit tous les
 * comportement requis pour qu'une implémentation de Catalogue puisse être
 * utilisable dans le contexte du TP.
 */
public interface Catalogue {

    /**
     * Ajoute une chanson dans le catalogue.
     * 
     * @param chanson la chanson à ajouter.
     */
    void ajouter(Chanson chanson);

    /**
     * Recherche une chanson dans le catalogue. Dans le cas présent, la durée est ce
     * qui nous intéresse. Cette méthode permet donc la recherche par durée.
     * 
     * @param duree la durée de la chanson recherchée, en secondes.
     * @return la première chanson trouvée dans le catalogue qui correspond à la
     *         durée recherchée.
     */
    Chanson rechercher(int duree);

    /**
     * Supprime une chanson du catalogue. Dans le cas présent, les titres et les
     * artistes importent peu; c'est vraiment la durée qui nous intéresse. Ainsi,
     * cette méthode permet de supprimer toutes les chansons qui ont la durée
     * spécifiée, par exemple pour les cas où une durée n'est plus requise.
     * 
     * @param duree
     */
    void supprimer(int duree);

    /**
     * Affiche toutes les chansons du catalogue dans l'ordre choisi. Si l'ordre est
     * <code>null</code>, on assume l'ordre croissant.
     * 
     * @param ordre l'ordre (Ordre.CROISSANT ou Ordre.DECROISSANT). Si l'ordre est
     *              <code>null</code>, on assume l'ordre croissant.
     */
    void afficher(Ordre ordre);
}
