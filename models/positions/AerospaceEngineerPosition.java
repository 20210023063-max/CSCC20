package models.positions;

import models.Position;

/**
 * Concrete Position subclass representing an Aerospace Engineer in Mechanical
 * Engineering.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class AerospaceEngineerPosition extends Position {

    private String engineeringLicenseCode;
    private boolean flightTestClearance;
    private double technicalHazardAllowance;

    /** Creates an AerospaceEngineerPosition with default role parameters. */
    public AerospaceEngineerPosition() {
        super(
                "POS-MECH-01",
                "Aerospace Engineer",
                "Designs space-rated payloads, propulsion hardware, and mechanical assemblies.",
                "Mechanical Engineering",
                "Senior",
                19,
                88_000.00,
                74_000.00,
                115_000.00,
                8_500.00,
                "Master of Engineering (M.Eng.) in Aerospace / Mechanical Engineering",
                3,
                false,
                true);
        this.engineeringLicenseCode = "PRC-ME-2004-0075";
        this.flightTestClearance = true;
        this.technicalHazardAllowance = 7_500.00;
    }

    /**
     * Checks whether the engineer is qualified for flight/payload test missions.
     *
     * @return {@code true} if flight-test cleared and licensed
     */
    public boolean isFlightQualified() {
        return flightTestClearance
                && engineeringLicenseCode != null
                && !engineeringLicenseCode.isBlank();
    }

    /**
     * Calculates annual technical bonus (includes flight-clearance incentive).
     *
     * @return annual technical bonus in PHP
     */
    public double calculateTechnicalBonus() {
        double baseBonus = baseSalary * 0.60;
        return isFlightQualified() ? baseBonus + 25_000.00 : baseBonus;
    }

    /**
     * Returns the engineering license code.
     * @return the engineering license code
     */
    /** @return the engineering license code */
    public String getEngineeringLicenseCode() { return engineeringLicenseCode; }
    /**
     * Checks whether the engineer has flight-test clearance.
     * @return {@code true} if the engineer has flight-test clearance
     */
    /** @return {@code true} if the engineer has flight-test clearance */
    public boolean isFlightTestClearance() { return flightTestClearance; }
    /**
     * Returns the monthly technical hazard allowance in PHP.
     * @return the monthly technical hazard allowance in PHP
     */
    /** @return the monthly technical hazard allowance in PHP */
    public double getTechnicalHazardAllowance() { return technicalHazardAllowance; }

    /**
     * Sets the engineering license code.
     * @param code the engineering license code to set
     */
    /** @param code the engineering license code to set */
    public void setEngineeringLicenseCode(String code) { this.engineeringLicenseCode = code; }
    /**
     * Updates the flag value.
     * @param clearance {@code true} to grant flight-test clearance
     */
    /** @param clearance {@code true} to grant flight-test clearance */
    public void setFlightTestClearance(boolean clearance) { this.flightTestClearance = clearance; }
    /**
     * Sets the monthly technical hazard allowance in PHP (must be non-negative).
     * @param allowance the monthly technical hazard allowance in PHP (must be non-negative)
     */
    /** @param allowance the monthly technical hazard allowance in PHP (must be non-negative) */
    public void setTechnicalHazardAllowance(double allowance) {
        if (allowance >= 0.0) {
            this.technicalHazardAllowance = allowance;
        }
    }

    @Override
    public double calculateRoleAllowance() {
        return technicalHazardAllowance;
    }

    @Override
    public double calculateAnnualBonus() {
        return calculateTechnicalBonus();
    }

    @Override
    public String[] getRoleResponsibilities() {
        return new String[] {
                "Design and fabricate space-grade mechanical components and payload systems",
                "Conduct structural, thermal, and zero-gravity endurance testing",
                "Maintain compliance with aerospace safety and quality certifications"
        };
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Engineering License: " + engineeringLicenseCode);
        System.out.println("Flight Qualified:    " + (isFlightQualified() ? "Yes (Cleared)" : "No"));
        System.out.printf("Tech. Hazard Pay:    PHP %,.2f / month%n", technicalHazardAllowance);
    }
}
