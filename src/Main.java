public class Main {
    public static void main(String[] args) {


        Zoo zoo = new Zoo(3);


        Dolphin d1 = new Dolphin("Flipper", 5, "Ocean", 25.5);
        Penguin p1 = new Penguin("Pingo", 3, "Antarctica", 15);
        Penguin p2 = new Penguin("Snow", 4, "Antarctica", 25);
        Penguin p3 = new Penguin("Ice", -2, "Antarctica", 10); // âge invalide


        try {
            zoo.addAquaticAnimal(d1);
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("Nombre total d’animaux : " + zoo.getTotalAnimals());

        try {
            zoo.addAquaticAnimal(p1);
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("Nombre total d’animaux : " + zoo.getTotalAnimals());

        try {
            zoo.addAquaticAnimal(p2);
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("Nombre total d’animaux : " + zoo.getTotalAnimals());


        try {
            zoo.addAquaticAnimal(p3);
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        System.out.println("Nombre total d’animaux : " + zoo.getTotalAnimals());


        try {
            zoo.addAquaticAnimal(new Dolphin("Blue", 6, "Ocean", 20));
        } catch (ZooFullException | InvalidAgeException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        System.out.println("Nombre final d’animaux : " + zoo.getTotalAnimals());
    }
}
