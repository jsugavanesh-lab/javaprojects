package MovieTicketBookingProject;


	import java.util.Scanner;

	public class MovieTicketBookingSystem {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        Theatre theatre = new Theatre(5, 5); // 5 Rows, 5 Columns

	        while (true) {

	            System.out.println("\n===== Movie Ticket Booking =====");
	            System.out.println("1. Show Seats");
	            System.out.println("2. Book Seat");
	            System.out.println("3. Cancel Seat");
	            System.out.println("4. Exit");

	            System.out.print("Enter Choice: ");
	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    theatre.showSeats();
	                    break;

	                case 2:
	                    System.out.print("Enter Row (0-4): ");
	                    int row = sc.nextInt();

	                    System.out.print("Enter Column (0-4): ");
	                    int col = sc.nextInt();

	                    theatre.bookSeat(row, col);
	                    break;

	                case 3:
	                    System.out.print("Enter Row (0-4): ");
	                    row = sc.nextInt();

	                    System.out.print("Enter Column (0-4): ");
	                    col = sc.nextInt();

	                    theatre.cancelSeat(row, col);
	                    break;

	                case 4:
	                    System.out.println("Thank You!");
	                    System.exit(0);

	                default:
	                    System.out.println("Invalid Choice");
	            }
	        }
	    }
	}


