package fr.nexus.erp;

public class SystemBoot {

    public static boolean droitAccess(int niveauAccreditation) {
        if (niveauAccreditation >= 5) {
            System.out.println("Accés autorisé");
            return true;
        } else {
            System.out.println("Accés refusé. Niveau insuffisant ");
            return false;
        }
    }

    public static void Etape() {
        String[] Etape = {"Initialisation", "Connexion DB", "Nettoyage", "Export"};

        System.out.println("Etape du programme");
        for (String etapes : Etape) {
            System.out.println("-" + etapes);
        }


    }

}
