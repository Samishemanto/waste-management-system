import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * Resident - Class representing a resident user in the system
 */
public class Resident extends User {
    private String address;
    private String houseNumber;
    private ArrayList<PickupRequest> pickupRequests;
    private ArrayList<Review> reviews;
    private double totalSpent;
    
    public Resident(String name, String email, String password, String phoneNumber, 
                   String address, String houseNumber) {
        super(name, email, password, phoneNumber);
        this.address = address;
        this.houseNumber = houseNumber;
        this.pickupRequests = new ArrayList<>();
        this.reviews = new ArrayList<>();
        this.totalSpent = 0.0;
    }
    
    // Methods for pickup requests
    public PickupRequest requestPickup(int recyclableBins, int nonRecyclableBins, String notes) {
        double cost = calculateCost(recyclableBins, nonRecyclableBins);
        totalSpent += cost;
        
        PickupRequest request = new PickupRequest(this, recyclableBins, nonRecyclableBins, notes, cost);
        pickupRequests.add(request);
        Database.addPickupRequest(request);
        return request;
    }
    
    private double calculateCost(int recyclableBins, int nonRecyclableBins) {
        // 10 pounds per recyclable bin, 15 pounds per non-recyclable bin
        return (recyclableBins * 10.0) + (nonRecyclableBins * 15.0);
    }
    
    public boolean cancelPickupRequest(PickupRequest request) {
        if (request.getStatus() == RequestStatus.PENDING) {
            request.setStatus(RequestStatus.CANCELLED);
            // Refund the cost if cancelled
            totalSpent -= request.getCost();
            return true;
        }
        return false;
    }
    
    public Review addReview(PickupRequest request, int rating, String comment) {
        if (request.getStatus() == RequestStatus.COMPLETED) {
            Review review = new Review(this, request, rating, comment);
            reviews.add(review);
            Database.addReview(review);
            return review;
        }
        return null;
    }
    
    // Getters and Setters
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getHouseNumber() {
        return houseNumber;
    }
    
    public void setHouseNumber(String houseNumber) {
        this.houseNumber = houseNumber;
    }
    
    public ArrayList<PickupRequest> getPickupRequests() {
        return pickupRequests;
    }
    
    public ObservableList<PickupRequest> getPickupRequestsObservable() {
        return FXCollections.observableArrayList(pickupRequests);
    }
    
    public ArrayList<Review> getReviews() {
        return reviews;
    }
    
    public double getTotalSpent() {
        return totalSpent;
    }
    
    @Override
    public String toString() {
        return super.toString() + ", Address: " + address + ", House #: " + houseNumber;
    }
}