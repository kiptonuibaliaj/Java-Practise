public class NullPointer {

    private static String name;

    public static void main(String[] args) {
    	// Call a method on name that will throw a NullPointerException
        if (name != null){
        System.out.println("My name has " + name.length() + " characters.");
    }}
}

/*
Edge cases: NullPointerException
Of all possible edge cases, the null variable one, where an object has not been set, is the one that tends to sneak up on programmers the most. It can arise for many reasons: someone forgot to initialize a variable, an object did not form properly, someone filled in a website form incorrectly, … The list goes on and on.

In Java, when a method is called on a null variable, a NullPointerException is thrown.

In this exercise, try to trigger a NullPointerException in the given code.


Overview

This solution intentionally causes a NullPointerException by calling a method on a variable that is null. It demonstrates how invoking a method on a null reference leads to this specific exception in Java.

Step-by-step breakdown

The variable name is declared as a static String but is not initialized, so its value defaults to null.
In the main method, the code tries to call name.length(). Since name is null, this method call cannot succeed.
The attempt to access length() on a null reference triggers a NullPointerException at runtime.
Why this solves the exercise

By calling a method on the null variable name, the code fulfills the requirement to produce a NullPointerException. This directly demonstrates the concept the exercise is asking you to understand and apply.
*/