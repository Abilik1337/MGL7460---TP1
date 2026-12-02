package ca.uqam.mgl7460_263.example;

import ca.uqam.mgl7460_263.types.clients.AnnonceurMQTT;
import ca.uqam.mgl7460_263.types.utils.*;

public class Moteur implements AnnonceurMQTT {

    private float vitesse;

    private float temperature;

    public float getTemperature() {
        return temperature;
    }

    public float getVitesse() {
        return vitesse;
    }

    public Moteur() {
        inscrireTypeAnnonce(new TypeAnnonce(TypeModification.Modification,"vitesse"));
        inscrireTypeAnnonce(new TypeAnnonce(TypeModification.Modification,"temperature"));
    }

    public void setVitesse(float vitesse) {
        float vieilleVitesse = this.vitesse;
        this.vitesse = vitesse;
        Annonce modificationVitesse = new Annonce(new TypeAnnonce(TypeModification.Modification,"vitesse"),new DonneesAnnonce(this,new TypeAnnonce(TypeModification.Modification,"vitesse"), vitesse, vieilleVitesse));
        this.envoyerAnnonce(modificationVitesse);
    }

    public void setTemperature(float temperature) {
        float vieilleTemperature = this.temperature;
        this.temperature = temperature;
        Annonce modificationTemperature = new Annonce(new TypeAnnonce(TypeModification.Modification,"temperature"),new DonneesAnnonce(this,new TypeAnnonce(TypeModification.Modification,"temperature"), temperature,vieilleTemperature));
        this.envoyerAnnonce(modificationTemperature);
    }

    @Override
    public void inscrireTypeAnnonce(TypeAnnonce typeAnnonce) {
        FabriqueMQTT.getSingelton().getSingletonServeurMQTT().inscrireAnnonceur(this,typeAnnonce);

    }

    @Override
    public void envoyerAnnonce(Annonce annonce)  {
        try {
            FabriqueMQTT.getSingelton().getSingletonServeurMQTT().traiterAnnonce(this,annonce);
        } catch (AnnonceNonPermise e) {
            throw new RuntimeException(e);
        }
    }
}
