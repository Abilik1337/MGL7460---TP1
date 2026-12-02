package ca.uqam.mgl7460_263.unit_testing;

import ca.uqam.mgl7460_263.etude_cas.types.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestsClientsCommandesProduits {

    @BeforeAll
    public static void initialiserDonnees() {
        //  1.  Créer produits
        CreationDonneesEtudeCas.creerProduits();

        //  2.  Créer Clients
        CreationDonneesEtudeCas.creerClients();
    }

    @Test
    public void testerCreationClient() {
        String prenom = "Donald", nom = "Trump", adresse = "1600 Pennsylvania Avenue, Washington D.C. 20006", adresseCourriel = "potus@whitehouse.gov", telephone = "202-456-2121";
        Client donald = FabriqueEtudeCas.getSingleton().creerClient(nom, prenom, adresse, adresseCourriel,telephone);
        assertEquals(nom,donald.getNom(),"Donald est supposé s'appeler Trump");
        assertEquals(prenom,donald.getPrenom(),"Trump est supposé s'appeler Donald");
        assertEquals(adresse,donald.getAdresse(), "l'adresse est supposée être "+ adresse);
    }

    @Test
    public void testerCreationProduits() {
        String nom = "Patate", description = "Une patate chaude";
        float prixUnitaire = 1.49f;
        Produit patate = FabriqueEtudeCas.getSingleton().creerProduit(nom,description,prixUnitaire);
        String codePatate = patate.getCode();
        assertEquals(FabriqueEtudeCas.getSingleton().getProduitAvecID(codePatate),patate, "Je suis supposé avoir récupéré patate avec code "+codePatate);
        assertEquals(nom,patate.getNom(),"Le nom de patate est supposé être "+patate);
        assertEquals(prixUnitaire,patate.getPrixUnitaire(),"Patate est supposée couter "+prixUnitaire);
    }

    @Test
    public void testerStructureCommande() {
        //  1.  Obtenir commande Pauline
        Commande commandePauline = getCommandePauline();

        //  3.  Vérifier prix de liste de la commande avant taxes
        assertEquals(755f,commandePauline.getPrixListeAvantTaxes(),"Le prix de liste de la commande avant taxes est 755 $" );

        //  7.  générer facture
        Facture facture = commandePauline.genererFacture();

        //  8.  Vérifier le prix de la facture
        assertEquals(commandePauline,facture.getCommande(), "La facture ne pointe pas vers la commande");

        //  9.  vérifier le montant de la facture
        float montantAttendu = 755f*(1+FabriqueEtudeCas.TAUX_TPS)*(1+FabriqueEtudeCas.TAUX_TVQ);
        assertEquals(montantAttendu, facture.getMontant(), "Le montant avec taxes est supposé être "+montantAttendu);

    }

    @Test
    public void testerFactures() {
        //  1.  Obtenir commandePauline
        Commande commandePauline = getCommandePauline();

        //  2.  générer facture
        Facture facture = commandePauline.genererFacture();

        //  3.  Vérifier les liens entre Commande et Facture
        assertEquals(facture,commandePauline.getFacture(), "La commande ne pointe pas vers la facture");
        assertEquals(commandePauline,facture.getCommande(), "La facture ne pointe pas vers la commande");

        //  4.  Vérifier le montant de la facture
        float montantAttendu = 755*(1+FabriqueEtudeCas.TAUX_TPS)*(1+FabriqueEtudeCas.TAUX_TVQ);
        assertEquals(Math.round(montantAttendu*100), Math.round(facture.getMontant()*100), "Le montant avec taxes est supposé être "+Math.round(montantAttendu*100)/100f);

        //  5.  Attribuer réduction de 10%
        float tauxReduction = 0.1f;
        facture.setTauxReduction(tauxReduction);
        assertEquals(Math.round(montantAttendu*0.9f*100), Math.round(facture.getMontant()*100), "Le montant avec taxes est supposé être "+Math.round(montantAttendu*0.9*100)/100f);

    }

    @Test
    public void testerInvaliderFactures() {
        //  1.  Obtenir commandePauline
        Commande commandePauline = getCommandePauline();

        //  2.  générer facture
        Facture facture = commandePauline.genererFacture();

        //  3.  Vérifier le montant de la facture
        float montantAttendu = 755*(1+FabriqueEtudeCas.TAUX_TPS)*(1+FabriqueEtudeCas.TAUX_TVQ);
        assertEquals(Math.round(montantAttendu*100), Math.round(facture.getMontant()*100), "Le montant avec taxes est supposé être "+Math.round(montantAttendu*100)/100f);

        //  4.  Modifier le prix unitAire de la table et vérifer que le montant de la commande a changé
        //      mais celui de la facture  n'a pas changé
        Produit table = CreationDonneesEtudeCas.singletonFabrique.getProduitAvecID(CreationDonneesEtudeCas.CODE_TABLE);
        float ancienPrixTable = table.getPrixUnitaire();
        float nouveauPrixTable = 2*ancienPrixTable;
        table.setPrixUnitaire(nouveauPrixTable);

        //  7   Le montant de la commande a changé
        float nouveauPrixCommande = (755+ancienPrixTable)*(1+FabriqueEtudeCas.TAUX_TPS)*(1+FabriqueEtudeCas.TAUX_TVQ);
        assertEquals(Math.round(nouveauPrixCommande*100f)/100f,Math.round(commandePauline.getPrixListeAvecTaxes()*100f)/100f, "Le prix de la commande est supposé être " + Math.round(nouveauPrixCommande*100f)/100f);

        //  8   Le prix de la facture est supposé être resté le même.
        assertEquals(Math.round(montantAttendu*100), Math.round(facture.getMontant()*100), "Le montant avec taxes est supposé être "+Math.round(montantAttendu*100)/100f);

        //  9.  Invalider la facture et essayer de nouveau
        facture.invalideMontantFacture();
        assertEquals(Math.round(nouveauPrixCommande*100), Math.round(facture.getMontant()*100), "Le montant avec taxes est supposé être "+Math.round(montantAttendu*100)/100f);
    }


    private Commande getCommandePauline() {
        //  1.  Obtenir singleton fabrique
        FabriqueEtudeCas fabrique = CreationDonneesEtudeCas.singletonFabrique;

        //  2.  Obtenir pauline
        Client pauline = fabrique.getClientAvecID(CreationDonneesEtudeCas.CODE_PAULINE);

        //  3.  Lui créer une commande
        Commande commandePauline = fabrique.creerCommande(pauline);

        //  4.  Ajouter 1 table
        commandePauline.ajouteProduit(fabrique.getProduitAvecID(CreationDonneesEtudeCas.CODE_TABLE),1);

        //  5.  Ajouter deux chaises
        commandePauline.ajouteProduit(fabrique.getProduitAvecID(CreationDonneesEtudeCas.CODE_CHAISE),2);

        //  6.  Retourner commande
        return commandePauline;
    }
    @Test
    public void testerPaiementsFacture() {
        //  1.  Obtenir commandePauline
        Commande commandePauline = getCommandePauline();

        //  2.  générer facture
        Facture facture = commandePauline.genererFacture();

        //  3.  Vérifier le montant de la facture
        float montantAttendu = 755*(1+FabriqueEtudeCas.TAUX_TPS)*(1+FabriqueEtudeCas.TAUX_TVQ);
        assertEquals(Math.round(montantAttendu*100), Math.round(facture.getMontant()*100), "Le montant avec taxes est supposé être "+Math.round(montantAttendu*100)/100f);

        //  4.  Vérifier si la facture est payée
        //  Effectuer paiements sur la facture
        assertFalse(facture.facturePayee(),"La facture n'est pas supposée être payée");

        //  5.  Effectuer quelques paiements incomplets
        facture.effectuerPaiement(400f);
        facture.effectuerPaiement(450f);
        assertFalse(facture.facturePayee(),"La facture n'est pas supposée être payée");

        //  6.  Completer le paiement
        facture.effectuerPaiement(21f);
        assertTrue(facture.facturePayee(),"La facture est maintenant supposée être payée");
    }

}
