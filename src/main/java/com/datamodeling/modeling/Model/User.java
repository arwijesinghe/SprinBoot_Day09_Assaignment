package com.datamodeling.modeling.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.Date;

public class User {

    private long id;

    @NotBlank(message = "First Name Is Required!")
    @Size(min = 2, max = 50)
    private String firstname;

    @NotBlank(message = "Last Name Is Required!")
    @Size(min = 2, max = 50)
    private String lastname;

    @NotBlank(message = "Email cannot be blank!")
    @Email(message = "Email must be valid!")
    private String email;

    @NotBlank(message = "Phone Number cannot be blank!")
    @Pattern(regexp = "^[0-9]{10}$",
            message = "Phone number must contain exactly 10 digits!")
    private String phoneNo;

    @NotNull(message = "Date of birth is required!")
    @Past(message = "Date of birth must be in the past!")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public LocalDate  getDob() {
        return dob;
    }

    public void setDob(LocalDate  dob) {
        this.dob = dob;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


}
