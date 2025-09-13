package com.SpringBoot.StudentManagement.Model.Enum;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Department {
    BSC_COMPUTER_SCIENCE("B.Sc Computer Science"),
    BSC_IT("B.Sc IT"),
    BCOM_COMMERCE("B.Com (Commerce)"),
    BA_ENGLISH_LITERATURE("B.A. English Literature"),
    BSC_MATHEMATICS("B.Sc Mathematics"),
    BSC_PHYSICS("B.Sc Physics"),
    BSC_CHEMISTRY("B.Sc Chemistry"),
    BBA("BBA (Bachelor of Business Administration)"),
    BCA("BCA (Bachelor of Computer Applications)"),
    BA_ECONOMICS("B.A. Economics"),
    BA_HISTORY("B.A. History"),
    BA_POLITICAL_SCIENCE("B.A. Political Science");

    private final String displayName;

    Department(String displayName) {
        this.displayName = displayName;
    }

    @JsonValue // Serialize enum -> JSON as displayName
    public String getDisplayName() {
        return displayName;
    }

    @JsonCreator // Deserialize JSON -> enum from displayName
    public static Department fromValue(String value) {
        for (Department dept : Department.values()) {
            if (dept.displayName.equalsIgnoreCase(value)) {
                return dept;
            }
        }
        throw new IllegalArgumentException("Unknown department: " + value);
    }
}
