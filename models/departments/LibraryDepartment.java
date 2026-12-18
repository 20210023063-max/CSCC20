package models.departments;

import models.Department;
import java.time.LocalDate;

/**
 * Concrete Department subclass representing the Library Department.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class LibraryDepartment extends Department {

    private int catalogVolumeCount;
    private int digitalSubscriptionCount;
    private double acquisitionBudget;

    /** Creates a LibraryDepartment with default organizational settings. */
    public LibraryDepartment() {
        super(
                "LIB",
                "Library",
                "Curates academic journals, archival collections, and digital research databases.",
                "Main Knowledge Center, Ground Floor",
                2_400_000.00,
                6,
                LocalDate.of(1999, 12, 1),
                true);
        this.catalogVolumeCount = 85_000;
        this.digitalSubscriptionCount = 42;
        this.acquisitionBudget = 350_000.00;
    }

    /**
     * Adds newly acquired physical or cataloged volumes to the library inventory.
     *
     * @param count number of volumes to add (must be positive)
     * @return updated total catalog volume count
     */
    public int addCatalogVolumes(int count) {
        if (count > 0) {
            this.catalogVolumeCount += count;
        }
        return this.catalogVolumeCount;
    }

    /**
     * Calculates average catalog volumes managed per active library staff member.
     *
     * @return volumes per active staff member (or total volumes if headcount is 0)
     */
    public double calculateVolumesPerStaff() {
        int active = getActiveHeadcount();
        return active > 0 ? (double) catalogVolumeCount / active : catalogVolumeCount;
    }

    /**
     * Returns the total number of cataloged library volumes.
     * @return the total number of cataloged library volumes
     */
    /** @return the total number of cataloged library volumes */
    public int getCatalogVolumeCount() { return catalogVolumeCount; }
    /**
     * Returns the number of active digital journal subscriptions.
     * @return the number of active digital journal subscriptions
     */
    /** @return the number of active digital journal subscriptions */
    public int getDigitalSubscriptionCount() { return digitalSubscriptionCount; }
    /**
     * Returns the annual acquisition budget in PHP.
     * @return the annual acquisition budget in PHP
     */
    /** @return the annual acquisition budget in PHP */
    public double getAcquisitionBudget() { return acquisitionBudget; }

    /**
     * Sets the catalog volume count (must be non-negative).
     * @param catalogVolumeCount the catalog volume count (must be non-negative)
     */
    /** @param catalogVolumeCount the catalog volume count (must be non-negative) */
    public void setCatalogVolumeCount(int catalogVolumeCount) {
        if (catalogVolumeCount >= 0) {
            this.catalogVolumeCount = catalogVolumeCount;
        }
    }
    /**
     * Sets the number of digital subscriptions (must be non-negative).
     * @param digitalSubscriptionCount the number of digital subscriptions (must be non-negative)
     */
    /** @param digitalSubscriptionCount the number of digital subscriptions (must be non-negative) */
    public void setDigitalSubscriptionCount(int digitalSubscriptionCount) {
        if (digitalSubscriptionCount >= 0) {
            this.digitalSubscriptionCount = digitalSubscriptionCount;
        }
    }
    /**
     * Sets the annual acquisition budget in PHP (must be non-negative).
     * @param acquisitionBudget the annual acquisition budget in PHP (must be non-negative)
     */
    /** @param acquisitionBudget the annual acquisition budget in PHP (must be non-negative) */
    public void setAcquisitionBudget(double acquisitionBudget) {
        if (acquisitionBudget >= 0.0) {
            this.acquisitionBudget = acquisitionBudget;
        }
    }

    @Override
    public String getDepartmentCategory() {
        return "Academic Support & Archives";
    }

    @Override
    public double calculateOperationalOverhead() {
        return acquisitionBudget + (digitalSubscriptionCount * 4_500.00);
    }

    @Override
    public void displaySpecificDetails() {
        System.out.printf("Catalog Volumes:     %,d (%.0f per active staff)%n",
                catalogVolumeCount, calculateVolumesPerStaff());
        System.out.println("Digital Journals:    " + digitalSubscriptionCount + " active subscriptions");
        System.out.printf("Acquisition Budget:  PHP %,.2f / year%n", acquisitionBudget);
    }
}
