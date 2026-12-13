package com.slotbooking.repository;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.slotbooking.model.Slot;
public interface SlotRepository extends MongoRepository<Slot,String> {
 List<Slot> findByActiveTrueAndStartTimeAfterOrderByStartTime(LocalDateTime time);
 List<Slot> findByStartTimeLessThanAndEndTimeGreaterThanAndActiveTrue(LocalDateTime end, LocalDateTime start);
 boolean existsByStartTimeLessThanAndEndTimeGreaterThan(
    LocalDateTime endTime,
    LocalDateTime startTime
);
}
