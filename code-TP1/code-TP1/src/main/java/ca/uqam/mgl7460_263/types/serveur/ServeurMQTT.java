package ca.uqam.mgl7460_263.types.serveur;

import ca.uqam.mgl7460_263.types.clients.AbonneMQTT;
import ca.uqam.mgl7460_263.types.clients.AnnonceurMQTT;
import ca.uqam.mgl7460_263.types.utils.Abonnement;
import ca.uqam.mgl7460_263.types.utils.Annonce;
import ca.uqam.mgl7460_263.types.utils.AnnonceNonPermise;
import ca.uqam.mgl7460_263.types.utils.TypeAnnonce;

import java.util.Iterator;

/**
 * L'interface des serveurs MQTT
 */
public interface ServeurMQTT {

    /**
     * Cette méthode, comme son nom l'indique réinitialise le serveur en:
     * 1) "oubliant" toutes les inscriptions d'annonceurs
     * 2) "oubliant" tous les abonnements d'abonnés
     *
     */
    public void initialiserServeur();

    /**
     * Retourne toutes les annonces reçues depuis la création ou la
     * (ré) initialisation du serveur
     * @return
     */
    public Iterator<Annonce> getToutesLesAnnoncesRecues();

    /**
     * Retourne toutes les annonces reçues dobnt le TypeAnnonce est type
     * @param type
     * @return
     */
    public Iterator<Annonce> getToutesLesAnnoncesRecuesDeType(TypeAnnonce type);

    /**
     * Methode pour inscrire un <code>AbonneMQTT</code> donné, à un <code>Abonnement</code>.
     * donné, qui contient assez d'informations pour que l'abonné ne reçoive pas des
     * notifications "non pertinentes"
     * @param abonne
     * @param abonnement
     */
    public void inscrireAbonne(AbonneMQTT abonne, Abonnement abonnement);

    /**
     * Méthode pour inscrire un <code>annonceur</code> à un >
     * @param annonceur
     * @param typeAnnonce
     */
    public void inscrireAnnonceur(AnnonceurMQTT annonceur, TypeAnnonce typeAnnonce);

    /**
     * Vérifie si un annonceurMQTT peut émettre des annonces de type typeAnnonce ou non. Cela veut tout simplement vérifier
     * l'annonceur s'est inscrit (au préalable) comme annonceur pour ce type d'annonce ou non.
     *
     * Le serveur fait cette vérification avant de traiter une annonce reçue.
     *
     * @param annonceurMQTT
     * @param typeAnnonce
     * @return
     */
    public boolean peutAnnoncer(AnnonceurMQTT annonceurMQTT, TypeAnnonce typeAnnonce);



    /**
     * Cette fonction vérifie simplement l'état des abonnements. Notez qu'un AbonneMQTT peut être intéressé par un
     * TypeAnnonce, d'une manière générale, mais ne PAS être intéressé par une Annonce particulière de ce type (comme
     * par exemple une annonce publié par un Annonceur dont l'abonné "s'en fout" (ou "s'en crisse")
     * @param abonneMQTT
     * @param typeAnnonce
     * @return
     */
    public boolean interesseParTypeAnnonce(AbonneMQTT abonneMQTT, TypeAnnonce typeAnnonce);

    /**
     * Cette fonction vérifie si l'abonné (abonneMQTT) est intéressé par cette annonce particulière (annonce), qui est présumée
     * avoir un type qui l'intéresse l'abonné, à priori. Cette fonction implique l'invocation du filtre (interface fonctionnelle)
     * spécifié par l'abonné (abonneMQTT) durant (dans) son abonnement.
     * @param abonneMQTT
     * @param annonce
     * @return
     */
    public boolean interesseParAnnonce(AbonneMQTT abonneMQTT, Annonce annonce);

    /**
     *
     * @param abonneMQTT
     * @param annonce
     */
    public void traiterAbonne(AbonneMQTT abonneMQTT, Annonce annonce);

    /**
     * Cette méthode permet d'annuler l'abonnement d'un abonné MQTT (abonne) à un TypeAnnonce
     * particulier. On suppose qu'il y un abonnement unique par TypeAnnonce, puisque
     * l'abonnement indiaue le filtre et le traitement spécifique à ce type d'annonce ...
     *
     * @param abonne
     * @param typeAnnonce
     * @return
     */
    public Abonnement desinscrireAbonne(AbonneMQTT abonne, TypeAnnonce typeAnnonce);

    /**
     * Cette méthode annule l'inscription d'un Annonceur à un TypeAnnonce particulier. Cela aura pour effet de DORÉNAVANT
     * refuser de traiter les annonces de type typeAnnonce provenant de annonceur
     *
     * @param annonceur
     * @param typeAnnonce
     * @return
     */
    public AnnonceurMQTT desinscrireAnnonceur(AnnonceurMQTT annonceur, TypeAnnonce typeAnnonce);

    /**
     * Retourne la liste des abonnés à un type d'annonce particulier
     * @param typeAnnonce
     * @return
     */
    public Iterator<AbonneMQTT> getAbonnesTypeAnnonce(TypeAnnonce typeAnnonce);

    /**
     * Retourne tous les abonnements d l'abonné (abonne) donné.
     * @param abonne
     * @return
     */
    public Iterator<Abonnement> getAbonnements(AbonneMQTT abonne);

    /**
     * Retourne la liste de tous les abonnés qui se sont enregistrés
     * @return
     */
    public Iterator<AbonneMQTT> getTousLesAbonnes();

    /**
     * retourne la liste de tous les annonceurs qui se sont déjà inmscrits
     * @return
     */
    public Iterator<AnnonceurMQTT> getTousLesAnnonceurs();

    /**
     * Cette méthode est le point d'entrée du traitement des annonces émises. Cette méthode fait
     * les vérifications nécessaires avant d'appliquer les traitements spécifiques à chaque abonnement
     * @param annonceur
     * @param annonce
     * @throws AnnonceNonPermise
     */
    public void traiterAnnonce(AnnonceurMQTT annonceur, Annonce annonce) throws AnnonceNonPermise;
}
