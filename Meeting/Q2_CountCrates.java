public class Q2_CountCrates {
    static int countCrates (int n) {
        if (n==0){
            return 0;
        }
        return n + countCrates(n-1);
    }
    static void display(String fruit,int n){
        int crates=countCrates(n);
        double cost;
        if(fruit.equalsIgnoreCase("Apples")){
            cost=250.00;
        }
        else{
            cost=180.00;
        }
        double total=crates*cost;
        System.out.printf("Total Crates:%d | Total Value:Rs%.2f",crates,total);
    }
    public static void main(String[] args){
        display("Apples",6);
    }
}
