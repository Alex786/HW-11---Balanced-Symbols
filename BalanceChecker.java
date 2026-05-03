/*
 * CSCI 310 - Data Structures
 * HW 11 - Balanced Symbols
 * Alexander Brown
*/

import java.util.ArrayList;

public class BalanceChecker extends Object implements BalanceChecker_Interface {
	private ArrayList<Character> closingChars; // List containing the closing symbol for each corresponding opening symbol.
	private ArrayList<Character> openingChars; // List containing the opening symbol for each corresponding closing symbol.

	public BalanceChecker() {
		// Default constructor for the BalancedChecker.
		closingChars = new ArrayList<Character>();
		openingChars = new ArrayList<Character>();
	}

	@Override public void addPair(Character open, Character close) throws DuplicateCharacterException {
		// Adds a pair of open/close characters.
		if (openingChars.contains(open) || closingChars.contains(close)) {
			throw new DuplicateCharacterException("Duplicate character found.");
		}

		openingChars.add(open);
		closingChars.add(close);
	}

	@Override public boolean isBalanced(String s) {
		// Checks the given parameter and returns true if it contains balanced symbols and returns false if the symbols are not balanced.
		DLinked_StackGeneric<Character> stack = new DLinked_StackGeneric<Character>();
		for (int i = 0; i < s.length(); i++) {
			Character c = s.charAt(i);
			if (openingChars.contains(c)) {
				stack.push(c);
			} else if (closingChars.contains(c)) {
				if (stack.isEmpty()) {
					return false;
				} else {
					Character top = stack.pop();
					if (!match(top, c)) {
						return false;
					}
				}
			}
		}
		return stack.isEmpty();
	}

	@Override public boolean isOpening(Character c) {
		// Checks to see if the given character has already been added as an opening symbol.
		for (Character ch : openingChars) {
			if (ch.equals(c)) {
				return true;
			}
		}
		return false;
	}

	@Override public boolean isClosing(Character c) {
		// Checks to see if the given character has already been added as a closing symbol.
		for (Character ch : closingChars) {
			if (ch.equals(c)) {
				return true;
			}
		}
		return false;
	}

	@Override public boolean match(Character c1, Character c2) {
		// Check of the two given characters are a match.
		int openIndex = openingChars.indexOf(c1);
		int closeIndex = closingChars.indexOf(c2);
		return openIndex != -1 && openIndex == closeIndex;
	}
}
