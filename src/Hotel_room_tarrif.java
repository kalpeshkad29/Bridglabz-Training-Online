public class Hotel_room_tarrif {
    public static void main(String[] args) {
        char room = 'D';
        int nights = 3;
        boolean peakSeason = true;
        boolean weekend = true;
        boolean breakfast = true;
        double rate = 0;

        if (room == 'S') {
            rate = 2500;
        }
        else if (room == 'D') {
            rate = 4000;
        }
        else if (room == 'U') {
            rate = 7000;
        }
        else {
            System.out.println("Invalid room type");
            return;
        }
        if (peakSeason == true) {
            rate = rate + rate * 0.25;
        }
        if (weekend == true) {
            rate = rate + 500;
        }
        if (breakfast == true) {
            rate = rate + 350;
        }
        double total = rate * nights;

        System.out.println("Nightly Rate: Rs " +  rate);
        System.out.println(nights + "-Night Total: Rs " +total);
    }
}