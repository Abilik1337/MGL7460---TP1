package ca.uqam.mgl7460_263.types.clients;

import ca.uqam.mgl7460_263.types.utils.Abonnement;
import ca.uqam.mgl7460_263.types.utils.Annonce;
import ca.uqam.mgl7460_263.types.utils.TypeAnnonce;

import java.util.Iterator;

/**
 * L'interface représentant un-e Abonné-e au serveur MQTT. Cette
 * interface a deux méthodes principales:
 * 1) celle de s'abonner à un type d'<code>Annonce</code> particulier,
 * représenté par un <code>Abonnement</code>
 * 2) celle de traiter une <code>Annonce</code> que le serveur a jugé
 * pertinente pour l'abonné
 */
public interface AbonneMQTT {

    /**
     * Méthode que les objets appellent pour s'abonner un type
     * d'annonce. Toute l'information pertinente est dans l'objet
     * <code>abonnement</code> du type <code>Abonnement</code>
     * @param abonnement
     */
    public void abonneMoi(Abonnement abonnement);

    /**
     * Retourne la liste d'abonnements de l'abonné, auprès du
     * singleton ServeurMQTT
     * @return
     */
    public Iterator<Abonnement> getAbonnements();

    /**
     * Désinscrire le récepteur du type d'annonce <code>typeAnnonce</code>
     * pour qu'il cesse d'y être notifié dans le futur
     * @param typeAnnonce
     * @return
     */
    public Abonnement desinscire(TypeAnnonce typeAnnonce);

    /**
     * Cette methode vérifie si le récepteur est imtéressé par le typeAnnonce
     * d'une manière générale. Cela correspond au cas où le récepteur s'est
     * abonné avec un abonnement correspondant à ce typeAnnonce. Cela étant,
     * il se peut qu'on annonce particulière de ce typeAnnonce ne l'intéresse pas.
     * Cela est déterminé par la fonction filtre de l'abonnement, et fera
     * l'objet de la fonction interesseParAnnonce
     * @param typeAnnonce
     * @return
     */
    public boolean interesseParTypeAnnonce(TypeAnnonce typeAnnonce);

    /**
     *
     * Cette méthode vérifie si le récepteur (AbonneMQTT) est intéressé par cette annonce, EN PARTICULIER.
     * Cela suppose que l'annonce est d'une type qui intéresse 'généralement' l'abonné, mais il se peut
     * que cette annonce EN PARTICULIER ne l'intéresse pas.
     * @param annonce
     * @return
     */
    public boolean interesseParAnnonce(Annonce annonce);
}
