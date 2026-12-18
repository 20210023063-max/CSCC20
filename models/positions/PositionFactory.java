package models.positions;

import models.Position;

/**
 * Factory class responsible for instantiating concrete {@link Position}
 * subclass objects from position title strings stored in {@code hris.db}.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public final class PositionFactory {

    private PositionFactory() {
        // Utility factory class
    }

    /**
     * Instantiates the concrete {@link Position} subclass matching the given
     * position title (case-insensitive). Returns a {@link GenericPosition} if
     * the title does not match a known position.
     *
     * @param positionTitle the position title from the database
     * @return a concrete {@link Position} subclass instance
     */
    public static Position createPosition(String positionTitle) {
        return createPosition(positionTitle, "General");
    }

    /**
     * Instantiates the concrete {@link Position} subclass matching the given
     * title, passing {@code fallbackDepartmentName} if a {@link GenericPosition}
     * must be created.
     *
     * @param positionTitle          the position title from the database
     * @param fallbackDepartmentName department name used only if unmapped
     * @return a concrete {@link Position} subclass instance
     */
    public static Position createPosition(String positionTitle, String fallbackDepartmentName) {
        if (positionTitle == null || positionTitle.isBlank()) {
            return new GenericPosition("Unassigned", fallbackDepartmentName);
        }

        String normalized = positionTitle.trim().toLowerCase();
        switch (normalized) {
            case "aerospace engineer":
                return new AerospaceEngineerPosition();
            case "astrophysicist":
                return new AstrophysicistPosition();
            case "chief magician":
                return new ChiefMagicianPosition();
            case "chief operations officer":
                return new ChiefOperationsOfficerPosition();
            case "experimental physicist":
                return new ExperimentalPhysicistPosition();
            case "head librarian":
                return new HeadLibrarianPosition();
            case "it officer":
                return new ITOfficerPosition();
            case "neurobiologist":
                return new NeurobiologistPosition();
            case "pharmaceutical sales representative":
                return new PharmaceuticalSalesRepresentativePosition();
            case "research microbiologist":
                return new ResearchMicrobiologistPosition();
            case "senior theoretical physicist":
                return new SeniorTheoreticalPhysicistPosition();
            default:
                return new GenericPosition(positionTitle, fallbackDepartmentName);
        }
    }

    /**
     * Creates and returns a plain array containing one instance of each of the
     * 11 known positions present in {@code hris.db}.
     *
     * @return array of all 11 concrete {@link Position} objects
     */
    public static Position[] createAllKnownPositions() {
        return new Position[] {
                new AerospaceEngineerPosition(),
                new AstrophysicistPosition(),
                new ChiefMagicianPosition(),
                new ChiefOperationsOfficerPosition(),
                new ExperimentalPhysicistPosition(),
                new HeadLibrarianPosition(),
                new ITOfficerPosition(),
                new NeurobiologistPosition(),
                new PharmaceuticalSalesRepresentativePosition(),
                new ResearchMicrobiologistPosition(),
                new SeniorTheoreticalPhysicistPosition()
        };
    }

    /**
     * Creates and returns a plain array of known positions belonging to a
     * specific department.
     *
     * @param departmentName the target department name
     * @return array of matching {@link Position} objects
     */
    public static Position[] createPositionsForDepartment(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            return new Position[0];
        }
        Position[] all = createAllKnownPositions();
        int matchCount = 0;
        for (int i = 0; i < all.length; i++) {
            if (departmentName.equalsIgnoreCase(all[i].getDepartmentName())) {
                matchCount++;
            }
        }
        Position[] matched = new Position[matchCount];
        int index = 0;
        for (int i = 0; i < all.length; i++) {
            if (departmentName.equalsIgnoreCase(all[i].getDepartmentName())) {
                matched[index] = all[i];
                index++;
            }
        }
        return matched;
    }
}
