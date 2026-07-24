package LibrayManagementProject;


	import java.time.LocalDate;
	import java.time.temporal.ChronoUnit;
	import java.util.ArrayList;
	import java.util.HashMap;

	public class Library {

	    ArrayList<Book> books = new ArrayList<>();
	    HashMap<String, Book> issuedBooks = new HashMap<>();
	    HashMap<String, LocalDate> issueDates = new HashMap<>();

	    public void addBook(Book book) {
	        books.add(book);
	    }

	    public void showBooks() {
	        for (Book b : books) {
	            System.out.println(b);
	        }
	    }

	    public void searchBook(String title) {
	        for (Book b : books) {
	            if (b.getTitle().equalsIgnoreCase(title)) {
	                System.out.println("Book Found: " + b);
	                return;
	            }
	        }
	        System.out.println("Book Not Found");
	    }

	    public void issueBook(String student, int id) {

	        for (Book b : books) {

	            if (b.getId() == id && !b.isIssued()) {

	                b.setIssued(true);

	                issuedBooks.put(student, b);
	                issueDates.put(student, LocalDate.now());

	                System.out.println("Book Issued Successfully");
	                return;
	            }
	        }

	        System.out.println("Book Not Available");
	    }

	    public void returnBook(String student) {

	        if (!issuedBooks.containsKey(student)) {
	            System.out.println("No Book Issued");
	            return;
	        }

	        Book b = issuedBooks.get(student);
	        b.setIssued(false);

	        LocalDate issueDate = issueDates.get(student);
	        long days = ChronoUnit.DAYS.between(issueDate, LocalDate.now());

	        if (days > 7) {

	            long fine = (days - 7) * 10;

	            System.out.println("Fine = Rs." + fine);
	        } else {
	            System.out.println("No Fine");
	        }

	        issuedBooks.remove(student);
	        issueDates.remove(student);

	        System.out.println("Book Returned");
	    }
	}


