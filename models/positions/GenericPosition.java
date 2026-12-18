package models.positions;

import models.Position;

/**
 * Fallback concrete Position subclass used when a position title from the
 * database does not match one of the dedicated subclasses.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class GenericPosition extends Position {

    /**
     * Creates a GenericPosition for an unmapped position title.
     *
     * @param title          position title from the database
     * @param departmentName department name associated with this position
     */
    public GenericPosition(String title, String departmentName) {
        super(
                "POS-GEN-00",
                (title != null && !title.isBlank()) ? title.trim() : "General Staff",
                "General organizational role.",
                (departmentName != null && !departmentName.isBlank()) ? departmentName.trim() : "General",
                "Mid",
                10,
                40_000.00,
                30_000.00,
                60_000.00,
                3_500.00,
                "Bachelor's Degree or Equivalent Experience",
                5,
                false,
                true);
    }

    @Override
    public double calculateRoleAllowance() {
        return 1_500.00;
    }

    @Override
    public double calculateAnnualBonus() {
        return baseSalary * 0.25;
    }

    @Override
    public String[] getRoleResponsibilities() {
        return new String[] {
                "Perform core operational duties assigned by the department",
                "Maintain accurate records and collaborate across teams"
        };
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Classification:      General / Unmapped Position");
    }
}
