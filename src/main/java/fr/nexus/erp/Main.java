package fr.nexus.erp;

public class Main {

    public static void main(String[] args){

        System.out.println("================================");
        System.out.println("DEMARAGE : ");
        System.out.println("================================");

        int niveauUser = 6;

        if (!SystemBoot.droitAccess(niveauUser)){
            System.out.println("Arret du programme");
            return;
        }

        SystemBoot.Etape();

        DataEngine.runPipeline();
    }
}
