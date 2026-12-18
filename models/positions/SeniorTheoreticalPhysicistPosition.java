package models.positions;

import models.Position;

/**
 * Concrete Position subclass representing a Senior Theoretical Physicist in
 * Physics.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class SeniorTheoreticalPhysicistPosition extends Position {

    private int publishedPapersCount;
    private double academicHonorarium;
    private boolean hasNobelDistinction;

    /** Creates a SeniorTheoreticalPhysicistPosition with default role parameters. */
    public SeniorTheoreticalPhysicistPosition() {
        super(
                "POS-PHYS-01",
                "Senior Theoretical Physicist",
                "Formulates foundational physical theories, mathematical models, and super-asymmetry research.",
                "Physics",
                "Principal",
                23,
                135_000.00,
                115_000.00,
                175_000.00,
                12_000.00,
                "Ph.D. in Theoretical Physics with Distinguished Publication Record",
                2,
                true,
                true);
        this.publishedPapersCount = 48;
        this.academicHonorarium = 12_500.00;
        this.hasNobelDistinction = true;
    }

    /**
     * Calculates monthly academic honorarium (enhanced for Nobel laureates).
     *
     * @return monthly academic honorarium in PHP
     */
    public double calculateAcademicHonorarium() {
        return hasNobelDistinction ? academicHonorarium + 7_500.00 : academicHonorarium;
    }

    /**
     * Records a newly published peer-reviewed paper.
     *
     * @return updated publication count
     */
    public int recordPublication() {
        this.publishedPapersCount++;
        return this.publishedPapersCount;
    }

    /**
     * Returns the total number of published peer-reviewed papers.
     * @return the total number of published peer-reviewed papers
     */
    /** @return the total number of published peer-reviewed papers */
    public int getPublishedPapersCount() { return publishedPapersCount; }
    /**
     * Returns the base monthly academic honorarium in PHP.
     * @return the base monthly academic honorarium in PHP
     */
    /** @return the base monthly academic honorarium in PHP */
    public double getAcademicHonorarium() { return academicHonorarium; }
    /**
     * Checks whether the role holder carries Nobel laureate distinction.
     * @return {@code true} if the role holder carries Nobel laureate distinction
     */
    /** @return {@code true} if the role holder carries Nobel laureate distinction */
    public boolean isHasNobelDistinction() { return hasNobelDistinction; }

    /**
     * Sets the published papers count (must be non-negative).
     * @param count the published papers count (must be non-negative)
     */
    /** @param count the published papers count (must be non-negative) */
    public void setPublishedPapersCount(int count) {
        if (count >= 0) {
            this.publishedPapersCount = count;
        }
    }
    /**
     * Sets the base monthly academic honorarium in PHP.
     * @param honorarium the base monthly academic honorarium in PHP
     */
    /** @param honorarium the base monthly academic honorarium in PHP */
    public void setAcademicHonorarium(double honorarium) {
        if (honorarium >= 0.0) {
            this.academicHonorarium = honorarium;
        }
    }
    /**
     * Updates the flag value.
     * @param hasNobelDistinction {@code true} to mark Nobel laureate distinction
     */
    /** @param hasNobelDistinction {@code true} to mark Nobel laureate distinction */
    public void setHasNobelDistinction(boolean hasNobelDistinction) {
        this.hasNobelDistinction = hasNobelDistinction;
    }

    @Override
    public double calculateRoleAllowance() {
        return calculateAcademicHonorarium();
    }

    @Override
    public double calculateAnnualBonus() {
        double distinctionBonus = hasNobelDistinction ? 50_000.00 : 0.0;
        return (baseSalary * 0.80) + distinctionBonus;
    }

    @Override
    public String[] getRoleResponsibilities() {
        return new String[] {
                "Lead theoretical physics and super-asymmetry research initiatives",
                "Author high-impact peer-reviewed journals and represent the institution globally",
                "Mentor junior physicists and review experimental proposals"
        };
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Published Papers:    " + publishedPapersCount);
        System.out.println("Nobel Distinction:   " + (hasNobelDistinction ? "Yes (Laureate)" : "No"));
        System.out.printf("Academic Honorarium: PHP %,.2f / month%n", calculateAcademicHonorarium());
    }
}
