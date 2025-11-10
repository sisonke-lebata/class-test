//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[][] sales = {
                {300,150,700},
                {250,200,600}
        };
        int total = 0;
        int max = sales[0][0];
        int min = sales[0][0];
        int count = 0;
        for(int[] year : sales){
            for(int sale : year){
                total += sale;
                if (sale < min)min = sale;
                if (sale > max)max = sale;
                count++;
            }
        }
        double average=(double)total/count;
        System.out.println("Product sales Report - 2025");
        System.out.println("==================================");
        System.out.println("Total sales  - "+total);
        System.out.println("Average sales  - "+ Math.round(average));
        System.out.println("Maximum sales  - "+ max);
        System.out.println("Minimum sales  - "+ min);


    }
}