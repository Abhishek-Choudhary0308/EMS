package com.technova.ems.model;

/**
 * Employee Type Master (Section 8.2 of BRS).
 * Used to decide which concrete Employee subclass to create
 * (Section 6.2 - Employee Types).
 */
public enum EmployeeCategory {
    DEVELOPER("ET001", "Developer"),
    TESTER("ET002", "Tester"),
    HR_EXECUTIVE("ET003", "HR Executive"),
    MANAGER("ET004", "Manager");

    private final String typeId;
    private final String typeName;

    EmployeeCategory(String typeId, String typeName) {
        this.typeId = typeId;
        this.typeName = typeName;
    }

    public String getTypeId() {
        return typeId;
    }

    public String getTypeName() {
        return typeName;
    }

    @Override
    public String toString() {
        return typeId + " - " + typeName;
    }
}
