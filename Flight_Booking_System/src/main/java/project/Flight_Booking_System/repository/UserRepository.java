package project.Flight_Booking_System.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import project.Flight_Booking_System.model.UserModel;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserModel,Integer> {

    public Optional<UserModel> findByName(String username);

    public Optional<UserModel> findByEmail(String email);
}
