package ro.adrian.reader;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ro.adrian.PersonResultValidator;
import ro.adrian.model.PersonResult;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
public class CSVReader {

  private final FileLinesReader fileLinesReader;
  private final PersonResultValidator personResultValidator;
  private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

  public List<PersonResult> readCsv(String fileName) throws IOException {
    List<String> csvLines = fileLinesReader.readLines(fileName);
    List<PersonResult> persons = new ArrayList<>();

    if (csvLines.isEmpty()) {
      return persons;
    }

    csvLines.removeFirst();

    persons = csvLines.stream()
            .map(line -> {
              try {
                return parseCsvLine(line);
              } catch (IllegalArgumentException e) {
                log.warn("Skipping invalid CSV line", e);
                return null;
              }
            })
            .filter(person -> person != null)
            .toList();
    log.info("CSV processing completed");
    return persons;
  }

  private PersonResult parseCsvLine(String line)  {
    personResultValidator.validate(line);
    String[] lineParts = line.split(",", -1);

    String firstName = lineParts[0];
    String lastName = lineParts[1];
    LocalDate dateOfBirth = LocalDate.parse(lineParts[2], FORMATTER);

    return new PersonResult(firstName, lastName, dateOfBirth);
  }
}
