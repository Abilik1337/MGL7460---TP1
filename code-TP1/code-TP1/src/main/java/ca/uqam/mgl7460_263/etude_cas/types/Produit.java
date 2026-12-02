package ca.uqam.mgl7460_263.etude_cas.types;

public interface Produit {

    /**
     * code interne du produit, des fois appelé SKU dans le jargon
     * @return
     */
    public String getCode();

    /**
     * Nom du produit
     * @return
     */
    public String getNom();

    /**
     * sa description. Modifiable après la création du produit
     * @return
     */
    public String getDescription();

    /**
     * son prix unitaire. Modifiable après la creation du produit
     * @return
     */
    public float getPrixUnitaire();

    /**
     * modifie le prix unitaire
     * @param prixUnitaire
     */
    public void setPrixUnitaire(float prixUnitaire);

    /**
     * modifie la description du produit
     * @param description
     */
    public void setDescription(String description);

    /**
     * retourne la quantité du produit en inventaire
     * @return
     */
    public int getQuantiteInventaire();

    /**
     * Modifie la quantité du produit en inventaire.
     *
     * @param quantite
     */
    public void setQuantiteInventaire(int quantite);
}
