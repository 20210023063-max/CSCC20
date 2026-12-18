package models.positions;

import models.Position;

/**
 * Concrete Position subclass representing an IT Officer in Information Technology.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class ITOfficerPosition extends Position {

    private int onCallHoursPerMonth;
    private double onCallHourlyRate;
    private String[] technicalCertifications;

    /** Creates an ITOfficerPosition with default role parameters. */
    public ITOfficerPosition() {
        super(
                "POS-IT-01",
                "IT Officer",
                "Administers enterprise servers, networks, security controls, and HRIS databases.",
                "Information Technology",
                "Mid",
                14,
                55_000.00,
                45_000.00,
                75_000.00,
                5_000.00,
                "B.S. in Information Technology or Computer Science",
                5,
                false,
                true);
        this.onCallHoursPerMonth = 16;
        this.onCallHourlyRate = 250.00;
        this.technicalCertifications = new String[] {
                "CompTIA Security+",
                "Linux Systems Administration",
                "SQL Database Administration"
        };
    }

    /**
     * Calculates monthly on-call standby pay.
     *
     * @return monthly on-call pay in PHP
     */
    public double calculateOnCallPay() {
        return onCallHoursPerMonth * onCallHourlyRate;
    }

    /**
     * Calculates overtime pay at 1.25x hourly basic rate (Philippine Labor Code
     * ordinary workday overtime rate).
     *
     * @param overtimeHours number of overtime hours worked
     * @return overtime pay in PHP
     */
    public double calculateOvertimePay(double overtimeHours) {
        if (overtimeHours <= 0.0) {
            return 0.0;
        }
        return calculateHourlyRate(22) * 1.25 * overtimeHours;
    }

    /**
     * Returns the monthly on-call standby hours.
     * @return the monthly on-call standby hours
     */
    public int getOnCallHoursPerMonth() { return onCallHoursPerMonth; }
    /**
     * Returns the hourly on-call standby rate in PHP.
     * @return the hourly on-call standby rate in PHP
     */
    public double getOnCallHourlyRate() { return onCallHourlyRate; }

    /**
     * Returns a copy of the technical certifications associated with this role.
     *
     * @return array of technical certification names
     */
    public String[] getTechnicalCertifications() {
        String[] copy = new String[technicalCertifications.length];
        for (int i = 0; i < technicalCertifications.length; i++) {
            copy[i] = technicalCertifications[i];
        }
        return copy;
    }

    /**
     * Sets the monthly on-call hours (must be non-negative).
     * @param hours the monthly on-call hours (must be non-negative)
     */
    public void setOnCallHoursPerMonth(int hours) {
        if (hours >= 0) {
            this.onCallHoursPerMonth = hours;
        }
    }
    /**
     * Sets the hourly on-call rate in PHP (must be non-negative).
     * @param rate the hourly on-call rate in PHP (must be non-negative)
     */
    public void setOnCallHourlyRate(double rate) {
        if (rate >= 0.0) {
            this.onCallHourlyRate = rate;
        }
    }

    @Override
    public double calculateRoleAllowance() {
        return calculateOnCallPay();
    }

    @Override
    public double calculateAnnualBonus() {
        return baseSalary * 0.75;
    }

    @Override
    public String[] getRoleResponsibilities() {
        return new String[] {
                "Monitor servers, databases, and network infrastructure uptime",
                "Respond to cybersecurity incidents and user support escalations",
                "Maintain backups, system patches, and HRIS application stability"
        };
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("On-Call Standby:     " + onCallHoursPerMonth + " hrs/month");
        System.out.printf("On-Call Pay:         PHP %,.2f / month%n", calculateOnCallPay());
        System.out.printf("OT Rate (1.25x):     PHP %,.2f / hour%n", calculateHourlyRate(22) * 1.25);
        System.out.println("Tech Certifications:");
        for (int i = 0; i < technicalCertifications.length; i++) {
            System.out.println("  * " + technicalCertifications[i]);
        }
    }
}
