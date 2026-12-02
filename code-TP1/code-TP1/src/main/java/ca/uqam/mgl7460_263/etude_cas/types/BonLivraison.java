package ca.uqam.mgl7460_263.etude_cas.types;

import java.util.Iterator;

public interface BonLivraison {

    /**
     * retourne le contenu du bon de livraison. Dans la mesure de la
     * disponibilité de l'inventaire (si on fait cette vérification),
     * c'est identique au contenu de la commande
     * @return
     */
    public Iterator<LigneProduit> getLigneProduits();

    /**
     * La commande pour laquelle on fait la livraison
     * @return
     */
    public Commande getCommande();

    /**
     * La facture correspondant à la commande associée
     * @return
     */
    public Facture getFacture();

    /**
     * Le client
     * @return
     */
    public Client getClient();

    /**
     * Retourne l'adresse de livraison. Par defaut, c'est l'adresse
     * du client, mais celle-ci peut être "modifiée" (overridden)
     * en appelant la method setAdresseLivraison
     * @return
     */
    public String getAdresseLivraison();

    /**
     * Spécifie l'adresse de livraison, quand on ne veut pas livrer
     * à l'adresse du client.
     *
     * @param adresseLivraison
     */
    public void setAdresseLivraison(String adresseLivraison);
}
