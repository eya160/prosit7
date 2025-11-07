public class Penguin extends Aquatic {

    private double divingDepth;

    public Penguin(String name, int age, String habitat, double divingDepth) {
        super(name, age, habitat);
        this.divingDepth = divingDepth;
    }

    public double getDivingDepth() {
        return divingDepth;
    }

    @Override
    public void swim() {
        System.out.println(" The penguin " + name + " is diving to " + divingDepth + " meters.");
    }

    @Override
    public String toString() {
        return "Penguin{name='" + name + "', age=" + age + ", habitat='" + habitat + "', depth=" + divingDepth + "}";
    }
}
