package ca.uqam.mgl7460_263.example;

import ca.uqam.mgl7460_263.impl.clients.AbonneMQTTImpl;
import ca.uqam.mgl7460_263.types.clients.AbonneMQTT;

public class AffichageMoteur extends AbonneMQTTImpl implements AbonneMQTT   {

    private Moteur moteur;

    public void afficherVitesse() {
        System.out.println("Affichage vitesse moteur");
    }

    public void afficherTemperature() {
        System.out.println("Affichage temperature moteur");
    }

    public Moteur getMoteur() {return moteur;}
}
