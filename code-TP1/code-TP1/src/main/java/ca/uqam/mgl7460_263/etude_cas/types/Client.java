package ca.uqam.mgl7460_263.etude_cas.types;

public interface Client {

    /**
     * numéro interne de client. Identifiant unique généré
     * par le système
     * @return
     */
    public String getNumeroClient();

    /**
     * Retourne la catégorie du client pour, au besoin offrir un
     * traitement spécifique de ses commandes
     * @return
     */
    public CategorieClient getCategorieClient();

    /**
     * Modifie la categorie du client
     * @param categorieClient
     */
    public void setCategorieClient(CategorieClient categorieClient);

    /**
     * nom de famille.
     * @return
     */
    public String getNom();

    /**
     * prenom
     * @return
     */
    public String getPrenom();

    /**
     * adresse postale
     * @return
     */
    public String getAdresse();

    /**
     * Modifie adresse
     * @param adresse
     */
    public void setAdresse(String adresse);

    /**
     * Adresse de courriel
     * @return
     */
    public String getAdresseCourriel();

    /**
     * Modifie adresse de courriel
     * @param adresseCourriel
     */
    public void setAdresseCourriel(String adresseCourriel);

    /**
     * Numero de telephone
     * @return
     */
    public String getTelephone();

    /**
     * Modifie numéro de téléphone
     * @param telephone
     */
    public void setTelephone(String telephone);
}
