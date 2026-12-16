package ro.adrian;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class PersonResultValidator {

  private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

  public void validate(String line) {
    String[] lineParts = line.split(",", -1);
    if (lineParts.length != 3) {
      throw new IllegalArgumentException("The line must contain 3 elements");
    }

    String firstName = lineParts[0];
    if (firstName.isBlank()) {
      throw new IllegalArgumentException("First name must be provided");
    }

    String lastName = lineParts[1];
    if (lastName.isBlank()) {
      throw new IllegalArgumentException("Last name must be provided");
    }

    String birthDate = lineParts[2];
    if (birthDate.isBlank()) {
      throw new IllegalArgumentException("Date of birth must be provided");
    }

    try {
      LocalDate.parse(birthDate, FORMATTER);
    } catch (DateTimeParseException e) {
      throw new IllegalArgumentException("Provide a valid date of birth", e);
    }
  }
}
