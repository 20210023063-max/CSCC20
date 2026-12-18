package models.positions;

import models.Department;
import models.Position;

/**
 * Concrete Position subclass representing the Chief Operations Officer in
 * Executive Management.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class ChiefOperationsOfficerPosition extends Position {

    private double executiveBonusRate;
    private double representationAllowance;
    private int overseenDepartmentCount;

    /** Creates a ChiefOperationsOfficerPosition with default role parameters. */
    public ChiefOperationsOfficerPosition() {
        super(
                "POS-EXEC-01",
                "Chief Operations Officer",
                "Leads organization-wide operations, budget governance, and strategic execution.",
                "Executive Management",
                "Executive",
                25,
                185_000.00,
                160_000.00,
                240_000.00,
                22_000.00,
                "MBA / Executive Operations Leadership Experience",
                1,
                true,
                true);
        this.executiveBonusRate = 0.25;
        this.representationAllowance = 20_000.00;
        this.overseenDepartmentCount = 9;
    }

    /**
     * Calculates annual executive performance incentive.
     *
     * @return executive performance incentive in PHP
     */
    public double calculatePerformanceIncentive() {
        return (baseSalary * 12.0) * executiveBonusRate;
    }

    /**
     * Evaluates whether a department's annual expenditure is within budget and
     * eligible for direct COO budget sign-off.
     *
     * @param department the department to review
     * @return {@code true} if the department is not null and not over budget
     */
    public boolean approveDepartmentBudget(Department department) {
        return department != null && !department.isOverBudget();
    }

    /**
     * Returns the executive performance bonus rate (0.0 to 1.0).
     * @return the executive performance bonus rate (0.0 to 1.0)
     */
    /** @return the executive performance bonus rate (0.0 to 1.0) */
    public double getExecutiveBonusRate() { return executiveBonusRate; }
    /**
     * Returns the monthly representation allowance in PHP.
     * @return the monthly representation allowance in PHP
     */
    /** @return the monthly representation allowance in PHP */
    public double getRepresentationAllowance() { return representationAllowance; }
    /**
     * Returns the number of departments overseen by the COO.
     * @return the number of departments overseen by the COO
     */
    /** @return the number of departments overseen by the COO */
    public int getOverseenDepartmentCount() { return overseenDepartmentCount; }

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
    /**
     * Sets the monthly representation allowance in PHP (must be non-negative).
     * @param allowance the monthly representation allowance in PHP (must be non-negative)
     */
    /** @param allowance the monthly representation allowance in PHP (must be non-negative) */
    public void setRepresentationAllowance(double allowance) {
        if (allowance >= 0.0) {
            this.representationAllowance = allowance;
        }
    }
    /**
     * Sets the number of overseen departments (must be non-negative).
     * @param count the number of overseen departments (must be non-negative)
     */
    /** @param count the number of overseen departments (must be non-negative) */
    public void setOverseenDepartmentCount(int count) {
        if (count >= 0) {
            this.overseenDepartmentCount = count;
        }
    }

    @Override
    public double calculateRoleAllowance() {
        return representationAllowance;
    }

    @Override
    public double calculateAnnualBonus() {
        return calculatePerformanceIncentive();
    }

    @Override
    public String[] getRoleResponsibilities() {
        return new String[] {
                "Oversee day-to-day administrative and operational functions across all departments",
                "Review and approve departmental budgets and headcount plans",
                "Translate board-level strategy into measurable operational KPIs"
        };
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Departments Overseen: " + overseenDepartmentCount);
        System.out.printf("Representation Pay:  PHP %,.2f / month%n", representationAllowance);
        System.out.printf("Performance Bonus:   %.0f%% of annual base salary%n", executiveBonusRate * 100.0);
    }
}
