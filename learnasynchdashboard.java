public class AsyncDashboard {
    public static void main(String[] args) throws Exception {
        CompletableFuture<UserSummary> userSummaryFuture = CompletableFuture
        	// Fetch the user data
            .supplyAsync(() -> fetchUserData("user123"))
            
            // Create summary based on fetched data
            .thenApply(userData -> createSummary(userData))
            
            // Add exception handling
            /*.exceptionally(ex -> new UserSummary(new UserData("error", "Error User")));*/
            .exceptionally(ex -> new UserSummary(new UserData("error", "Error User")));
        Thread.sleep(5000);
    }
    
    private static UserData fetchUserData(String userId) {
        simulateNetworkLatency(300);
        return new UserData(userId, "John Doe");
    }
    
    private static UserSummary createSummary(UserData userData) {
        simulateNetworkLatency(200);
        return new UserSummary(userData);
    }
    
    private static void simulateNetworkLatency(int millis) {
        try { Thread.sleep(millis); } catch (InterruptedException e) {}
    }
}

/*
Let's break down the solution...

Overview

This solution uses a CompletableFuture to asynchronously fetch user data, process it into a summary, and handle any exceptions that might occur during these steps. The approach ensures that all required actions happen in a non-blocking, efficient way.

Step-by-step breakdown

The code starts an asynchronous task with:

CompletableFuture.supplyAsync(() -> fetchUserData("user123"))
This fetches user data in the background.

The result of fetching is then processed:

.thenApply(userData -> createSummary(userData))
This step takes the fetched data and creates a summary from it.

Exception handling is added at the end:

.exceptionally(ex -> new UserSummary(new UserData("error", "Error User")))
If any error occurs during fetching or processing, a fallback summary is created.

Why this solves the exercise

The solution meets all requirements: it fetches user data asynchronously, processes that data, and gracefully handles exceptions within the CompletableFuture chain. This structure is efficient and robust, making it well-suited for real-world asynchronous programming in Java.
*/