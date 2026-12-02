package ca.uqam.mgl7460_263.types.utils;

import ca.uqam.mgl7460_263.etude_cas.impl.SaisieCommandeImpl;
import ca.uqam.mgl7460_263.etude_cas.impl.TraitementCommandeImpl;
import ca.uqam.mgl7460_263.etude_cas.types.SaisieCommande;
import ca.uqam.mgl7460_263.etude_cas.types.TraitementCommande;
import ca.uqam.mgl7460_263.impl.serveur.ServeurMQTTImpl;
import ca.uqam.mgl7460_263.impl.utils.FabriqueMQTTImpl;
import ca.uqam.mgl7460_263.types.serveur.ServeurMQTT;

public interface FabriqueMQTT {

    public static FabriqueMQTT getSingelton() {return FabriqueMQTTImpl.getSingleton();}

    public ServeurMQTT getSingletonServeurMQTT();

}
