package models.positions;

import models.Position;

/**
 * Concrete Position subclass representing the Chief Magician in Executive Management.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class ChiefMagicianPosition extends Position {

    private int specialClearanceLevel;
    private double discretionaryAllowance;
    private double executiveBonusRate;

    /** Creates a ChiefMagicianPosition with default role parameters. */
    public ChiefMagicianPosition() {
        super(
                "POS-EXEC-02",
                "Chief Magician",
                "Oversees unconventional special projects, crisis defense, and executive innovation.",
                "Executive Management",
                "Executive",
                24,
                165_000.00,
                140_000.00,
                210_000.00,
                18_000.00,
                "Executive Leadership & Special Operations Mastery",
                1,
                true,
                true);
        this.specialClearanceLevel = 5;
        this.discretionaryAllowance = 15_000.00;
        this.executiveBonusRate = 0.20;
    }

    /**
     * Checks whether this executive role has sufficient clearance to authorize
     * a special operation of the specified required clearance level.
     *
     * @param requiredClearance minimum clearance level required (1 to 5)
     * @return {@code true} if authorized
     */
    public boolean authorizeSpecialOperation(int requiredClearance) {
        return requiredClearance >= 1 && specialClearanceLevel >= requiredClearance;
    }

    /**
     * Calculates annual executive bonus as a percentage of annual base salary.
     *
     * @return executive bonus in PHP
     */
    public double calculateExecutiveBonus() {
        return (baseSalary * 12.0) * executiveBonusRate;
    }

    /**
     * Returns the special clearance level (1 to 5).
     * @return the special clearance level (1 to 5)
     */
    /** @return the special clearance level (1 to 5) */
    public int getSpecialClearanceLevel() { return specialClearanceLevel; }
    /**
     * Returns the monthly discretionary allowance in PHP.
     * @return the monthly discretionary allowance in PHP
     */
    /** @return the monthly discretionary allowance in PHP */
    public double getDiscretionaryAllowance() { return discretionaryAllowance; }
    /**
     * Returns the executive bonus rate (0.0 to 1.0).
     * @return the executive bonus rate (0.0 to 1.0)
     */
    /** @return the executive bonus rate (0.0 to 1.0) */
    public double getExecutiveBonusRate() { return executiveBonusRate; }

    /**
     * Sets the special clearance level (1 to 5).
     * @param level the special clearance level (1 to 5)
     */
    /** @param level the special clearance level (1 to 5) */
    public void setSpecialClearanceLevel(int level) {
        if (level >= 1 && level <= 5) {
            this.specialClearanceLevel = level;
        }
    }
    /**
     * Sets the monthly discretionary allowance in PHP (must be non-negative).
     * @param allowance the monthly discretionary allowance in PHP (must be non-negative)
     */
    /** @param allowance the monthly discretionary allowance in PHP (must be non-negative) */
    public void setDiscretionaryAllowance(double allowance) {
        if (allowance >= 0.0) {
            this.discretionaryAllowance = allowance;
        }
    }
    /**
     * Sets the executive bonus rate (0.0 to 1.0).
     * @param rate the executive bonus rate (0.0 to 1.0)
     */
    /** @param rate the executive bonus rate (0.0 to 1.0) */
    public void setExecutiveBonusRate(double rate) {
        if (rate >= 0.0 && rate <= 1.0) {
            this.executiveBonusRate = rate;
        }
    }

    @Override
    public double calculateRoleAllowance() {
        return discretionaryAllowance;
    }

    @Override
    public double calculateAnnualBonus() {
        return calculateExecutiveBonus();
    }

    @Override
    public String[] getRoleResponsibilities() {
        return new String[] {
                "Direct high-priority special initiatives and executive defense strategy",
                "Advise executive leadership on unconventional risk mitigation",
                "Authorize confidential cross-department projects"
        };
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Clearance Level:     Level " + specialClearanceLevel + " (Maximum)");
        System.out.printf("Discretionary Pay:   PHP %,.2f / month%n", discretionaryAllowance);
        System.out.printf("Exec. Bonus Rate:    %.0f%% of annual base salary%n", executiveBonusRate * 100.0);
    }
}
