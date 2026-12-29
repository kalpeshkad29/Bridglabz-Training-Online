public class Q1_Count_Buses {
    public static void main(String[] args) {
        String[] type={"Bus","Truck","Bus"};
        String[] reg={"MH-01","GJ-02","KA-03"};

        int [] mileage={45000,18000,32000};
        int n =mileage.length;
        int bus=0;
        int truck=0;
        for(int i=0;i<n;i++){

            if(type[i].equals("Bus")){
                bus++;
            }
            else {
                truck++;
            }
        }
        for (int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if (mileage[j]>mileage[j+1]){
                    int temp=mileage[j];
                    mileage[j]=mileage[j+1];
                    mileage[j+1]=temp;
                    String tempReg =reg[j];
                    reg[j]=reg[j+1];
                    reg[j+1]=tempReg;
                    String tempType=type[j];
                    type[j]=type[j+1];
                    type[j+1]=tempType;
                }
            }
        }
        System.out.println("Fleet counts -> Buses: "+bus+" | Trucks: "+truck);
        System.out.println("Ordered by mileage: ");
        for(int i=0;i<n;i++){
            System.out.println((i+1)+" ["+reg[i]+"] "+mileage[i]+" km");
        }

    }
}
