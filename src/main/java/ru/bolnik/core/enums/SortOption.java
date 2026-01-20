package ru.bolnik.core.enums;

// Enum для сортировки
public enum SortOption {
    LAUNCH_NAME("Launch name"),
    START_TIME("Start time"),
    TOTAL("Total"),
    PASSED("Passed"),
    FAILED("Failed"),
    SKIPPED("Skipped"),
    PRODUCT_BUG("Product Bug"),
    AUTO_BUG("Auto Bug"),
    SYSTEM_ISSUE("System Issue"),
    TO_INVESTIGATE("To Investigate");

    private final String text;

    SortOption(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }
}


