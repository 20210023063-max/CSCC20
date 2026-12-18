package models.positions;

import models.Position;

/**
 * Concrete Position subclass representing a Pharmaceutical Sales Representative
 * in the Sales Department.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class PharmaceuticalSalesRepresentativePosition extends Position {

    private double commissionRate;
    private double monthlySalesQuota;
    private double actualAnnualSales;
    private double travelAllowance;

    /** Creates a PharmaceuticalSalesRepresentativePosition with default role parameters. */
    public PharmaceuticalSalesRepresentativePosition() {
        super(
                "POS-SALES-01",
                "Pharmaceutical Sales Representative",
                "Promotes pharmaceutical products to physicians, hospitals, and healthcare accounts.",
                "Sales",
                "Senior",
                16,
                62_000.00,
                50_000.00,
                85_000.00,
                6_000.00,
                "B.S. in Business, Marketing, or Life Sciences + Sales Track Record",
                6,
                false,
                true);
        this.commissionRate = 0.03;
        this.monthlySalesQuota = 400_000.00;
        this.actualAnnualSales = 5_200_000.00;
        this.travelAllowance = 8_000.00;
    }

    /**
     * Calculates sales commission on a given sales volume.
     *
     * @param totalSales closed sales revenue in PHP
     * @return commission amount in PHP
     */
    public double calculateSalesCommission(double totalSales) {
        if (totalSales <= 0.0) {
            return 0.0;
        }
        return totalSales * commissionRate;
    }

    /**
     * Checks whether a given monthly sales figure meets or exceeds the monthly quota.
     *
     * @param monthlySales sales closed in a month
     * @return {@code true} if {@code monthlySales >= monthlySalesQuota}
     */
    public boolean meetsQuota(double monthlySales) {
        return monthlySales >= monthlySalesQuota;
    }

    /**
     * Returns the sales commission rate (0.0 to 1.0).
     * @return the sales commission rate (0.0 to 1.0)
     */
    /** @return the sales commission rate (0.0 to 1.0) */
    public double getCommissionRate() { return commissionRate; }
    /**
     * Returns the monthly sales quota in PHP.
     * @return the monthly sales quota in PHP
     */
    /** @return the monthly sales quota in PHP */
    public double getMonthlySalesQuota() { return monthlySalesQuota; }
    /**
     * Returns the actual annual closed sales volume in PHP.
     * @return the actual annual closed sales volume in PHP
     */
    /** @return the actual annual closed sales volume in PHP */
    public double getActualAnnualSales() { return actualAnnualSales; }
    /**
     * Returns the monthly field travel allowance in PHP.
     * @return the monthly field travel allowance in PHP
     */
    /** @return the monthly field travel allowance in PHP */
    public double getTravelAllowance() { return travelAllowance; }

    /**
     * Sets the sales commission rate (0.0 to 1.0).
     * @param commissionRate the sales commission rate (0.0 to 1.0)
     */
    /** @param commissionRate the sales commission rate (0.0 to 1.0) */
    public void setCommissionRate(double commissionRate) {
        if (commissionRate >= 0.0 && commissionRate <= 1.0) {
            this.commissionRate = commissionRate;
        }
    }
    /**
     * Sets the monthly sales quota in PHP (must be non-negative).
     * @param quota the monthly sales quota in PHP (must be non-negative)
     */
    /** @param quota the monthly sales quota in PHP (must be non-negative) */
    public void setMonthlySalesQuota(double quota) {
        if (quota >= 0.0) {
            this.monthlySalesQuota = quota;
        }
    }
    /**
     * Sets the actual annual sales volume in PHP (must be non-negative).
     * @param sales the actual annual sales volume in PHP (must be non-negative)
     */
    /** @param sales the actual annual sales volume in PHP (must be non-negative) */
    public void setActualAnnualSales(double sales) {
        if (sales >= 0.0) {
            this.actualAnnualSales = sales;
        }
    }
    /**
     * Sets the monthly travel allowance in PHP (must be non-negative).
     * @param travelAllowance the monthly travel allowance in PHP (must be non-negative)
     */
    /** @param travelAllowance the monthly travel allowance in PHP (must be non-negative) */
    public void setTravelAllowance(double travelAllowance) {
        if (travelAllowance >= 0.0) {
            this.travelAllowance = travelAllowance;
        }
    }

    @Override
    public double calculateRoleAllowance() {
        return travelAllowance;
    }

    @Override
    public double calculateAnnualBonus() {
        return calculateSalesCommission(actualAnnualSales);
    }

    @Override
    public String[] getRoleResponsibilities() {
        return new String[] {
                "Present pharmaceutical product portfolios to physicians and clinic networks",
                "Achieve monthly and quarterly territorial revenue quotas",
                "Coordinate product feedback between healthcare providers and R&D teams"
        };
    }

    @Override
    public void displaySpecificDetails() {
        System.out.printf("Commission Rate:     %.1f%%%n", commissionRate * 100.0);
        System.out.printf("Monthly Sales Quota: PHP %,.2f%n", monthlySalesQuota);
        System.out.printf("Annual Sales Volume: PHP %,.2f (Est. Commission: PHP %,.2f)%n",
                actualAnnualSales, calculateSalesCommission(actualAnnualSales));
        System.out.printf("Travel Allowance:    PHP %,.2f / month%n", travelAllowance);
    }
}
