public class Conditions {
    public static void main(String[] args) {

        int age = 20;
        boolean inscrit = true;
        boolean boursier = false;

        System.out.println("Etudiant majeur et inscrit : " + (age >= 18 && inscrit));

        System.out.println("Etudiant inscrit ou boursier : " + (inscrit || boursier));

        System.out.println("Etudiant non inscrit : " + (!inscrit));

        System.out.println("Etudiant majeur, inscrit et non boursier : " + (age >= 18 && inscrit && !boursier));

    }
}