package models.departments;

import models.Department;
import java.time.LocalDate;

/**
 * Concrete Department subclass representing the Sales Department.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class SalesDepartment extends Department {

    private double quarterlySalesQuota;
    private double currentQuarterSales;
    private String[] coveredRegions;

    /** Creates a SalesDepartment with default organizational settings. */
    public SalesDepartment() {
        super(
                "SALES",
                "Sales",
                "Drives pharmaceutical product revenue, client partnerships, and territory expansion.",
                "Commercial Wing, 1st Floor",
                3_200_000.00,
                12,
                LocalDate.of(2012, 2, 1),
                true);
        this.quarterlySalesQuota = 5_000_000.00;
        this.currentQuarterSales = 4_250_000.00;
        this.coveredRegions = new String[] {
                "Metro Manila",
                "Southern Luzon",
                "Central Visayas"
        };
    }

    /**
     * Records closed sales revenue for the current quarter.
     *
     * @param amount sales revenue in PHP (must be positive)
     * @return updated current quarter sales total
     */
    public double recordSales(double amount) {
        if (amount > 0.0) {
            this.currentQuarterSales += amount;
        }
        return this.currentQuarterSales;
    }

    /**
     * Calculates the percentage of the quarterly sales quota achieved so far.
     *
     * @return quota achievement percentage
     */
    public double calculateQuotaAchievementPercent() {
        if (quarterlySalesQuota <= 0.0) {
            return 0.0;
        }
        return (currentQuarterSales / quarterlySalesQuota) * 100.0;
    }

    /**
     * Returns a copy of the regions covered by the Sales Department.
     *
     * @return array of region names
     */
    public String[] getCoveredRegions() {
        String[] copy = new String[coveredRegions.length];
        for (int i = 0; i < coveredRegions.length; i++) {
            copy[i] = coveredRegions[i];
        }
        return copy;
    }

    /**
     * Returns the quarterly sales quota in PHP.
     * @return the quarterly sales quota in PHP
     */
    /** @return the quarterly sales quota in PHP */
    public double getQuarterlySalesQuota() { return quarterlySalesQuota; }
    /**
     * Returns the current quarter closed sales in PHP.
     * @return the current quarter closed sales in PHP
     */
    /** @return the current quarter closed sales in PHP */
    public double getCurrentQuarterSales() { return currentQuarterSales; }

    /**
     * Sets the quarterly sales quota in PHP (must be non-negative).
     * @param quarterlySalesQuota the quarterly sales quota in PHP (must be non-negative)
     */
    /** @param quarterlySalesQuota the quarterly sales quota in PHP (must be non-negative) */
    public void setQuarterlySalesQuota(double quarterlySalesQuota) {
        if (quarterlySalesQuota >= 0.0) {
            this.quarterlySalesQuota = quarterlySalesQuota;
        }
    }
    /**
     * Sets the current quarter sales in PHP (must be non-negative).
     * @param currentQuarterSales the current quarter sales in PHP (must be non-negative)
     */
    /** @param currentQuarterSales the current quarter sales in PHP (must be non-negative) */
    public void setCurrentQuarterSales(double currentQuarterSales) {
        if (currentQuarterSales >= 0.0) {
            this.currentQuarterSales = currentQuarterSales;
        }
    }

    @Override
    public String getDepartmentCategory() {
        return "Commercial & Revenue";
    }

    @Override
    public double calculateOperationalOverhead() {
        return 220_000.00 + (coveredRegions.length * 60_000.00);
    }

    @Override
    public void displaySpecificDetails() {
        System.out.printf("Quarterly Quota:     PHP %,.2f%n", quarterlySalesQuota);
        System.out.printf("Quarter-to-Date:     PHP %,.2f (%.1f%% achieved)%n",
                currentQuarterSales, calculateQuotaAchievementPercent());
        System.out.println("Covered Regions (" + coveredRegions.length + "):");
        for (int i = 0; i < coveredRegions.length; i++) {
            System.out.println("  * " + coveredRegions[i]);
        }
    }
}
