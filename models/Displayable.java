package models;

/**
 * Defines a common contract for HRIS entities that can display formatted
 * details and provide a concise one-line summary.
 *
 * <p>
 * Implemented by {@link Person}, {@link Department}, and {@link Position} to
 * enable polymorphic rendering across heterogeneous HRIS objects.
 * </p>
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public interface Displayable {

    /**
     * Prints the complete formatted details of this entity to standard output.
     */
    void displayInformation();

    /**
     * Returns a concise single-line summary describing this entity.
     *
     * @return a human-readable summary string
     */
    String getSummary();
}
