package ca.uqam.mgl7460_263.etude_cas.impl;



import ca.uqam.mgl7460_263.etude_cas.types.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class CommandeImpl implements Commande {

    private Facture facture;

    private List<BonLivraison> bonsDeLivraison;

    private static int COMPTEUR_COMMANDE = 0;

    private String numeroCommande;

    private Client client;

    private HashMap<Produit, LigneProduit> detailsCommande ;

    private StatutCommande statutCommande;

    private float tauxRabais;

    public CommandeImpl(Client client) {
        genereIDCommande();
        detailsCommande = new HashMap<>();
        bonsDeLivraison = new ArrayList<>();
        this.client = client;
        this.statutCommande = StatutCommande.EN_COURS;
    }

    private void genereIDCommande() {
        if (numeroCommande == null) {
            numeroCommande = "COM" + ++COMPTEUR_COMMANDE;
        }
    }

    @Override
    public String getNumeroCommande() {
        return numeroCommande;
    }

    @Override
    public Client getClient() {
        return client;
    }

    @Override
    public Iterator<LigneProduit> getLigneProduits() {
        return detailsCommande.values().iterator();
    }

    @Override
    public void ajouteProduit(Produit produit, int quantite) {
        LigneProduit ligneProduit = new LigneProduit(produit, quantite);
        detailsCommande.put(produit, ligneProduit);
    }

    @Override
    public void retireProduit(Produit produit) {
        detailsCommande.remove(produit);
    }

    @Override
    public float getPrixListeAvantTaxes() {
        return (float)detailsCommande.values().stream().mapToDouble(ligneProduit -> ligneProduit.produit().getPrixUnitaire()* ligneProduit.quantite()).sum();
    }

    @Override
    public float getPrixListeAvecTaxes() {
        float prixAvantTaxes = getPrixListeAvantTaxes();
        return prixAvantTaxes*(1+FabriqueEtudeCas.TAUX_TPS)*(1+ FabriqueEtudeCas.TAUX_TVQ);
    }

    @Override
    public Facture genererFacture() {
        this.facture = FabriqueEtudeCas.getSingleton().creerFacturePourCommande(this);
        return facture;
    }

    @Override
    public Facture getFacture() {
        return facture;
    }

    @Override
    public Iterator<BonLivraison> getBonsLivraison() {
        return bonsDeLivraison.iterator();
    }

    @Override
    public void ajouterBonLivraison(BonLivraison bonLivraison) {
        bonsDeLivraison.add(bonLivraison);
    }

    @Override
    public void retirerBonLivraison(BonLivraison bonLivraison) {
        bonsDeLivraison.remove(bonLivraison);
    }

    @Override
    public BonLivraison genererBonLivraison() {
        BonLivraison bonLivraison = FabriqueEtudeCas.getSingleton().creerBonLivraisonPourCommande(this);
        bonsDeLivraison.add(bonLivraison);
        return bonLivraison;
    }

    @Override
    public void soumettre() {
        this.statutCommande = StatutCommande.SOUMISE;
    }

    @Override
    public boolean soumise() {
        return this.statutCommande == StatutCommande.SOUMISE;
    }

    @Override
    public StatutCommande getStatutCommande() {
        return this.statutCommande;
    }

    @Override
    public void setStatutCommande(StatutCommande nouveau) {
        this.statutCommande = nouveau;
    }
}
