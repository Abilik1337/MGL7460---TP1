package ca.uqam.mgl7460_263.types.utils;

import ca.uqam.mgl7460_263.types.clients.AbonneMQTT;

@FunctionalInterface
public interface FiltreAnnonce {

    public boolean concernePar(AbonneMQTT abonneMQTT, Annonce annonce);

}
