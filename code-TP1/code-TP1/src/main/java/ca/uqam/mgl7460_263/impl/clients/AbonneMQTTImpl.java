package ca.uqam.mgl7460_263.impl.clients;

import ca.uqam.mgl7460_263.types.clients.AbonneMQTT;
import ca.uqam.mgl7460_263.types.serveur.ServeurMQTT;
import ca.uqam.mgl7460_263.types.utils.Abonnement;
import ca.uqam.mgl7460_263.types.utils.Annonce;
import ca.uqam.mgl7460_263.types.utils.FabriqueMQTT;
import ca.uqam.mgl7460_263.types.utils.TypeAnnonce;

import java.util.Iterator;

public abstract class AbonneMQTTImpl implements AbonneMQTT {

    private ServeurMQTT singletonServeurMQTT = null;

    public AbonneMQTTImpl() {
        singletonServeurMQTT = FabriqueMQTT.getSingelton().getSingletonServeurMQTT();
    }

    public final void abonneMoi(Abonnement abonnement) {
        //  1.  Demander au <code>singletonServeurMQTT</code> de m'abonner
        singletonServeurMQTT.inscrireAbonne( this,abonnement);
    }

    /**
     * Retourne la liste d'abonnements de l'abonné, auprès du
     * singleton ServeurMQTT
     *
     * @return
     */
    @Override
    public Iterator<Abonnement> getAbonnements() {
        return singletonServeurMQTT.getAbonnements(this);
    }

    /**
     * Désinscrire le récepteur du type d'annonce <code>typeAnnonce</code>
     * pour qu'il cesse d'y être notifié dans le futur
     *
     * @param typeAnnonce
     * @return
     */
    @Override
    public Abonnement desinscire(TypeAnnonce typeAnnonce) {
        return singletonServeurMQTT.desinscrireAbonne(this, typeAnnonce);
    }

    /**
     *
     * @param typeAnnonce
     * @return
     */
    @Override
    public boolean interesseParTypeAnnonce(TypeAnnonce typeAnnonce) {
        return singletonServeurMQTT.interesseParTypeAnnonce(this,typeAnnonce);
    }

    /**
     *
     * @param annonce
     * @return
     */
    @Override
    public boolean interesseParAnnonce(Annonce annonce) {
        return singletonServeurMQTT.interesseParAnnonce(this,annonce);
    }
}
