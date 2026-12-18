package models.departments;

import models.Department;
import java.time.LocalDate;

/**
 * Concrete Department subclass representing the Mechanical Engineering Department.
 *
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public class MechanicalEngineeringDepartment extends Department {

    private int workshopCount;
    private String safetyCertificationCode;
    private double equipmentMaintenanceBudget;
    private String[] inspectionQueue;
    private int inspectionCount;

    /** Creates a MechanicalEngineeringDepartment with default organizational settings. */
    public MechanicalEngineeringDepartment() {
        super(
                "MECH",
                "Mechanical Engineering",
                "Designs aerospace hardware, mechanical prototypes, and precision laboratory instrumentation.",
                "Engineering Annex, Bay B",
                4_500_000.00,
                8,
                LocalDate.of(2003, 5, 1),
                true);
        this.workshopCount = 3;
        this.safetyCertificationCode = "ISO-45001-MECH-2026";
        this.equipmentMaintenanceBudget = 410_000.00;
        this.inspectionQueue = new String[8];
        this.inspectionQueue[0] = "CNC 5-Axis Mill #1";
        this.inspectionQueue[1] = "Zero-G Payload Test Rig";
        this.inspectionCount = 2;
    }

    /**
     * Schedules a workshop machine or prototype rig for safety inspection.
     *
     * @param equipmentName name of the equipment to inspect
     * @return {@code true} if queued, {@code false} if blank or already queued
     */
    public boolean scheduleEquipmentInspection(String equipmentName) {
        if (equipmentName == null || equipmentName.isBlank()) {
            return false;
        }
        String trimmed = equipmentName.trim();
        for (int i = 0; i < inspectionCount; i++) {
            if (inspectionQueue[i].equalsIgnoreCase(trimmed)) {
                return false;
            }
        }
        if (inspectionCount == inspectionQueue.length) {
            String[] expanded = new String[inspectionQueue.length * 2];
            for (int i = 0; i < inspectionCount; i++) {
                expanded[i] = inspectionQueue[i];
            }
            inspectionQueue = expanded;
        }
        inspectionQueue[inspectionCount] = trimmed;
        inspectionCount++;
        return true;
    }

    /**
     * Checks whether the department holds a valid safety certification code.
     *
     * @return {@code true} if certified
     */
    public boolean isSafetyCertified() {
        return safetyCertificationCode != null && !safetyCertificationCode.isBlank();
    }

    /**
     * Returns a copy of the pending equipment inspection queue.
     *
     * @return array of equipment names
     */
    public String[] getInspectionQueue() {
        String[] copy = new String[inspectionCount];
        for (int i = 0; i < inspectionCount; i++) {
            copy[i] = inspectionQueue[i];
        }
        return copy;
    }

    /**
     * Returns the number of active mechanical workshops.
     * @return the number of active mechanical workshops
     */
    /** @return the number of active mechanical workshops */
    public int getWorkshopCount() { return workshopCount; }
    /**
     * Returns the safety certification code.
     * @return the safety certification code
     */
    /** @return the safety certification code */
    public String getSafetyCertificationCode() { return safetyCertificationCode; }
    /**
     * Returns the annual equipment maintenance budget in PHP.
     * @return the annual equipment maintenance budget in PHP
     */
    /** @return the annual equipment maintenance budget in PHP */
    public double getEquipmentMaintenanceBudget() { return equipmentMaintenanceBudget; }

    /**
     * Sets the number of workshops (must be non-negative).
     * @param workshopCount the number of workshops (must be non-negative)
     */
    /** @param workshopCount the number of workshops (must be non-negative) */
    public void setWorkshopCount(int workshopCount) {
        if (workshopCount >= 0) {
            this.workshopCount = workshopCount;
        }
    }
    /**
     * Sets the safety certification code.
     * @param safetyCertificationCode the safety certification code to set
     */
    /** @param safetyCertificationCode the safety certification code to set */
    public void setSafetyCertificationCode(String safetyCertificationCode) {
        this.safetyCertificationCode = safetyCertificationCode;
    }
    /**
     * Sets the equipment maintenance budget in PHP.
     * @param equipmentMaintenanceBudget the equipment maintenance budget in PHP
     */
    /** @param equipmentMaintenanceBudget the equipment maintenance budget in PHP */
    public void setEquipmentMaintenanceBudget(double equipmentMaintenanceBudget) {
        if (equipmentMaintenanceBudget >= 0.0) {
            this.equipmentMaintenanceBudget = equipmentMaintenanceBudget;
        }
    }

    @Override
    public String getDepartmentCategory() {
        return "Engineering & Technology";
    }

    @Override
    public double calculateOperationalOverhead() {
        return equipmentMaintenanceBudget + (workshopCount * 65_000.00);
    }

    @Override
    public void displaySpecificDetails() {
        System.out.println("Active Workshops:    " + workshopCount);
        System.out.println("Safety Cert. Code:   " + (isSafetyCertified() ? safetyCertificationCode : "Uncertified"));
        System.out.printf("Maint. Budget:       PHP %,.2f / year%n", equipmentMaintenanceBudget);
        System.out.println("Inspection Queue (" + inspectionCount + "):");
        for (int i = 0; i < inspectionCount; i++) {
            System.out.println("  * " + inspectionQueue[i]);
        }
    }
}
