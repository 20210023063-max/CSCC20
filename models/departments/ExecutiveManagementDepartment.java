package models.departments;

import models.Department;
import java.time.LocalDate;

/**
 * Concrete Department subclass representing Executive Management.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class ExecutiveManagementDepartment extends Department {

    private double boardApprovalLimit;
    private int executiveCommitteeSize;
    private double strategicReserveFund;

    /** Creates an ExecutiveManagementDepartment with default organizational settings. */
    public ExecutiveManagementDepartment() {
        super(
                "EXEC",
                "Executive Management",
                "Directs enterprise strategy, governance, operational oversight, and special initiatives.",
                "Administration Tower, Penthouse Floor",
                9_500_000.00,
                5,
                LocalDate.of(1999, 12, 1),
                true);
        this.boardApprovalLimit = 2_500_000.00;
        this.executiveCommitteeSize = 4;
        this.strategicReserveFund = 1_500_000.00;
    }

    /**
     * Checks whether a proposed expenditure can be approved directly without
     * convening the full Board of Directors.
     *
     * @param amount proposed expenditure in PHP
     * @return {@code true} if within {@link #boardApprovalLimit}
     */
    public boolean canApproveExpenditure(double amount) {
        return amount >= 0.0 && amount <= boardApprovalLimit;
    }

    /**
     * Allocates funds from the strategic reserve fund.
     *
     * @param amount amount to allocate in PHP
     * @return {@code true} if sufficient reserve exists and allocation succeeded
     */
    public boolean allocateStrategicReserve(double amount) {
        if (amount <= 0.0 || amount > strategicReserveFund) {
            return false;
        }
        strategicReserveFund -= amount;
        return true;
    }

    /**
     * Returns the direct expenditure approval limit in PHP.
     * @return the direct expenditure approval limit in PHP
     */
    /** @return the direct expenditure approval limit in PHP */
    public double getBoardApprovalLimit() { return boardApprovalLimit; }
    /**
     * Returns the number of executive committee seats.
     * @return the number of executive committee seats
     */
    /** @return the number of executive committee seats */
    public int getExecutiveCommitteeSize() { return executiveCommitteeSize; }
    /**
     * Returns the remaining strategic reserve fund in PHP.
     * @return the remaining strategic reserve fund in PHP
     */
    /** @return the remaining strategic reserve fund in PHP */
    public double getStrategicReserveFund() { return strategicReserveFund; }

    /**
     * Sets the board approval limit in PHP (must be non-negative).
     * @param boardApprovalLimit the board approval limit in PHP (must be non-negative)
     */
    /** @param boardApprovalLimit the board approval limit in PHP (must be non-negative) */
    public void setBoardApprovalLimit(double boardApprovalLimit) {
        if (boardApprovalLimit >= 0.0) {
            this.boardApprovalLimit = boardApprovalLimit;
        }
    }
    /**
     * Sets the executive committee size (must be positive).
     * @param executiveCommitteeSize the executive committee size (must be positive)
     */
    /** @param executiveCommitteeSize the executive committee size (must be positive) */
    public void setExecutiveCommitteeSize(int executiveCommitteeSize) {
        if (executiveCommitteeSize > 0) {
            this.executiveCommitteeSize = executiveCommitteeSize;
        }
    }
    /**
     * Sets the strategic reserve fund in PHP (must be non-negative).
     * @param strategicReserveFund the strategic reserve fund in PHP (must be non-negative)
     */
    /** @param strategicReserveFund the strategic reserve fund in PHP (must be non-negative) */
    public void setStrategicReserveFund(double strategicReserveFund) {
        if (strategicReserveFund >= 0.0) {
            this.strategicReserveFund = strategicReserveFund;
        }
    }

    @Override
    public String getDepartmentCategory() {
        return "Corporate Leadership & Governance";
    }

    @Override
    public double calculateOperationalOverhead() {
        return 450_000.00 + (executiveCommitteeSize * 50_000.00);
    }

    @Override
    public void displaySpecificDetails() {
        System.out.printf("Board Approval Cap:  PHP %,.2f%n", boardApprovalLimit);
        System.out.println("Exec. Committee:     " + executiveCommitteeSize + " seats");
        System.out.printf("Strategic Reserve:   PHP %,.2f%n", strategicReserveFund);
    }
}
