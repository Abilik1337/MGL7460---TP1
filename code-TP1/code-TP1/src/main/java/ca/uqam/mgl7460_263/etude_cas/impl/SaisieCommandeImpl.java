package ca.uqam.mgl7460_263.etude_cas.impl;

import ca.uqam.mgl7460_263.etude_cas.types.*;
import ca.uqam.mgl7460_263.types.utils.*;

public class SaisieCommandeImpl implements SaisieCommande {

    public SaisieCommandeImpl() {
        inscrireTypeAnnonce(new TypeAnnonce(TypeModification.Creation,"Commande"));
    }


    @Override
    public Client saisieClient(String nom, String prenom, String adresse, String telephone) {
        return null;
    }

    @Override
    public Commande creationCommande(Client client) {
        return FabriqueEtudeCas.getSingleton().creerCommande(client);
    }

    @Override
    public Commande ajoutProduitCommande(Commande commande, Produit produit, int quantite) {
        commande.ajouteProduit(produit, quantite);
        DonneesAnnonce donneesAnnonce = new DonneesAnnonce(this,new TypeAnnonce(TypeModification.Modification, "Commande"),commande, produit);
        Annonce annonce = new Annonce(new TypeAnnonce(TypeModification.Modification,"Commande"), donneesAnnonce);
        try {
            this.envoyerAnnonce(annonce);
        } catch (AnnonceNonPermise e) {
            throw new RuntimeException(e);
        }
        return commande;
    }

    @Override
    public Commande supprimerProduitCommande(Commande commande, Produit produit) {
        commande.retireProduit(produit);
        DonneesAnnonce donneesAnnonce = new DonneesAnnonce(this,new TypeAnnonce(TypeModification.Modification, "Commande"),commande, produit);
        Annonce annonce = new Annonce(new TypeAnnonce(TypeModification.Modification,"Commande"), donneesAnnonce);
        try {
            this.envoyerAnnonce(annonce);
        } catch (AnnonceNonPermise e) {
            throw new RuntimeException(e);
        }
        return commande;
    }

    @Override
    public void soumettreCommande(Commande commande) {;
        commande.soumettre();
        DonneesAnnonce donneesAnnonce = new DonneesAnnonce(this,new TypeAnnonce(TypeModification.Creation, "Commande"),commande);
        Annonce annonce = new Annonce(new TypeAnnonce(TypeModification.Creation,"Commande"), donneesAnnonce);
        try {
            this.envoyerAnnonce(annonce);
        } catch (AnnonceNonPermise e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void inscrireTypeAnnonce(TypeAnnonce typeAnnonce) {
        FabriqueMQTT.getSingelton().getSingletonServeurMQTT().inscrireAnnonceur(this, typeAnnonce);
    }

    @Override
    public void envoyerAnnonce(Annonce annonce) throws AnnonceNonPermise {
        FabriqueMQTT.getSingelton().getSingletonServeurMQTT().traiterAnnonce(this, annonce);
    }
}
