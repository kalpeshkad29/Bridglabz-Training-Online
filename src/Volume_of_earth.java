public class Volume_of_earth {
    public static void main(String[] args){
        int radiusInKm=6378;
        double radiusInMiles= radiusInKm/1.6;
        double volumeInKm =(4.0/3.0)*Math.PI* Math.pow(radiusInKm,3);
        double volumeInMiles= (4.0/3.0)*Math.PI*Math.pow(radiusInMiles,3);
        System.out.printf("The volume of Earth in cubic kilometers is %.2f " +
                "and cubic miles is %.2f%n",volumeInKm,volumeInMiles);
    }
}
