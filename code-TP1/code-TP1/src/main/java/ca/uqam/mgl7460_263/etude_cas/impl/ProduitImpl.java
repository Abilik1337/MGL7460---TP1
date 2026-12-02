package ca.uqam.mgl7460_263.etude_cas.impl;

import ca.uqam.mgl7460_263.etude_cas.types.Produit;

public class ProduitImpl implements Produit {

    private static int COMPTEUR_PRODUIT=0;


    private String code;

    private String nom;

    private String description;

    private float prixUnitaire;

    private int quantiteInventaire;

    private void genererCode() {
        this.code = "PR" + ++COMPTEUR_PRODUIT;
    }

    public ProduitImpl(String nom, String description) {
        genererCode();
        this.nom = nom;
        this.description = description;
    }

    public ProduitImpl(String nom, String description, float prixUnitaire) {
        this(nom, description);
        this.prixUnitaire = prixUnitaire;
    }

    /**
     * code interne du produit, des fois appelé SKU dans le jargon
     *
     * @return
     */
    @Override
    public String getCode() {
        return code;
    }

    /**
     * Nom du produit
     *
     * @return
     */
    @Override
    public String getNom() {
        return nom;
    }

    /**
     * sa description. Modifiable après la création du produit
     *
     * @return
     */
    @Override
    public String getDescription() {
        return description;
    }

    /**
     * son prix unitaire. Modifiable après la creation du produit
     *
     * @return
     */
    @Override
    public float getPrixUnitaire() {
        return prixUnitaire;
    }

    /**
     * modifie le prix unitaire
     *
     * @param prixUnitaire
     */
    @Override
    public void setPrixUnitaire(float prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    /**
     * modifie la description du produit
     *
     * @param description
     */
    @Override
    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public int getQuantiteInventaire() {
        return this.quantiteInventaire;
    }

    @Override
    public void setQuantiteInventaire(int quantite) {
        this.quantiteInventaire = quantite;
    }
}
