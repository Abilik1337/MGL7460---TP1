package ca.uqam.mgl7460_263.types.utils;

import ca.uqam.mgl7460_263.types.clients.AnnonceurMQTT;

public class AnnonceNonPermise extends Exception {

    private TypeAnnonce typeAnnonceProposee;

    private TypeAnnonce typeAnnonceInscrite;

    public AnnonceNonPermise(AnnonceurMQTT annonceur, TypeAnnonce typeEmise, TypeAnnonce typeInscription) {
        super("Annonceur " + annonceur + " a émis une annonce du type "+typeEmise + " alors que "+ typeInscription + " était inscrite.");
        typeAnnonceInscrite = typeInscription;
        typeAnnonceProposee = typeEmise;
    }


    public TypeAnnonce getTypeAnnonceProposee() {
        return typeAnnonceProposee;
    }

    public TypeAnnonce getTypeAnnonceInscrite() {
        return typeAnnonceInscrite;
    }
}
