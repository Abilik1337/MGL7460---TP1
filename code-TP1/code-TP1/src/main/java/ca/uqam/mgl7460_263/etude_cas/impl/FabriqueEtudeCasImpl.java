package ca.uqam.mgl7460_263.etude_cas.impl;

import ca.uqam.mgl7460_263.etude_cas.types.*;

import java.util.HashMap;
import java.util.Iterator;

public class FabriqueEtudeCasImpl implements FabriqueEtudeCas {

    private HashMap<String, Client> clients = new HashMap<>();

    private HashMap<String, Produit> produits = new HashMap<>();

    private HashMap<String,Commande> commandes = new HashMap<>();

    private static FabriqueEtudeCasImpl SINGLETON;
    @Override
    public Client creerClient(String nom, String prenom, String adresse, String adresseCourriel, String telephone) {
        Client client = new ClientImpl(nom,prenom,adresse);
        client.setAdresseCourriel(adresseCourriel);
        client.setTelephone(telephone);
        clients.put(client.getNumeroClient(),client);
        return client;
    }

    @Override
    public Client getClientAvecID(String idClient) {
        return clients.get(idClient);
    }

    @Override
    public Commande creerCommande(Client client) {
        Commande commande = new CommandeImpl(client);
        commandes.put(commande.getNumeroCommande(), commande);
        return commande;
    }

    @Override
    public Commande getCommandeAvecID(String idCommande) {
        return commandes.get(idCommande);
    }

    @Override
    public Produit creerProduit(String nom, String description, float prixUnitaire) {
        Produit produit = new ProduitImpl(nom,description,prixUnitaire);
        produits.put(produit.getCode(), produit);
        return produit;
    }

    @Override
    public Produit getProduitAvecID(String idProduit) {
        return produits.get(idProduit);
    }

    @Override
    public Iterator<Commande> getCommandes() {
        return commandes.values().iterator();
    }

    @Override
    public Iterator<Produit> getProduits() {
        return produits.values().iterator();
    }

    @Override
    public Iterator<Client> getClients() {
        return clients.values().iterator();
    }

    @Override
    public Facture creerFacturePourCommande(Commande commande) {
        return new FactureImpl(commande);
    }

    @Override
    public BonLivraison creerBonLivraisonPourCommande(Commande commande) {
        return new BonLivraisonImpl(commande);
    }

    public static FabriqueEtudeCas getSingleton() {
        if (SINGLETON == null) SINGLETON = new FabriqueEtudeCasImpl();
        return SINGLETON;
    }

    @Override
    public SaisieCommande getSaisieCommande() {
        return new SaisieCommandeImpl();
    }

    @Override
    public TraitementCommande getTraitementCommande() {
        return new TraitementCommandeImpl();
    }
}
