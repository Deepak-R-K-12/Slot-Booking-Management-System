package com.slotbooking.repository;
import java.util.List;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.slotbooking.model.Booking;
public interface BookingRepository extends MongoRepository<Booking,String> {
 boolean existsBySlotIdAndStatus(String slotId, String status);
 List<Booking> findByUserIdOrderByBookedAtDesc(String userId);
 boolean existsBySlotIdAndUserIdAndStatus(String slotId, String userId, String status);
}
