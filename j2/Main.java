import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, String> reindeers = new HashMap <>();

        reindeers.put("Dasher", "present");
        reindeers.put("Dancer", "Veterinaire");
        reindeers.put("Prancer", "present ?");
        reindeers.put("Vixen", "spa");
        reindeers.put("Comet", "present");
        reindeers.put("Cupid", "Parti");
        reindeers.put("Donner", "present");
        reindeers.put("Blitzen", "present");

        int present = 0;

        for (String status : reindeers.values()) { //foreach equivalent
            if (status.contains("present")) {
                present ++;
            }
        }
        System.out.printf("\n Santa, %d out of 8 reindeers are present in the stable tonight \n", present);
    }
}