package ca.uqam.mgl7460_263.types.utils;

import ca.uqam.mgl7460_263.types.clients.AbonneMQTT;

@FunctionalInterface
public interface TraitementAnnonce {
    public void traiterAnnonce(AbonneMQTT abonneMQTT, Annonce annonce);
}
