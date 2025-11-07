public class Zoo {

    private Aquatic[] aquaticAnimals;
    private int count;

    public Zoo(int capacity) {
        aquaticAnimals = new Aquatic[capacity];
        count = 0;
    }


    public void addAquaticAnimal(Aquatic animal) throws ZooFullException, InvalidAgeException {

        if (animal.getAge() < 0) {
            throw new InvalidAgeException("Âge d’animal invalide : l’âge ne peut pas être négatif.");
        }


        if (count >= aquaticAnimals.length) {
            throw new ZooFullException("Le zoo est plein, impossible d’ajouter un nouvel animal.");
        }


        aquaticAnimals[count++] = animal;
        System.out.println(animal.getName() + " ajouté avec succès au zoo.");
    }


    public void makeAllSwim() {
        for (int i = 0; i < count; i++) {
            aquaticAnimals[i].swim();
        }
    }

    public double getMaxPenguinDepth() {
        double maxDepth = 0;
        for (int i = 0; i < count; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                double depth = ((Penguin) aquaticAnimals[i]).getDivingDepth();
                if (depth > maxDepth) {
                    maxDepth = depth;
                }
            }
        }
        return maxDepth;
    }

    public void displayNumberByType() {
        int dolphinCount = 0, penguinCount = 0;
        for (int i = 0; i < count; i++) {
            if (aquaticAnimals[i] instanceof Dolphin)
                dolphinCount++;
            else if (aquaticAnimals[i] instanceof Penguin)
                penguinCount++;
        }
        System.out.println("Nombre de dauphins : " + dolphinCount);
        System.out.println("Nombre de pingouins : " + penguinCount);
    }

    public int getTotalAnimals() {
        return count;
    }
}
