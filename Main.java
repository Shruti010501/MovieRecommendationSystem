import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MovieService service = new MovieService();
        
        while (true) {
            System.out.println("\n🎬 Movie Recommendation App");
            System.out.println("1. Show all movies");
            System.out.println("2. Recommend by genre");
            System.out.println("3. Recommend top-rated");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = sc.nextInt();
            sc.nextLine();  // clear buffer
            
            switch (choice) {
                case 1:
                    service.displayAllMovies();
                    break;
                case 2:
                    System.out.print("Enter genre (e.g., Sci-Fi, Action): ");
                    String genre = sc.nextLine();
                    service.recommendByGenre(genre);
                    break;
                case 3:
                    service.recommendTopRated();
                    break;
                case 4:
                    System.out.println("👋 Goodbye!");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println("❌ Invalid choice. Try again.");
            }
        }
    }
}
