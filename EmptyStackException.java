/*
 * CSCI 310 - Data Structures
 * HW 11 - Balanced Symbols
 * Alexander Brown
*/

// Exception thrown when trying to access elements of an empty stack.
public class EmptyStackException extends RuntimeException{
	public EmptyStackException() {
		// Default constructor.
		super("Stack is empty.");
	}

	public EmptyStackException(String s) {
		// Constructs an EmpthStackException with the specified detail message.
		super(s);
	}
}
