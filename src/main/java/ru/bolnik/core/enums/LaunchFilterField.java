package ru.bolnik.core.enums;

public enum LaunchFilterField {
    LAUNCH_NUMBER("Launch number"),
    DESCRIPTION("Description"),
    OWNER("Owner"),
    START_TIME("Start time"),
    ATTRIBUTE("Attribute"),
    TOTAL("Total"),
    PASSED("Passed"),
    FAILED("Failed"),
    SKIPPED("Skipped"),
    PRODUCT_BUG_GROUP("Product Bug Group"),
    PRODUCT_BUG("Product Bug"),
    AUTOMATION_BUG_GROUP("Automation Bug Group"),
    AUTOMATION_BUG("Automation Bug"),
    SYSTEM_ISSUE_GROUP("System Issue Group"),
    SYSTEM_ISSUE("System Issue"),
    TO_INVESTIGATE_GROUP("To Investigate Group"),
    TO_INVESTIGATE("To Investigate");

    private final String displayName;

    LaunchFilterField(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
