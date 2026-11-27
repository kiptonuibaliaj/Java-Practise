class SecurityChecker {
  public static void main(String[] args) {
    String url = "https://www.datacamp.com";
    // Enter the right position to retrieve the 's' of the above url
    int charPosition = 5;

    System.out.println("s means secure : ");
    // Enter the correct method on url to find the security character
    System.out.println(url.equals(charPosition));
  }
}