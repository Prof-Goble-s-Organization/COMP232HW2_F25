/**
 * Interface used by an ADT to indicate that a COMP232Iterator can be obtained for
 * the data structure.
 * 
 * @author Grant Braught
 * @author Dickinson College
 * @version Feb 18, 2016
 */
public interface COMP232Iterable<E> {

	/**
	 * Get a COMP232Iterator for the elements of this data structure.
	 * 
	 * @return a COMP232Iterator for the data structure.
	 */
	public COMP232Iterator<E> getIterator();
}