import java.util.Scanner;

public class ResumeScreeningSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input Job Description
        System.out.println("Enter Job Description:");
        String jobDescription = sc.nextLine().toLowerCase();

        // Input Resume
        System.out.println("Enter Candidate Resume:");
        String resume = sc.nextLine().toLowerCase();

        // Split words into arrays
        String[] jobWords = jobDescription.split(" ");
        String[] resumeWords = resume.split(" ");

        int matchCount = 0;

        // Compare words
        for (int i = 0; i < jobWords.length; i++) {
            for (int j = 0; j < resumeWords.length; j++) {
                if (jobWords[i].equals(resumeWords[j])) {
                    matchCount++;
                    break;  // avoid counting same word multiple times
                }
            }
        }

        // Calculate percentage
        double matchPercentage = ((double) matchCount / jobWords.length) * 100;

        System.out.println("Match Percentage: " + matchPercentage + "%");

        sc.close();
    }
}