package project.Flight_Booking_System.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import project.Flight_Booking_System.model.Notification;
import project.Flight_Booking_System.model.UserModel;
import project.Flight_Booking_System.repository.NotificationRepository;
import project.Flight_Booking_System.repository.UserRepository;

import java.util.Date;

@Service
public class NotificationService {

    @Autowired
    private NotificationRepository notificationRepository;

    @Autowired
    private UserRepository userRepository;

    public void createNotification(Integer userId, String message) {

        UserModel user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Notification notification = new Notification();
        notification.setMessage(message);
        notification.setCreateAt(new Date());
        notification.setUserModel(user);

        notificationRepository.save(notification);

        System.out.println("📩 Notification saved for user: " + user.getEmail());
    }
}
