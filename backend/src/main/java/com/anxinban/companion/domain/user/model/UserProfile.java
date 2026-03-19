package com.anxinban.companion.domain.user.model;

import java.time.LocalDate;

public class UserProfile {

    private Long id;
    private String userNo;
    private String name;
    private String preferredName;
    private String gender;
    private LocalDate birthDate;
    private String phone;
    private String address;
    private String medicalNotes;
    private String emergencyState;
    private String status;

    public UserProfile() {
    }

    public UserProfile(Long id, String userNo, String name, String preferredName, String gender, LocalDate birthDate,
                       String phone, String address, String medicalNotes, String emergencyState, String status) {
        this.id = id;
        this.userNo = userNo;
        this.name = name;
        this.preferredName = preferredName;
        this.gender = gender;
        this.birthDate = birthDate;
        this.phone = phone;
        this.address = address;
        this.medicalNotes = medicalNotes;
        this.emergencyState = emergencyState;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserNo() {
        return userNo;
    }

    public void setUserNo(String userNo) {
        this.userNo = userNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPreferredName() {
        return preferredName;
    }

    public void setPreferredName(String preferredName) {
        this.preferredName = preferredName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMedicalNotes() {
        return medicalNotes;
    }

    public void setMedicalNotes(String medicalNotes) {
        this.medicalNotes = medicalNotes;
    }

    public String getEmergencyState() {
        return emergencyState;
    }

    public void setEmergencyState(String emergencyState) {
        this.emergencyState = emergencyState;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
