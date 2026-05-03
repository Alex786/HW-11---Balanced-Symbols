/*
 * CSCI 310 - Data Structures
 * HW 11 - Balanced Symbols
 * Alexander Brown
*/

// A generic doubly linked node.
public class DNode_Generic<E> extends Object {
	protected E element; // Data element stored in this node.
	protected DNode_Generic<E> next; // Reference to the next node.
	protected DNode_Generic<E> prev; // Reference to the previous node.

	protected DNode_Generic(E element) {
		// Constructs a new node containing the specified data item.
		this.element = element;
		this.next = null;
		this.prev = null;
	}
}
