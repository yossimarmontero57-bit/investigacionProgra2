package ucr.ac.cr.creativeSpace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ucr.ac.cr.creativeSpace.model.Reservation;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {
    List<Reservation> findByUserId(Integer id);
    List<Reservation> findBySpaceId(Integer id);
}
