import java.io.OptionalDataException;

public class productSales implements iProduct {
    public int TotalSales(int [][] productSales) {
        int total = 0;
        for(int [] year : productSales)
            for(int sale : year)
                total += sale;
        return total;
        }
        public double AverageSales(int [][] productSales) {
        int total = TotalSales((productSales);
        int count = 0;
        for (int [] year : productSales);
       count += total;
        return (double)(count/total);
        }
        public int max(int [][] productSales) {
        int max= productSales[0][0];
        for(int [] year : productSales)
            for(int sale : year)
                if (sale>max)
                    max = sale;
        return max;
        }
        public int min(int [][] productSales) {
            int min = productSales[0][0];
            for (int[] year : productSales)
                for (int sale : year)
                    if (sale < min)
                        min = sale;
            return min;
        }
}



