package models.departments;

import models.Department;
import java.time.LocalDate;

/**
 * Concrete Department subclass representing the Microbiology Department.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class MicrobiologyDepartment extends Department {

    private int containmentLevel;
    private int cleanRoomCount;
    private double biohazardDisposalCost;

    /** Creates a MicrobiologyDepartment with default organizational settings. */
    public MicrobiologyDepartment() {
        super(
                "MICRO",
                "Microbiology",
                "Leads pharmaceutical microbiology research, pathogen analysis, and clean-room testing.",
                "Biomedical Research Wing, 3rd Floor",
                4_600_000.00,
                7,
                LocalDate.of(2008, 9, 1),
                true);
        this.containmentLevel = 3;
        this.cleanRoomCount = 2;
        this.biohazardDisposalCost = 290_000.00;
    }

    /**
     * Evaluates the department's bio-containment risk tier based on its
     * containment level.
     *
     * @return risk label ("Low", "Moderate", "High", or "Maximum")
     */
    public String assessContainmentRisk() {
        if (containmentLevel <= 1) {
            return "Low (BSL-1)";
        }
        if (containmentLevel == 2) {
            return "Moderate (BSL-2)";
        }
        if (containmentLevel == 3) {
            return "High (BSL-3)";
        }
        return "Maximum (BSL-4)";
    }

    /**
     * Checks whether personnel entering this department require special
     * high-containment biohazard clearance.
     *
     * @return {@code true} if containment level is 3 or higher
     */
    public boolean requiresSpecialClearance() {
        return containmentLevel >= 3;
    }

    /**
     * Returns the bio-containment level (1 to 4).
     * @return the bio-containment level (1 to 4)
     */
    /** @return the bio-containment level (1 to 4) */
    public int getContainmentLevel() { return containmentLevel; }
    /**
     * Returns the number of clean rooms.
     * @return the number of clean rooms
     */
    /** @return the number of clean rooms */
    public int getCleanRoomCount() { return cleanRoomCount; }
    /**
     * Returns the annual biohazard disposal cost in PHP.
     * @return the annual biohazard disposal cost in PHP
     */
    /** @return the annual biohazard disposal cost in PHP */
    public double getBiohazardDisposalCost() { return biohazardDisposalCost; }

    /**
     * Sets the containment level (1 to 4).
     * @param containmentLevel the containment level (1 to 4)
     */
    /** @param containmentLevel the containment level (1 to 4) */
    public void setContainmentLevel(int containmentLevel) {
        if (containmentLevel >= 1 && containmentLevel <= 4) {
            this.containmentLevel = containmentLevel;
        }
    }
    /**
     * Sets the number of clean rooms (must be non-negative).
     * @param cleanRoomCount the number of clean rooms (must be non-negative)
     */
    /** @param cleanRoomCount the number of clean rooms (must be non-negative) */
    public void setCleanRoomCount(int cleanRoomCount) {
        if (cleanRoomCount >= 0) {
            this.cleanRoomCount = cleanRoomCount;
        }
    }
    /**
     * Sets the annual biohazard disposal cost in PHP.
     * @param biohazardDisposalCost the annual biohazard disposal cost in PHP
     */
    /** @param biohazardDisposalCost the annual biohazard disposal cost in PHP */
    public void setBiohazardDisposalCost(double biohazardDisposalCost) {
        if (biohazardDisposalCost >= 0.0) {
            this.biohazardDisposalCost = biohazardDisposalCost;
        }
    }

    @Override
    public String getDepartmentCategory() {
        return "Natural Sciences & Research";
    }

    @Override
    public double calculateOperationalOverhead() {
        return biohazardDisposalCost + (cleanRoomCount * 110_000.00);
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Containment Risk:    " + assessContainmentRisk());
        System.out.println("Clean Rooms:         " + cleanRoomCount);
        System.out.println("Special Clearance:   " + (requiresSpecialClearance() ? "Required" : "Standard"));
        System.out.printf("Biohazard Disposal:  PHP %,.2f / year%n", biohazardDisposalCost);
    }
}
