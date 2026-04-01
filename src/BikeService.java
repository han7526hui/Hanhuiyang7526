import java.time.LocalDateTime;
import java.util.LinkedList;

public class BikeService {
     public static LinkedList<Bike> bikes = new LinkedList<>();

    static {
        bikes.add(new Bike("B001", true, 85, LocalDateTime.now(), "Campus A"));
        bikes.add(new Bike("B002", false, 40, LocalDateTime.now(), "Campus B"));
        bikes.add(new Bike("B003", true, 92, LocalDateTime.now(), "Campus A"));
    }

    // ===== 1. Find available bikes + Validate location
    public String validateLocationAndFindAvailableBike(String location) {
        for (Bike bike : bikes) {
            if (location.equals(bike.getLocation()) && bike.isAvailable()) {
                System.out.println("A bike is available at the location you requested.");
                return bike.getBikeID();
            }
        }
        System.out.println("Sorry, no bikes are available at the location you requested. Please try again later.");
        return null;
    }

    // ===== 2. Reserve bike
    public void reserveBike(String bikeID, LocalDateTime tripStartTime) {
        if (bikeID != null) {
            for (Bike bike : bikes) {
                if (bike.getBikeID().equals(bikeID)) {
                    bike.setAvailable(false);
                    bike.setLastUsedTime(tripStartTime);
                    System.out.println("Reserving the bike with the " + bikeID + ". Please follow the on-screen instructions to locate the bike and start your pleasant journey.");
                    break;
                }
            }
        } else {
            System.out.println("Sorry, we're unable to reserve a bike at this time. Please try again later.");
        }
    }

    // ===== 3. Release bike (Return bike)
    public void releaseBike(String bikeID) {
        for (Bike bike : bikes) {
            if (bike.getBikeID().equals(bikeID)) {
                bike.setAvailable(true);
                bike.setLastUsedTime(LocalDateTime.now());
                System.out.println("Your trip has ended. Thank you for riding with us.");
                break;
            }
        }
    }
}
