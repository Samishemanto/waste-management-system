import java.util.ArrayList;

/**
 * Admin - Class representing an administrator user in the system
 */
public class Admin extends User {
    private static Admin instance;
    
    private Admin() {
        super("Admin", "ADMIN", "admin", "0");
    }
    
    public static Admin getInstance() {
        if (instance == null) {
            instance = new Admin();
        }
        return instance;
    }
    
    public boolean assignWasteCollector(PickupRequest request, WasteCollector collector) {
        if (request.getStatus() == RequestStatus.PENDING) {
            request.setStatus(RequestStatus.ASSIGNED);
            request.setCollector(collector);
            collector.getAssignedRequests().add(request);
            return true;
        }
        return false;
    }
    
    public ArrayList<Resident> getAllResidents() {
        return Database.getResidents();
    }
    
    public ArrayList<WasteCollector> getAllWasteCollectors() {
        return Database.getWasteCollectors();
    }
    
    public ArrayList<PickupRequest> getAllPickupRequests() {
        return Database.getPickupRequests();
    }
    
    public ArrayList<Review> getAllReviews() {
        return Database.getReviews();
    }
    
    public double getTotalEarnings() {
        double total = 0.0;
        for (PickupRequest request : getAllPickupRequests()) {
            if (request.getStatus() == RequestStatus.COMPLETED || 
                request.getStatus() == RequestStatus.ASSIGNED) {
                total += request.getCost();
            }
        }
        return total;
    }
    
    public int getTotalRecyclableBinsCollected() {
        int total = 0;
        for (PickupRequest request : getAllPickupRequests()) {
            if (request.getStatus() == RequestStatus.COMPLETED) {
                total += request.getRecyclableBins();
            }
        }
        return total;
    }
    
    public int getTotalNonRecyclableBinsCollected() {
        int total = 0;
        for (PickupRequest request : getAllPickupRequests()) {
            if (request.getStatus() == RequestStatus.COMPLETED) {
                total += request.getNonRecyclableBins();
            }
        }
        return total;
    }
}