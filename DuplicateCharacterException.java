/*
 * CSCI 310 - Data Structures
 * HW 11 - Balanced Symbols
 * Alexander Brown
*/

public class DuplicateCharacterException extends RuntimeException {
	// Thrown when an application attempts to add a duplicate character (either opening or closing).

	public DuplicateCharacterException() {
		super("Duplicate character found.");
	}

	public DuplicateCharacterException(String message) {
		super(message);
	}
}
