package ca.uqam.mgl7460_263.unit_testing;

import ca.uqam.mgl7460_263.etude_cas.types.*;
import ca.uqam.mgl7460_263.types.clients.AbonneMQTT;
import ca.uqam.mgl7460_263.types.serveur.ServeurMQTT;
import ca.uqam.mgl7460_263.types.utils.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

public class TestsServeurMQTT {


    private static ServeurMQTT serveurMQTT = null;

    private static SaisieCommande serviceSaisieCommande = null;

    private static TraitementCommande serviceTraitementCommande = null;

    @BeforeAll
    public static void chargerLesDonnees() {
        //  0.  Créer les données
        CreationDonneesEtudeCas.creerClients();
        CreationDonneesEtudeCas.creerProduits();

        //  1.  Obtenir une instance (singleton) du serveurMQTT
        serveurMQTT = FabriqueMQTT.getSingelton().getSingletonServeurMQTT();

        //  2.  Obtenir une instance de SaisieCommande
        serviceSaisieCommande = FabriqueEtudeCas.getSingleton().getSaisieCommande();

        //  3.  Obtenir une instance of TraitementCommande
        serviceTraitementCommande = FabriqueEtudeCas.getSingleton().getTraitementCommande();

    }

    @BeforeEach
    public void reinitialiserServeurMQTT() {
        serveurMQTT.initialiserServeur();
    }

    private void inscrireAnnonceurServiceSaisieCommande() {
        //  1.  serviceSaisieCommande s'inscrit auprès du ServiceMQTT pour pouvoir annoncer des
        //      créations de commandes
        serviceSaisieCommande.inscrireTypeAnnonce(new TypeAnnonce(TypeModification.Creation, "Commande"));

        //  2.  serviceSaisieCommande s'inscrit auprès du ServiceMQTT pour pouvoir annoncer les
        //      modifications de commandes
        serviceSaisieCommande.inscrireTypeAnnonce(new TypeAnnonce(TypeModification.Modification, "Commande"));
    }

    private void abonnerTraitementCommandeCreationCommande() {
        //  1.  abonner serviceTraitementCommande aux creations de commande venant de serviceSaisieCommande
        //      a.  Spécifier la fonction de filtrage: on va s'abonner juste aux annonces venant de serviceSaisieCommande
        FiltreAnnonce filtre = (AbonneMQTT abonneMQTT, Annonce annonce) -> annonce.donneesAnnonce().annonceur().equals(serviceSaisieCommande);

        //      b.  Pour les annonces de creation de commandes venant de serviceSaisieCommande (filtre précédet), on va générer la facture
        //          pour la commande qui vient d'être créée.
        TraitementAnnonce traitement = (AbonneMQTT abonneMQTT, Annonce annonce) -> {((TraitementCommande)abonneMQTT).genererFacture((Commande)annonce.donneesAnnonce().donneesModification()[0]);};
        Abonnement abonnement = new Abonnement(serviceTraitementCommande,new TypeAnnonce(TypeModification.Creation,"Commande"),filtre,traitement);

        //      c.  L'abonnement en tant que tel
        serviceTraitementCommande.abonneMoi(abonnement);
    }

    private void abonnerTraitementCommandeModificationCommande() {
        //  1.  serviceSaisieCommande s'inscrit auprès du ServiceMQTT pour pouvoir annoncer des
        //      créations de commandes
        serviceSaisieCommande.inscrireTypeAnnonce(new TypeAnnonce(TypeModification.Modification, "Commande"));

        //  2.  abonner serviceTraitementCommande aux creations de commande venant de serviceSaisieCommande
        //      a.  Spécifier la fonction de filtrage: on va s'abonner juste aux annonces venant de serviceSaisieCommande,
        //          et pour les commandes déjà soumises
        FiltreAnnonce filtre = (AbonneMQTT abonneMQTT, Annonce annonce) -> annonce.donneesAnnonce().annonceur().equals(serviceSaisieCommande) &&
                ((Commande)annonce.donneesAnnonce().donneesModification()[0]).soumise();

        //      b.  Pour les annonces de modification de commandes déjà soumise, venant de serviceSaisieCommande (filtre précédent),
        //      on est supposé mettre à jour la facture pour refléter les changements à la commande. Le plus simple est de regénérer la
        //      facture au complet
        TraitementAnnonce traitement = (AbonneMQTT abonneMQTT, Annonce annonce) -> {((TraitementCommande)abonneMQTT).genererFacture((Commande)annonce.donneesAnnonce().donneesModification()[0]);};
        Abonnement abonnement = new Abonnement(serviceTraitementCommande,new TypeAnnonce(TypeModification.Modification,"Commande"),filtre,traitement);

        //      c.  L'abonnement en tant que tel
        serviceTraitementCommande.abonneMoi(abonnement);
    }

    @Test
    public void testerAbonnement() {

        //  1.  Abonner TraitementCommande à (Creation,Commande)
        this.abonnerTraitementCommandeCreationCommande();

        //  2.  On vérifie que ServeurMQTT a tout comme il faut.
        //      a.  serviceTratementCommande interessé par les créations de commande
        assertTrue(serveurMQTT.interesseParTypeAnnonce(serviceTraitementCommande,new TypeAnnonce(TypeModification.Creation,"Commande")), "Ooops! serviceTraitementCommande est supposé s'être abonné aux créations de commande");

        //      b. ... et pas autre chose (Modificationd de commande)
        assertFalse(serveurMQTT.interesseParTypeAnnonce(serviceTraitementCommande,new TypeAnnonce(TypeModification.Modification, "Commande") ), "servicetraitementCommande est supposé NE PAS être intéressé par les modifications de commande");
    }

    @Test
    public void testerPublicationAnnonce() {
        //  1.  Inscrire les services
        //      a.  annonceur SaisieCommande peut émettre (Creation, Commande) et (Modification, Commande)
        this.inscrireAnnonceurServiceSaisieCommande();

        //      b.  Inscrire serviceTraitementCommande comme 'abonné' à la création et la
        //          modification de commande
        this.abonnerTraitementCommandeCreationCommande();
        this.abonnerTraitementCommandeModificationCommande();

        //  2.  L'envoi d'une annonce de la part de serviceSaisieCommande
        //      a.  Obtenir client
        Client carney = serviceSaisieCommande.saisieClient("Carney", "Marc", "Rideau Hall, Ottawa", "(613) 987-3000");

        //      b.  Créer commande pour le client
        Commande commandeCarney = serviceSaisieCommande.creationCommande(carney);

        //      c.  Rajouter quelques produits
        Produit table = CreationDonneesEtudeCas.singletonFabrique.getProduitAvecID(CreationDonneesEtudeCas.CODE_TABLE);
        Produit chaise = CreationDonneesEtudeCas.singletonFabrique.getProduitAvecID(CreationDonneesEtudeCas.CODE_CHAISE);
        //          i.  Rajouter une table
        serviceSaisieCommande.ajoutProduitCommande(commandeCarney,table, 1);

        //          ii. Rajouter 4 chaises
        serviceSaisieCommande.ajoutProduitCommande(commandeCarney,chaise, 4);

        //      d.  Soumettre la commande
        serviceSaisieCommande.soumettreCommande(commandeCarney);

        //  3.  Vérifier qu'un facture a été créée par serviceTraitementFacture
        assertNotNull(commandeCarney.getFacture(),"La soumission de la commande est supposée avoir généré une facture");

    }

    @Test
    public void testerInscriptionAnnonceur() {

        //  1.  Demander d'inscrire serviceSaisieCommande comme annonceur de création et de modification de commande
        // serviceSaisieCommande.inscrireTypeAnnonce(new TypeAnnonce(TypeModification.Creation, "Commande"));
        this.inscrireAnnonceurServiceSaisieCommande();

        //  2.  Vérifier qu'il a bien été inscrit par le serveur MQTT
        assertTrue(serveurMQTT.peutAnnoncer(serviceSaisieCommande,new TypeAnnonce(TypeModification.Creation, "Commande")), "serviceSaisieCommande est supposé pouvoir annoncer des créations de commandes");
        AtomicBoolean found = new AtomicBoolean(false);
        serveurMQTT.getTousLesAnnonceurs().forEachRemaining(annonceur -> {
            found.set(found.get() || annonceur.equals(serviceSaisieCommande));
        });
        assertTrue(found.get(), "Je suis supposé trouver serviceSaisieCommande parmi les émtteurs de [Creation,Commande]");
    }

    @Test
    public void echouerAnnonceNonAutorisee() {
        //  1.  D'abord, inscrire serviceSaisieCommande comme annoncceur de
        //      creation et modification de commande
        this.inscrireAnnonceurServiceSaisieCommande();

        //  2.  serviceSaisieCommande emet une annonce de effacement de commande
        TypeAnnonce effacementCommande = new TypeAnnonce(TypeModification.Effacement,"Commande");
        DonneesAnnonce donneesAnnonce = new DonneesAnnonce(serviceSaisieCommande,effacementCommande);   // pas obligé de fournir des données
        Annonce annonceModificationCommande = new Annonce(effacementCommande,donneesAnnonce);

        //  3.  C'est supposé déclencher une RunTimeException
        assertThrows(AnnonceNonPermise.class, () -> {serviceSaisieCommande.envoyerAnnonce(annonceModificationCommande);},"La publication de l'annonce du type (Modification, Commande) par serviceSaisieCommande est supposé être refusé");
    }

    @Test
    public void annonceModificationCommandeNonSoumiseIgnoree() {
        //  1.  D'abord, inscrire serviceSaisieCommande comme annonceur de création et
        //      modification de commande
        this.inscrireAnnonceurServiceSaisieCommande();

        //  2.  Ensuite, abonner serviceTraitementCommande à la création et
        //      à la modification de commandes
        this.abonnerTraitementCommandeCreationCommande();
        this.abonnerTraitementCommandeModificationCommande();

        //  3.  Créer commande pour carney sans la soumettre
        Commande commandePourCarney = creerCommandePourCarney();

        //  4.  Vérifier qu'il y a eu deux notifications de modification
        //      de commande, mais pas de facture de (re)générée
        Iterator<Annonce> annoncesRecues = serveurMQTT.getToutesLesAnnoncesRecuesDeType(new TypeAnnonce(TypeModification.Modification,"Commande"));
        AtomicInteger compteur = new AtomicInteger(0);
        annoncesRecues.forEachRemaining(annonce -> {compteur.incrementAndGet();});

        assertEquals(2,compteur.get(),"ServeurMQTT supposé avoir reçu deux notifications du type modification commande");

        assertNull(commandePourCarney.getFacture(), "On n'est pas supposé avoir (re)généré une facture, puisqu'elle n'est pas soumise");

        //  5.  Soumettre la facture, et vérifier de nouveau
        serviceSaisieCommande.soumettreCommande(commandePourCarney);

        Facture premiereFacture = commandePourCarney.getFacture();

        //  6.  Modifier commande et vérifier que l'on obtient une nouvelle facture
        //      a.  On va retirer la table
        Produit table = CreationDonneesEtudeCas.singletonFabrique.getProduitAvecID(CreationDonneesEtudeCas.CODE_TABLE);
        serviceSaisieCommande.supprimerProduitCommande(commandePourCarney, table);

        Facture deuxiemeFacture = commandePourCarney.getFacture();

        assertNotEquals(premiereFacture,deuxiemeFacture, "Je viens de retirer un produit d'une commande soumise. Je suis supposé avoir regénéré la facture");
    }

    private Commande creerCommandePourCarney() {
        //  1.  Obtenir client
        Client carney = serviceSaisieCommande.saisieClient("Carney", "Marc", "Rideau Hall, Ottawa", "(613) 987-3000");

        //  2.  Créer commande pour le client
        Commande commandeCarney = serviceSaisieCommande.creationCommande(carney);

        //  3.  Rajouter quelques produits
        //          i.  Rajouter une table
        Produit table = CreationDonneesEtudeCas.singletonFabrique.getProduitAvecID(CreationDonneesEtudeCas.CODE_TABLE);
        serviceSaisieCommande.ajoutProduitCommande(commandeCarney,table, 1);

        //          ii. Rajouter 4 chaises
        Produit chaise = CreationDonneesEtudeCas.singletonFabrique.getProduitAvecID(CreationDonneesEtudeCas.CODE_CHAISE);
        serviceSaisieCommande.ajoutProduitCommande(commandeCarney,chaise, 4);

        //  4.  Retourner commande
        return commandeCarney;
    }
}
