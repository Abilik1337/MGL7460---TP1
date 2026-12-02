package ca.uqam.mgl7460_263.types.utils;

import ca.uqam.mgl7460_263.types.clients.AnnonceurMQTT;

public record DonneesAnnonce (AnnonceurMQTT annonceur, TypeAnnonce typeAnnonce, Object...donneesModification){

    public Object getNouvelleValeur() {
        if (donneesModification.length >= 1) return donneesModification[0];
        return null;
    }

    public Object getAncienneValeur() {
        if (donneesModification.length == 2) return donneesModification[1];
        return null;
    }
}
