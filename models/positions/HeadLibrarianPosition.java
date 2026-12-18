package models.positions;

import models.Position;

/**
 * Concrete Position subclass representing the Head Librarian in the Library Department.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class HeadLibrarianPosition extends Position {

    private double archiveCustodianAllowance;
    private int managedCollectionsCount;
    private double acquisitionApprovalLimit;

    /** Creates a HeadLibrarianPosition with default role parameters. */
    public HeadLibrarianPosition() {
        super(
                "POS-LIB-01",
                "Head Librarian",
                "Directs library operations, archival preservation, and journal acquisitions.",
                "Library",
                "Lead",
                17,
                68_000.00,
                56_000.00,
                90_000.00,
                6_500.00,
                "Master of Library and Information Science (MLIS)",
                1,
                true,
                true);
        this.archiveCustodianAllowance = 5_000.00;
        this.managedCollectionsCount = 14;
        this.acquisitionApprovalLimit = 150_000.00;
    }

    /**
     * Checks whether a book/journal acquisition request falls within the Head
     * Librarian's direct approval authority.
     *
     * @param cost estimated acquisition cost in PHP
     * @return {@code true} if within {@link #acquisitionApprovalLimit}
     */
    public boolean canApproveAcquisition(double cost) {
        return cost >= 0.0 && cost <= acquisitionApprovalLimit;
    }

    /**
     * Returns the monthly archival custodian allowance.
     *
     * @return custodian allowance in PHP
     */
    public double calculateCustodianAllowance() {
        return archiveCustodianAllowance;
    }

    /**
     * Returns the monthly archive custodian allowance in PHP.
     * @return the monthly archive custodian allowance in PHP
     */
    /** @return the monthly archive custodian allowance in PHP */
    public double getArchiveCustodianAllowance() { return archiveCustodianAllowance; }
    /**
     * Returns the number of specialized collections managed.
     * @return the number of specialized collections managed
     */
    /** @return the number of specialized collections managed */
    public int getManagedCollectionsCount() { return managedCollectionsCount; }
    /**
     * Returns the direct acquisition approval limit in PHP.
     * @return the direct acquisition approval limit in PHP
     */
    /** @return the direct acquisition approval limit in PHP */
    public double getAcquisitionApprovalLimit() { return acquisitionApprovalLimit; }

    /**
     * Sets the monthly custodian allowance in PHP (must be non-negative).
     * @param allowance the monthly custodian allowance in PHP (must be non-negative)
     */
    /** @param allowance the monthly custodian allowance in PHP (must be non-negative) */
    public void setArchiveCustodianAllowance(double allowance) {
        if (allowance >= 0.0) {
            this.archiveCustodianAllowance = allowance;
        }
    }
    /**
     * Sets the number of managed collections (must be non-negative).
     * @param count the number of managed collections (must be non-negative)
     */
    /** @param count the number of managed collections (must be non-negative) */
    public void setManagedCollectionsCount(int count) {
        if (count >= 0) {
            this.managedCollectionsCount = count;
        }
    }
    /**
     * Sets the acquisition approval limit in PHP (must be non-negative).
     * @param limit the acquisition approval limit in PHP (must be non-negative)
     */
    /** @param limit the acquisition approval limit in PHP (must be non-negative) */
    public void setAcquisitionApprovalLimit(double limit) {
        if (limit >= 0.0) {
            this.acquisitionApprovalLimit = limit;
        }
    }

    @Override
    public double calculateRoleAllowance() {
        return calculateCustodianAllowance();
    }

    @Override
    public double calculateAnnualBonus() {
        return baseSalary * 0.60;
    }

    @Override
    public String[] getRoleResponsibilities() {
        return new String[] {
                "Manage physical archives, rare manuscripts, and digital journal subscriptions",
                "Approve annual book and database acquisitions within authorized limits",
                "Lead library staff and establish cataloging standards"
        };
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Managed Collections: " + managedCollectionsCount + " specialized collections");
        System.out.printf("Custodian Allowance: PHP %,.2f / month%n", archiveCustodianAllowance);
        System.out.printf("Acquisition Limit:   PHP %,.2f per order%n", acquisitionApprovalLimit);
    }
}
