package models;

/**
 * Abstract superclass representing an organizational job position/role.
 *
 * <p>
 * Encapsulates common compensation rules (including Philippine 13th-month pay),
 * salary grade bounds, qualifications, and supervisory metadata. Concrete
 * subclasses represent specific positions found in the organization and
 * override polymorphic compensation, bonus, responsibility, and display hooks.
 * </p>
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public abstract class Position implements Displayable {

    /** Unique position code (e.g., POS-PHYS-01). */
    protected String positionCode;

    /** Official position title matching the HRIS database value. */
    protected String title;

    /** Description of the role's purpose and scope. */
    protected String description;

    /** Name of the department that owns this position. */
    protected String departmentName;

    /** Organizational level (e.g., Mid, Senior, Lead, Principal, Executive). */
    protected String jobLevel;

    /** Standardized salary grade tier. */
    protected int salaryGrade;

    /** Standard monthly basic salary in PHP. */
    protected double baseSalary;

    /** Minimum allowed monthly basic salary for this position. */
    protected double minSalary;

    /** Maximum allowed monthly basic salary for this position. */
    protected double maxSalary;

    /** Standard monthly base allowance in PHP. */
    protected double baseAllowance;

    /** Minimum educational or professional qualification required. */
    protected String requiredQualification;

    /** Maximum authorized headcount slots for this position. */
    protected int maxSlots;

    /** Indicates whether this position carries supervisory authority. */
    protected boolean isSupervisory;

    /** Indicates whether this position is currently active/open. */
    protected boolean isActive;

    /**
     * Constructs a Position with the specified attributes.
     *
     * @param positionCode          unique position code
     * @param title                 official position title
     * @param description           role description
     * @param departmentName        owning department name
     * @param jobLevel              hierarchy level (Mid, Senior, Lead, Executive, etc.)
     * @param salaryGrade           salary grade number
     * @param baseSalary            standard monthly basic salary
     * @param minSalary             minimum monthly salary bound
     * @param maxSalary             maximum monthly salary bound
     * @param baseAllowance         standard monthly base allowance
     * @param requiredQualification minimum qualification required
     * @param maxSlots              maximum authorized headcount slots
     * @param isSupervisory         whether the role is supervisory
     * @param isActive              whether the role is active
     */
    protected Position(
            String positionCode,
            String title,
            String description,
            String departmentName,
            String jobLevel,
            int salaryGrade,
            double baseSalary,
            double minSalary,
            double maxSalary,
            double baseAllowance,
            String requiredQualification,
            int maxSlots,
            boolean isSupervisory,
            boolean isActive) {
        this.positionCode = positionCode;
        this.title = title;
        this.description = description;
        this.departmentName = departmentName;
        this.jobLevel = jobLevel;
        this.salaryGrade = salaryGrade;
        this.minSalary = Math.max(0.0, minSalary);
        this.maxSalary = Math.max(this.minSalary, maxSalary);
        this.baseSalary = clampSalary(baseSalary);
        this.baseAllowance = Math.max(0.0, baseAllowance);
        this.requiredQualification = requiredQualification;
        this.maxSlots = Math.max(1, maxSlots);
        this.isSupervisory = isSupervisory;
        this.isActive = isActive;
    }

    private double clampSalary(double salary) {
        if (salary < minSalary) {
            return minSalary;
        }
        if (salary > maxSalary) {
            return maxSalary;
        }
        return salary;
    }

    /**********************************
     * Compensation & 13th-Month Pay
     **********************************/

    /**
     * Calculates total monthly allowances by combining the standard base
     * allowance with the subclass-specific role allowance.
     *
     * @return total monthly allowance in PHP
     */
    public double calculateTotalAllowances() {
        return baseAllowance + calculateRoleAllowance();
    }

    /**
     * Calculates total monthly compensation (basic salary plus total allowances).
     *
     * @return total monthly compensation in PHP
     */
    public double calculateMonthlyCompensation() {
        return baseSalary + calculateTotalAllowances();
    }

    /**
     * Calculates the full annual 13th-month pay entitlement (equivalent to
     * 1/12 of total annual basic salary earned over 12 months).
     *
     * @return full 13th-month pay in PHP
     */
    public double calculateThirteenthMonthPay() {
        return calculateProratedThirteenthMonthPay(12);
    }

    /**
     * Calculates prorated 13th-month pay based on the number of months worked
     * within the calendar year (PD 851 formula: {@code (baseSalary * monthsWorked) / 12}).
     *
     * @param monthsWorked number of months worked in the calendar year (0 to 12)
     * @return prorated 13th-month pay in PHP
     */
    public double calculateProratedThirteenthMonthPay(int monthsWorked) {
        int clampedMonths = monthsWorked;
        if (clampedMonths < 0) {
            clampedMonths = 0;
        } else if (clampedMonths > 12) {
            clampedMonths = 12;
        }
        return (baseSalary * clampedMonths) / 12.0;
    }

    /**
     * Calculates total annual compensation including 12 months of basic salary,
     * full 13th-month pay, 12 months of total allowances, and role-specific
     * annual bonus.
     *
     * @return total annual compensation in PHP
     */
    public double calculateAnnualCompensation() {
        return (baseSalary * 12.0)
                + calculateThirteenthMonthPay()
                + (calculateTotalAllowances() * 12.0)
                + calculateAnnualBonus();
    }

    /**
     * Calculates the daily basic pay rate using the specified number of working
     * days per month.
     *
     * @param workingDaysPerMonth working days in a month (must be positive; defaults to 22 if &lt;= 0)
     * @return daily basic pay rate in PHP
     */
    public double calculateDailyRate(int workingDaysPerMonth) {
        int days = workingDaysPerMonth > 0 ? workingDaysPerMonth : 22;
        return baseSalary / days;
    }

    /**
     * Calculates the hourly basic pay rate assuming an 8-hour workday.
     *
     * @param workingDaysPerMonth working days in a month (defaults to 22 if &lt;= 0)
     * @return hourly basic pay rate in PHP
     */
    public double calculateHourlyRate(int workingDaysPerMonth) {
        return calculateDailyRate(workingDaysPerMonth) / 8.0;
    }

    /**********************************
     * Salary Band & Role Operations
     **********************************/

    /**
     * Checks whether a proposed monthly basic salary falls within this
     * position's salary band.
     *
     * @param proposedSalary proposed monthly salary
     * @return {@code true} if within {@code [minSalary, maxSalary]}
     */
    public boolean isSalaryWithinRange(double proposedSalary) {
        return proposedSalary >= minSalary && proposedSalary <= maxSalary;
    }

    /**
     * Applies a percentage salary increase to the base salary, capped at
     * {@link #maxSalary}.
     *
     * @param percent percentage increase (e.g., 5.0 for 5%)
     * @return the new base salary after adjustment
     */
    public double applySalaryIncrease(double percent) {
        if (percent <= 0.0) {
            return baseSalary;
        }
        double updated = baseSalary * (1.0 + (percent / 100.0));
        this.baseSalary = Math.min(updated, maxSalary);
        return this.baseSalary;
    }

    /**
     * Promotes this position to a new salary grade and updates its base salary
     * (expanding {@link #maxSalary} if needed to accommodate the promotion).
     *
     * @param newGrade      new salary grade (must be positive)
     * @param newBaseSalary new monthly base salary (must be &gt;= minSalary)
     * @return {@code true} if promotion succeeded, {@code false} otherwise
     */
    public boolean promoteGrade(int newGrade, double newBaseSalary) {
        if (newGrade <= 0 || newBaseSalary < minSalary) {
            return false;
        }
        this.salaryGrade = newGrade;
        if (newBaseSalary > this.maxSalary) {
            this.maxSalary = newBaseSalary;
        }
        this.baseSalary = newBaseSalary;
        return true;
    }

    /**
     * Determines whether this position is considered a management or executive role.
     *
     * @return {@code true} if supervisory or Executive job level
     */
    public boolean isManagementRole() {
        return isSupervisory || "Executive".equalsIgnoreCase(jobLevel);
    }

    /**
     * Checks whether this position belongs to the given department.
     *
     * @param department the department to check against
     * @return {@code true} if the department name matches
     */
    public boolean belongsToDepartment(Department department) {
        if (department == null || department.getName() == null || departmentName == null) {
            return false;
        }
        return departmentName.equalsIgnoreCase(department.getName());
    }

    /** Activates this position. */
    public void activate() {
        this.isActive = true;
    }

    /** Deactivates this position. */
    public void deactivate() {
        this.isActive = false;
    }

    /*********
     * Getters
     *********/

    /**
     * Returns the unique position code.
     * @return the unique position code
     */
    /** @return the unique position code */
    public String getPositionCode() { return positionCode; }
    /**
     * Returns the official position title.
     * @return the official position title
     */
    /** @return the official position title */
    public String getTitle() { return title; }
    /**
     * Returns the role description.
     * @return the role description
     */
    /** @return the role description */
    public String getDescription() { return description; }
    /**
     * Returns the owning department name.
     * @return the owning department name
     */
    /** @return the owning department name */
    public String getDepartmentName() { return departmentName; }
    /**
     * Returns the organizational job level.
     * @return the organizational job level
     */
    /** @return the organizational job level */
    public String getJobLevel() { return jobLevel; }
    /**
     * Returns the salary grade number.
     * @return the salary grade number
     */
    /** @return the salary grade number */
    public int getSalaryGrade() { return salaryGrade; }
    /**
     * Returns the monthly basic salary in PHP.
     * @return the monthly basic salary in PHP
     */
    /** @return the monthly basic salary in PHP */
    public double getBaseSalary() { return baseSalary; }
    /**
     * Returns the minimum allowed monthly salary in PHP.
     * @return the minimum allowed monthly salary in PHP
     */
    /** @return the minimum allowed monthly salary in PHP */
    public double getMinSalary() { return minSalary; }
    /**
     * Returns the maximum allowed monthly salary in PHP.
     * @return the maximum allowed monthly salary in PHP
     */
    /** @return the maximum allowed monthly salary in PHP */
    public double getMaxSalary() { return maxSalary; }
    /**
     * Returns the standard monthly base allowance in PHP.
     * @return the standard monthly base allowance in PHP
     */
    /** @return the standard monthly base allowance in PHP */
    public double getBaseAllowance() { return baseAllowance; }
    /**
     * Returns the minimum required qualification.
     * @return the minimum required qualification
     */
    /** @return the minimum required qualification */
    public String getRequiredQualification() { return requiredQualification; }
    /**
     * Returns the maximum authorized slots for this position.
     * @return the maximum authorized slots for this position
     */
    /** @return the maximum authorized slots for this position */
    public int getMaxSlots() { return maxSlots; }
    /**
     * Checks whether this position has supervisory authority.
     * @return {@code true} if this position has supervisory authority
     */
    /** @return {@code true} if this position has supervisory authority */
    public boolean isSupervisory() { return isSupervisory; }
    /**
     * Checks whether this position is active.
     * @return {@code true} if this position is active
     */
    /** @return {@code true} if this position is active */
    public boolean isActive() { return isActive; }

    /*********
     * Setters
     *********/

    /**
     * Sets the unique position code.
     * @param positionCode the unique position code to set
     */
    /** @param positionCode the unique position code to set */
    public void setPositionCode(String positionCode) {
        if (positionCode != null && !positionCode.isBlank()) {
            this.positionCode = positionCode.trim();
        }
    }

    /**
     * Sets the official position title.
     * @param title the official position title to set
     */
    /** @param title the official position title to set */
    public void setTitle(String title) {
        if (title != null && !title.isBlank()) {
            this.title = title.trim();
        }
    }

    /**
     * Sets the role description.
     * @param description the role description to set
     */
    /** @param description the role description to set */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Sets the owning department name.
     * @param departmentName the owning department name to set
     */
    /** @param departmentName the owning department name to set */
    public void setDepartmentName(String departmentName) {
        if (departmentName != null && !departmentName.isBlank()) {
            this.departmentName = departmentName.trim();
        }
    }

    /**
     * Sets the organizational job level.
     * @param jobLevel the organizational job level to set
     */
    /** @param jobLevel the organizational job level to set */
    public void setJobLevel(String jobLevel) {
        if (jobLevel != null && !jobLevel.isBlank()) {
            this.jobLevel = jobLevel.trim();
        }
    }

    /**
     * Sets the salary grade number (must be positive).
     * @param salaryGrade the salary grade number (must be positive)
     */
    /** @param salaryGrade the salary grade number (must be positive) */
    public void setSalaryGrade(int salaryGrade) {
        if (salaryGrade > 0) {
            this.salaryGrade = salaryGrade;
        }
    }

    /**
     * Sets the monthly basic salary (must be within salary band).
     * @param baseSalary the monthly basic salary (must be within salary band)
     */
    /** @param baseSalary the monthly basic salary (must be within salary band) */
    public void setBaseSalary(double baseSalary) {
        if (isSalaryWithinRange(baseSalary)) {
            this.baseSalary = baseSalary;
        }
    }

    /**
     * Sets the minimum monthly salary bound.
     * @param minSalary the minimum monthly salary bound
     */
    /** @param minSalary the minimum monthly salary bound */
    public void setMinSalary(double minSalary) {
        if (minSalary >= 0.0 && minSalary <= this.maxSalary) {
            this.minSalary = minSalary;
            if (this.baseSalary < this.minSalary) {
                this.baseSalary = this.minSalary;
            }
        }
    }

    /**
     * Sets the maximum monthly salary bound.
     * @param maxSalary the maximum monthly salary bound
     */
    /** @param maxSalary the maximum monthly salary bound */
    public void setMaxSalary(double maxSalary) {
        if (maxSalary >= this.minSalary) {
            this.maxSalary = maxSalary;
            if (this.baseSalary > this.maxSalary) {
                this.baseSalary = this.maxSalary;
            }
        }
    }

    /**
     * Sets the monthly base allowance in PHP (must be non-negative).
     * @param baseAllowance the monthly base allowance in PHP (must be non-negative)
     */
    /** @param baseAllowance the monthly base allowance in PHP (must be non-negative) */
    public void setBaseAllowance(double baseAllowance) {
        if (baseAllowance >= 0.0) {
            this.baseAllowance = baseAllowance;
        }
    }

    /**
     * Sets the required qualification description.
     * @param requiredQualification the required qualification description
     */
    /** @param requiredQualification the required qualification description */
    public void setRequiredQualification(String requiredQualification) {
        this.requiredQualification = requiredQualification;
    }

    /**
     * Sets the maximum authorized slots (must be positive).
     * @param maxSlots the maximum authorized slots (must be positive)
     */
    /** @param maxSlots the maximum authorized slots (must be positive) */
    public void setMaxSlots(int maxSlots) {
        if (maxSlots > 0) {
            this.maxSlots = maxSlots;
        }
    }

    /**
     * Updates the flag value.
     * @param supervisory {@code true} if the role is supervisory
     */
    /** @param supervisory {@code true} if the role is supervisory */
    public void setSupervisory(boolean supervisory) {
        this.isSupervisory = supervisory;
    }

    /**
     * Updates the flag value.
     * @param active {@code true} to mark the position active
     */
    /** @param active {@code true} to mark the position active */
    public void setActive(boolean active) {
        this.isActive = active;
    }

    /**********************************
     * Displayable & Abstract Hooks
     **********************************/

    /**
     * Calculates the monthly role-specific allowance unique to this concrete
     * position (e.g., hazard pay, on-call pay, observatory stipend).
     *
     * @return monthly role-specific allowance in PHP
     */
    public abstract double calculateRoleAllowance();

    /**
     * Calculates the annual performance or role-specific bonus for this position.
     *
     * @return annual bonus amount in PHP
     */
    public abstract double calculateAnnualBonus();

    /**
     * Returns the core responsibilities associated with this concrete position.
     *
     * @return an array of responsibility descriptions
     */
    public abstract String[] getRoleResponsibilities();

    /**
     * Prints subclass-specific attributes and metrics for this position.
     */
    public abstract void displaySpecificDetails();

    @Override
    public void displayInformation() {
        System.out.println("\n==========================================");
        System.out.println("           POSITION INFORMATION");
        System.out.println("==========================================");
        System.out.println("Position Code:   " + positionCode);
        System.out.println("Title:           " + title);
        System.out.println("Department:      " + departmentName);
        System.out.println("Job Level:       " + jobLevel + " (SG-" + salaryGrade + ")");
        System.out.println("Supervisory:     " + (isSupervisory ? "Yes" : "No"));
        System.out.println("Status:          " + (isActive ? "Active" : "Inactive"));
        System.out.println("Max Slots:       " + maxSlots);
        System.out.println("Qualification:   " + requiredQualification);
        System.out.println("Description:     " + description);

        System.out.println("\nCOMPENSATION & 13TH-MONTH PAY");
        System.out.println("------------------------------------------");
        System.out.printf("Base Salary:         PHP %,.2f / month%n", baseSalary);
        System.out.printf("Salary Band:         PHP %,.2f - PHP %,.2f%n", minSalary, maxSalary);
        System.out.printf("Base Allowance:      PHP %,.2f / month%n", baseAllowance);
        System.out.printf("Role Allowance:      PHP %,.2f / month%n", calculateRoleAllowance());
        System.out.printf("Monthly Total:       PHP %,.2f / month%n", calculateMonthlyCompensation());
        System.out.printf("Daily Rate (22d):    PHP %,.2f / day%n", calculateDailyRate(22));
        System.out.printf("Hourly Rate (8h):    PHP %,.2f / hour%n", calculateHourlyRate(22));
        System.out.printf("13th-Month Pay:      PHP %,.2f / year%n", calculateThirteenthMonthPay());
        System.out.printf("Annual Role Bonus:   PHP %,.2f / year%n", calculateAnnualBonus());
        System.out.printf("Annual Total Comp.:  PHP %,.2f / year%n", calculateAnnualCompensation());

        System.out.println("\nROLE-SPECIFIC DETAILS");
        System.out.println("------------------------------------------");
        displaySpecificDetails();

        System.out.println("\nKEY RESPONSIBILITIES");
        System.out.println("------------------------------------------");
        String[] responsibilities = getRoleResponsibilities();
        for (int i = 0; i < responsibilities.length; i++) {
            System.out.println("  " + (i + 1) + ". " + responsibilities[i]);
        }
        System.out.println("==========================================");
    }

    @Override
    public String getSummary() {
        return String.format("[%s] %s | %s | SG-%d | PHP %,.2f/mo (13th Mo: PHP %,.2f)",
                positionCode, title, departmentName, salaryGrade,
                calculateMonthlyCompensation(), calculateThirteenthMonthPay());
    }

    @Override
    public String toString() {
        return title + " (" + positionCode + ")";
    }
}
