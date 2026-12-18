package models;

import models.departments.DepartmentFactory;
import models.positions.PositionFactory;

import java.time.LocalDate;
import java.time.Period;

/**
 * Personnel Class (Subclass of abstract class {@link Person}).
 *
 * <p>
 * Represents an employee of the organization and composes concrete
 * {@link Department} and {@link Position} subclass objects to demonstrate
 * encapsulation, inheritance, abstraction, and runtime polymorphism.
 * </p>
 *
 * @author CSCC 20 class of 2026-2027
 * @version 2.0
 */
public class Personnel extends Person {

    /**********************
     * Employee Information
     **********************/

    /** Employee Number (employeeID). */
    private String employeeNumber;

    /** Position object currently held in the organization. */
    private Position position;

    /** Department object to which the employee belongs. */
    private Department department;

    /** Date when the employee was hired. */
    private LocalDate hireDate;

    /** Employment Status, e.g. Permanent, Full-time, Part-time. */
    private String employmentStatus;

    /** The SSS number of the employee. */
    private String sssNumber;

    /** Tax Identification Number. */
    private String tinNumber;

    /** PhilHealth number of the employee. */
    private String philHealthNumber;

    /** Pag-IBIG number of the employee. */
    private String pagibigNumber;

    /** Government-issued ID number (e.g., Passport, Driver's License). */
    private String governmentIdNumber;

    // Emergency Contacts
    /** In-case of Emergency contact person. */
    private String emergencyContactName;

    /** Emergency person relationship, e.g. Spouse, Parent, etc. */
    private String emergencyContactRelationship;

    /** Emergency contact number. */
    private String emergencyContactNumber;

    // Employee Status
    /** Indicates whether the employee is currently active. */
    private boolean isActive;

    /** Last active date if separated/inactive. */
    private LocalDate lastActiveDate;

    // Employee Notes
    /** Additional notes associated with the employee. */
    private String notes;

    // System generated ID
    private int id;

    /**
     * Creates a Personnel object with concrete {@link Position} and
     * {@link Department} objects.
     *
     * @param firstName                    first name
     * @param lastName                     last name
     * @param middleName                   middle name (optional)
     * @param suffix                       name suffix (optional)
     * @param prefix                       name prefix (optional)
     * @param sex                          biological sex
     * @param birthDate                    birth date
     * @param civilStatus                  civil status
     * @param email                        email address (optional)
     * @param primaryContactNumber         primary contact number
     * @param secondaryContactNumber       secondary contact number (optional)
     * @param address1                     primary address
     * @param address2                     secondary address (optional)
     * @param cityMunicipality             city or municipality
     * @param employeeNumber               unique employee number
     * @param position                     the employee's {@link Position} object
     * @param department                   the employee's {@link Department} object
     * @param hireDate                     hiring date
     * @param employmentStatus             employment status
     * @param sssNumber                    SSS number (optional)
     * @param tinNumber                    TIN number (optional)
     * @param philHealthNumber             PhilHealth number (optional)
     * @param pagibigNumber                Pag-IBIG number (optional)
     * @param governmentIdNumber           government ID number (optional)
     * @param emergencyContactName         emergency contact name (optional)
     * @param emergencyContactRelationship emergency contact relationship (optional)
     * @param emergencyContactNumber       emergency contact number (optional)
     * @param isActive                     active flag
     * @param lastActiveDate               last active date (optional)
     * @param notes                        additional notes (optional)
     */
    public Personnel(
            String firstName,
            String lastName,
            String middleName,
            String suffix,
            String prefix,
            String sex,
            LocalDate birthDate,
            String civilStatus,
            String email,
            String primaryContactNumber,
            String secondaryContactNumber,
            String address1,
            String address2,
            String cityMunicipality,
            String employeeNumber,
            Position position,
            Department department,
            LocalDate hireDate,
            String employmentStatus,
            String sssNumber,
            String tinNumber,
            String philHealthNumber,
            String pagibigNumber,
            String governmentIdNumber,
            String emergencyContactName,
            String emergencyContactRelationship,
            String emergencyContactNumber,
            boolean isActive,
            LocalDate lastActiveDate,
            String notes) {
        super(
                firstName,
                lastName,
                middleName,
                suffix,
                prefix,
                sex,
                birthDate,
                civilStatus,
                email,
                primaryContactNumber,
                secondaryContactNumber,
                address1,
                address2,
                cityMunicipality);

        this.employeeNumber = employeeNumber;
        this.position = position;
        this.department = department;
        this.hireDate = hireDate;
        this.employmentStatus = employmentStatus;

        this.sssNumber = sssNumber;
        this.tinNumber = tinNumber;
        this.philHealthNumber = philHealthNumber;
        this.pagibigNumber = pagibigNumber;
        this.governmentIdNumber = governmentIdNumber;

        this.emergencyContactName = emergencyContactName;
        this.emergencyContactRelationship = emergencyContactRelationship;
        this.emergencyContactNumber = emergencyContactNumber;

        this.isActive = isActive;
        this.lastActiveDate = lastActiveDate;
        this.notes = notes;
    }

    /**
     * Convenience constructor accepting raw position title and department name
     * strings, resolving them automatically into concrete {@link Position} and
     * {@link Department} subclass objects via their factories.
     *
     * @param firstName                    first name
     * @param lastName                     last name
     * @param middleName                   middle name (optional)
     * @param suffix                       name suffix (optional)
     * @param prefix                       name prefix (optional)
     * @param sex                          biological sex
     * @param birthDate                    birth date
     * @param civilStatus                  civil status
     * @param email                        email address (optional)
     * @param primaryContactNumber         primary contact number
     * @param secondaryContactNumber       secondary contact number (optional)
     * @param address1                     primary address
     * @param address2                     secondary address (optional)
     * @param cityMunicipality             city or municipality
     * @param employeeNumber               unique employee number
     * @param positionTitle                position title string
     * @param departmentName               department name string
     * @param hireDate                     hiring date
     * @param employmentStatus             employment status
     * @param sssNumber                    SSS number (optional)
     * @param tinNumber                    TIN number (optional)
     * @param philHealthNumber             PhilHealth number (optional)
     * @param pagibigNumber                Pag-IBIG number (optional)
     * @param governmentIdNumber           government ID number (optional)
     * @param emergencyContactName         emergency contact name (optional)
     * @param emergencyContactRelationship emergency contact relationship (optional)
     * @param emergencyContactNumber       emergency contact number (optional)
     * @param isActive                     active flag
     * @param lastActiveDate               last active date (optional)
     * @param notes                        additional notes (optional)
     */
    public Personnel(
            String firstName,
            String lastName,
            String middleName,
            String suffix,
            String prefix,
            String sex,
            LocalDate birthDate,
            String civilStatus,
            String email,
            String primaryContactNumber,
            String secondaryContactNumber,
            String address1,
            String address2,
            String cityMunicipality,
            String employeeNumber,
            String positionTitle,
            String departmentName,
            LocalDate hireDate,
            String employmentStatus,
            String sssNumber,
            String tinNumber,
            String philHealthNumber,
            String pagibigNumber,
            String governmentIdNumber,
            String emergencyContactName,
            String emergencyContactRelationship,
            String emergencyContactNumber,
            boolean isActive,
            LocalDate lastActiveDate,
            String notes) {
        this(
                firstName,
                lastName,
                middleName,
                suffix,
                prefix,
                sex,
                birthDate,
                civilStatus,
                email,
                primaryContactNumber,
                secondaryContactNumber,
                address1,
                address2,
                cityMunicipality,
                employeeNumber,
                PositionFactory.createPosition(positionTitle, departmentName),
                DepartmentFactory.createDepartment(departmentName),
                hireDate,
                employmentStatus,
                sssNumber,
                tinNumber,
                philHealthNumber,
                pagibigNumber,
                governmentIdNumber,
                emergencyContactName,
                emergencyContactRelationship,
                emergencyContactNumber,
                isActive,
                lastActiveDate,
                notes);
    }

    /**********************************
     * Tenure & Compensation Methods
     **********************************/

    /**
     * Calculates completed years of service from {@link #hireDate} until today
     * (or {@link #lastActiveDate} if inactive).
     *
     * @return completed years of service
     */
    public int getYearsOfService() {
        if (hireDate == null) {
            return 0;
        }
        LocalDate end = (!isActive && lastActiveDate != null) ? lastActiveDate : LocalDate.now();
        if (end.isBefore(hireDate)) {
            return 0;
        }
        return Period.between(hireDate, end).getYears();
    }

    /**
     * Determines how many months the employee has worked in the current
     * calendar year (used for prorating 13th-month pay).
     *
     * @return months worked in the current calendar year (0 to 12)
     */
    public int getMonthsWorkedInCurrentYear() {
        if (!isActive || hireDate == null) {
            return 0;
        }
        LocalDate today = LocalDate.now();
        if (hireDate.isAfter(today)) {
            return 0;
        }
        if (hireDate.getYear() < today.getYear()) {
            return 12;
        }
        int months = today.getMonthValue() - hireDate.getMonthValue() + 1;
        return Math.max(0, Math.min(12, months));
    }

    /**
     * Calculates monthly total compensation via the assigned {@link Position}.
     *
     * @return monthly compensation in PHP, or 0.0 if no position is assigned
     */
    public double calculateMonthlyCompensation() {
        return position != null ? position.calculateMonthlyCompensation() : 0.0;
    }

    /**
     * Calculates this employee's 13th-month pay for the current calendar year,
     * automatically prorated if hired mid-year.
     *
     * @return 13th-month pay in PHP
     */
    public double calculateThirteenthMonthPay() {
        if (position == null) {
            return 0.0;
        }
        return position.calculateProratedThirteenthMonthPay(getMonthsWorkedInCurrentYear());
    }

    /**
     * Calculates prorated 13th-month pay for an explicitly specified number of
     * months worked (useful for payroll simulations).
     *
     * @param monthsWorked number of months worked (0 to 12)
     * @return prorated 13th-month pay in PHP
     */
    public double calculateProratedThirteenthMonthPay(int monthsWorked) {
        if (position == null) {
            return 0.0;
        }
        return position.calculateProratedThirteenthMonthPay(monthsWorked);
    }

    /**
     * Calculates this employee's total annual compensation including 12 months
     * of base pay, prorated/full 13th-month pay, 12 months of allowances, and
     * role-specific annual bonus.
     *
     * @return total annual compensation in PHP
     */
    public double calculateAnnualCompensation() {
        if (position == null) {
            return 0.0;
        }
        return (position.getBaseSalary() * 12.0)
                + calculateThirteenthMonthPay()
                + (position.calculateTotalAllowances() * 12.0)
                + position.calculateAnnualBonus();
    }

    /*********
     * Getters
     *********/

    /**
     * Returns the database primary key ID.
     * @return the database primary key ID
     */
    /** @return the database primary key ID */
    public int getId() { return this.id; }
    /**
     * Returns the unique employee number.
     * @return the unique employee number
     */
    /** @return the unique employee number */
    public String getEmployeeNumber() { return this.employeeNumber; }
    /**
     * Returns the assigned {@link Position} object.
     * @return the assigned {@link Position} object
     */
    /** @return the assigned {@link Position} object */
    public Position getPosition() { return this.position; }
    /**
     * Returns the assigned {@link Department} object.
     * @return the assigned {@link Department} object
     */
    /** @return the assigned {@link Department} object */
    public Department getDepartment() { return this.department; }

    /**
     * Convenience getter returning the title of the employee's position.
     *
     * @return position title string, or {@code null} if unassigned
     */
    public String getPositionTitle() {
        return this.position != null ? this.position.getTitle() : null;
    }

    /**
     * Convenience getter returning the name of the employee's department.
     *
     * @return department name string, or {@code null} if unassigned
     */
    public String getDepartmentName() {
        return this.department != null ? this.department.getName() : null;
    }

    /**
     * Returns the hire date.
     * @return the hire date
     */
    /** @return the hire date */
    public LocalDate getHireDate() { return this.hireDate; }
    /**
     * Returns the employment status.
     * @return the employment status
     */
    /** @return the employment status */
    public String getEmploymentStatus() { return this.employmentStatus; }
    /**
     * Returns the SSS number.
     * @return the SSS number
     */
    /** @return the SSS number */
    public String getSssNumber() { return this.sssNumber; }
    /**
     * Returns the Tax Identification Number (TIN).
     * @return the Tax Identification Number (TIN)
     */
    /** @return the Tax Identification Number (TIN) */
    public String getTinNumber() { return this.tinNumber; }
    /**
     * Returns the PhilHealth number.
     * @return the PhilHealth number
     */
    /** @return the PhilHealth number */
    public String getPhilHealthNumber() { return this.philHealthNumber; }
    /**
     * Returns the Pag-IBIG number.
     * @return the Pag-IBIG number
     */
    /** @return the Pag-IBIG number */
    public String getPagibigNumber() { return this.pagibigNumber; }
    /**
     * Returns the government-issued ID number.
     * @return the government-issued ID number
     */
    /** @return the government-issued ID number */
    public String getGovernmentIdNumber() { return this.governmentIdNumber; }
    /**
     * Returns the emergency contact person's name.
     * @return the emergency contact person's name
     */
    /** @return the emergency contact person's name */
    public String getEmergencyContactName() { return this.emergencyContactName; }
    /**
     * Returns the relationship to the emergency contact.
     * @return the relationship to the emergency contact
     */
    /** @return the relationship to the emergency contact */
    public String getEmergencyContactRelationship() { return this.emergencyContactRelationship; }
    /**
     * Returns the emergency contact number.
     * @return the emergency contact number
     */
    /** @return the emergency contact number */
    public String getEmergencyContactNumber() { return this.emergencyContactNumber; }
    /**
     * Checks whether the employee is currently active.
     * @return {@code true} if the employee is currently active
     */
    /** @return {@code true} if the employee is currently active */
    public boolean getIsActive() { return this.isActive; }
    /**
     * Returns the last active date, or {@code null} if currently active.
     * @return the last active date, or {@code null} if currently active
     */
    /** @return the last active date, or {@code null} if currently active */
    public LocalDate getLastActiveDate() { return this.lastActiveDate; }
    /**
     * Returns additional notes associated with the employee.
     * @return additional notes associated with the employee
     */
    /** @return additional notes associated with the employee */
    public String getNotes() { return this.notes; }

    /*********
     * Setters
     *********/

    /**
     * Sets the database primary key ID.
     * @param id the database primary key ID
     */
    /** @param id the database primary key ID */
    public void setId(int id) { this.id = id; }
    /**
     * Sets the unique employee number.
     * @param employeeNumber the unique employee number
     */
    /** @param employeeNumber the unique employee number */
    public void setEmployeeNumber(String employeeNumber) { this.employeeNumber = employeeNumber; }
    /**
     * Sets the {@link Position} object to assign.
     * @param position the {@link Position} object to assign
     */
    /** @param position the {@link Position} object to assign */
    public void setPosition(Position position) { this.position = position; }

    /**
     * Convenience setter that resolves a position title string into a concrete
     * {@link Position} object.
     *
     * @param positionTitle position title
     */
    public void setPosition(String positionTitle) {
        this.position = PositionFactory.createPosition(positionTitle, getDepartmentName());
    }

    /**
     * Sets the {@link Department} object to assign.
     * @param department the {@link Department} object to assign
     */
    /** @param department the {@link Department} object to assign */
    public void setDepartment(Department department) { this.department = department; }

    /**
     * Convenience setter that resolves a department name string into a concrete
     * {@link Department} object.
     *
     * @param departmentName department name
     */
    public void setDepartment(String departmentName) {
        this.department = DepartmentFactory.createDepartment(departmentName);
    }

    /**
     * Sets the hire date.
     * @param hireDate the hire date to set
     */
    /** @param hireDate the hire date to set */
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }
    /**
     * Sets the employment status.
     * @param employmentStatus the employment status to set
     */
    /** @param employmentStatus the employment status to set */
    public void setEmploymentStatus(String employmentStatus) { this.employmentStatus = employmentStatus; }
    /**
     * Sets the SSS number.
     * @param sssNumber the SSS number to set
     */
    /** @param sssNumber the SSS number to set */
    public void setSssNumber(String sssNumber) { this.sssNumber = sssNumber; }
    /**
     * Sets the TIN number.
     * @param tinNumber the TIN number to set
     */
    /** @param tinNumber the TIN number to set */
    public void setTinNumber(String tinNumber) { this.tinNumber = tinNumber; }
    /**
     * Sets the PhilHealth number.
     * @param philHealthNumber the PhilHealth number to set
     */
    /** @param philHealthNumber the PhilHealth number to set */
    public void setPhilHealthNumber(String philHealthNumber) { this.philHealthNumber = philHealthNumber; }
    /**
     * Sets the Pag-IBIG number.
     * @param pagibigNumber the Pag-IBIG number to set
     */
    /** @param pagibigNumber the Pag-IBIG number to set */
    public void setPagibigNumber(String pagibigNumber) { this.pagibigNumber = pagibigNumber; }
    /**
     * Sets the government ID number.
     * @param governmentIdNumber the government ID number to set
     */
    /** @param governmentIdNumber the government ID number to set */
    public void setGovernmentIdNumber(String governmentIdNumber) { this.governmentIdNumber = governmentIdNumber; }
    /**
     * Sets the emergency contact name.
     * @param emergencyContactName the emergency contact name to set
     */
    /** @param emergencyContactName the emergency contact name to set */
    public void setEmergencyContactName(String emergencyContactName) { this.emergencyContactName = emergencyContactName; }
    /**
     * Sets the emergency contact relationship.
     * @param emergencyContactRelationship the emergency contact relationship to set
     */
    /** @param emergencyContactRelationship the emergency contact relationship to set */
    public void setEmergencyContactRelationship(String emergencyContactRelationship) { this.emergencyContactRelationship = emergencyContactRelationship; }
    /**
     * Sets the emergency contact number.
     * @param emergencyContactNumber the emergency contact number to set
     */
    /** @param emergencyContactNumber the emergency contact number to set */
    public void setEmergencyContactNumber(String emergencyContactNumber) { this.emergencyContactNumber = emergencyContactNumber; }
    /**
     * Updates the flag value.
     * @param isActive {@code true} if active, {@code false} otherwise
     */
    /** @param isActive {@code true} if active, {@code false} otherwise */
    public void setIsActive(boolean isActive) { this.isActive = isActive; }
    /**
     * Sets the last active date.
     * @param lastActiveDate the last active date to set
     */
    /** @param lastActiveDate the last active date to set */
    public void setLastActiveDate(LocalDate lastActiveDate) { this.lastActiveDate = lastActiveDate; }
    /**
     * Sets additional employee notes.
     * @param notes additional employee notes to set
     */
    /** @param notes additional employee notes to set */
    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public String getSummary() {
        return String.format("[%s] %s | %s (%s) | PHP %,.2f/mo | 13th Mo: PHP %,.2f",
                employeeNumber,
                getFullName(),
                getPositionTitle(),
                getDepartmentName(),
                calculateMonthlyCompensation(),
                calculateThirteenthMonthPay());
    }

    /**
     * Displays the complete personal, contact, employment, department/position
     * object details, compensation (including 13th-month pay), government IDs,
     * and emergency contact information of the employee.
     */
    @Override
    public void displayInformation() {
        System.out.println("\n==========================================");
        System.out.println("          PERSONNEL INFORMATION");
        System.out.println("==========================================");

        // Personal Information
        System.out.println("\nPERSONAL INFORMATION");
        System.out.println("------------------------------------------");
        System.out.println("Full Name: " + getFullName());
        System.out.println("First Name: " + firstName);
        System.out.println("Middle Name: " + middleName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Prefix: " + prefix);
        System.out.println("Suffix: " + suffix);
        System.out.println("Sex: " + sex);
        System.out.println("Birth Date: " + birthDate + " (Age: " + calculateAge() + ")");
        System.out.println("Civil Status: " + civilStatus);

        // Contact Information
        System.out.println("\nCONTACT INFORMATION");
        System.out.println("------------------------------------------");
        System.out.println("Email: " + email);
        System.out.println("Primary Contact: " + primaryContactNumber);
        System.out.println("Secondary Contact: " + secondaryContactNumber);
        System.out.println("Address 1: " + address1);
        System.out.println("Address 2: " + address2);
        System.out.println("City/Municipality: " + cityMunicipality);

        // Employment Information
        System.out.println("\nEMPLOYMENT INFORMATION");
        System.out.println("------------------------------------------");
        System.out.println("Employee Number: " + employeeNumber);
        System.out.println("Position: " + (position != null
                ? position.getTitle() + " [" + position.getPositionCode() + ", SG-" + position.getSalaryGrade() + "]"
                : "Unassigned"));
        System.out.println("Department: " + (department != null
                ? department.getName() + " [" + department.getDepartmentCode() + " - " + department.getDepartmentCategory() + "]"
                : "Unassigned"));
        System.out.println("Hire Date: " + hireDate + " (" + getYearsOfService() + " yrs of service)");
        System.out.println("Employment Status: " + employmentStatus);

        // Compensation Breakdown
        if (position != null) {
            int monthsWorked = getMonthsWorkedInCurrentYear();
            System.out.println("\nCOMPENSATION & 13TH-MONTH PAY");
            System.out.println("------------------------------------------");
            System.out.printf("Base Salary:         PHP %,.2f / month%n", position.getBaseSalary());
            System.out.printf("Total Allowances:    PHP %,.2f / month%n", position.calculateTotalAllowances());
            System.out.printf("Monthly Total:       PHP %,.2f / month%n", calculateMonthlyCompensation());
            System.out.printf("13th-Month Pay:      PHP %,.2f (%d/12 months)%n",
                    calculateThirteenthMonthPay(), monthsWorked);
            System.out.printf("Annual Role Bonus:   PHP %,.2f%n", position.calculateAnnualBonus());
            System.out.printf("Annual Total Comp.:  PHP %,.2f%n", calculateAnnualCompensation());
        }

        // Government Identification
        System.out.println("\nGOVERNMENT IDENTIFICATION");
        System.out.println("------------------------------------------");
        System.out.println("SSS Number: " + sssNumber);
        System.out.println("TIN Number: " + tinNumber);
        System.out.println("PhilHealth Number: " + philHealthNumber);
        System.out.println("Pag-IBIG Number: " + pagibigNumber);
        System.out.println("Government ID: " + governmentIdNumber);

        // Emergency Contact
        System.out.println("\nEMERGENCY CONTACT");
        System.out.println("------------------------------------------");
        System.out.println("Contact Name: " + emergencyContactName);
        System.out.println("Relationship: " + emergencyContactRelationship);
        System.out.println("Contact Number: " + emergencyContactNumber);

        // Employee Status
        System.out.println("\nEMPLOYEE STATUS");
        System.out.println("------------------------------------------");
        System.out.println("Active: " + (isActive ? "Yes" : "No"));
        System.out.println("Last Active Date: " + lastActiveDate);

        // Additional Notes
        System.out.println("\nADDITIONAL INFORMATION");
        System.out.println("------------------------------------------");
        System.out.println("Notes: " + notes);

        System.out.println("\n==========================================");
    }
}
