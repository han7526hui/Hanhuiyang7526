import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.Iterator;

public class RentalService {
    private LinkedList<ActiveRental> activeRentalsList = new LinkedList<>();
    private BikeService bikeService;

    // 依赖注入 BikeService，解耦车辆管理
    public RentalService(BikeService bikeService) {
        this.bikeService = bikeService;
    }

    // 1. Start rental（完全来自原 reserveBike 方法的订单部分）
    public void startRental(String bikeID, String userEmail, LocalDateTime tripStartTime) {
        if (bikeID != null) {
            // 调用 BikeService 完成车辆预约
            bikeService.reserveBike(bikeID, tripStartTime);
            // 创建租赁记录并加入活跃列表
            ActiveRental activeRental = new ActiveRental(bikeID, userEmail, tripStartTime);
            activeRentalsList.add(activeRental);
        } else {
            System.out.println("Sorry, we're unable to start the rental at this time.");
        }
    }

    // 2. End rental（完全来自原 removeTrip 方法的订单部分）
    public void endRental(String bikeID) {
        // 从活跃订单列表中移除
        Iterator<ActiveRental> iterator = activeRentalsList.iterator();
        while (iterator.hasNext()) {
            ActiveRental rental = iterator.next();
            if (rental.getBikeID().equals(bikeID)) {
                iterator.remove();
                break;
            }
        }
        // 调用 BikeService 释放车辆
        bikeService.releaseBike(bikeID);
    }

    // 3. Cancel rental（按PPT要求实现，逻辑与结束租赁一致）
    public void cancelRental(String bikeID) {
        endRental(bikeID);
        System.out.println("Rental for bike " + bikeID + " has been cancelled.");
    }

    // 4. Track active rentals（完全来自原 viewActiveRentals 方法）
    public void trackActiveRentals() {
        if (activeRentalsList.isEmpty()) {
            System.out.println("No active rentals at the moment.");
        } else {
            for (ActiveRental rental : activeRentalsList) {
                System.out.println(rental);
            }
        }
    }
}
