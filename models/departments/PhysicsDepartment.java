package models.departments;

import models.Department;
import java.time.LocalDate;

/**
 * Concrete Department subclass representing the Physics Department.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class PhysicsDepartment extends Department {

    private String[] researchFocusAreas;
    private double labEquipmentGrant;
    private int activeExperimentsCount;

    /** Creates a PhysicsDepartment with default organizational settings. */
    public PhysicsDepartment() {
        super(
                "PHYS",
                "Physics",
                "Pursues theoretical physics, super-asymmetry, and high-precision laser experimentation.",
                "Physical Sciences Hall, 4th Floor",
                6_500_000.00,
                10,
                LocalDate.of(2000, 8, 15),
                true);
        this.researchFocusAreas = new String[] {
                "String Theory & Super-Asymmetry",
                "High-Energy Laser Interferometry",
                "Quantum Mechanics"
        };
        this.labEquipmentGrant = 900_000.00;
        this.activeExperimentsCount = 5;
    }

    /**
     * Allocates funds from the physics laboratory equipment grant.
     *
     * @param amount amount to allocate in PHP
     * @return {@code true} if sufficient grant remains and allocation succeeded
     */
    public boolean allocateResearchGrant(double amount) {
        if (amount <= 0.0 || amount > labEquipmentGrant) {
            return false;
        }
        labEquipmentGrant -= amount;
        return true;
    }

    /**
     * Checks whether the department actively researches a given focus area.
     *
     * @param keyword keyword or phrase to match against research focus areas
     * @return {@code true} if a focus area contains the keyword
     */
    public boolean hasResearchFocus(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return false;
        }
        String lower = keyword.trim().toLowerCase();
        for (int i = 0; i < researchFocusAreas.length; i++) {
            if (researchFocusAreas[i].toLowerCase().contains(lower)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns a copy of the department's research focus areas.
     *
     * @return array of focus area names
     */
    public String[] getResearchFocusAreas() {
        String[] copy = new String[researchFocusAreas.length];
        for (int i = 0; i < researchFocusAreas.length; i++) {
            copy[i] = researchFocusAreas[i];
        }
        return copy;
    }

    /**
     * Returns the remaining laboratory equipment grant in PHP.
     * @return the remaining laboratory equipment grant in PHP
     */
    /** @return the remaining laboratory equipment grant in PHP */
    public double getLabEquipmentGrant() { return labEquipmentGrant; }
    /**
     * Returns the number of active physics experiments.
     * @return the number of active physics experiments
     */
    /** @return the number of active physics experiments */
    public int getActiveExperimentsCount() { return activeExperimentsCount; }

    /**
     * Sets the laboratory equipment grant in PHP (must be non-negative).
     * @param labEquipmentGrant the laboratory equipment grant in PHP (must be non-negative)
     */
    /** @param labEquipmentGrant the laboratory equipment grant in PHP (must be non-negative) */
    public void setLabEquipmentGrant(double labEquipmentGrant) {
        if (labEquipmentGrant >= 0.0) {
            this.labEquipmentGrant = labEquipmentGrant;
        }
    }
    /**
     * Sets the number of active experiments (must be non-negative).
     * @param activeExperimentsCount the number of active experiments (must be non-negative)
     */
    /** @param activeExperimentsCount the number of active experiments (must be non-negative) */
    public void setActiveExperimentsCount(int activeExperimentsCount) {
        if (activeExperimentsCount >= 0) {
            this.activeExperimentsCount = activeExperimentsCount;
        }
    }

    @Override
    public String getDepartmentCategory() {
        return "Natural Sciences & Research";
    }

    @Override
    public double calculateOperationalOverhead() {
        return 300_000.00 + (activeExperimentsCount * 85_000.00);
    }

    @Override
    public void displaySpecificDetails() {
        System.out.printf("Remaining Lab Grant: PHP %,.2f%n", labEquipmentGrant);
        System.out.println("Active Experiments:  " + activeExperimentsCount);
        System.out.println("Research Focus Areas:");
        for (int i = 0; i < researchFocusAreas.length; i++) {
            System.out.println("  * " + researchFocusAreas[i]);
        }
    }
}
