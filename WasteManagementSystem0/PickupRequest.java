import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * PickupRequest - Class representing a waste pickup request in the system
 */
public class PickupRequest implements Serializable {
    private static int idCounter = 1;
    
    private int requestID;
    private Resident resident;
    private WasteCollector collector;
    private int recyclableBins;
    private int nonRecyclableBins;
    private String notes;
    private RequestStatus status;
    private LocalDateTime requestDate;
    private LocalDateTime completionDate;
    private double cost;
    
    public PickupRequest(Resident resident, int recyclableBins, int nonRecyclableBins, 
                         String notes, double cost) {
        this.requestID = idCounter++;
        this.resident = resident;
        this.recyclableBins = recyclableBins;
        this.nonRecyclableBins = nonRecyclableBins;
        this.notes = notes;
        this.status = RequestStatus.PENDING;
        this.requestDate = LocalDateTime.now();
        this.cost = cost;
    }
    
    // Getters and Setters
    public int getRequestID() {
        return requestID;
    }
    
    public Resident getResident() {
        return resident;
    }
    
    public WasteCollector getCollector() {
        return collector;
    }
    
    public void setCollector(WasteCollector collector) {
        this.collector = collector;
    }
    
    public int getRecyclableBins() {
        return recyclableBins;
    }
    
    public int getNonRecyclableBins() {
        return nonRecyclableBins;
    }
    
    public int getTotalBins() {
        return recyclableBins + nonRecyclableBins;
    }
    
    public String getNotes() {
        return notes;
    }
    
    public void setNotes(String notes) {
        this.notes = notes;
    }
    
    public RequestStatus getStatus() {
        return status;
    }
    
    public void setStatus(RequestStatus status) {
        this.status = status;
        if (status == RequestStatus.COMPLETED) {
            this.completionDate = LocalDateTime.now();
        }
    }
    
    public LocalDateTime getRequestDate() {
        return requestDate;
    }
    
    public LocalDateTime getCompletionDate() {
        return completionDate;
    }
    
    public double getCost() {
        return cost;
    }
    
    public String getFormattedRequestDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return requestDate.format(formatter);
    }
    
    public String getFormattedCompletionDate() {
        if (completionDate == null) {
            return "Not completed";
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return completionDate.format(formatter);
    }
    
    @Override
    public String toString() {
        return "Request #" + requestID + 
               " - " + status + 
               " - Recyclable: " + recyclableBins + 
               ", Non-recyclable: " + nonRecyclableBins +
               " - Cost: £" + cost;
    }
}