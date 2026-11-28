class OddityFinder {
  public static void main(String[] args) {
    int[] intArray = {32, 67, 86, 90, 26, 34, 92, 13, 70, 50};
    
    for (int number : intArray) {
      // Call your custom method
      if (isOdd(number)) System.out.print(number + "\n");
    }
  }

  // Give the correct return type for your method
  public static boolean isOdd(int n) {
    // Use clever math to determine that it is odd
    return (n % 2) != 0;
  }
}
/*The compiler is stopping because the blanks (____) were never replaced with real Java code. Java doesn't know what ____ means, so it reports "cannot find symbol" for each one. That message simply means the compiler found a name it doesn't recognize as a class, method, or variable.

Each blank stands for a different concept:

Method call: the if needs the name of the method you're calling. Your method is named isOdd.
Return type: every method declares what kind of value it hands back. Since isOdd answers a yes/no question, it should return a boolean.
Expression: the modulo operator % gives the remainder of a division. An odd number divided by 2 leaves a remainder of 1, while an even number leaves 0. Using the parameter n, you can check whether that remainder is nonzero.
How do you fix it?

Replace each blank with the matching piece:

if (isOdd(number)) System.out.print(number + "\n");

public static boolean isOdd(int n) {

return (n % 2) != 0;
Now the call matches the method name, the return type fits the true/false result of the comparison, and n % 2 uses the remainder to test for oddness. Once all three blanks are filled in, the compile errors should disappear and your program will print only the odd numbers.*/