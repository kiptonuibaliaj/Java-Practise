class WeightWatcher {
  public static void main(String[] args) {
    int[] weights = {198, 190, 188, 187, 190, 198, 201, 250, 203, 210, 205, 170, 180, 200, 203, 210, 180};

    // Use the correct symbol to mark the difference between the elements and the collection
    for (int weight : weights){
      // Call the right variable to print how much each batch weighs
      System.out.println(weight);
    }
  }
}  /*There was an error in your code
The error comes from the following part of the code:

for (int weight = weights){
  System.out.println(weights);
}
What is the issue?

You're very close, and your overall structure is right. The problem is the symbol between int weight and weights.

In Java, a standard for loop with an = sign expects three parts separated by semicolons: initialization, a condition, and an update (for example, int i = 0; i < 10; i++). When the compiler sees int weight = weights and then a closing parenthesis, it's waiting for a semicolon to continue that three-part structure, which is why it reports ';' expected.

But your goal here is different: you want to go through each element of the weights array one at a time. For that, Java provides the enhanced for loop (also called the "for-each" loop). It uses a colon : to separate the single element variable from the collection being looped over. You can read it as "for each weight in weights."

Once that's fixed, there's one more thing to notice: inside the loop, weight holds the current element, while weights is the whole array. To print how much each batch weighs, you'll want to print the single-element variable rather than the entire collection.

How do you fix it?

Replace the = with a colon :, and print the element variable instead of the array:

for (int weight : weights){
  System.out.println(weight);
}
Now the loop picks up each value in weights, stores it in weight, and prints it. You already had the right ideas and variable names, so this is just a small syntax adjustment. Nice work getting this far! */