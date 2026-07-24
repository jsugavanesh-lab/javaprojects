package MovieTicketBookingProject;

public class Theatre {
	

	    private boolean[][] seats;

	    public Theatre(int rows, int cols) {
	        seats = new boolean[rows][cols];
	    }

	    public void showSeats() {
	        System.out.println("\nSeat Layout");
	        System.out.println("O = Available, X = Booked");

	        for (int i = 0; i < seats.length; i++) {
	            for (int j = 0; j < seats[i].length; j++) {
	                if (seats[i][j]) {
	                    System.out.print("X ");
	                } else {
	                    System.out.print("O ");
	                }
	            }
	            System.out.println();
	        }
	    }

	    public void bookSeat(int row, int col) {

	        if (row < 0 || row >= seats.length ||
	            col < 0 || col >= seats[0].length) {

	            System.out.println("Invalid Seat Number");
	            return;
	        }

	        if (seats[row][col]) {
	            System.out.println("Seat Already Booked");
	        } else {
	            seats[row][col] = true;
	            System.out.println("Seat Booked Successfully");
	        }
	    }

	    public void cancelSeat(int row, int col) {

	        if (row < 0 || row >= seats.length ||
	            col < 0 || col >= seats[0].length) {

	            System.out.println("Invalid Seat Number");
	            return;
	        }

	        if (!seats[row][col]) {
	            System.out.println("Seat Already Available");
	        } else {
	            seats[row][col] = false;
	            System.out.println("Booking Cancelled Successfully");
	        }
	    }
	}


