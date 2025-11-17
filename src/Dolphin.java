public class Dolphin extends Aquatic {
    protected float swimmingSpeed;

    public Dolphin() {}

    public Dolphin(String name, String habitat, float swimmingSpeed) {
        super(name, habitat);
        this.swimmingSpeed = swimmingSpeed;
    }

    @Override
    public String toString() {
        return super.toString() + ", Dolphin{swimmingSpeed=" + swimmingSpeed + "}";
    }

    @Override
    public void swim() {
        System.out.println("This dolphin is swimming.");
    }
}
