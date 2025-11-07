public abstract class Aquatic extends Animal {

    public Aquatic(String name, int age, String habitat) {
        super(name, age, habitat);
    }


    public abstract void swim();


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Aquatic other = (Aquatic) obj;
        return age == other.age &&
                name.equals(other.name) &&
                habitat.equals(other.habitat);
    }
}
