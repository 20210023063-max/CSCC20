package models.positions;

import models.Position;

/**
 * Concrete Position subclass representing a Research Microbiologist in
 * Microbiology.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class ResearchMicrobiologistPosition extends Position {

    private int biohazardRiskLevel;
    private double labHazardAllowance;
    private int ledResearchProjectsCount;

    /** Creates a ResearchMicrobiologistPosition with default role parameters. */
    public ResearchMicrobiologistPosition() {
        super(
                "POS-MICRO-01",
                "Research Microbiologist",
                "Leads pharmaceutical microbiology research teams and clean-room assay studies.",
                "Microbiology",
                "Lead",
                21,
                105_000.00,
                88_000.00,
                135_000.00,
                9_500.00,
                "Ph.D. in Microbiology",
                3,
                true,
                true);
        this.biohazardRiskLevel = 3;
        this.labHazardAllowance = 9_000.00;
        this.ledResearchProjectsCount = 4;
    }

    /**
     * Calculates monthly biohazard pay scaled by {@link #biohazardRiskLevel}.
     *
     * @return monthly biohazard allowance in PHP
     */
    public double calculateBiohazardPay() {
        return labHazardAllowance + (biohazardRiskLevel * 1_500.00);
    }

    /**
     * Determines whether this role is qualified to operate inside high-containment
     * (BSL-3 / BSL-4) laboratories.
     *
     * @return {@code true} if risk level is 3 or higher
     */
    public boolean isHighContainmentQualified() {
        return biohazardRiskLevel >= 3;
    }

    /**
     * Returns the biohazard risk level (1 to 4).
     * @return the biohazard risk level (1 to 4)
     */
    /** @return the biohazard risk level (1 to 4) */
    public int getBiohazardRiskLevel() { return biohazardRiskLevel; }
    /**
     * Returns the base monthly laboratory hazard allowance in PHP.
     * @return the base monthly laboratory hazard allowance in PHP
     */
    /** @return the base monthly laboratory hazard allowance in PHP */
    public double getLabHazardAllowance() { return labHazardAllowance; }
    /**
     * Returns the number of research projects led.
     * @return the number of research projects led
     */
    /** @return the number of research projects led */
    public int getLedResearchProjectsCount() { return ledResearchProjectsCount; }

    /**
     * Sets the biohazard risk level (1 to 4).
     * @param level the biohazard risk level (1 to 4)
     */
    /** @param level the biohazard risk level (1 to 4) */
    public void setBiohazardRiskLevel(int level) {
        if (level >= 1 && level <= 4) {
            this.biohazardRiskLevel = level;
        }
    }
    /**
     * Sets the base monthly laboratory hazard allowance in PHP.
     * @param allowance the base monthly laboratory hazard allowance in PHP
     */
    /** @param allowance the base monthly laboratory hazard allowance in PHP */
    public void setLabHazardAllowance(double allowance) {
        if (allowance >= 0.0) {
            this.labHazardAllowance = allowance;
        }
    }
    /**
     * Sets the number of led research projects (must be non-negative).
     * @param count the number of led research projects (must be non-negative)
     */
    /** @param count the number of led research projects (must be non-negative) */
    public void setLedResearchProjectsCount(int count) {
        if (count >= 0) {
            this.ledResearchProjectsCount = count;
        }
    }

    @Override
    public double calculateRoleAllowance() {
        return calculateBiohazardPay();
    }

    @Override
    public double calculateAnnualBonus() {
        return (baseSalary * 0.75) + (ledResearchProjectsCount * 10_000.00);
    }

    @Override
    public String[] getRoleResponsibilities() {
        return new String[] {
                "Lead pharmaceutical microbiology research teams and clinical validation",
                "Enforce high-containment biohazard protocols in clean-room facilities",
                "Coordinate product safety trials with regulatory and sales teams"
        };
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Biohazard Level:     BSL-" + biohazardRiskLevel
                + (isHighContainmentQualified() ? " (High-Containment Qualified)" : ""));
        System.out.printf("Biohazard Pay:       PHP %,.2f / month%n", calculateBiohazardPay());
        System.out.println("Led Research Proj.:  " + ledResearchProjectsCount);
    }
}
