package com.technova.ems.model;

/**
 * Department Master (Section 8.1 of BRS).
 * Holds a Department ID and Name so new departments can be
 * added later without impacting existing functionality.
 */
public enum Department {
    SOFTWARE_DEVELOPMENT("D001", "Software Development"),
    QUALITY_ASSURANCE("D002", "Quality Assurance (QA)"),
    HUMAN_RESOURCES("D003", "Human Resources (HR)"),
    PROJECT_MANAGEMENT("D004", "Project Management");

    private final String deptId;
    private final String deptName;

    Department(String deptId, String deptName) {
        this.deptId = deptId;
        this.deptName = deptName;
    }

    public String getDeptId() {
        return deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    @Override
    public String toString() {
        return deptId + " - " + deptName;
    }
}
