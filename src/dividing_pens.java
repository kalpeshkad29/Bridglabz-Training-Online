public class dividing_pens {
    public static void main (String[] args){
        int Pens=14;
        int Students=3;
        int penPerStudent= Pens/Students;
        int remainingPens=Pens%Students;
        System.out.println("The pen per student is " + penPerStudent +
                " and the remaining pen not distributed is "+ remainingPens);
    }
}
