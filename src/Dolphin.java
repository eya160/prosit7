public class Dolphin extends Aquatic {

    private double swimmingSpeed;

    public Dolphin(String name, int age, String habitat, double swimmingSpeed) {
        super(name, age, habitat);
        this.swimmingSpeed = swimmingSpeed;
    }

    @Override
    public void swim() {
        System.out.println(" The dolphin " + name + " is swimming at " + swimmingSpeed + " km/h.");
    }

    @Override
    public String toString() {
        return "Dolphin{name='" + name + "', age=" + age + ", habitat='" + habitat + "', speed=" + swimmingSpeed + "}";
    }
}
