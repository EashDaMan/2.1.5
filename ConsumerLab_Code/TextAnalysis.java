public class TextAnalysis {
  
  public static double totalSentiment(String fileName) {
    String text = Review.textToString(fileName);
    double total = 0;
    for (String word : text.split(" ")) {
      total += Review.sentimentVal(Review.removePunctuation(word));
    }
    return total;
  }

  public static void main(String[] args) {
    double review1Score = totalSentiment("movieReview1.txt");
    double review2Score = totalSentiment("movieReview2.txt");

    System.out.println("Home Alone score: " + review1Score);
    System.out.println("Home Alone 2 score: " + review2Score);

    if (review1Score > review2Score) {
      System.out.println("Review 1 is more positive!");
    } else if (review1Score < review2Score) {
      System.out.println("Review 2 is more positive!");
    } else {
      System.out.println("Both reviews are equally positive!");
    }
  }
}