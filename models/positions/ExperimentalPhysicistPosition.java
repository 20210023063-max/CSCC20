package models.positions;

import models.Position;

/**
 * Concrete Position subclass representing an Experimental Physicist in Physics.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class ExperimentalPhysicistPosition extends Position {

    private String labEquipmentResponsibility;
    private double experimentSafetyAllowance;
    private int activeExperimentsCount;

    /** Creates an ExperimentalPhysicistPosition with default role parameters. */
    public ExperimentalPhysicistPosition() {
        super(
                "POS-PHYS-02",
                "Experimental Physicist",
                "Designs and conducts high-energy laser and quantum laboratory experiments.",
                "Physics",
                "Senior",
                20,
                96_000.00,
                80_000.00,
                125_000.00,
                8_500.00,
                "Ph.D. in Experimental Physics",
                4,
                false,
                true);
        this.labEquipmentResponsibility = "High-Powered Optical Laser Array & Cryostat";
        this.experimentSafetyAllowance = 6_500.00;
        this.activeExperimentsCount = 3;
    }

    /**
     * Calculates monthly laboratory safety allowance.
     *
     * @return lab safety pay in PHP
     */
    public double calculateLabSafetyPay() {
        return experimentSafetyAllowance;
    }

    /**
     * Calculates annual experiment grant bonus based on active experiments.
     *
     * @return experiment grant bonus in PHP
     */
    public double calculateExperimentGrantBonus() {
        return (baseSalary * 0.50) + (activeExperimentsCount * 12_000.00);
    }

    /**
     * Returns the primary laboratory equipment assigned to this role.
     * @return the primary laboratory equipment assigned to this role
     */
    /** @return the primary laboratory equipment assigned to this role */
    public String getLabEquipmentResponsibility() { return labEquipmentResponsibility; }
    /**
     * Returns the monthly experiment safety allowance in PHP.
     * @return the monthly experiment safety allowance in PHP
     */
    /** @return the monthly experiment safety allowance in PHP */
    public double getExperimentSafetyAllowance() { return experimentSafetyAllowance; }
    /**
     * Returns the number of active experiments led.
     * @return the number of active experiments led
     */
    /** @return the number of active experiments led */
    public int getActiveExperimentsCount() { return activeExperimentsCount; }

    /**
     * Sets the primary laboratory equipment description.
     * @param equipment the primary laboratory equipment description
     */
    /** @param equipment the primary laboratory equipment description */
    public void setLabEquipmentResponsibility(String equipment) {
        this.labEquipmentResponsibility = equipment;
    }
    /**
     * Sets the monthly experiment safety allowance in PHP.
     * @param allowance the monthly experiment safety allowance in PHP
     */
    /** @param allowance the monthly experiment safety allowance in PHP */
    public void setExperimentSafetyAllowance(double allowance) {
        if (allowance >= 0.0) {
            this.experimentSafetyAllowance = allowance;
        }
    }
    /**
     * Sets the number of active experiments (must be non-negative).
     * @param count the number of active experiments (must be non-negative)
     */
    /** @param count the number of active experiments (must be non-negative) */
    public void setActiveExperimentsCount(int count) {
        if (count >= 0) {
            this.activeExperimentsCount = count;
        }
    }

    @Override
    public double calculateRoleAllowance() {
        return calculateLabSafetyPay();
    }

    @Override
    public double calculateAnnualBonus() {
        return calculateExperimentGrantBonus();
    }

    @Override
    public String[] getRoleResponsibilities() {
        return new String[] {
                "Calibrate and operate high-energy laser and cryogenic instrumentation",
                "Empirically validate theoretical physics models through controlled experiments",
                "Publish experimental datasets and maintain laboratory safety standards"
        };
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Primary Equipment:   " + labEquipmentResponsibility);
        System.out.printf("Lab Safety Pay:      PHP %,.2f / month%n", experimentSafetyAllowance);
        System.out.println("Active Experiments:  " + activeExperimentsCount);
    }
}
