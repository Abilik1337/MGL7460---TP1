package ca.uqam.mgl7460_263.etude_cas.types;


import ca.uqam.mgl7460_263.etude_cas.impl.FabriqueEtudeCasImpl;

import java.util.Iterator;

public interface FabriqueEtudeCas {

    /**
     * Tauxc de TPS
     */
    public static float TAUX_TPS = 0.05f;

    /**
     * Taux de TVQ à appliquer sur le montant taxé déjà avec la TPS
     */
    public static float TAUX_TVQ = 0.0975f;


    /**
     * Méthode statique pour retourner un singleton de la fabrique
     * @return
     */
    public static FabriqueEtudeCas getSingleton() {
            return FabriqueEtudeCasImpl.getSingleton();
    }

    /**
     * Retourne "une instance du service de saisie de commande". Ce n'est pas un singleton
     *
     * Une application peut manipuler plusieurs instances de SaisieCommande.
     * @return
     */
    public SaisieCommande getSaisieCommande();

    /**
     *  Retourne "une instance du service TraitementCommande". Ce n'est pas un singleton
     * @return
     */
    public TraitementCommande getTraitementCommande();

    /**
     * retourner un nouveau client ayant les attributs spécifiés en paramètre. Cette méthode doit insérer le client dans un index
     * propre à la Fabriqaue, permettant d'aller chercher un client en spécifiant son ID
     * @param nom
     * @param prenom
     * @param adresse
     * @param adresseCourriel
     * @param telephone
     * @return
     */
    public Client creerClient(String nom, String prenom, String adresse, String adresseCourriel, String telephone);

    /**
     * Retourne le client ayant idClient comme identificateur. Noter que ces identificateurs doivent être générés
     * automatiquement par la c lasse d'implantation de Client
     * @param idClient
     * @return
     */
    public Client getClientAvecID(String idClient);

    /**
     * Créer une commande pour le client passé en paramètre. Cette méthode devrait, par la même occasion,
     * insérer la commande dans un index propre à la Fabrique, qui permettra de chercher une commande
     * par son identification--lequel est généré automatiquement par la classe d'implantation de Commande
     *
     * @param client
     * @return
     */
    public Commande creerCommande(Client client);

    /**
     * Retourne la commande ayant comme identificateur (automatiquement généré) l'argument.
     * @param idCommande
     * @return
     */
    public Commande getCommandeAvecID(String idCommande);

    /**
     * Créer produit avec les attributs spécifiès en paramètres, et insérer le produit dans
     * un index propre à la Fabrique, permettant de le chercher avec la valeur de cet identification
     * par la suite (méthode suivante)
     * @param nom
     * @param description
     * @param prixUnitaire
     * @return
     */
    public Produit creerProduit(String nom, String description, float prixUnitaire);

    /**
     * Va chercher (dans l'index) le produit ayant la c lé "ideProduit" dans l'index ...
     * @param idProduit
     * @return
     */
    public Produit getProduitAvecID(String idProduit);

    /**
     * Retourner la liste de commandes créées par cette Fabrique (qui sont, en princioe,
     * emmagasinées dans l'index prévu à cet effet)
     * @return
     */
    public Iterator<Commande> getCommandes();

    /**
     * Retourner la liste de produits créés par cette Fabrique (qui sont, en princioe,
     * emmagasinées dans l'index prévu à cet effet)
     *
     * @return
     */
    public Iterator<Produit> getProduits();

    /**
     * Retourner la liste de clients créés par cette Fabrique (qui sont, en princioe,
     * emmagasinées dans l'index prévu à cet effet)
     *
     * @return
     */
    public Iterator<Client> getClients();

    /**
     * Créer une facture pour la commande passée en paramètre. Les Factures ne sont pas
     * insérées dans un index
     *
     * @param commande
     * @return
     */
    public Facture creerFacturePourCommande(Commande commande);

    /**
     * Créer un bon de livraison pour la commande passée en paramètres. Les BonLivraison ne
     * sobnt pas insérés dans un index
     * @param commande
     * @return
     */
    public BonLivraison creerBonLivraisonPourCommande(Commande commande);
}
