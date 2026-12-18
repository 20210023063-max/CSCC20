package models;

import java.time.LocalDate;
import java.time.Period;

/**
 * Represents the basic properties of a person.
 * 
 * <p>
 * This abstract class is intended to be extended by other classes. This serves as an abstract superclass for different types of personnel used in the systme.
 * </p>
 * <p>
 * It contains common properties and methods for all types of persons.
 * </p>
 * 
 * <p>
 * Subclasses may include Personnel, Teacher, and other types of persons used.
 * </p>
 * 
 * @author CSCC 20 class of 2026-2027
 * @version 1.0
 */
public abstract class Person implements Displayable {

    // Personal Information

    /** The first name of the person */
    protected String firstName;

    /** The last name or family name of the person */
    protected String lastName;

    /** The middle name of the person */
    protected String middleName;
    /** The name suffix of the person, such as Jr., Sr., or III */
    protected String suffix;
    /** The name prefix of the person, such as Mr., Ms., or Dr. */
    protected String prefix;

    /** The biological sex of the person */
    protected String sex;
    /** The birthdate of the person */
    protected LocalDate birthDate;
    /** The civil status of the person, such as Single, Married, Widowed, or Divorced. */
    protected String civilStatus;
    
    // Contact Information
    /** The email address of the person */
    protected String email;
    /** The primary contact number of the person */
    protected String primaryContactNumber;
    /** The secondary or backup number of the person */
    protected String secondaryContactNumber;
    /** The house and street address of the person */
    protected String address1;
    /** The local community or barangay address */
    protected String address2;
    /** The city or municipality of the person */
    protected String cityMunicipality;

    /**
     * Creates an instance of a person
     * 
     * <p>
     * This default constructor will called by the subclasses and be used to create an instance of a person with default values.
     * </p>
     */
    public Person() {}


    /**
     * Creates an instance of a person with the specified properties.
     * 
     * @param firstName (String, required) the first name of the person
     * @param lastName (String, required) the last name or family name of the person
     * @param middleName (String, optional) the middle name of the person
     * @param suffix (String, optional) the name suffix, such as Jr., Sr., or III
     * @param prefix (String, optional) the name prefix, such as Mr., Ms., or Dr.
     * @param sex (String, required) the biological sex of the person
     * @param birthDate (LocalDate, required) the birth date of the person
     * @param civilStatus (String, required) the civil status of the person, such as "Single", "Married", "Widowed", or "Divorced"
     * @param email (String, optional) the email address of the person
     * @param primaryContactNumber (String, optional) the primary contact number
     * @param secondaryContactNumber (String, optional) the secondary contact number
     * @param address1 (String, optional) the primary residential address
     * @param address2 (String, optional) additional address information
     * @param cityMunicipality (String, optional) the city or municipality of residence
     */
    public Person(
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
        String cityMunicipality
    ) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.suffix = suffix;
        this.prefix = prefix;
        this.sex = sex;
        this.birthDate = birthDate;
        this.civilStatus = civilStatus;
        this.email = email;
        this.primaryContactNumber = primaryContactNumber;
        this.secondaryContactNumber = secondaryContactNumber;
        this.address1 = address1;
        this.address2 = address2;
        this.cityMunicipality = cityMunicipality;
    }

    /**
     * Returns the full name of the person
     * 
     * <p>
     * The returned value (string) will be formatted as: <br>
     * [Prefix] [First Name] [Middle Name] [Last Name] [Suffix]
     * </p>
     * <p>
     * The prefix and suffix are optional.
     * </p>
     * 
     * @return the complete name of the person
     */
    public String getFullName() {
        
        // Use StringBuilder for string concatenation
        StringBuilder sb = new StringBuilder();

        // Add prefix if present
        if (prefix != null && !prefix.isBlank()) {
            
            sb.append(prefix.trim()).append(" ");
        }

        // Add first name
        if (firstName != null) {
            
            sb.append(firstName.trim());
        }

        // Add space before middle name if needed
        if (middleName != null && !middleName.isBlank()) {
            
            sb.append(" ").append(middleName.trim());
        }

        // Add space before last name
        sb.append(" ");

        // Add last name
        if (lastName != null) {
            
            sb.append(lastName.trim());
        }

        // Add suffix if present
        if (suffix != null && !suffix.isBlank()) {
            
            sb.append(" ").append(suffix.trim());
        }

        return sb.toString().trim();
    }

    /**
     * Returns the birth date of the person.
     *
     * @return the birth date
     */
    public LocalDate getBirthDate() {

        return this.birthDate;
    }

    /**
     * Calculates the age of the person
     * @return the age of the person
     */
    public int calculateAge() {

        LocalDate start = getBirthDate();
        LocalDate end = LocalDate.now();

        return Period.between(start, end).getYears();
    }


    /*********
     * Getters 
     *********/
    
    /**
     * Returns the first name.
     * @return the first name
     */
    /** @return the first name */
    public String getFirstName() { return this.firstName; }
    /**
     * Returns the last name.
     * @return the last name
     */
    /** @return the last name */
    public String getLastName() { return this.lastName; }
    /**
     * Returns the middle name.
     * @return the middle name
     */
    /** @return the middle name */
    public String getMiddleName() { return this.middleName; }
    /**
     * Returns the name suffix.
     * @return the name suffix
     */
    /** @return the name suffix */
    public String getSuffix() { return this.suffix; }
    /**
     * Returns the name prefix.
     * @return the name prefix
     */
    /** @return the name prefix */
    public String getPrefix() { return this.prefix; }
    /**
     * Returns the biological sex.
     * @return the biological sex
     */
    /** @return the biological sex */
    public String getSex() { return this.sex; }
    /**
     * Returns the civil status.
     * @return the civil status
     */
    /** @return the civil status */
    public String getCivilStatus() { return this.civilStatus; }
    /**
     * Returns the email address.
     * @return the email address
     */
    /** @return the email address */
    public String getEmail() { return this.email; }
    /**
     * Returns the primary contact number.
     * @return the primary contact number
     */
    /** @return the primary contact number */
    public String getPrimaryContactNumber() { return this.primaryContactNumber; }
    /**
     * Returns the secondary contact number.
     * @return the secondary contact number
     */
    /** @return the secondary contact number */
    public String getSecondaryContactNumber() { return this.secondaryContactNumber; }
    /**
     * Returns the primary residential address.
     * @return the primary residential address
     */
    /** @return the primary residential address */
    public String getAddress1() { return this.address1; }
    /**
     * Returns the secondary residential address.
     * @return the secondary residential address
     */
    /** @return the secondary residential address */
    public String getAddress2() { return this.address2; }
    /**
     * Returns the city or municipality.
     * @return the city or municipality
     */
    /** @return the city or municipality */
    public String getCityMunicipality() { return this.cityMunicipality; }

    /********* 
     * Setters 
     *********/
    /**
     * Sets the first name.
     * @param firstName the first name to set
     */
    /** @param firstName the first name to set */
    public void setFirstName(String firstName) { this.firstName = firstName; }
    /**
     * Sets the last name.
     * @param lastName the last name to set
     */
    /** @param lastName the last name to set */
    public void setLastName(String lastName) { this.lastName = lastName; }
    /**
     * Sets the middle name.
     * @param middleName the middle name to set
     */
    /** @param middleName the middle name to set */
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    /**
     * Sets the name suffix.
     * @param suffix the name suffix to set
     */
    /** @param suffix the name suffix to set */
    public void setSuffix(String suffix) { this.suffix = suffix; }
    /**
     * Sets the name prefix.
     * @param prefix the name prefix to set
     */
    /** @param prefix the name prefix to set */
    public void setPrefix(String prefix) { this.prefix = prefix; }
    /**
     * Sets the biological sex.
     * @param sex the biological sex to set
     */
    /** @param sex the biological sex to set */
    public void setSex(String sex) { this.sex = sex; }
    /**
     * Sets the civil status.
     * @param civilStatus the civil status to set
     */
    /** @param civilStatus the civil status to set */
    public void setCivilStatus(String civilStatus) { this.civilStatus = civilStatus; }
    /**
     * Sets the email address.
     * @param email the email address to set
     */
    /** @param email the email address to set */
    public void setEmail(String email) { this.email = email; }
    /**
     * Sets the primary contact number.
     * @param primaryContactNumber the primary contact number to set
     */
    /** @param primaryContactNumber the primary contact number to set */
    public void setPrimaryContactNumber(String primaryContactNumber) { this.primaryContactNumber = primaryContactNumber; }
    /**
     * Sets the secondary contact number.
     * @param secondaryContactNumber the secondary contact number to set
     */
    /** @param secondaryContactNumber the secondary contact number to set */
    public void setSecondaryContactNumber(String secondaryContactNumber) { this.secondaryContactNumber = secondaryContactNumber; }
    /**
     * Sets the primary residential address.
     * @param address1 the primary residential address to set
     */
    /** @param address1 the primary residential address to set */
    public void setAddress1(String address1) { this.address1 = address1; }
    /**
     * Sets the secondary residential address.
     * @param address2 the secondary residential address to set
     */
    /** @param address2 the secondary residential address to set */
    public void setAddress2(String address2) { this.address2 = address2; }
    /**
     * Sets the city or municipality.
     * @param cityMunicipality the city or municipality to set
     */
    /** @param cityMunicipality the city or municipality to set */
    public void setCityMunicipality(String cityMunicipality) { this.cityMunicipality = cityMunicipality; }
    


    /**
     * Returns a concise single-line summary of the person.
     *
     * @return summary string containing full name and age
     */
    @Override
    public String getSummary() {
        return getFullName() + " (Age: " + calculateAge() + ")";
    }

    /****************** 
     * Abstract methods 
     ******************/
    
    /** 
     * Displays the information of the person
     */   
    @Override
    public abstract void displayInformation();
}