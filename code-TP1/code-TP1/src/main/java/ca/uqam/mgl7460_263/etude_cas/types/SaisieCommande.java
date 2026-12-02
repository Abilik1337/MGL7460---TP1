package ca.uqam.mgl7460_263.etude_cas.types;

import ca.uqam.mgl7460_263.types.clients.AnnonceurMQTT;

/**
 * Cette interface centralise les principales fonctions de création, modification, et
 * soumission de commande, à travers le site de vente en ligne. Donc, quand un-e acheteur-e
 * potentiel saisit des informations sur le site web, et appuie sur des boutons "submit", ou "save", etc.,
 * chaque bouton appelle l'une des fonctions décrites.
 *
 * Ça correspond plus ou moins à l'interface du service qui réagit (back-end) aux intéractions sur l'interface web
 */
public interface SaisieCommande extends AnnonceurMQTT {

    /**
     * Méthode qui génère (crée) un objet client à partir de données saisies dans l'interface graohique de l'application
     * imaginaire
     * @param nom
     * @param prenom
     * @param adresse
     * @param telephone
     * @return
     */
    public Client saisieClient(String nom, String prenom, String adresse, String telephone);

    /**
     * Méthode qui crée une commande vide pour un client donné. Vous pouvez voir ça comme la création d'un panier
     * et son association avec un client déjà identifié
     *
     * @param client
     * @return
     */
    public Commande creationCommande(Client client);

    /**
     * Ajouter produit en quantité donnée, à la commande passée en argument. Vous pouvez voir cela comme l'ajout
     * d'un produit à un panier, et la spécification du nombre d'examplaires commandés
     * @param commande
     * @param produit
     * @param quantite
     * @return
     */
    public Commande ajoutProduitCommande(Commande commande, Produit produit, int quantite);

    /**
     * Lorsqu'on retire un produit de la commande (du panier)
     * @param commande
     * @param produit
     * @return
     */
    public Commande supprimerProduitCommande(Commande commande, Produit produit);

    /**
     * méthode pour "soumettre" la commande déjè "accumulée". C'est l'équivalent de faire un "checkout" sur un site
     * de vente en ligne, une fois que vous avez finalisé le choix des items à commander, et leur quantité
     * @param commande
     */
    public void soumettreCommande(Commande commande);
}
