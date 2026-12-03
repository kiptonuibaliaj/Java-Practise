public class SalesCalculator {
    public static void main(String[] args) {
        List<Double> sales = List.of(200.0, 450.0, 700.0, 150.0, 300.0);

        double totalSalesAfterTax = sales.stream()
        	// Apply 10% tax increase to each transaction
            .map(amount -> amount * 1.1) 
            // Sum up all the updated sales values.
            .reduce(0.0, (sum, value) -> sum + value);

        System.out.println("Total Sales After Tax: $" + totalSalesAfterTax);
    }
}
/*
concept behind it. The reduce() method combines all the elements of a stream into a single value. It takes two arguments:

An identity (the starting value), which you correctly set to 0.0.
A lambda expression that describes how to combine two values. In (sum, value) -> ..., sum is the running total so far, and value is the next element coming from the stream.*/