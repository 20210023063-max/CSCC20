package models;

import java.time.LocalDate;

/**
 * Abstract superclass representing an organizational department.
 *
 * <p>
 * Manages department metadata, headcount capacity, budget tracking, and
 * array-backed collections of {@link Position} and {@link Personnel} objects.
 * Concrete subclasses model specific departments from the HRIS database and
 * override polymorphic category, operational overhead, and display methods.
 * </p>
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public abstract class Department implements Displayable {

    private static final int INITIAL_POSITION_CAPACITY = 4;

    /** Short unique department code (e.g., PHYS, IT). */
    protected String departmentCode;

    /** Official department name matching the HRIS database value. */
    protected String name;

    /** Overview of the department's mandate. */
    protected String description;

    /** Physical location (building/floor/wing). */
    protected String location;

    /** Employee number of the assigned department head (optional). */
    protected String headEmployeeNumber;

    /** Allocated annual budget in PHP. */
    protected double annualBudget;

    /** Maximum authorized active headcount for this department. */
    protected int maxHeadcount;

    /** Date the department was established. */
    protected LocalDate establishedDate;

    /** Indicates whether the department is currently active. */
    protected boolean isActive;

    /** Regular array storing positions under this department. */
    protected Position[] positions;

    /** Number of positions currently stored in {@link #positions}. */
    protected int positionCount;

    /** Regular array storing personnel assigned to this department. */
    protected Personnel[] members;

    /** Number of personnel currently stored in {@link #members}. */
    protected int memberCount;

    /**
     * Constructs a Department with the specified core attributes.
     *
     * @param departmentCode  unique short code
     * @param name            official department name
     * @param description     department mandate
     * @param location        physical office/lab location
     * @param annualBudget    annual budget in PHP
     * @param maxHeadcount    maximum authorized headcount
     * @param establishedDate date the department was established
     * @param isActive        whether the department is active
     */
    protected Department(
            String departmentCode,
            String name,
            String description,
            String location,
            double annualBudget,
            int maxHeadcount,
            LocalDate establishedDate,
            boolean isActive) {
        this.departmentCode = departmentCode;
        this.name = name;
        this.description = description;
        this.location = location;
        this.annualBudget = Math.max(0.0, annualBudget);
        this.maxHeadcount = Math.max(1, maxHeadcount);
        this.establishedDate = establishedDate;
        this.isActive = isActive;
        this.positions = new Position[INITIAL_POSITION_CAPACITY];
        this.positionCount = 0;
        this.members = new Personnel[this.maxHeadcount];
        this.memberCount = 0;
    }

    /**********************************
     * Array-Backed Position Management
     **********************************/

    /**
     * Adds a position to this department's {@link Position} array if it is not
     * already present (checked by title).
     *
     * @param position the position to add
     * @return {@code true} if added, {@code false} if null or duplicate
     */
    public boolean addPosition(Position position) {
        if (position == null || position.getTitle() == null) {
            return false;
        }
        for (int i = 0; i < positionCount; i++) {
            if (positions[i].getTitle().equalsIgnoreCase(position.getTitle())) {
                return false;
            }
        }
        if (positionCount == positions.length) {
            Position[] expanded = new Position[positions.length * 2];
            for (int i = 0; i < positionCount; i++) {
                expanded[i] = positions[i];
            }
            positions = expanded;
        }
        positions[positionCount] = position;
        positionCount++;
        return true;
    }

    /**
     * Removes a position from this department by its position code.
     *
     * @param positionCode the position code to remove
     * @return {@code true} if removed, {@code false} if not found
     */
    public boolean removePosition(String positionCode) {
        if (positionCode == null) {
            return false;
        }
        for (int i = 0; i < positionCount; i++) {
            if (positionCode.equalsIgnoreCase(positions[i].getPositionCode())) {
                for (int j = i; j < positionCount - 1; j++) {
                    positions[j] = positions[j + 1];
                }
                positions[positionCount - 1] = null;
                positionCount--;
                return true;
            }
        }
        return false;
    }

    /**
     * Returns a trimmed array copy of all positions in this department.
     *
     * @return array of positions
     */
    public Position[] getPositions() {
        Position[] copy = new Position[positionCount];
        for (int i = 0; i < positionCount; i++) {
            copy[i] = positions[i];
        }
        return copy;
    }

    /**
     * Returns the number of positions registered under this department.
     *
     * @return position count
     */
    public int getPositionCount() {
        return positionCount;
    }

    /**********************************
     * Array-Backed Member Management
     **********************************/

    /**
     * Adds a personnel member to this department if there is capacity and the
     * employee is not already in the roster.
     *
     * @param employee the personnel record to add
     * @return {@code true} if added, {@code false} if null, full, or duplicate
     */
    public boolean addMember(Personnel employee) {
        if (employee == null || employee.getEmployeeNumber() == null) {
            return false;
        }
        if (employee.getIsActive() && !hasVacancy()) {
            return false;
        }
        for (int i = 0; i < memberCount; i++) {
            if (employee.getEmployeeNumber().equalsIgnoreCase(members[i].getEmployeeNumber())) {
                return false;
            }
        }
        if (memberCount == members.length) {
            Personnel[] expanded = new Personnel[members.length * 2];
            for (int i = 0; i < memberCount; i++) {
                expanded[i] = members[i];
            }
            members = expanded;
        }
        members[memberCount] = employee;
        memberCount++;
        return true;
    }

    /**
     * Removes a personnel member from this department by employee number.
     *
     * @param employeeNumber the employee number to remove
     * @return {@code true} if removed, {@code false} if not found
     */
    public boolean removeMember(String employeeNumber) {
        if (employeeNumber == null) {
            return false;
        }
        for (int i = 0; i < memberCount; i++) {
            if (employeeNumber.equalsIgnoreCase(members[i].getEmployeeNumber())) {
                for (int j = i; j < memberCount - 1; j++) {
                    members[j] = members[j + 1];
                }
                members[memberCount - 1] = null;
                memberCount--;
                if (employeeNumber.equalsIgnoreCase(headEmployeeNumber)) {
                    headEmployeeNumber = null;
                }
                return true;
            }
        }
        return false;
    }

    /**
     * Returns a trimmed array copy of all personnel assigned to this department.
     *
     * @return array of personnel members
     */
    public Personnel[] getMembers() {
        Personnel[] copy = new Personnel[memberCount];
        for (int i = 0; i < memberCount; i++) {
            copy[i] = members[i];
        }
        return copy;
    }

    /**
     * Returns an array containing only active personnel in this department.
     *
     * @return array of active personnel
     */
    public Personnel[] getActiveMembers() {
        int activeCount = getActiveHeadcount();
        Personnel[] active = new Personnel[activeCount];
        int index = 0;
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getIsActive()) {
                active[index] = members[i];
                index++;
            }
        }
        return active;
    }

    /**
     * Finds a member inside this department by employee number.
     *
     * @param employeeNumber employee number to search for
     * @return matching {@link Personnel}, or {@code null} if not found
     */
    public Personnel findMemberByEmployeeNumber(String employeeNumber) {
        if (employeeNumber == null) {
            return null;
        }
        for (int i = 0; i < memberCount; i++) {
            if (employeeNumber.equalsIgnoreCase(members[i].getEmployeeNumber())) {
                return members[i];
            }
        }
        return null;
    }

    /**********************************
     * Capacity & Leadership
     **********************************/

    /**
     * Returns the total number of personnel in this department.
     *
     * @return total headcount
     */
    public int getHeadcount() {
        return memberCount;
    }

    /**
     * Returns the number of active personnel in this department.
     *
     * @return active headcount
     */
    public int getActiveHeadcount() {
        int count = 0;
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getIsActive()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Returns the number of remaining open slots before reaching maxHeadcount.
     *
     * @return remaining available slots
     */
    public int getRemainingSlots() {
        int remaining = maxHeadcount - getActiveHeadcount();
        return Math.max(0, remaining);
    }

    /**
     * Checks whether the department still has open headcount slots.
     *
     * @return {@code true} if active headcount is below {@link #maxHeadcount}
     */
    public boolean hasVacancy() {
        return getActiveHeadcount() < maxHeadcount;
    }

    /**
     * Assigns an active member of this department as its department head.
     *
     * @param employee the personnel to assign as department head
     * @return {@code true} if assignment succeeded, {@code false} otherwise
     */
    public boolean assignDepartmentHead(Personnel employee) {
        if (employee == null || !employee.getIsActive()) {
            return false;
        }
        Personnel member = findMemberByEmployeeNumber(employee.getEmployeeNumber());
        if (member == null) {
            return false;
        }
        this.headEmployeeNumber = member.getEmployeeNumber();
        return true;
    }

    /**
     * Resolves and returns the {@link Personnel} currently assigned as
     * department head, if any.
     *
     * @return the department head, or {@code null} if unassigned
     */
    public Personnel getDepartmentHead() {
        return findMemberByEmployeeNumber(headEmployeeNumber);
    }

    /** Activates this department. */
    public void activate() {
        this.isActive = true;
    }

    /** Deactivates this department. */
    public void deactivate() {
        this.isActive = false;
    }

    /**********************************
     * Payroll & Budget Analytics
     **********************************/

    /**
     * Sums monthly total compensation across all active department members.
     *
     * @return total monthly payroll in PHP
     */
    public double calculateMonthlyPayroll() {
        double total = 0.0;
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getIsActive()) {
                total += members[i].calculateMonthlyCompensation();
            }
        }
        return total;
    }

    /**
     * Sums 13th-month pay liability across all active department members.
     *
     * @return total 13th-month pay in PHP
     */
    public double calculateTotalThirteenthMonthPay() {
        double total = 0.0;
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getIsActive()) {
                total += members[i].calculateThirteenthMonthPay();
            }
        }
        return total;
    }

    /**
     * Sums annual compensation (including 13th-month pay and bonuses) across
     * all active members, plus this department's operational overhead.
     *
     * @return total annual department expenditure in PHP
     */
    public double calculateAnnualPayroll() {
        double personnelCost = 0.0;
        for (int i = 0; i < memberCount; i++) {
            if (members[i].getIsActive()) {
                personnelCost += members[i].calculateAnnualCompensation();
            }
        }
        return personnelCost + calculateOperationalOverhead();
    }

    /**
     * Calculates remaining annual budget after annual payroll and overhead.
     *
     * @return remaining budget in PHP (negative if over budget)
     */
    public double calculateRemainingBudget() {
        return annualBudget - calculateAnnualPayroll();
    }

    /**
     * Calculates the percentage of {@link #annualBudget} consumed by annual
     * payroll and operational overhead.
     *
     * @return utilization percentage
     */
    public double getBudgetUtilizationPercent() {
        if (annualBudget <= 0.0) {
            return 0.0;
        }
        return (calculateAnnualPayroll() / annualBudget) * 100.0;
    }

    /**
     * Checks whether total annual department cost exceeds {@link #annualBudget}.
     *
     * @return {@code true} if over budget
     */
    public boolean isOverBudget() {
        return calculateAnnualPayroll() > annualBudget;
    }

    /*********
     * Getters
     *********/

    /**
     * Returns the unique short department code.
     * @return the unique short department code
     */
    public String getDepartmentCode() { return departmentCode; }
    /**
     * Returns the official department name.
     * @return the official department name
     */
    public String getName() { return name; }
    /**
     * Returns the department description.
     * @return the department description
     */
    public String getDescription() { return description; }
    /**
     * Returns the physical location of the department.
     * @return the physical location of the department
     */
    public String getLocation() { return location; }
    /**
     * Returns the employee number of the assigned department head, or {@code null}.
     * @return the employee number of the assigned department head, or {@code null}
     */
    public String getHeadEmployeeNumber() { return headEmployeeNumber; }
    /**
     * Returns the annual budget allocation in PHP.
     * @return the annual budget allocation in PHP
     */
    public double getAnnualBudget() { return annualBudget; }
    /**
     * Returns the maximum authorized headcount.
     * @return the maximum authorized headcount
     */
    public int getMaxHeadcount() { return maxHeadcount; }
    /**
     * Returns the date the department was established.
     * @return the date the department was established
     */
    public LocalDate getEstablishedDate() { return establishedDate; }
    /**
     * Checks whether the department is currently active.
     * @return {@code true} if the department is currently active
     */
    public boolean isActive() { return isActive; }

    /*********
     * Setters
     *********/

    /**
     * Sets the unique short department code.
     * @param departmentCode the unique short department code to set
     */
    public void setDepartmentCode(String departmentCode) {
        if (departmentCode != null && !departmentCode.isBlank()) {
            this.departmentCode = departmentCode.trim();
        }
    }

    /**
     * Sets the official department name.
     * @param name the official department name to set
     */
    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name.trim();
        }
    }

    /**
     * Sets the department description.
     * @param description the department description to set
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Sets the physical location.
     * @param location the physical location to set
     */
    public void setLocation(String location) {
        this.location = location;
    }

    /**
     * Sets the employee number of the department head.
     * @param headEmployeeNumber the employee number of the department head
     */
    public void setHeadEmployeeNumber(String headEmployeeNumber) {
        this.headEmployeeNumber = headEmployeeNumber;
    }

    /**
     * Sets the annual budget in PHP (must be non-negative).
     * @param annualBudget the annual budget in PHP (must be non-negative)
     */
    public void setAnnualBudget(double annualBudget) {
        if (annualBudget >= 0.0) {
            this.annualBudget = annualBudget;
        }
    }

    /**
     * Sets the maximum headcount (must be at least active headcount).
     * @param maxHeadcount the maximum headcount (must be at least active headcount)
     */
    public void setMaxHeadcount(int maxHeadcount) {
        if (maxHeadcount >= getActiveHeadcount() && maxHeadcount > 0) {
            this.maxHeadcount = maxHeadcount;
        }
    }

    /**
     * Sets the date the department was established.
     * @param establishedDate the date the department was established
     */
    public void setEstablishedDate(LocalDate establishedDate) {
        this.establishedDate = establishedDate;
    }

    /**
     * Updates the flag value.
     * @param active {@code true} to mark the department active, {@code false} otherwise
     */
    public void setActive(boolean active) {
        this.isActive = active;
    }

    /**********************************
     * Displayable & Abstract Hooks
     **********************************/

    /**
     * Returns the broad organizational category for this department
     * (e.g., "Natural Sciences &amp; Research", "Corporate Executive").
     *
     * @return department category name
     */
    public abstract String getDepartmentCategory();

    /**
     * Calculates annual department-specific operational overhead beyond staff
     * salaries (e.g., lab maintenance, software licenses, observatory upkeep).
     *
     * @return annual operational overhead in PHP
     */
    public abstract double calculateOperationalOverhead();

    /**
     * Prints subclass-specific attributes and metrics for this department.
     */
    public abstract void displaySpecificDetails();

    @Override
    public void displayInformation() {
        System.out.println("\n==========================================");
        System.out.println("          DEPARTMENT INFORMATION");
        System.out.println("==========================================");
        System.out.println("Code:            " + departmentCode);
        System.out.println("Name:            " + name);
        System.out.println("Category:        " + getDepartmentCategory());
        System.out.println("Location:        " + location);
        System.out.println("Established:     " + establishedDate);
        System.out.println("Status:          " + (isActive ? "Active" : "Inactive"));
        Personnel head = getDepartmentHead();
        System.out.println("Department Head: " + (head != null
                ? head.getFullName() + " (" + head.getEmployeeNumber() + ")"
                : (headEmployeeNumber != null ? headEmployeeNumber : "Unassigned")));
        System.out.println("Description:     " + description);

        System.out.println("\nHEADCOUNT & BUDGET");
        System.out.println("------------------------------------------");
        System.out.printf("Headcount:       %d / %d active (%d slots open)%n",
                getActiveHeadcount(), maxHeadcount, getRemainingSlots());
        System.out.printf("Annual Budget:   PHP %,.2f%n", annualBudget);
        System.out.printf("Monthly Payroll: PHP %,.2f%n", calculateMonthlyPayroll());
        System.out.printf("13th-Month Pay:  PHP %,.2f%n", calculateTotalThirteenthMonthPay());
        System.out.printf("Op. Overhead:    PHP %,.2f / year%n", calculateOperationalOverhead());
        System.out.printf("Annual Total:    PHP %,.2f (%.1f%% of budget)%n",
                calculateAnnualPayroll(), getBudgetUtilizationPercent());
        System.out.printf("Remaining:       PHP %,.2f (%s)%n",
                calculateRemainingBudget(), isOverBudget() ? "OVER BUDGET" : "Within Budget");

        System.out.println("\nDEPARTMENT-SPECIFIC DETAILS");
        System.out.println("------------------------------------------");
        displaySpecificDetails();

        System.out.println("\nPOSITIONS (" + positionCount + ")");
        System.out.println("------------------------------------------");
        if (positionCount == 0) {
            System.out.println("  (None registered)");
        } else {
            for (int i = 0; i < positionCount; i++) {
                System.out.println("  - " + positions[i].getSummary());
            }
        }

        System.out.println("\nASSIGNED PERSONNEL (" + memberCount + ")");
        System.out.println("------------------------------------------");
        if (memberCount == 0) {
            System.out.println("  (None assigned)");
        } else {
            for (int i = 0; i < memberCount; i++) {
                Personnel p = members[i];
                System.out.printf("  - %s | %s | %s (%s)%n",
                        p.getEmployeeNumber(),
                        p.getFullName(),
                        p.getPositionTitle(),
                        p.getIsActive() ? "Active" : "Inactive");
            }
        }
        System.out.println("==========================================");
    }

    @Override
    public String getSummary() {
        return String.format("[%s] %s (%s) | %d/%d staff | Annual Cost: PHP %,.2f / PHP %,.2f",
                departmentCode, name, getDepartmentCategory(),
                getActiveHeadcount(), maxHeadcount,
                calculateAnnualPayroll(), annualBudget);
    }

    @Override
    public String toString() {
        return name + " (" + departmentCode + ")";
    }
}
