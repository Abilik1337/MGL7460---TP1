package ca.uqam.mgl7460_263.etude_cas.impl;

import ca.uqam.mgl7460_263.etude_cas.types.CategorieClient;
import ca.uqam.mgl7460_263.etude_cas.types.Client;

public class ClientImpl implements Client {

    private static int NUMERO_CLIENT = 0;

    private String nom;
    private String prenom;
    private String adresse;
    private String adresseCourriel;
    private String telephone;
    private CategorieClient categorieClient;
    private String numeroClient;

    private void genererIDClient() {
        numeroClient = "CL" + ++NUMERO_CLIENT;
    }

    public ClientImpl(String nom, String prenom, String adresse) {
        this.genererIDClient();
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.categorieClient = CategorieClient.FirstTimer;
        this.adresseCourriel = adresse;
    }
    /**
     * numéro interne de client. Identifiant unique généré
     * par le système
     *
     * @return
     */
    @Override
    public String getNumeroClient() {
        return numeroClient;
    }

    /**
     * Retourne la catégorie du client pour, au besoin offrir un
     * traitement spécifique de ses commandes
     *
     * @return
     */
    @Override
    public CategorieClient getCategorieClient() {
        return categorieClient;
    }

    /**
     * Modifie la categorie du client
     *
     * @param categorieClient
     */
    @Override
    public void setCategorieClient(CategorieClient categorieClient) {
        this.categorieClient = categorieClient;
    }

    /**
     * nom de famille.
     *
     * @return
     */
    @Override
    public String getNom() {
        return nom;
    }

    /**
     * prenom
     *
     * @return
     */
    @Override
    public String getPrenom() {
        return prenom;
    }

    /**
     * adresse postale
     *
     * @return
     */
    @Override
    public String getAdresse() {
        return adresse;
    }

    /**
     * Modifie adresse
     *
     * @param adresse
     */
    @Override
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    /**
     * Adresse de courriel
     *
     * @return
     */
    @Override
    public String getAdresseCourriel() {
        return adresseCourriel;
    }

    /**
     * Modifie adresse de courriel
     *
     * @param adresseCourriel
     */
    @Override
    public void setAdresseCourriel(String adresseCourriel) {
        this.adresseCourriel = adresseCourriel;
    }

    /**
     * Numero de telephone
     *
     * @return
     */
    @Override
    public String getTelephone() {
        return telephone;
    }

    /**
     * Modifie numéro de téléphone
     *
     * @param telephone
     */
    @Override
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }
}
