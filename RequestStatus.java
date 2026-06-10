/**
 * RequestStatus - Enumeration for different statuses of pickup requests
 */
public enum RequestStatus {
    PENDING("Pending"),
    ASSIGNED("Assigned"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled");
    
    private final String displayName;
    
    RequestStatus(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
}