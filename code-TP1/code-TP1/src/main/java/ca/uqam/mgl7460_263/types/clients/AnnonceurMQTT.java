package ca.uqam.mgl7460_263.types.clients;

import ca.uqam.mgl7460_263.types.utils.Annonce;
import ca.uqam.mgl7460_263.types.utils.AnnonceNonPermise;
import ca.uqam.mgl7460_263.types.utils.TypeAnnonce;

public interface AnnonceurMQTT {

    /**
     * Cette méthode permet à un AnnonceurMQTT de s'inscrire auprès du
     * serveur MQTT pour pouvoir publier des annonces de type typeAnnonce
     * @param typeAnnonce
     */
    public void inscrireTypeAnnonce(TypeAnnonce typeAnnonce);

    /**
     * C,est la méthode que l'annonceur utilise pour "publier" une annonce. Cette méthode doit demander
     * au ServeurMQTT de traiter l'annonce
     *
     * Si l'annonceur de n'est pas préalablement inscrit pour pouvoir émettre des annonces du même type
     * (méthode précédente!), alors l'envoi de l'annonce va lever l'exception AnnonceNonPermise
     *
     * @param annonce
     * @throws AnnonceNonPermise
     */
    public void envoyerAnnonce(Annonce annonce) throws AnnonceNonPermise;
}
