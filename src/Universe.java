import java.util.ArrayList;

public class Universe {

    private ArrayList<Satellite> satellites;

    public Universe() {

        satellites = new ArrayList<>();

        satellites.add(new Satellite("Aurora-1", "Communication"));
        satellites.add(new Satellite("Eagle-2", "Military"));
        satellites.add(new Satellite("SkyEye", "Observation"));
    }

    public void listSatellites() {

        System.out.println("\nSatellites:");

        for (int i = 0; i < satellites.size(); i++) {
            System.out.println((i + 1) + ". " + satellites.get(i));
        }
    }

    public void tick() {

        System.out.println("One tick has passed.");

        for (Satellite s : satellites) {
            s.tick();
        }
    }

    public void pingSatellite(int index) {

        if (index >= 0 && index < satellites.size()) {
            satellites.get(index).ping();
        } else {
            System.out.println("Satellite not found.");
        }
    }
}