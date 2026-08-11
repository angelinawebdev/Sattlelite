public class Satellite {

    private String name;
    private String type;
    private int health;

    public Satellite(String name, String type) {
        this.name = name;
        this.type = type;
        this.health = 100;
        this.score = 50;
    }

    public void ping() {
        System.out.println(name + " is responding.");
    }

    public void tick() {
        System.out.println(name + " updated.");
    }

    @Override
    public String toString() {
        return name + " | " + type + " | Health: " + health;
        System.out.println(name + "is responding.");

    }
}