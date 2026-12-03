/**
 * Interface contract for any seat that can be booked or cancelled.
 */
public interface Bookable {
    boolean book();
    boolean cancel();
}
