package ca.uqam.mgl7460_263.etude_cas.impl;

import ca.uqam.mgl7460_263.etude_cas.types.Commande;
import ca.uqam.mgl7460_263.etude_cas.types.FabriqueEtudeCas;
import ca.uqam.mgl7460_263.etude_cas.types.Facture;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FactureImpl implements Facture {

    /**
     * la commande dont je suis la facture
     */
    private Commande commande;

    /**
     * Le taux de réduction appliqué à la facture
     */
    private float tauxReduction = 0;

    /**
     * le montant de la facture. Mémorisé, pour des
     * raisons d'efficacité, mais recalculé si des
     * modifications l'invalident.
     */
    private float montantFacture = 0;

    /**
     * total des paiements effectués à date
     */
    private float totalPaiements = 0f;

    /**
     * le boolean qui indique si le montant de la facture
     * est à jour. Initialisé à faux. Mis à true, lors d'un
     * calcul de montant. Mise à faux par les opérations qui
     * invalident le montant de la facture déjà calculé
     */
    private boolean montantFactureAJour = false;

    /**
     * lignesFactures: même chose que LigneProduit, avec
     * le prix unitaire et le prix total en plus
     */
    private List<LigneFacture> lignesFacture;

    /**
     * Méthode pour la création d'une facture pour une commande
     * @param commande
     */
    public FactureImpl(Commande commande) {
        this.commande = commande;
        this.lignesFacture = new ArrayList<>();
        commande.getLigneProduits().forEachRemaining(ligneProduit -> {
            int quantite = ligneProduit.quantite();
            float prixUnitaire = ligneProduit.produit().getPrixUnitaire();
            LigneFacture ligneFacture = new LigneFacture(ligneProduit.produit(),quantite,prixUnitaire, quantite*prixUnitaire);
            this.lignesFacture.add(ligneFacture);
        });
    }

    @Override
    public Commande getCommande() {
        return commande;
    }

    @Override
    public float getMontant() {
        if (montantFactureAJour) {return montantFacture;}
        float montantAvantReduction = commande.getPrixListeAvantTaxes();
        montantFacture = montantAvantReduction * (1-tauxReduction)*(1+ FabriqueEtudeCas.TAUX_TPS)*(1+FabriqueEtudeCas.TAUX_TVQ);
        this.montantFactureAJour = true;
        return montantFacture;
    }

    @Override
    public float getTauxReduction() {
        return tauxReduction;
    }

    @Override
    public void setTauxReduction(float tauxReduction) {
        this.tauxReduction = tauxReduction;
        this.invalideMontantFacture();
    }

    @Override
    public boolean factureAJour() {
        return montantFactureAJour;
    }

    @Override
    public void ajouterLigneFacture(LigneFacture ligneFacture) {
        lignesFacture.add(ligneFacture);
        this.invalideMontantFacture();
    }

    @Override
    public void retirerLigneFacture(LigneFacture ligneFacture) {
        lignesFacture.remove(ligneFacture);
        this.invalideMontantFacture();
    }

    @Override
    public void invalideMontantFacture() {
        this.montantFactureAJour = false;
    }

    @Override
    public Iterator<LigneFacture> getLignesFacture() {
        return lignesFacture.iterator();
    }

    @Override
    public void effectuerPaiement(float paiement) {
        totalPaiements += paiement;
    }

    @Override
    public boolean facturePayee() {
        return totalPaiements >= getMontant();
    }

    @Override
    public float getTotalPaiements() {
        return totalPaiements;
    }
}
