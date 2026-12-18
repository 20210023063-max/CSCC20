package models.departments;

import models.Department;
import java.time.LocalDate;

/**
 * Fallback concrete Department subclass used for any department name in the
 * database that does not have a dedicated subclass yet.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class GenericDepartment extends Department {

    /**
     * Creates a GenericDepartment for an unmapped department name.
     *
     * @param name department name from the database
     */
    public GenericDepartment(String name) {
        super(
                buildCode(name),
                (name != null && !name.isBlank()) ? name.trim() : "General",
                "General organizational department.",
                "Main Building",
                2_000_000.00,
                10,
                LocalDate.now(),
                true);
    }

    private static String buildCode(String name) {
        if (name == null || name.isBlank()) {
            return "GEN";
        }
        String cleaned = name.trim().replaceAll("[^A-Za-z0-9]", "").toUpperCase();
        if (cleaned.length() <= 4) {
            return cleaned.isEmpty() ? "GEN" : cleaned;
        }
        return cleaned.substring(0, 4);
    }

    @Override
    public String getDepartmentCategory() {
        return "General Operations";
    }

    @Override
    public double calculateOperationalOverhead() {
        return 150_000.00;
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Classification:      General / Unmapped Department");
    }
}
