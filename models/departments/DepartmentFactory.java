package models.departments;

import models.Department;

/**
 * Factory class responsible for instantiating concrete {@link Department}
 * subclass objects from department name strings stored in {@code hris.db}.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public final class DepartmentFactory {

    private DepartmentFactory() {
        // Utility factory class
    }

    /**
     * Instantiates the concrete {@link Department} subclass matching the given
     * department name (case-insensitive). Returns a {@link GenericDepartment}
     * if the name does not match a known department.
     *
     * @param departmentName the department name from the database
     * @return a concrete {@link Department} subclass instance
     */
    public static Department createDepartment(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            return new GenericDepartment("Unassigned");
        }

        String normalized = departmentName.trim().toLowerCase();
        switch (normalized) {
            case "astronomy":
                return new AstronomyDepartment();
            case "biology":
                return new BiologyDepartment();
            case "executive management":
                return new ExecutiveManagementDepartment();
            case "information technology":
                return new InformationTechnologyDepartment();
            case "library":
                return new LibraryDepartment();
            case "mechanical engineering":
                return new MechanicalEngineeringDepartment();
            case "microbiology":
                return new MicrobiologyDepartment();
            case "physics":
                return new PhysicsDepartment();
            case "sales":
                return new SalesDepartment();
            default:
                return new GenericDepartment(departmentName);
        }
    }

    /**
     * Creates and returns a plain array containing one instance of each of the
     * 9 known departments present in {@code hris.db}.
     *
     * @return array of all 9 concrete {@link Department} objects
     */
    public static Department[] createAllKnownDepartments() {
        return new Department[] {
                new AstronomyDepartment(),
                new BiologyDepartment(),
                new ExecutiveManagementDepartment(),
                new InformationTechnologyDepartment(),
                new LibraryDepartment(),
                new MechanicalEngineeringDepartment(),
                new MicrobiologyDepartment(),
                new PhysicsDepartment(),
                new SalesDepartment()
        };
    }
}
