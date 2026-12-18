package services;

import dao.PersonnelDAO;
import models.Department;
import models.Displayable;
import models.Personnel;
import models.Position;
import models.departments.DepartmentFactory;
import models.positions.PositionFactory;

import java.sql.SQLException;

/**
 * Service layer coordinating read-only loading from {@code hris.db} via
 * {@link PersonnelDAO} and managing the in-memory object graph of
 * {@link Department}, {@link Position}, and {@link Personnel} instances using
 * regular Java arrays.
 *
 * <p>
 * All simulations (transfers, salary raises, department head assignments) run
 * strictly in memory so {@code database/hris.db} is never modified.
 * </p>
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class HRISService {

    private final PersonnelDAO personnelDAO;
    private Personnel[] personnelList;
    private Department[] departments;
    private Position[] positions;

    /** Creates an HRISService backed by a new {@link PersonnelDAO}. */
    public HRISService() {
        this.personnelDAO = new PersonnelDAO();
        this.personnelList = new Personnel[0];
        this.departments = new Department[0];
        this.positions = new Position[0];
    }

    /**
     * Loads all personnel records from {@code hris.db} (read-only) and wires
     * up the concrete {@link Department} and {@link Position} subclass arrays.
     *
     * @throws SQLException if reading from SQLite fails
     */
    public void loadFromDatabase() throws SQLException {
        this.personnelList = personnelDAO.getAll();
        this.departments = DepartmentFactory.createAllKnownDepartments();
        this.positions = PositionFactory.createAllKnownPositions();

        // Ensure any unmapped department or position present in the DB is also registered
        for (int i = 0; i < personnelList.length; i++) {
            Personnel p = personnelList[i];
            if (p.getDepartmentName() != null && findDepartmentByName(p.getDepartmentName()) == null) {
                departments = appendDepartment(departments, p.getDepartment());
            }
            if (p.getPositionTitle() != null && findPositionByTitle(p.getPositionTitle()) == null) {
                positions = appendPosition(positions, p.getPosition());
            }
        }

        // Attach each position to its owning department
        for (int i = 0; i < positions.length; i++) {
            Position pos = positions[i];
            Department owner = findDepartmentByName(pos.getDepartmentName());
            if (owner != null) {
                owner.addPosition(pos);
            }
        }

        // Attach each personnel record to the shared Department object in departments[]
        for (int i = 0; i < personnelList.length; i++) {
            Personnel p = personnelList[i];
            Department sharedDept = findDepartmentByName(p.getDepartmentName());
            if (sharedDept != null) {
                p.setDepartment(sharedDept);
                sharedDept.addMember(p);
                // Auto-assign the first supervisory/executive member as default department head
                if (sharedDept.getHeadEmployeeNumber() == null
                        && p.getPosition() != null
                        && p.getPosition().isManagementRole()) {
                    sharedDept.assignDepartmentHead(p);
                }
            }
        }
    }

    private Department[] appendDepartment(Department[] source, Department item) {
        Department[] expanded = new Department[source.length + 1];
        for (int i = 0; i < source.length; i++) {
            expanded[i] = source[i];
        }
        expanded[source.length] = item;
        return expanded;
    }

    private Position[] appendPosition(Position[] source, Position item) {
        Position[] expanded = new Position[source.length + 1];
        for (int i = 0; i < source.length; i++) {
            expanded[i] = source[i];
        }
        expanded[source.length] = item;
        return expanded;
    }

    /**********************************
     * Array Accessors & Lookups
     **********************************/

    /**
     * Returns a copy of all loaded personnel records.
     *
     * @return array of all {@link Personnel} objects
     */
    public Personnel[] getAllPersonnel() {
        Personnel[] copy = new Personnel[personnelList.length];
        for (int i = 0; i < personnelList.length; i++) {
            copy[i] = personnelList[i];
        }
        return copy;
    }

    /**
     * Returns a copy of all loaded departments.
     *
     * @return array of all {@link Department} objects
     */
    public Department[] getAllDepartments() {
        Department[] copy = new Department[departments.length];
        for (int i = 0; i < departments.length; i++) {
            copy[i] = departments[i];
        }
        return copy;
    }

    /**
     * Returns a copy of all loaded positions.
     *
     * @return array of all {@link Position} objects
     */
    public Position[] getAllPositions() {
        Position[] copy = new Position[positions.length];
        for (int i = 0; i < positions.length; i++) {
            copy[i] = positions[i];
        }
        return copy;
    }

    /**
     * Finds a loaded {@link Personnel} by employee number (case-insensitive).
     *
     * @param employeeNumber employee number (e.g., EMP-2026-073)
     * @return matching {@link Personnel}, or {@code null} if not found
     */
    public Personnel findPersonnelByEmployeeNumber(String employeeNumber) {
        if (employeeNumber == null || employeeNumber.isBlank()) {
            return null;
        }
        String target = employeeNumber.trim();
        for (int i = 0; i < personnelList.length; i++) {
            if (target.equalsIgnoreCase(personnelList[i].getEmployeeNumber())) {
                return personnelList[i];
            }
        }
        return null;
    }

    /**
     * Finds a {@link Department} by its exact name (case-insensitive).
     *
     * @param name department name
     * @return matching {@link Department}, or {@code null} if not found
     */
    public Department findDepartmentByName(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }
        String target = name.trim();
        for (int i = 0; i < departments.length; i++) {
            if (target.equalsIgnoreCase(departments[i].getName())) {
                return departments[i];
            }
        }
        return null;
    }

    /**
     * Finds a {@link Department} by its code or name (case-insensitive).
     *
     * @param codeOrName department code or name
     * @return matching {@link Department}, or {@code null} if not found
     */
    public Department findDepartmentByCodeOrName(String codeOrName) {
        if (codeOrName == null || codeOrName.isBlank()) {
            return null;
        }
        String target = codeOrName.trim();
        for (int i = 0; i < departments.length; i++) {
            if (target.equalsIgnoreCase(departments[i].getDepartmentCode())
                    || target.equalsIgnoreCase(departments[i].getName())) {
                return departments[i];
            }
        }
        return null;
    }

    /**
     * Finds a {@link Position} by its exact title (case-insensitive).
     *
     * @param title position title
     * @return matching {@link Position}, or {@code null} if not found
     */
    public Position findPositionByTitle(String title) {
        if (title == null || title.isBlank()) {
            return null;
        }
        String target = title.trim();
        for (int i = 0; i < positions.length; i++) {
            if (target.equalsIgnoreCase(positions[i].getTitle())) {
                return positions[i];
            }
        }
        return null;
    }

    /**
     * Returns an array of personnel currently assigned to the specified department.
     *
     * @param departmentName department name
     * @return array of matching {@link Personnel}
     */
    public Personnel[] getPersonnelByDepartment(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            return new Personnel[0];
        }
        int count = 0;
        for (int i = 0; i < personnelList.length; i++) {
            if (departmentName.trim().equalsIgnoreCase(personnelList[i].getDepartmentName())) {
                count++;
            }
        }
        Personnel[] matches = new Personnel[count];
        int index = 0;
        for (int i = 0; i < personnelList.length; i++) {
            if (departmentName.trim().equalsIgnoreCase(personnelList[i].getDepartmentName())) {
                matches[index] = personnelList[i];
                index++;
            }
        }
        return matches;
    }

    /**
     * Returns an array of personnel currently holding the specified position title.
     *
     * @param positionTitle position title
     * @return array of matching {@link Personnel}
     */
    public Personnel[] getPersonnelByPosition(String positionTitle) {
        if (positionTitle == null || positionTitle.isBlank()) {
            return new Personnel[0];
        }
        int count = 0;
        for (int i = 0; i < personnelList.length; i++) {
            if (positionTitle.trim().equalsIgnoreCase(personnelList[i].getPositionTitle())) {
                count++;
            }
        }
        Personnel[] matches = new Personnel[count];
        int index = 0;
        for (int i = 0; i < personnelList.length; i++) {
            if (positionTitle.trim().equalsIgnoreCase(personnelList[i].getPositionTitle())) {
                matches[index] = personnelList[i];
                index++;
            }
        }
        return matches;
    }

    /**
     * Queries the database directly via {@link PersonnelDAO#getByDepartment(String)}
     * (read-only) to verify DAO-level filtering.
     *
     * @param departmentName department name
     * @return array of {@link Personnel} directly from SQLite
     * @throws SQLException if a database error occurs
     */
    public Personnel[] queryDatabaseByDepartment(String departmentName) throws SQLException {
        return personnelDAO.getByDepartment(departmentName);
    }

    /**********************************
     * In-Memory HR Operations
     **********************************/

    /**
     * Transfers an employee in memory from their current department to a target
     * department after checking headcount vacancy. Does NOT write to {@code hris.db}.
     *
     * @param employeeNumber   employee number to transfer
     * @param targetDepartment destination department
     * @return {@code true} if the in-memory transfer succeeded
     */
    public boolean transferPersonnelInMemory(String employeeNumber, Department targetDepartment) {
        Personnel employee = findPersonnelByEmployeeNumber(employeeNumber);
        if (employee == null || targetDepartment == null) {
            return false;
        }
        Department currentDept = employee.getDepartment();
        if (currentDept != null && currentDept.getName().equalsIgnoreCase(targetDepartment.getName())) {
            return false;
        }
        if (employee.getIsActive() && !targetDepartment.hasVacancy()) {
            return false;
        }
        if (currentDept != null) {
            currentDept.removeMember(employee.getEmployeeNumber());
        }
        boolean added = targetDepartment.addMember(employee);
        if (added) {
            employee.setDepartment(targetDepartment);
            return true;
        }
        // Roll back in memory if add failed unexpectedly
        if (currentDept != null) {
            currentDept.addMember(employee);
        }
        return false;
    }

    /**
     * Builds a heterogeneous {@link Displayable} array containing a department,
     * a position, and a personnel record to demonstrate interface polymorphism.
     *
     * @return array of {@link Displayable} entities
     */
    public Displayable[] buildSamplePolymorphicArray() {
        int size = 0;
        if (departments.length > 0) size++;
        if (positions.length > 0) size++;
        if (personnelList.length > 0) size++;

        Displayable[] items = new Displayable[size];
        int index = 0;
        if (departments.length > 0) {
            items[index++] = departments[0];
        }
        if (positions.length > 0) {
            items[index++] = positions[0];
        }
        if (personnelList.length > 0) {
            items[index] = personnelList[0];
        }
        return items;
    }

    /**********************************
     * Organization-Wide Payroll Metrics
     **********************************/

    /**
     * Sums monthly payroll across all departments.
     *
     * @return total monthly organization payroll in PHP
     */
    public double calculateOrganizationMonthlyPayroll() {
        double total = 0.0;
        for (int i = 0; i < departments.length; i++) {
            total += departments[i].calculateMonthlyPayroll();
        }
        return total;
    }

    /**
     * Sums total 13th-month pay liability across all departments.
     *
     * @return total organization 13th-month pay in PHP
     */
    public double calculateOrganizationThirteenthMonthPay() {
        double total = 0.0;
        for (int i = 0; i < departments.length; i++) {
            total += departments[i].calculateTotalThirteenthMonthPay();
        }
        return total;
    }

    /**
     * Sums total annual budgets across all departments.
     *
     * @return total annual budget in PHP
     */
    public double calculateOrganizationAnnualBudget() {
        double total = 0.0;
        for (int i = 0; i < departments.length; i++) {
            total += departments[i].getAnnualBudget();
        }
        return total;
    }

    /**
     * Sums total annual payroll and operational overhead across all departments.
     *
     * @return total annual organization expenditure in PHP
     */
    public double calculateOrganizationAnnualExpenditure() {
        double total = 0.0;
        for (int i = 0; i < departments.length; i++) {
            total += departments[i].calculateAnnualPayroll();
        }
        return total;
    }

    /**
     * Prints a complete organization-wide payroll, 13th-month pay, and budget
     * report broken down by department and employee.
     */
    public void displayOrganizationPayrollReport() {
        System.out.println("\n==========================================================================================================");
        System.out.println("                         ORGANIZATION PAYROLL & 13TH-MONTH PAY REPORT");
        System.out.println("==========================================================================================================");
        System.out.printf("%-6s %-24s %5s %15s %15s %17s %15s%n",
                "CODE", "DEPARTMENT", "STAFF", "MONTHLY PAY", "13TH-MONTH", "ANNUAL TOTAL*", "REMAINING");
        System.out.println("----------------------------------------------------------------------------------------------------------");

        for (int i = 0; i < departments.length; i++) {
            Department d = departments[i];
            System.out.printf("%-6s %-24s %2d/%-2d %,15.2f %,15.2f %,17.2f %,15.2f%n",
                    d.getDepartmentCode(),
                    d.getName(),
                    d.getActiveHeadcount(),
                    d.getMaxHeadcount(),
                    d.calculateMonthlyPayroll(),
                    d.calculateTotalThirteenthMonthPay(),
                    d.calculateAnnualPayroll(),
                    d.calculateRemainingBudget());
        }

        System.out.println("----------------------------------------------------------------------------------------------------------");
        System.out.printf("%-31s %5d %,15.2f %,15.2f %,17.2f %,15.2f%n",
                "ORGANIZATION TOTAL",
                personnelList.length,
                calculateOrganizationMonthlyPayroll(),
                calculateOrganizationThirteenthMonthPay(),
                calculateOrganizationAnnualExpenditure(),
                calculateOrganizationAnnualBudget() - calculateOrganizationAnnualExpenditure());
        System.out.println("*Annual Total includes 12-month basic pay, allowances, 13th-month pay, bonuses, and department overhead.");

        System.out.println("\nEMPLOYEE 13TH-MONTH PAY BREAKDOWN");
        System.out.println("----------------------------------------------------------------------------------------------------------");
        System.out.printf("%-14s %-28s %-34s %6s %15s%n",
                "EMP #", "FULL NAME", "POSITION", "MONTHS", "13TH-MONTH PAY");
        System.out.println("----------------------------------------------------------------------------------------------------------");
        for (int i = 0; i < personnelList.length; i++) {
            Personnel p = personnelList[i];
            System.out.printf("%-14s %-28s %-34s %3d/12 %,15.2f%n",
                    p.getEmployeeNumber(),
                    p.getFullName(),
                    p.getPositionTitle(),
                    p.getMonthsWorkedInCurrentYear(),
                    p.calculateThirteenthMonthPay());
        }
        System.out.println("==========================================================================================================");
    }
}
