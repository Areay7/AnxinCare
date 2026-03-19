package com.anxinban.companion.domain.user.model;

public class EmergencyContact {

    private Long id;
    private Long userId;
    private String name;
    private String relationType;
    private String phone;
    private Integer priorityLevel;
    private Boolean primary;

    public EmergencyContact() {
    }

    public EmergencyContact(Long id, Long userId, String name, String relationType, String phone,
                            Integer priorityLevel, Boolean primary) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.relationType = relationType;
        this.phone = phone;
        this.priorityLevel = priorityLevel;
        this.primary = primary;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRelationType() {
        return relationType;
    }

    public void setRelationType(String relationType) {
        this.relationType = relationType;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(Integer priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public Boolean getPrimary() {
        return primary;
    }

    public void setPrimary(Boolean primary) {
        this.primary = primary;
    }
}
