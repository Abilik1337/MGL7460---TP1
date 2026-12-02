package ca.uqam.mgl7460_263.unit_testing;

import ca.uqam.mgl7460_263.etude_cas.types.Client;
import ca.uqam.mgl7460_263.etude_cas.types.FabriqueEtudeCas;
import ca.uqam.mgl7460_263.etude_cas.types.Produit;

public class CreationDonneesEtudeCas {

    public static FabriqueEtudeCas singletonFabrique = FabriqueEtudeCas.getSingleton();

    public static String CODE_TABLE = null;

    public static String CODE_CHAISE = null;

    public static String CODE_LAMPE = null;

    public static String CODE_PAULINE = null;

    public static String CODE_IBRAHIMA = null;

    public static void creerProduits() {
        Produit table = singletonFabrique.creerProduit("Table", "Table de travail", 325f);
        CODE_TABLE = table.getCode();

        Produit chaise = singletonFabrique.creerProduit("Chaise", "Chaise de bureau ergonomique", 215f);
        CODE_CHAISE = chaise.getCode();

        Produit lampe = singletonFabrique.creerProduit("Lampe","Lampe de table de travail", 79.95f);
        CODE_LAMPE = lampe.getCode();

    }

    public static void creerClients() {
        Client pauline = singletonFabrique.creerClient("Jensen", "Pauline", "525 Sherbrooke Ouest, H3A 1E3, Montréal", "jensen.pauline@yahoo.com", "(514) 987-3000");
        CODE_PAULINE = pauline.getNumeroClient();

        Client ibrahima = singletonFabrique.creerClient("Anan", "Ibrahima", "2100 Saint Urbain, H2X 3X8 Montréal", "anan.ibrahima@courrier.uqam.ca", "(514) 987-3000");
        CODE_IBRAHIMA = ibrahima.getNumeroClient();
    }


}
