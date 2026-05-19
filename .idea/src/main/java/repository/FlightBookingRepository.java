package repository;

import com.example.airlinelab.model.FlightBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;



@Repository

public interface FlightBookingRepository extends JpaRepository<FlightBooking, Integer> {
    // Trova le prenotazioni in base all'ID del cliente
    List<FlightBooking> findByCustomerId(Integer customerId);
}