package question;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class GuaranteeExpiration {
	public static void main(String[] args) {
		// Purchase date in format dd/MM/yy
		String purchaseDate = "22/02/22";
		// Guarantee period in years
		int guaranteePeriod = 2;

		// Parse purchase date
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yy");
		LocalDate date = LocalDate.parse(purchaseDate, formatter);

		// Calculate expiration date
		LocalDate expirationDate = date.plusYears(guaranteePeriod);

		// Format and print expiration date
		String formattedDate = expirationDate.format(formatter);
		System.out.println("Guarantee expires on: " + formattedDate);
	}
}