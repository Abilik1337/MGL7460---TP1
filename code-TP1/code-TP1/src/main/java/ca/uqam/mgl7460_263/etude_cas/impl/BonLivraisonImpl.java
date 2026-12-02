package ca.uqam.mgl7460_263.etude_cas.impl;

import ca.uqam.mgl7460_263.etude_cas.types.*;

import java.util.HashMap;
import java.util.Iterator;

public class BonLivraisonImpl implements BonLivraison {

    private Commande commande;

    private HashMap<Produit,LigneProduit> contenu;

    private String adresseLivraison;

    public BonLivraisonImpl(Commande commande) {
        this.commande = commande;
        this.contenu = new HashMap<>();
        commande.getLigneProduits().forEachRemaining(ligne -> {
            Produit prod = ligne.produit();
            LigneProduit lp = new LigneProduit(prod,  ligne.quantite());
            contenu.put(prod, lp);
        });
    }

    @Override
    public Iterator<LigneProduit> getLigneProduits() {
        return contenu.values().iterator();
    }

    @Override
    public Commande getCommande() {
        return commande;
    }

    @Override
    public Facture getFacture() {
        return commande.getFacture();
    }

    @Override
    public Client getClient() {
        return commande.getClient();
    }

    @Override
    public String getAdresseLivraison() {
        if (adresseLivraison == null) {
            adresseLivraison = getClient().getAdresse();
        }
        return adresseLivraison;
    }

    @Override
    public void setAdresseLivraison(String adresseLivraison) {
        this.adresseLivraison = adresseLivraison;
    }
}
