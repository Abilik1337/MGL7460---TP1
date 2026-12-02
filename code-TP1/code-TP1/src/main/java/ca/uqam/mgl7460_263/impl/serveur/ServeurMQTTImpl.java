package ca.uqam.mgl7460_263.impl.serveur;

import ca.uqam.mgl7460_263.types.clients.AbonneMQTT;
import ca.uqam.mgl7460_263.types.clients.AnnonceurMQTT;
import ca.uqam.mgl7460_263.types.serveur.ServeurMQTT;
import ca.uqam.mgl7460_263.types.utils.*;

import java.util.*;

public class ServeurMQTTImpl implements ServeurMQTT {

    private static ServeurMQTT __singleton = null;

    private HashMap<TypeAnnonce, List<AnnonceurMQTT>> annonceurs = null;

    private HashMap<TypeAnnonce,List<AbonneMQTT>> abonnes = null;

    private HashMap<AbonneMQTT, List<Abonnement>> abonnements = null;

    private HashMap<AnnonceurMQTT,List<TypeAnnonce>> annonces = null;

    private List<Annonce> annoncesRecues = null;

    private HashMap<TypeAnnonce,List<Annonce>> annoncesRecuesParType;

    private ServeurMQTTImpl() {
        initialiserServeur();
    }

    public static ServeurMQTT getSingleton() {
        if (__singleton == null) __singleton = new ServeurMQTTImpl();

        return __singleton;
    }

    @Override
    public void initialiserServeur() {
        annonceurs = new HashMap<>();
        abonnes = new HashMap<>();
        abonnements = new HashMap<>();
        annonces = new HashMap<>();
        annoncesRecues = new ArrayList<>();
        annoncesRecuesParType = new HashMap<>();
    }

    @Override
    public Iterator<Annonce> getToutesLesAnnoncesRecues() {
        return annoncesRecues.iterator();
    }

    @Override
    public Iterator<Annonce> getToutesLesAnnoncesRecuesDeType(TypeAnnonce type) {
        return annoncesRecuesParType.computeIfAbsent(type,typeAnnonce -> new ArrayList<>()).iterator();
    }

    @Override
    public void inscrireAbonne(AbonneMQTT abonne, Abonnement abonnement) {
        TypeAnnonce typeAnnonce = abonnement.typeAnnonce();

        // forme classique
        List<AbonneMQTT> listeAbonnes = abonnes.get(typeAnnonce);
        if (listeAbonnes == null) {
            listeAbonnes = new ArrayList<>();
            abonnes.put(typeAnnonce,listeAbonnes);
        }
        listeAbonnes.add(abonne);

        // forme avec computeIfAbsent
        List<Abonnement> abonnementsDeLAbonne = abonnements.computeIfAbsent(abonne, ab -> new ArrayList<>());
        abonnementsDeLAbonne.add(abonnement);
        return;
    }

    @Override
    public void inscrireAnnonceur(AnnonceurMQTT annonceur, TypeAnnonce typeAnnonce) {

        // 1.   Ajoute l'annonceur aux annonceurs pour TypeAnnonce typeAnnonce
        //      (format classique)
        List<AnnonceurMQTT> listeAnnonceurs = annonceurs.get(typeAnnonce);
        if (listeAnnonceurs == null) {
            listeAnnonceurs = new ArrayList<>();
            annonceurs.put(typeAnnonce,listeAnnonceurs);
        }
        listeAnnonceurs.add(annonceur);

        // ajoute typeAnnonce à la liste des types d'annonces de l'annonceur
        //      (en utilisant computeIfAbsent)
        List<TypeAnnonce> typesAnnoncesAnnonceur = annonces.computeIfAbsent(annonceur, publisher -> new ArrayList<>());
        typesAnnoncesAnnonceur.add(typeAnnonce);

        return;
    }

    @Override
    public boolean peutAnnoncer(AnnonceurMQTT annonceurMQTT, TypeAnnonce typeAnnonce) {
        return annonceurs.computeIfAbsent(typeAnnonce, type -> new ArrayList<>()).contains(annonceurMQTT);
    }

    @Override
    public boolean interesseParAnnonce(AbonneMQTT abonneMQTT, Annonce annonce) {
        TypeAnnonce typeAnnonce = annonce.typeAnnonce();
        //  1.  D'abord, va chercher l'abonnement. On prend le premier
        //      qui correspond au même type d'annonce
        Optional<Abonnement> abonnement = abonnements.get(abonneMQTT).stream().filter(abon -> abon.typeAnnonce().equals(typeAnnonce)).findFirst();
        FiltreAnnonce filtre = abonnement.get().filtreAnnonce();

        //  2.  Maintenant, on applique le filtre sur la situation courante et on retourne le résultat
        return filtre.concernePar(abonneMQTT, annonce);
    }

    @Override
    public boolean interesseParTypeAnnonce(AbonneMQTT abonneMQTT, TypeAnnonce typeAnnonce) {
        Optional<Abonnement> abonnement = abonnements.get(abonneMQTT).stream().filter(ab -> ab.typeAnnonce().equals(typeAnnonce)).findFirst();
        return abonnement.isPresent();
    }

    @Override
    public void traiterAbonne(AbonneMQTT abonneMQTT, Annonce annonce) {
        //  1.  D'abord, va chercher l'abonnement. On prend le premier
        //      qui correspond au même type d'annonce
        TypeAnnonce typeAnnonce = annonce.typeAnnonce();
        Optional<Abonnement> abonnement = abonnements.get(abonneMQTT).stream().filter(abon -> abon.typeAnnonce().equals(typeAnnonce)).findFirst();
        TraitementAnnonce traitement = abonnement.get().traitementAnnonce();

        //  2.  Maintenant, on applique le traitement sur la situation courante
        traitement.traiterAnnonce(abonneMQTT, annonce);

        return;
    }

    @Override
    public Abonnement desinscrireAbonne(AbonneMQTT abonne, TypeAnnonce typeAnnonce) {

        boolean found = false;
        //  1.  Retirer l'abonne de la liste d'abonnes de
        //      <code>typeAnnonce</code>
        List<AbonneMQTT> listeAbonnes = abonnes.get(typeAnnonce);

        if (listeAbonnes.contains(abonne)) {
            listeAbonnes.remove(abonne);
            found = true;
        }

        //  2.  Retire l'abonnement correspondant au typeAnnonce
        //      de la liste d'abonnements de abonne
        Optional<Abonnement> abonnement = abonnements.get(abonne).stream().filter(abon -> abon.typeAnnonce().equals(typeAnnonce)).findFirst();

        if (abonnement.isPresent()) {
            abonnements.get(abonne).remove(abonnement.get());
        } else found = false;

        return found? abonnement.get(): null;
    }

    @Override
    public AnnonceurMQTT desinscrireAnnonceur(AnnonceurMQTT annonceur, TypeAnnonce typeAnnonce) {
        // Il faut: 1) enlever l'annonceur de la liste des annonceurs pour typeAnnonce (annonceurs),
        // et 2) enlever typeAnnonce de la liste des types d'annonces pour l'annonceur (annonces)

        //  1.  enlever l'annonceur de la liste des annonceurs pour typeAnnonce (annonceurs)
        boolean foundAnnonceurs = annonceurs.get(typeAnnonce).remove(annonceur);

        //  2.  enlever typeAnnonce de la liste des types d'annonces pour l'annonceur (annonces)
        boolean foundAnnonces = annonces.get(annonceur).remove(typeAnnonce);

        return (foundAnnonceurs && foundAnnonces) ? annonceur : null;
    }

    @Override
    public Iterator<AbonneMQTT> getAbonnesTypeAnnonce(TypeAnnonce typeAnnonce) {
        return abonnes.get(typeAnnonce).iterator();
    }

    @Override
    public Iterator<Abonnement> getAbonnements(AbonneMQTT abonne) {
        // pour ne pas avoir de null pointer exception
        return abonnements.computeIfAbsent(abonne, abonneMQTT -> new ArrayList<>()).iterator();
    }

    @Override
    public Iterator<AbonneMQTT> getTousLesAbonnes() {
        return abonnements.keySet().iterator();
    }

    @Override
    public Iterator<AnnonceurMQTT> getTousLesAnnonceurs() {
        return annonces.keySet().iterator();
    }

    @Override
    public void traiterAnnonce(AnnonceurMQTT annonceur, Annonce annonce) throws AnnonceNonPermise {
        //  0.  D'abord, "logger" l'annonce
        this.journaliserReception(annonce);

        //  1.  Ensuite, je vérifie que l'annonceur a le droit d'emettre de telles annonces
        if (!peutAnnoncer(annonceur,annonce.typeAnnonce())) throw new AnnonceNonPermise(annonceur,annonce.typeAnnonce(),null);

        //  2.  Maintenant, on chercher les abonnes au TypeAnnonce
        TypeAnnonce typeAnnonce = annonce.typeAnnonce();
        abonnes.get(typeAnnonce).stream()
                //  on cherche ceux réellement intéressés par l'annonce
                .filter(abonneMQTT -> interesseParAnnonce(abonneMQTT,annonce))
                //  et on demande à chacun de la traiter
                .forEach(abonneMQTT -> traiterAbonne(abonneMQTT, annonce));

    }

    private void journaliserReception(Annonce annonce) {
        this.annoncesRecues.add(annonce);
        List<Annonce> autresAnnoncesMemeType = this.annoncesRecuesParType.computeIfAbsent(annonce.typeAnnonce(), type -> new ArrayList<>());
        autresAnnoncesMemeType.add(annonce);
    }
}
