public class Q2_temperature {
    public static void main(String[] args) {

        int[] readings = {4, -15, 6, 9, 7, 11};

        boolean found = false;

        for (int i = 0; i < readings.length; i++) {

            // Skip invalid temperature readings
            if (readings[i] < -10) {
                System.out.println("Skipped Glitch : " + readings[i] + " C");
                continue;
            }

            // Stop at the first dangerous temperature
            if (readings[i] > 8) {
                System.out.println("Danger Spike : " + readings[i] + " C");
                System.out.println("Position : " + (i + 1));
                found = true;
                break;
            }
        }

        // If no dangerous temperature is found
        if (!found) {
            System.out.println("All Safe");
        }
    }
}
