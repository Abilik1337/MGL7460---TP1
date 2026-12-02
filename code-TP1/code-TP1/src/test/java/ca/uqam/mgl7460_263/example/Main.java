package ca.uqam.mgl7460_263.example;

import ca.uqam.mgl7460_263.types.utils.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //  1.  Créér deux moteurs
        Moteur moteur1 = new Moteur();
        Moteur moteur2 = new Moteur();

        //  2.  Les inscrire comme annonceurs pour modification de
        //      température et de vitesse
        moteur1.inscrireTypeAnnonce(new TypeAnnonce(TypeModification.Modification,"vitesse"));
        moteur1.inscrireTypeAnnonce(new TypeAnnonce(TypeModification.Modification,"temperature"));

        moteur2.inscrireTypeAnnonce(new TypeAnnonce(TypeModification.Modification,"vitesse"));
        moteur2.inscrireTypeAnnonce(new TypeAnnonce(TypeModification.Modification,"temperature"));

        //  3.  Créer un affichage moteur
        AffichageMoteur affichageMoteur = new AffichageMoteur();

        //  4.  L'abonner aux modifications de changement de temperature de moteur1 et de changement
        //      de vitesse de moteur2
        //      a.  Pour la modification de temperature,
        //          i.  je ne m'intéresse qu'à celle de moteur1
        FiltreAnnonce filtreTemp = (abonne, annonce) -> annonce.donneesAnnonce().annonceur().equals(moteur1);
        //          ii. Pour le traitement, juste reafficher la temperature
        TraitementAnnonce traitementTemp =  (abonneMQTT, annonce) -> ((AffichageMoteur)abonneMQTT).afficherTemperature();
        affichageMoteur.abonneMoi(new Abonnement(affichageMoteur,new TypeAnnonce(TypeModification.Modification,"temperature"),filtreTemp,traitementTemp));

        //      b.  Pour la modification de vitesse,
        //          i.  je ne m'intéresse qu'à celle de moteur2
        FiltreAnnonce filtreVitesse = (abonne, annonce) -> annonce.donneesAnnonce().annonceur().equals(moteur2);
        //          ii. Pour le traitement, juste reafficher la temperature
        TraitementAnnonce traitementVitesse =  (abonneMQTT, annonce) -> ((AffichageMoteur)abonneMQTT).afficherVitesse();
        affichageMoteur.abonneMoi(new Abonnement(affichageMoteur,new TypeAnnonce(TypeModification.Modification,"vitesse"),filtreVitesse,traitementVitesse));



        //  5   Modifier la temperature de moteur1
        System.out.println("Modification temperature de moteur1");
        moteur1.setTemperature(90);

        //  6.  Modifier la vitesse de moteur1
        System.out.println("Modification vitesse de moteur1");
        moteur1.setVitesse(1600);

        //  7.  Modifier la temperature de moteur2
        System.out.println("Modification temperature de moteur2");
        moteur2.setTemperature(100);

        //  8.  Modifier la vitesse de moteur2
        System.out.println("Modification vitesse de moteur2");
        moteur2.setVitesse(1500);
    }
}