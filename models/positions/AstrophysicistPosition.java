package models.positions;

import models.Position;

/**
 * Concrete Position subclass representing an Astrophysicist in Astronomy.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class AstrophysicistPosition extends Position {

    private int observatoryHoursPerMonth;
    private double nightObservationRate;
    private int discoveredObjectsCount;

    /** Creates an AstrophysicistPosition with default role parameters. */
    public AstrophysicistPosition() {
        super(
                "POS-ASTRO-01",
                "Astrophysicist",
                "Analyzes deep-space telemetry, planetary motion, and astrophysical phenomena.",
                "Astronomy",
                "Senior",
                20,
                92_000.00,
                78_000.00,
                120_000.00,
                8_000.00,
                "Ph.D. in Astrophysics or Astronomy",
                3,
                false,
                true);
        this.observatoryHoursPerMonth = 24;
        this.nightObservationRate = 350.00;
        this.discoveredObjectsCount = 1;
    }

    /**
     * Calculates monthly stipend earned for night-shift observatory hours.
     *
     * @return monthly observatory stipend in PHP
     */
    public double calculateObservatoryStipend() {
        return observatoryHoursPerMonth * nightObservationRate;
    }

    /**
     * Logs a newly verified celestial discovery and returns the updated count.
     *
     * @return updated discovered objects count
     */
    public int logDiscovery() {
        this.discoveredObjectsCount++;
        return this.discoveredObjectsCount;
    }

    /**
     * Returns the scheduled observatory hours per month.
     * @return the scheduled observatory hours per month
     */
    /** @return the scheduled observatory hours per month */
    public int getObservatoryHoursPerMonth() { return observatoryHoursPerMonth; }
    /**
     * Returns the hourly night-observation stipend rate in PHP.
     * @return the hourly night-observation stipend rate in PHP
     */
    /** @return the hourly night-observation stipend rate in PHP */
    public double getNightObservationRate() { return nightObservationRate; }
    /**
     * Returns the number of logged celestial discoveries.
     * @return the number of logged celestial discoveries
     */
    /** @return the number of logged celestial discoveries */
    public int getDiscoveredObjectsCount() { return discoveredObjectsCount; }

    /**
     * Sets the monthly observatory hours (must be non-negative).
     * @param hours the monthly observatory hours (must be non-negative)
     */
    /** @param hours the monthly observatory hours (must be non-negative) */
    public void setObservatoryHoursPerMonth(int hours) {
        if (hours >= 0) {
            this.observatoryHoursPerMonth = hours;
        }
    }
    /**
     * Sets the hourly night-observation rate in PHP (must be non-negative).
     * @param rate the hourly night-observation rate in PHP (must be non-negative)
     */
    /** @param rate the hourly night-observation rate in PHP (must be non-negative) */
    public void setNightObservationRate(double rate) {
        if (rate >= 0.0) {
            this.nightObservationRate = rate;
        }
    }

    @Override
    public double calculateRoleAllowance() {
        return calculateObservatoryStipend();
    }

    @Override
    public double calculateAnnualBonus() {
        return (baseSalary * 0.50) + (discoveredObjectsCount * 15_000.00);
    }

    @Override
    public String[] getRoleResponsibilities() {
        return new String[] {
                "Conduct deep-sky telescopic observations and spectral data analysis",
                "Publish peer-reviewed findings on planetary and galactic phenomena",
                "Collaborate with international observatories and space agencies"
        };
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Observatory Hours:   " + observatoryHoursPerMonth + " hrs/month");
        System.out.printf("Observatory Stipend: PHP %,.2f / month%n", calculateObservatoryStipend());
        System.out.println("Logged Discoveries:  " + discoveredObjectsCount);
    }
}
