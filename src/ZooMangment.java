import java.util.Scanner;
public class ZooMangment {
    public static void main(String[] args) {
        int nbrCages;
        String zooName;

        Scanner sc = new Scanner(System.in);

        System.out.print("Veuillez entrer le nom du zoo : ");
        zooName = sc.nextLine();
        while (zooName.trim().isEmpty()) {
            System.out.print("Le nom du zoo ne peut pas être vide. Réessayez : ");
            zooName = sc.nextLine();
        }

        System.out.print("Veuillez entrer le nombre de cages : ");
        while (!sc.hasNextInt()) {
            System.out.print("Veuillez entrer un entier positif : ");
            sc.next();
        }
        nbrCages = sc.nextInt();
        while (nbrCages <= 0) {
            System.out.print("Le nombre de cages doit être positif. Réessayez : ");
            nbrCages = sc.nextInt();
        }


        System.out.println("Zoo créé avec succès : " + zooName + " contient " + nbrCages + " cages.");

        sc.close();
    }
}
