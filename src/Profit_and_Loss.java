public class Profit_and_Loss {
    public static void main(String[] args){
        int costprice=129;
        int sellingprice=191;
        int profit=sellingprice-costprice;
        double profitpercentage=(profit*100.0)/costprice;
        System.out.printf("The cost price is INR %d and selling price is INR %d\n" +
                        "and the profit is INR %d and the profit percentage is %.2f%% "
                         ,costprice,sellingprice,profit,profitpercentage);
    }
}
