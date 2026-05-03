/*
 * CSCI 310 - Data Structures
 * HW 11 - Balanced Symbols
 * Alexander Brown
*/

// A generic stack implemented with a doubly linked list.
public class DLinked_StackGeneric<E> extends Object implements StackGeneric_Interface<E> {
	private int size; // The number of elements currently in this stack.
	private DNode_Generic<E> tos; // A reference to the top of this stack.

	public DLinked_StackGeneric() {
		// Constructs an empty stack.
		this.size = 0;
		this.tos = null;
	}

	@Override public void push(E element) {
		// Adds the given element to the top of the stack.
		DNode_Generic<E> newNode = new DNode_Generic<E>(element);
		if (this.size == 0) {
			this.tos = newNode;
		} else {
			newNode.next = this.tos;
			this.tos.prev = newNode;
			this.tos = newNode;
		}
		this.size++;
	}

	@Override public void clear() {
		// Removes all elements from this stack. If the stack is empty, nothing is done.
		if (this.size != 0) {
			this.size = 0;
			this.tos = null;
		}
	}

	@Override public E pop() throws EmptyStackException {
		// Removes and returns the element at the top of this stack.
		if (this.size == 0) {
			throw new EmptyStackException("pop exception on empty stack");
		}

		E result = this.tos.element;
		if (this.size == 1) {
			this.tos = null;
		} else {
			this.tos = this.tos.next;
			this.tos.prev = null;
		}
		this.size--;
		return result;
	}

	@Override public boolean isEmpty() {
		// Returns true if this stack is empty, returns false otherwise.
		return this.size == 0;
	}

	@Override public E peek() throws EmptyStackException {
		// Returns but does not remove the element at the top of this stack.
		if (this.size == 0) {
			throw new EmptyStackException("peek exception on empty stack");
		}
		return this.tos.element;
	}

	@Override public int size() {
		// Returns the number of elements in this stack.
		return this.size;
	}

	@Override public String toString() {
		// Returns a string representation of this stack.
		StringBuilder result = new StringBuilder("TOS [");
		DNode_Generic<E> current = this.tos;
		while (current != null) {
			result.append(current.element);
			if (current.next != null) {
				result.append(", ");
			}
			current = current.next;
		}
		result.append("]");
		return result.toString();
	}
}