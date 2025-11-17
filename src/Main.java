public class Main {
    public static void main(String[] args) {

        // Instruction 21: Instances avec constructeurs par défaut
        Aquatic aq = new Aquatic();
        Terrestrial t = new Terrestrial();
        Dolphin d = new Dolphin();
        Penguin p = new Penguin();

        // Vérification
        System.out.println("Default constructors OK");


        // Instruction 22 : constructeurs paramétrés
        Aquatic aq2 = new Aquatic("Shark", "Ocean");
        Terrestrial t2 = new Terrestrial("Lion", 4);
        Dolphin d2 = new Dolphin("Flipper", "Sea", 35.7f);
        Penguin p2 = new Penguin("Pingu", "Ice Water", 15.2f);

        // Affichage toString
        System.out.println(aq2);
        System.out.println(t2);
        System.out.println(d2);
        System.out.println(p2);

        // Instruction 24 : comportement swim()
        aq2.swim();
        d2.swim();
        p2.swim(); // utilise la méthode de Aquatic
    }
}
