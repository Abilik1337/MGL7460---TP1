package ca.uqam.mgl7460_263.etude_cas.impl;

import ca.uqam.mgl7460_263.etude_cas.types.BonLivraison;
import ca.uqam.mgl7460_263.etude_cas.types.Commande;
import ca.uqam.mgl7460_263.etude_cas.types.Facture;
import ca.uqam.mgl7460_263.etude_cas.types.TraitementCommande;
import ca.uqam.mgl7460_263.impl.clients.AbonneMQTTImpl;

public class TraitementCommandeImpl extends AbonneMQTTImpl implements TraitementCommande {
    @Override
    public Facture genererFacture(Commande commande, float... tauxReduction) {
        Facture facture = commande.genererFacture();
        if (tauxReduction != null && tauxReduction.length > 0) {facture.setTauxReduction(tauxReduction[0]);}
        return facture;
    }

    @Override
    public float reCalculerMontantFacture(Facture facture) {
        facture.invalideMontantFacture();
        return facture.getMontant();
    }

    @Override
    public BonLivraison mettreAJourBonLivraison(BonLivraison bonLivraison) {
        return genererBonLivraison(bonLivraison.getCommande());
    }

    @Override
    public BonLivraison genererBonLivraison(Commande commande) {
        BonLivraison bonLivraison = commande.genererBonLivraison();
        return bonLivraison;
    }
}
