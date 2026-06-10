import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * WasteCollector - Class representing a waste collector user in the system
 */
public class WasteCollector extends User {
    private ArrayList<PickupRequest> assignedRequests;
    private int totalRecyclableBinsCollected;
    private int totalNonRecyclableBinsCollected;
    
    public WasteCollector(String name, String email, String password, String phoneNumber) {
        super(name, email, password, phoneNumber);
        this.assignedRequests = new ArrayList<>();
        this.totalRecyclableBinsCollected = 0;
        this.totalNonRecyclableBinsCollected = 0;
    }
    
    public boolean acceptRequest(PickupRequest request) {
        if (request.getStatus() == RequestStatus.PENDING) {
            request.setStatus(RequestStatus.ASSIGNED);
            request.setCollector(this);
            assignedRequests.add(request);
            return true;
        }
        return false;
    }
    
    public boolean completeRequest(PickupRequest request) {
        if (request.getStatus() == RequestStatus.ASSIGNED && request.getCollector() == this) {
            request.setStatus(RequestStatus.COMPLETED);
            totalRecyclableBinsCollected += request.getRecyclableBins();
            totalNonRecyclableBinsCollected += request.getNonRecyclableBins();
            return true;
        }
        return false;
    }
    
    public boolean cancelRequest(PickupRequest request) {
        if ((request.getStatus() == RequestStatus.PENDING || request.getStatus() == RequestStatus.ASSIGNED) 
            && (request.getCollector() == null || request.getCollector() == this)) {
            request.setStatus(RequestStatus.CANCELLED);
            if (request.getCollector() == this) {
                assignedRequests.remove(request);
                request.setCollector(null);
            }
            return true;
        }
        return false;
    }
    
    // Getters
    public ArrayList<PickupRequest> getAssignedRequests() {
        return assignedRequests;
    }
    
    public ObservableList<PickupRequest> getAssignedRequestsObservable() {
        return FXCollections.observableArrayList(assignedRequests);
    }
    
    public int getTotalRecyclableBinsCollected() {
        return totalRecyclableBinsCollected;
    }
    
    public int getTotalNonRecyclableBinsCollected() {
        return totalNonRecyclableBinsCollected;
    }
    
    public int getTotalBinsCollected() {
        return totalRecyclableBinsCollected + totalNonRecyclableBinsCollected;
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Total bins collected: " + getTotalBinsCollected();
    }
}