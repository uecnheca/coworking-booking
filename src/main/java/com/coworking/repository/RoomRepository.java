package com.coworking.repository;

import com.coworking.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByBranchId(Long branchId);

    @Query("SELECT r FROM Room r WHERE r.pricePerHour <= :maxPrice")
    List<Room> findRoomsWithMaxPrice(@Param("maxPrice") Double maxPrice);
}