package models.departments;

import models.Department;
import java.time.LocalDate;

/**
 * Concrete Department subclass representing the Astronomy Department.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class AstronomyDepartment extends Department {

    private String observatoryName;
    private int telescopeCount;
    private double observatoryMaintenanceCost;
    private String[] scheduledTargets;
    private int scheduledTargetCount;

    /** Creates an AstronomyDepartment with default organizational settings. */
    public AstronomyDepartment() {
        super(
                "ASTRO",
                "Astronomy",
                "Conducts observational and theoretical astrophysics research and planetary discovery.",
                "Observatory Dome, North Wing",
                3_500_000.00,
                6,
                LocalDate.of(2002, 1, 15),
                true);
        this.observatoryName = "Palomar-Caltech Satellite Observatory";
        this.telescopeCount = 3;
        this.observatoryMaintenanceCost = 320_000.00;
        this.scheduledTargets = new String[10];
        this.scheduledTargets[0] = "Planetary Object 2008 NQ17";
        this.scheduledTargets[1] = "Andromeda Galaxy Deep-Field Scan";
        this.scheduledTargetCount = 2;
    }

    /**
     * Schedules a new celestial observation target in the observatory queue.
     *
     * @param celestialTarget name of the celestial object to observe
     * @return {@code true} if scheduled, {@code false} if blank or already queued
     */
    public boolean scheduleObservationSession(String celestialTarget) {
        if (celestialTarget == null || celestialTarget.isBlank()) {
            return false;
        }
        String trimmed = celestialTarget.trim();
        for (int i = 0; i < scheduledTargetCount; i++) {
            if (scheduledTargets[i].equalsIgnoreCase(trimmed)) {
                return false;
            }
        }
        if (scheduledTargetCount == scheduledTargets.length) {
            String[] expanded = new String[scheduledTargets.length * 2];
            for (int i = 0; i < scheduledTargetCount; i++) {
                expanded[i] = scheduledTargets[i];
            }
            scheduledTargets = expanded;
        }
        scheduledTargets[scheduledTargetCount] = trimmed;
        scheduledTargetCount++;
        return true;
    }

    /**
     * Returns a copy of all scheduled celestial observation targets.
     *
     * @return array of scheduled targets
     */
    public String[] getScheduledTargets() {
        String[] copy = new String[scheduledTargetCount];
        for (int i = 0; i < scheduledTargetCount; i++) {
            copy[i] = scheduledTargets[i];
        }
        return copy;
    }

    /**
     * Returns the observatory name.
     * @return the observatory name
     */
    /** @return the observatory name */
    public String getObservatoryName() { return observatoryName; }
    /**
     * Returns the number of active telescopes.
     * @return the number of active telescopes
     */
    /** @return the number of active telescopes */
    public int getTelescopeCount() { return telescopeCount; }
    /**
     * Returns the annual observatory base maintenance cost in PHP.
     * @return the annual observatory base maintenance cost in PHP
     */
    /** @return the annual observatory base maintenance cost in PHP */
    public double getObservatoryMaintenanceCost() { return observatoryMaintenanceCost; }

    /**
     * Sets the observatory name.
     * @param observatoryName the observatory name to set
     */
    /** @param observatoryName the observatory name to set */
    public void setObservatoryName(String observatoryName) { this.observatoryName = observatoryName; }
    /**
     * Sets the number of active telescopes (must be non-negative).
     * @param telescopeCount the number of active telescopes (must be non-negative)
     */
    /** @param telescopeCount the number of active telescopes (must be non-negative) */
    public void setTelescopeCount(int telescopeCount) {
        if (telescopeCount >= 0) {
            this.telescopeCount = telescopeCount;
        }
    }
    /**
     * Sets the annual maintenance cost in PHP (must be non-negative).
     * @param observatoryMaintenanceCost the annual maintenance cost in PHP (must be non-negative)
     */
    /** @param observatoryMaintenanceCost the annual maintenance cost in PHP (must be non-negative) */
    public void setObservatoryMaintenanceCost(double observatoryMaintenanceCost) {
        if (observatoryMaintenanceCost >= 0.0) {
            this.observatoryMaintenanceCost = observatoryMaintenanceCost;
        }
    }

    @Override
    public String getDepartmentCategory() {
        return "Natural Sciences & Research";
    }

    @Override
    public double calculateOperationalOverhead() {
        return observatoryMaintenanceCost + (telescopeCount * 45_000.00);
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Observatory:         " + observatoryName);
        System.out.println("Active Telescopes:   " + telescopeCount);
        System.out.printf("Base Upkeep Cost:    PHP %,.2f / year%n", observatoryMaintenanceCost);
        System.out.println("Scheduled Targets (" + scheduledTargetCount + "):");
        for (int i = 0; i < scheduledTargetCount; i++) {
            System.out.println("  * " + scheduledTargets[i]);
        }
    }
}
