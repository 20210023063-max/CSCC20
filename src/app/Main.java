package app;

import models.Department;
import models.Displayable;
import models.Personnel;
import models.Position;
import models.departments.AstronomyDepartment;
import models.departments.BiologyDepartment;
import models.departments.ExecutiveManagementDepartment;
import models.departments.InformationTechnologyDepartment;
import models.departments.LibraryDepartment;
import models.departments.MechanicalEngineeringDepartment;
import models.departments.MicrobiologyDepartment;
import models.departments.PhysicsDepartment;
import models.departments.SalesDepartment;
import models.positions.AerospaceEngineerPosition;
import models.positions.AstrophysicistPosition;
import models.positions.ChiefMagicianPosition;
import models.positions.ChiefOperationsOfficerPosition;
import models.positions.ExperimentalPhysicistPosition;
import models.positions.HeadLibrarianPosition;
import models.positions.ITOfficerPosition;
import models.positions.NeurobiologistPosition;
import models.positions.PharmaceuticalSalesRepresentativePosition;
import models.positions.ResearchMicrobiologistPosition;
import models.positions.SeniorTheoreticalPhysicistPosition;
import services.HRISService;

import java.sql.SQLException;
import java.util.Scanner;

/**
 * Interactive console entry point for the Human Resource Information System (HRIS).
 *
 * <p>
 * Loads all personnel records from {@code database/hris.db} (strictly read-only)
 * into concrete {@link Department} and {@link Position} subclass objects, and
 * provides an interactive menu plus a full OOP polymorphism &amp; inheritance
 * showcase.
 * </p>
 *
 * @author CSCC 20 class of 2026-2027
 * @version 2.0
 */
public class Main {

    private static final HRISService service = new HRISService();

    /** Private constructor preventing instantiation of the entry-point class. */
    private Main() {
    }

    /**
     * Application entry point. Pass {@code --showcase} to run the automated OOP
     * showcase directly and exit, or run with no arguments for the interactive menu.
     *
     * @param args optional command-line arguments ({@code --showcase})
     */
    public static void main(String[] args) {
        try {
            service.loadFromDatabase();
        } catch (SQLException e) {
            System.err.println("Failed to load records from database/hris.db: " + e.getMessage());
            return;
        }

        if (args != null && args.length > 0 && "--showcase".equalsIgnoreCase(args[0])) {
            runFullOOPShowcase();
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMainMenu();
                int choice = readInt(scanner, "Select an option (0-6): ");
                switch (choice) {
                    case 1:
                        handlePersonnelMenu(scanner);
                        break;
                    case 2:
                        handleDepartmentsMenu(scanner);
                        break;
                    case 3:
                        handlePositionsMenu(scanner);
                        break;
                    case 4:
                        service.displayOrganizationPayrollReport();
                        break;
                    case 5:
                        handleSimulationMenu(scanner);
                        break;
                    case 6:
                        runFullOOPShowcase();
                        break;
                    case 0:
                        System.out.println("\nExiting HRIS. Note: database/hris.db was never modified.");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please choose between 0 and 6.");
                }
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n====================================================");
        System.out.println("     HRIS - Department & Position Management");
        System.out.println("====================================================");
        System.out.printf("Loaded (Read-Only): %d Personnel | %d Departments | %d Positions%n",
                service.getAllPersonnel().length,
                service.getAllDepartments().length,
                service.getAllPositions().length);
        System.out.println("----------------------------------------------------");
        System.out.println("1. View All Personnel (List / Search / Filter)");
        System.out.println("2. View All Departments (Roster, Budget & Dept Actions)");
        System.out.println("3. View All Positions (Pay, 13th-Month & Role Actions)");
        System.out.println("4. Organization Payroll & 13th-Month Pay Report");
        System.out.println("5. In-Memory HR Simulation (Raise / Transfer / Head)");
        System.out.println("6. Run Full OOP Polymorphism & Inheritance Showcase");
        System.out.println("0. Exit");
        System.out.println("====================================================");
    }

    /**********************************
     * 1. Personnel Menu
     **********************************/

    private static void handlePersonnelMenu(Scanner scanner) {
        Personnel[] all = service.getAllPersonnel();
        System.out.println("\n--- ALL PERSONNEL (" + all.length + ") ---");
        for (int i = 0; i < all.length; i++) {
            System.out.printf("%2d. %s%n", i + 1, all[i].getSummary());
        }

        System.out.println("\nSub-options:");
        System.out.println("  1. Inspect an employee by Employee Number");
        System.out.println("  2. Filter personnel by Department name");
        System.out.println("  3. Filter personnel by Position title");
        System.out.println("  0. Back to main menu");

        int sub = readInt(scanner, "Choose sub-option: ");
        if (sub == 1) {
            System.out.print("Enter Employee Number (e.g., EMP-2026-073): ");
            String empNo = scanner.nextLine().trim();
            Personnel found = service.findPersonnelByEmployeeNumber(empNo);
            if (found != null) {
                found.displayInformation();
            } else {
                System.out.println("No personnel found with employee number: " + empNo);
            }
        } else if (sub == 2) {
            System.out.print("Enter Department name (e.g., Physics): ");
            String deptName = scanner.nextLine().trim();
            Personnel[] matches = service.getPersonnelByDepartment(deptName);
            printFilteredPersonnel("Department: " + deptName, matches);
        } else if (sub == 3) {
            System.out.print("Enter Position title (e.g., IT Officer): ");
            String posTitle = scanner.nextLine().trim();
            Personnel[] matches = service.getPersonnelByPosition(posTitle);
            printFilteredPersonnel("Position: " + posTitle, matches);
        }
    }

    private static void printFilteredPersonnel(String label, Personnel[] matches) {
        System.out.println("\nResults for " + label + " (" + matches.length + "):");
        if (matches.length == 0) {
            System.out.println("  (No matching records)");
            return;
        }
        for (int i = 0; i < matches.length; i++) {
            System.out.printf("  %d. %s%n", i + 1, matches[i].getSummary());
        }
    }

    /**********************************
     * 2. Departments Menu
     **********************************/

    private static void handleDepartmentsMenu(Scanner scanner) {
        Department[] departments = service.getAllDepartments();
        System.out.println("\n--- ALL DEPARTMENTS (" + departments.length + ") ---");
        for (int i = 0; i < departments.length; i++) {
            System.out.printf("%2d. %s%n", i + 1, departments[i].getSummary());
        }

        int choice = readInt(scanner, "\nEnter department number to inspect (0 to go back): ");
        if (choice < 1 || choice > departments.length) {
            return;
        }

        Department selected = departments[choice - 1];
        selected.displayInformation();

        System.out.print("\nRun a department-specific subclass action for " + selected.getName() + "? (y/n): ");
        String confirm = scanner.nextLine().trim();
        if ("y".equalsIgnoreCase(confirm) || "yes".equalsIgnoreCase(confirm)) {
            runDepartmentSpecificAction(scanner, selected);
        }
    }

    private static void runDepartmentSpecificAction(Scanner scanner, Department dept) {
        if (dept instanceof AstronomyDepartment astro) {
            System.out.print("Enter celestial target to schedule (e.g., Orion Nebula): ");
            String target = scanner.nextLine();
            boolean added = astro.scheduleObservationSession(target);
            System.out.println(added
                    ? "Scheduled '" + target.trim() + "'. Total queued targets: " + astro.getScheduledTargets().length
                    : "Could not schedule target (blank or duplicate).");
        } else if (dept instanceof BiologyDepartment bio) {
            System.out.println("Biosafety Compliance Check: "
                    + (bio.verifyBiosafetyCompliance() ? "COMPLIANT (BSL-" + bio.getBiosafetyLevel() + ")" : "NON-COMPLIANT"));
            System.out.printf("Annual Lab Maintenance Cost: PHP %,.2f%n", bio.calculateLabMaintenanceCost());
        } else if (dept instanceof ExecutiveManagementDepartment exec) {
            double amount = readDouble(scanner, "Enter proposed expenditure amount (PHP) to test board limit: ");
            System.out.println(exec.canApproveExpenditure(amount)
                    ? "APPROVED within Executive Management board limit."
                    : "EXCEEDS direct approval cap; full Board review required.");
        } else if (dept instanceof InformationTechnologyDepartment it) {
            System.out.printf("SLA Uptime Target: %.2f%% -> Max allowed downtime: %.1f mins/year%n",
                    it.getUptimeTargetPercent(), it.calculateAllowedDowntimeMinutesPerYear());
            System.out.printf("Estimated Infrastructure Cost: PHP %,.2f/year%n", it.estimateInfrastructureCost());
        } else if (dept instanceof LibraryDepartment lib) {
            int added = readInt(scanner, "Enter number of new catalog volumes to add (in memory): ");
            int total = lib.addCatalogVolumes(added);
            System.out.printf("Updated Catalog Volumes: %,d (%.0f volumes per active staff)%n",
                    total, lib.calculateVolumesPerStaff());
        } else if (dept instanceof MechanicalEngineeringDepartment mech) {
            System.out.print("Enter equipment name to queue for inspection (e.g., Wind Tunnel #2): ");
            String eq = scanner.nextLine();
            boolean queued = mech.scheduleEquipmentInspection(eq);
            System.out.println(queued
                    ? "Queued '" + eq.trim() + "'. Pending inspections: " + mech.getInspectionQueue().length
                    : "Could not queue equipment (blank or duplicate).");
        } else if (dept instanceof MicrobiologyDepartment micro) {
            System.out.println("Containment Risk Assessment: " + micro.assessContainmentRisk());
            System.out.println("Requires Special Clearance: " + (micro.requiresSpecialClearance() ? "Yes" : "No"));
        } else if (dept instanceof PhysicsDepartment phys) {
            double amount = readDouble(scanner, "Enter grant amount (PHP) to allocate from lab grant: ");
            boolean ok = phys.allocateResearchGrant(amount);
            System.out.printf(ok
                    ? "Grant allocated! Remaining Lab Equipment Grant: PHP %,.2f%n"
                    : "Allocation denied (invalid amount or exceeds remaining grant of PHP %,.2f).%n",
                    phys.getLabEquipmentGrant());
        } else if (dept instanceof SalesDepartment sales) {
            double amount = readDouble(scanner, "Enter new closed sales revenue (PHP) to record: ");
            double total = sales.recordSales(amount);
            System.out.printf("Updated Quarter Sales: PHP %,.2f (%.1f%% of quota)%n",
                    total, sales.calculateQuotaAchievementPercent());
        } else {
            System.out.println("No specialized action defined for " + dept.getName() + ".");
        }
    }

    /**********************************
     * 3. Positions Menu
     **********************************/

    private static void handlePositionsMenu(Scanner scanner) {
        Position[] positions = service.getAllPositions();
        System.out.println("\n--- ALL POSITIONS (" + positions.length + ") ---");
        for (int i = 0; i < positions.length; i++) {
            System.out.printf("%2d. %s%n", i + 1, positions[i].getSummary());
        }

        int choice = readInt(scanner, "\nEnter position number to inspect (0 to go back): ");
        if (choice < 1 || choice > positions.length) {
            return;
        }

        Position selected = positions[choice - 1];
        selected.displayInformation();

        System.out.print("\nRun a position-specific subclass calculator for " + selected.getTitle() + "? (y/n): ");
        String confirm = scanner.nextLine().trim();
        if ("y".equalsIgnoreCase(confirm) || "yes".equalsIgnoreCase(confirm)) {
            runPositionSpecificAction(scanner, selected);
        }
    }

    private static void runPositionSpecificAction(Scanner scanner, Position pos) {
        if (pos instanceof ITOfficerPosition itPos) {
            double otHours = readDouble(scanner, "Enter overtime hours worked this month: ");
            System.out.printf("Monthly On-Call Pay: PHP %,.2f | Overtime Pay (%.1f hrs @ 1.25x): PHP %,.2f%n",
                    itPos.calculateOnCallPay(), otHours, itPos.calculateOvertimePay(otHours));
        } else if (pos instanceof PharmaceuticalSalesRepresentativePosition salesPos) {
            double monthlySales = readDouble(scanner, "Enter monthly sales closed (PHP): ");
            System.out.printf("Meets Monthly Quota (PHP %,.2f)? %s | Commission Earned: PHP %,.2f%n",
                    salesPos.getMonthlySalesQuota(),
                    salesPos.meetsQuota(monthlySales) ? "YES" : "NO",
                    salesPos.calculateSalesCommission(monthlySales));
        } else if (pos instanceof AstrophysicistPosition astroPos) {
            int total = astroPos.logDiscovery();
            System.out.printf("Logged new celestial discovery! Total discoveries: %d | Updated Annual Bonus: PHP %,.2f%n",
                    total, astroPos.calculateAnnualBonus());
        } else if (pos instanceof NeurobiologistPosition neuroPos) {
            System.out.print("Enter certification keyword to check (e.g., BSL-2): ");
            String kw = scanner.nextLine();
            System.out.println("Has Certification '" + kw + "': " + (neuroPos.hasCertification(kw) ? "Yes" : "No"));
            System.out.printf("Lab Hazard Allowance: PHP %,.2f/month%n", neuroPos.calculateHazardAllowance());
        } else if (pos instanceof ChiefMagicianPosition magPos) {
            int level = readInt(scanner, "Enter operation clearance level to authorize (1-5): ");
            System.out.println("Operation Authorization: "
                    + (magPos.authorizeSpecialOperation(level) ? "AUTHORIZED" : "DENIED"));
        } else if (pos instanceof ChiefOperationsOfficerPosition cooPos) {
            Department[] depts = service.getAllDepartments();
            System.out.println("COO Budget Sign-Off Review Across Departments:");
            for (int i = 0; i < depts.length; i++) {
                System.out.printf("  - %-24s : %s%n",
                        depts[i].getName(),
                        cooPos.approveDepartmentBudget(depts[i]) ? "APPROVED" : "FLAGGED (Over Budget)");
            }
        } else if (pos instanceof HeadLibrarianPosition libPos) {
            double cost = readDouble(scanner, "Enter acquisition request cost (PHP): ");
            System.out.println("Head Librarian Direct Approval: "
                    + (libPos.canApproveAcquisition(cost) ? "APPROVED" : "REQUIRES EXECUTIVE SIGN-OFF"));
        } else if (pos instanceof AerospaceEngineerPosition aeroPos) {
            System.out.println("Flight-Test Qualified: " + (aeroPos.isFlightQualified() ? "Yes" : "No"));
            System.out.printf("Annual Technical Bonus: PHP %,.2f%n", aeroPos.calculateTechnicalBonus());
        } else if (pos instanceof ResearchMicrobiologistPosition microPos) {
            System.out.println("High-Containment (BSL-3+) Qualified: "
                    + (microPos.isHighContainmentQualified() ? "Yes" : "No"));
            System.out.printf("Monthly Biohazard Pay: PHP %,.2f%n", microPos.calculateBiohazardPay());
        } else if (pos instanceof ExperimentalPhysicistPosition expPos) {
            System.out.printf("Lab Safety Pay: PHP %,.2f/mo | Experiment Grant Bonus: PHP %,.2f/yr%n",
                    expPos.calculateLabSafetyPay(), expPos.calculateExperimentGrantBonus());
        } else if (pos instanceof SeniorTheoreticalPhysicistPosition theoPos) {
            int count = theoPos.recordPublication();
            System.out.printf("Recorded new publication! Total papers: %d | Academic Honorarium: PHP %,.2f/mo%n",
                    count, theoPos.calculateAcademicHonorarium());
        } else {
            System.out.printf("13th-Month Pay: PHP %,.2f%n", pos.calculateThirteenthMonthPay());
        }
    }

    /**********************************
     * 5. In-Memory HR Simulation Menu
     **********************************/

    private static void handleSimulationMenu(Scanner scanner) {
        System.out.println("\n--- IN-MEMORY HR SIMULATION (Does NOT modify hris.db) ---");
        System.out.println("1. Simulate Salary Raise for an Employee");
        System.out.println("2. Calculate Prorated 13th-Month Pay (Custom Months Worked)");
        System.out.println("3. Transfer Employee to Another Department");
        System.out.println("4. Assign Department Head");
        System.out.println("5. Reload Original Data from hris.db");
        System.out.println("0. Back to main menu");

        int choice = readInt(scanner, "Choose simulation option: ");
        switch (choice) {
            case 1:
                simulateSalaryRaise(scanner);
                break;
            case 2:
                simulateProratedThirteenthMonth(scanner);
                break;
            case 3:
                simulateTransfer(scanner);
                break;
            case 4:
                simulateAssignHead(scanner);
                break;
            case 5:
                try {
                    service.loadFromDatabase();
                    System.out.println("Reloaded original records cleanly from database/hris.db.");
                } catch (SQLException e) {
                    System.err.println("Reload failed: " + e.getMessage());
                }
                break;
            default:
                break;
        }
    }

    private static void simulateSalaryRaise(Scanner scanner) {
        System.out.print("Enter Employee Number (e.g., EMP-2026-001): ");
        String empNo = scanner.nextLine().trim();
        Personnel emp = service.findPersonnelByEmployeeNumber(empNo);
        if (emp == null || emp.getPosition() == null) {
            System.out.println("Employee not found.");
            return;
        }
        double percent = readDouble(scanner, "Enter percentage increase (e.g., 10 for 10%): ");
        double oldBase = emp.getPosition().getBaseSalary();
        double old13th = emp.calculateThirteenthMonthPay();
        double newBase = emp.getPosition().applySalaryIncrease(percent);
        double new13th = emp.calculateThirteenthMonthPay();

        System.out.println("\nSalary Raise Simulation for " + emp.getFullName() + " (" + emp.getPositionTitle() + "):");
        System.out.printf("  Base Salary:    PHP %,.2f -> PHP %,.2f (Max cap: PHP %,.2f)%n",
                oldBase, newBase, emp.getPosition().getMaxSalary());
        System.out.printf("  13th-Month Pay: PHP %,.2f -> PHP %,.2f%n", old13th, new13th);
        if (emp.getDepartment() != null) {
            System.out.printf("  Dept (%s) Remaining Budget: PHP %,.2f%n",
                    emp.getDepartment().getName(), emp.getDepartment().calculateRemainingBudget());
        }
    }

    private static void simulateProratedThirteenthMonth(Scanner scanner) {
        System.out.print("Enter Employee Number (e.g., EMP-2026-002): ");
        String empNo = scanner.nextLine().trim();
        Personnel emp = service.findPersonnelByEmployeeNumber(empNo);
        if (emp == null || emp.getPosition() == null) {
            System.out.println("Employee not found.");
            return;
        }
        int months = readInt(scanner, "Enter months worked in calendar year (0-12): ");
        double prorated = emp.calculateProratedThirteenthMonthPay(months);
        System.out.printf("Prorated 13th-Month Pay for %s (%s, Base PHP %,.2f) at %d/12 months: PHP %,.2f%n",
                emp.getFullName(), emp.getPositionTitle(), emp.getPosition().getBaseSalary(),
                Math.max(0, Math.min(12, months)), prorated);
    }

    private static void simulateTransfer(Scanner scanner) {
        System.out.print("Enter Employee Number to transfer: ");
        String empNo = scanner.nextLine().trim();
        Personnel emp = service.findPersonnelByEmployeeNumber(empNo);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }
        System.out.print("Enter target Department code or name (e.g., PHYS or Physics): ");
        String targetQuery = scanner.nextLine().trim();
        Department target = service.findDepartmentByCodeOrName(targetQuery);
        if (target == null) {
            System.out.println("Target department not found.");
            return;
        }
        String oldDept = emp.getDepartmentName();
        boolean transferred = service.transferPersonnelInMemory(empNo, target);
        if (transferred) {
            System.out.printf("Transferred %s from %s -> %s (in memory).%n",
                    emp.getFullName(), oldDept, target.getName());
            System.out.printf("New headcount in %s: %d/%d%n",
                    target.getName(), target.getActiveHeadcount(), target.getMaxHeadcount());
        } else {
            System.out.println("Transfer failed (same department or no vacancy available).");
        }
    }

    private static void simulateAssignHead(Scanner scanner) {
        System.out.print("Enter Department code or name (e.g., IT): ");
        String deptQuery = scanner.nextLine().trim();
        Department dept = service.findDepartmentByCodeOrName(deptQuery);
        if (dept == null) {
            System.out.println("Department not found.");
            return;
        }
        System.out.print("Enter Employee Number of an active member in " + dept.getName() + ": ");
        String empNo = scanner.nextLine().trim();
        Personnel emp = service.findPersonnelByEmployeeNumber(empNo);
        boolean assigned = dept.assignDepartmentHead(emp);
        if (assigned) {
            System.out.println("Assigned " + emp.getFullName() + " as head of " + dept.getName() + " (in memory).");
        } else {
            System.out.println("Assignment failed: employee must be an active member of " + dept.getName() + ".");
        }
    }

    /**********************************
     * 6. Automated Full OOP Showcase
     **********************************/

    /**
     * Runs a comprehensive, read-only demonstration of Encapsulation,
     * Abstraction, Inheritance, and Polymorphism across all 9 departments,
     * 11 positions, and 12 personnel loaded from {@code hris.db}.
     */
    public static void runFullOOPShowcase() {
        System.out.println("\n##########################################################################################");
        System.out.println("             HRIS FULL OOP POLYMORPHISM & INHERITANCE SHOWCASE (READ-ONLY)");
        System.out.println("##########################################################################################");

        // 1. Interface Polymorphism via Displayable[]
        System.out.println("\n[1] INTERFACE POLYMORPHISM: Displayable[] (Department + Position + Personnel)");
        System.out.println("------------------------------------------------------------------------------------------");
        Displayable[] polymorphicItems = service.buildSamplePolymorphicArray();
        for (int i = 0; i < polymorphicItems.length; i++) {
            System.out.printf("  Item %d (%s): %s%n",
                    i + 1,
                    polymorphicItems[i].getClass().getSimpleName(),
                    polymorphicItems[i].getSummary());
        }

        // 2. Department Inheritance & Dynamic Dispatch
        System.out.println("\n[2] DEPARTMENT INHERITANCE & POLYMORPHISM (9 Concrete Subclasses of abstract Department)");
        System.out.println("------------------------------------------------------------------------------------------");
        Department[] departments = service.getAllDepartments();
        for (int i = 0; i < departments.length; i++) {
            Department d = departments[i];
            System.out.printf("  %-32s | Cat: %-33s | Overhead: PHP %,10.2f%n",
                    d.getClass().getSimpleName(),
                    d.getDepartmentCategory(),
                    d.calculateOperationalOverhead());
        }

        // 3. Position Inheritance, Polymorphic Compensation & 13th-Month Pay
        System.out.println("\n[3] POSITION INHERITANCE & 13TH-MONTH PAY (11 Concrete Subclasses of abstract Position)");
        System.out.println("------------------------------------------------------------------------------------------");
        Position[] positions = service.getAllPositions();
        for (int i = 0; i < positions.length; i++) {
            Position p = positions[i];
            System.out.printf("  %-41s | Role Allow: %,9.2f | 13th Mo: %,10.2f | Bonus: %,10.2f%n",
                    p.getClass().getSimpleName(),
                    p.calculateRoleAllowance(),
                    p.calculateThirteenthMonthPay(),
                    p.calculateAnnualBonus());
        }

        // 4. Organization Payroll & 13th-Month Pay Report
        service.displayOrganizationPayrollReport();

        // 5. Sample Subclass-Specific Functions Across Concrete Classes
        System.out.println("\n[4] SUBCLASS-SPECIFIC FUNCTION HIGHLIGHTS");
        System.out.println("------------------------------------------------------------------------------------------");
        Department itDept = service.findDepartmentByName("Information Technology");
        if (itDept instanceof InformationTechnologyDepartment it) {
            System.out.printf("  * IT SLA Allowed Downtime: %.1f mins/year (Target %.2f%%)%n",
                    it.calculateAllowedDowntimeMinutesPerYear(), it.getUptimeTargetPercent());
        }
        Department salesDept = service.findDepartmentByName("Sales");
        if (salesDept instanceof SalesDepartment sales) {
            System.out.printf("  * Sales Quota Achievement: %.1f%% (PHP %,.2f / PHP %,.2f)%n",
                    sales.calculateQuotaAchievementPercent(), sales.getCurrentQuarterSales(), sales.getQuarterlySalesQuota());
        }
        Department physDept = service.findDepartmentByName("Physics");
        if (physDept instanceof PhysicsDepartment phys) {
            System.out.println("  * Physics Researches 'Quantum': " + phys.hasResearchFocus("Quantum"));
        }
        Personnel sheldon = service.findPersonnelByEmployeeNumber("EMP-2026-073");
        if (sheldon != null && sheldon.getPosition() instanceof SeniorTheoreticalPhysicistPosition theo) {
            System.out.printf("  * %s (%s) Academic Honorarium: PHP %,.2f/mo | 13th-Month: PHP %,.2f%n",
                    sheldon.getFullName(), theo.getTitle(), theo.calculateAcademicHonorarium(),
                    sheldon.calculateThirteenthMonthPay());
        }
        Personnel johnWick = service.findPersonnelByEmployeeNumber("EMP-2026-002");
        if (johnWick != null && johnWick.getPosition() instanceof ITOfficerPosition itPos) {
            System.out.printf("  * %s (Hired %s) Prorated 13th-Month (%d/12 mo): PHP %,.2f | 10h OT: PHP %,.2f%n",
                    johnWick.getFullName(), johnWick.getHireDate(),
                    johnWick.getMonthsWorkedInCurrentYear(),
                    johnWick.calculateThirteenthMonthPay(),
                    itPos.calculateOvertimePay(10));
        }
        Personnel penny = service.findPersonnelByEmployeeNumber("EMP-2026-079");
        if (penny != null && penny.getPosition() instanceof PharmaceuticalSalesRepresentativePosition salesPos) {
            System.out.printf("  * %s Commission on PHP 500,000 sales: PHP %,.2f (Meets Quota: %s)%n",
                    penny.getFullName(),
                    salesPos.calculateSalesCommission(500_000.00),
                    salesPos.meetsQuota(500_000.00) ? "Yes" : "No");
        }
        System.out.println("##########################################################################################");
    }

    /**********************************
     * Input Helpers
     **********************************/

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return 0;
            }
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                return 0.0;
            }
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
