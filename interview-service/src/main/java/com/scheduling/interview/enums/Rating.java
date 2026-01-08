package com.scheduling.interview.enums;

public enum Rating {
	POOR(1),
    BELOW_AVERAGE(2),
    AVERAGE(3),
    GOOD(4),
    EXCELLENT(5);
    
    private final int value;
    
    Rating(int value) {
        this.value = value;
    }
    
    public int getValue() {
        return value;
    }
}
