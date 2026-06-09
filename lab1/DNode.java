/**
 * A simple node class for a singly-linked list.  Each node has a
 * reference to a stored element and a next node.
 * This class is based on the <code>DNode</code> class by Roberto Tamassia.
 *
 * @author Jochen Lang
 */

public class DNode {
  private Object element;
  private DNode next;
  private DNode prev; // Added as the new prev

  DNode() { this(null, 0, null); }
    DNode(DNode p, Object e, DNode n) { // Added prev to represent the doubly linked node
    element = e;
    next = n;
	prev = p; // Added as the new prev
  }
  public void setElement(Object newElem) { element = newElem; }
  public void setNext(DNode newNext) { next = newNext; }
  public void setPrev(DNode newPrev) { prev = newPrev; } //Added for the new pointer prev node
  
  public Object getElement() { return element; }
  public DNode getNext() { return next; }
  public DNode getPrev() { return prev; } // Added to return the value of prev
}