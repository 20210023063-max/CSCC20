package models.departments;

import models.Department;
import java.time.LocalDate;

/**
 * Concrete Department subclass representing the Information Technology Department.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class InformationTechnologyDepartment extends Department {

    private int managedServerCount;
    private double uptimeTargetPercent;
    private double annualSoftwareLicenseCost;

    /** Creates an InformationTechnologyDepartment with default organizational settings. */
    public InformationTechnologyDepartment() {
        super(
                "IT",
                "Information Technology",
                "Maintains enterprise infrastructure, networks, databases, cybersecurity, and HRIS platforms.",
                "Tech Operations Center, 4th Floor",
                4_200_000.00,
                10,
                LocalDate.of(2005, 3, 10),
                true);
        this.managedServerCount = 24;
        this.uptimeTargetPercent = 99.9;
        this.annualSoftwareLicenseCost = 480_000.00;
    }

    /**
     * Calculates maximum allowed unplanned downtime in minutes per year based
     * on the SLA {@link #uptimeTargetPercent}.
     *
     * @return allowed downtime minutes per 365-day year
     */
    public double calculateAllowedDowntimeMinutesPerYear() {
        double minutesInYear = 365.0 * 24.0 * 60.0;
        return minutesInYear * ((100.0 - uptimeTargetPercent) / 100.0);
    }

    /**
     * Estimates annual infrastructure cost (server upkeep + software licenses).
     *
     * @return annual infrastructure cost in PHP
     */
    public double estimateInfrastructureCost() {
        return annualSoftwareLicenseCost + (managedServerCount * 15_000.00);
    }

    /**
     * Returns the number of managed enterprise servers.
     * @return the number of managed enterprise servers
     */
    /** @return the number of managed enterprise servers */
    public int getManagedServerCount() { return managedServerCount; }
    /**
     * Returns the SLA uptime target percentage.
     * @return the SLA uptime target percentage
     */
    /** @return the SLA uptime target percentage */
    public double getUptimeTargetPercent() { return uptimeTargetPercent; }
    /**
     * Returns the annual software license cost in PHP.
     * @return the annual software license cost in PHP
     */
    /** @return the annual software license cost in PHP */
    public double getAnnualSoftwareLicenseCost() { return annualSoftwareLicenseCost; }

    /**
     * Sets the number of managed servers (must be non-negative).
     * @param managedServerCount the number of managed servers (must be non-negative)
     */
    /** @param managedServerCount the number of managed servers (must be non-negative) */
    public void setManagedServerCount(int managedServerCount) {
        if (managedServerCount >= 0) {
            this.managedServerCount = managedServerCount;
        }
    }
    /**
     * Sets the SLA uptime target percentage (0 to 100).
     * @param uptimeTargetPercent the SLA uptime target percentage (0 to 100)
     */
    /** @param uptimeTargetPercent the SLA uptime target percentage (0 to 100) */
    public void setUptimeTargetPercent(double uptimeTargetPercent) {
        if (uptimeTargetPercent > 0.0 && uptimeTargetPercent <= 100.0) {
            this.uptimeTargetPercent = uptimeTargetPercent;
        }
    }
    /**
     * Sets the annual software license cost in PHP.
     * @param annualSoftwareLicenseCost the annual software license cost in PHP
     */
    /** @param annualSoftwareLicenseCost the annual software license cost in PHP */
    public void setAnnualSoftwareLicenseCost(double annualSoftwareLicenseCost) {
        if (annualSoftwareLicenseCost >= 0.0) {
            this.annualSoftwareLicenseCost = annualSoftwareLicenseCost;
        }
    }

    @Override
    public String getDepartmentCategory() {
        return "Engineering & Technology";
    }

    @Override
    public double calculateOperationalOverhead() {
        return estimateInfrastructureCost();
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Managed Servers:     " + managedServerCount);
        System.out.printf("Uptime SLA Target:   %.2f%% (Max %.1f mins downtime/year)%n",
                uptimeTargetPercent, calculateAllowedDowntimeMinutesPerYear());
        System.out.printf("Software Licenses:   PHP %,.2f / year%n", annualSoftwareLicenseCost);
    }
}
