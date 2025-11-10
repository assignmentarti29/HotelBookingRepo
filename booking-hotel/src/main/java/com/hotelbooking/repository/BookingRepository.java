package com.hotelbooking.repository;

import com.hotelbooking.model.BookingModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<BookingModel, Long> {

    List<BookingModel> findByHotelId(String hotelId);

    @Query("SELECT b FROM BookingModel b " +
           "WHERE b.hotelId = :hotelId " +
           "AND b.startDate <= :end " +
           "AND b.endDate >= :start")
    List<BookingModel> findOverlapping(@Param("hotelId") String hotelId,
                                       @Param("start") LocalDate start,
                                       @Param("end") LocalDate end);

    default List<BookingModel> findOverlappingSafe(String hotelId, LocalDate start, LocalDate end) {
        if (hotelId == null || start == null || end == null) {
            return Collections.emptyList();
        }
        return findOverlapping(hotelId, start, end);
    }
}
