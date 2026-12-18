package models.departments;

import models.Department;
import java.time.LocalDate;

/**
 * Concrete Department subclass representing the Biology Department.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class BiologyDepartment extends Department {

    private int biosafetyLevel;
    private int activeLabCount;
    private int specimenStorageUnits;
    private boolean biosafetyAuditPassed;

    /** Creates a BiologyDepartment with default organizational settings. */
    public BiologyDepartment() {
        super(
                "BIO",
                "Biology",
                "Advances neurobiology, cellular biology, and life-sciences experimentation.",
                "Life Sciences Building, 2nd Floor",
                3_800_000.00,
                8,
                LocalDate.of(2004, 6, 1),
                true);
        this.biosafetyLevel = 2;
        this.activeLabCount = 4;
        this.specimenStorageUnits = 12;
        this.biosafetyAuditPassed = true;
    }

    /**
     * Verifies whether the department satisfies biosafety compliance criteria
     * (valid biosafety level 1-4, passed audit, and at least one active lab).
     *
     * @return {@code true} if compliant
     */
    public boolean verifyBiosafetyCompliance() {
        return biosafetyAuditPassed
                && biosafetyLevel >= 1
                && biosafetyLevel <= 4
                && activeLabCount > 0;
    }

    /**
     * Calculates annual laboratory maintenance cost based on labs and storage units.
     *
     * @return laboratory maintenance cost in PHP
     */
    public double calculateLabMaintenanceCost() {
        return (activeLabCount * 75_000.00) + (specimenStorageUnits * 8_500.00);
    }

    /**
     * Returns the biosafety level (1 to 4).
     * @return the biosafety level (1 to 4)
     */
    /** @return the biosafety level (1 to 4) */
    public int getBiosafetyLevel() { return biosafetyLevel; }
    /**
     * Returns the number of active laboratories.
     * @return the number of active laboratories
     */
    /** @return the number of active laboratories */
    public int getActiveLabCount() { return activeLabCount; }
    /**
     * Returns the number of specimen storage units.
     * @return the number of specimen storage units
     */
    /** @return the number of specimen storage units */
    public int getSpecimenStorageUnits() { return specimenStorageUnits; }
    /**
     * Checks whether the latest biosafety audit was passed.
     * @return {@code true} if the latest biosafety audit was passed
     */
    /** @return {@code true} if the latest biosafety audit was passed */
    public boolean isBiosafetyAuditPassed() { return biosafetyAuditPassed; }

    /**
     * Sets the biosafety level (1 to 4).
     * @param biosafetyLevel the biosafety level (1 to 4)
     */
    /** @param biosafetyLevel the biosafety level (1 to 4) */
    public void setBiosafetyLevel(int biosafetyLevel) {
        if (biosafetyLevel >= 1 && biosafetyLevel <= 4) {
            this.biosafetyLevel = biosafetyLevel;
        }
    }
    /**
     * Sets the number of active laboratories (must be non-negative).
     * @param activeLabCount the number of active laboratories (must be non-negative)
     */
    /** @param activeLabCount the number of active laboratories (must be non-negative) */
    public void setActiveLabCount(int activeLabCount) {
        if (activeLabCount >= 0) {
            this.activeLabCount = activeLabCount;
        }
    }
    /**
     * Sets the number of specimen storage units (must be non-negative).
     * @param specimenStorageUnits the number of specimen storage units (must be non-negative)
     */
    /** @param specimenStorageUnits the number of specimen storage units (must be non-negative) */
    public void setSpecimenStorageUnits(int specimenStorageUnits) {
        if (specimenStorageUnits >= 0) {
            this.specimenStorageUnits = specimenStorageUnits;
        }
    }
    /**
     * Updates the flag value.
     * @param biosafetyAuditPassed {@code true} if the biosafety audit passed
     */
    /** @param biosafetyAuditPassed {@code true} if the biosafety audit passed */
    public void setBiosafetyAuditPassed(boolean biosafetyAuditPassed) {
        this.biosafetyAuditPassed = biosafetyAuditPassed;
    }

    @Override
    public String getDepartmentCategory() {
        return "Natural Sciences & Research";
    }

    @Override
    public double calculateOperationalOverhead() {
        return calculateLabMaintenanceCost() + (biosafetyLevel * 30_000.00);
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Biosafety Level:     BSL-" + biosafetyLevel);
        System.out.println("Active Laboratories: " + activeLabCount);
        System.out.println("Specimen Units:      " + specimenStorageUnits);
        System.out.println("Biosafety Compliant: " + (verifyBiosafetyCompliance() ? "Yes (Passed)" : "No (Action Required)"));
    }
}
