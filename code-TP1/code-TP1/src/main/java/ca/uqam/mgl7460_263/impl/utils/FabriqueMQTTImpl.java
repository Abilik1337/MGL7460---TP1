package ca.uqam.mgl7460_263.impl.utils;

import ca.uqam.mgl7460_263.etude_cas.impl.SaisieCommandeImpl;
import ca.uqam.mgl7460_263.etude_cas.impl.TraitementCommandeImpl;
import ca.uqam.mgl7460_263.etude_cas.types.SaisieCommande;
import ca.uqam.mgl7460_263.etude_cas.types.TraitementCommande;
import ca.uqam.mgl7460_263.impl.serveur.ServeurMQTTImpl;
import ca.uqam.mgl7460_263.types.serveur.ServeurMQTT;
import ca.uqam.mgl7460_263.types.utils.FabriqueMQTT;

public class FabriqueMQTTImpl implements FabriqueMQTT {

    private static FabriqueMQTT SINGLETON;

    public static FabriqueMQTT getSingleton() {
        if (SINGLETON == null) SINGLETON = new FabriqueMQTTImpl();
        return SINGLETON;
    }

    public ServeurMQTT getSingletonServeurMQTT() {
        return ServeurMQTTImpl.getSingleton();
    }
}
