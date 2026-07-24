package LibrayManagementProject;


	import java.util.Scanner;

	public class LibraryManagementSystem {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        Library library = new Library();

	        while (true) {

	            System.out.println("\n===== Library Menu =====");
	            System.out.println("1.Add Book");
	            System.out.println("2.Show Books");
	            System.out.println("3.Search Book");
	            System.out.println("4.Issue Book");
	            System.out.println("5.Return Book");
	            System.out.println("6.Exit");

	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:

	                    System.out.print("Book ID: ");
	                    int id = sc.nextInt();

	                    sc.nextLine();

	                    System.out.print("Title: ");
	                    String title = sc.nextLine();

	                    System.out.print("Author: ");
	                    String author = sc.nextLine();

	                    library.addBook(new Book(id, title, author));

	                    break;

	                case 2:

	                    library.showBooks();
	                    break;

	                case 3:

	                    sc.nextLine();

	                    System.out.print("Enter Title: ");
	                    String search = sc.nextLine();

	                    library.searchBook(search);

	                    break;

	                case 4:

	                    System.out.print("Student Name: ");
	                    String student = sc.next();

	                    System.out.print("Book ID: ");
	                    int issueId = sc.nextInt();

	                    library.issueBook(student, issueId);

	                    break;

	                case 5:

	                    System.out.print("Student Name: ");
	                    String name = sc.next();

	                    library.returnBook(name);

	                    break;

	                case 6:

	                    System.exit(0);

	                default:

	                    System.out.println("Invalid Choice");
	            }
	        }
	    }
	}


