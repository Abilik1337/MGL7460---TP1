package ca.uqam.mgl7460_263.etude_cas.types;

public record LigneProduit (Produit produit, int quantite){

    public String toString() {
        return "Produit: " + produit.getNom() + ", Quantité: " + quantite;
    }

}
