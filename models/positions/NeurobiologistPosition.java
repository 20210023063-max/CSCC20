package models.positions;

import models.Position;

/**
 * Concrete Position subclass representing a Neurobiologist in Biology.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class NeurobiologistPosition extends Position {

    private int labHazardTier;
    private double researchGrantBonus;
    private String[] clinicalCertifications;

    /** Creates a NeurobiologistPosition with default role parameters. */
    public NeurobiologistPosition() {
        super(
                "POS-BIO-01",
                "Neurobiologist",
                "Conducts experimental research on nervous system biology and neural plasticity.",
                "Biology",
                "Senior",
                21,
                98_000.00,
                82_000.00,
                128_000.00,
                9_000.00,
                "Ph.D. in Neurobiology",
                3,
                false,
                true);
        this.labHazardTier = 2;
        this.researchGrantBonus = 35_000.00;
        this.clinicalCertifications = new String[] {
                "BSL-2 Lab Certification",
                "Neural Imaging Ethics Clearance"
        };
    }

    /**
     * Calculates monthly laboratory hazard pay based on {@link #labHazardTier}.
     *
     * @return monthly hazard allowance in PHP
     */
    public double calculateHazardAllowance() {
        return labHazardTier * 3_500.00;
    }

    /**
     * Checks whether this role requires or carries a given certification keyword.
     *
     * @param keyword certification keyword to search
     * @return {@code true} if matched
     */
    public boolean hasCertification(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return false;
        }
        String lower = keyword.trim().toLowerCase();
        for (int i = 0; i < clinicalCertifications.length; i++) {
            if (clinicalCertifications[i].toLowerCase().contains(lower)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Returns the laboratory hazard tier (1 to 4).
     * @return the laboratory hazard tier (1 to 4)
     */
    public int getLabHazardTier() { return labHazardTier; }
    /**
     * Returns the annual research grant bonus in PHP.
     * @return the annual research grant bonus in PHP
     */
    public double getResearchGrantBonus() { return researchGrantBonus; }

    /**
     * Returns a copy of the clinical certifications associated with this role.
     *
     * @return array of certification names
     */
    public String[] getClinicalCertifications() {
        String[] copy = new String[clinicalCertifications.length];
        for (int i = 0; i < clinicalCertifications.length; i++) {
            copy[i] = clinicalCertifications[i];
        }
        return copy;
    }

    /**
     * Sets the laboratory hazard tier (1 to 4).
     * @param labHazardTier the laboratory hazard tier (1 to 4)
     */
    public void setLabHazardTier(int labHazardTier) {
        if (labHazardTier >= 1 && labHazardTier <= 4) {
            this.labHazardTier = labHazardTier;
        }
    }
    /**
     * Sets the annual research grant bonus in PHP.
     * @param researchGrantBonus the annual research grant bonus in PHP
     */
    public void setResearchGrantBonus(double researchGrantBonus) {
        if (researchGrantBonus >= 0.0) {
            this.researchGrantBonus = researchGrantBonus;
        }
    }

    @Override
    public double calculateRoleAllowance() {
        return calculateHazardAllowance();
    }

    @Override
    public double calculateAnnualBonus() {
        return (baseSalary * 0.50) + researchGrantBonus;
    }

    @Override
    public String[] getRoleResponsibilities() {
        return new String[] {
                "Design and execute neurobiological experiments under BSL protocols",
                "Lead cross-disciplinary research publications and peer reviews",
                "Supervise laboratory specimen integrity and ethical compliance"
        };
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Lab Hazard Tier:     Tier " + labHazardTier);
        System.out.printf("Hazard Allowance:    PHP %,.2f / month%n", calculateHazardAllowance());
        System.out.printf("Grant Bonus:         PHP %,.2f / year%n", researchGrantBonus);
        System.out.println("Certifications:");
        for (int i = 0; i < clinicalCertifications.length; i++) {
            System.out.println("  * " + clinicalCertifications[i]);
        }
    }
}
