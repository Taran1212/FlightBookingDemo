    package project.Flight_Booking_System.model;

    import com.fasterxml.jackson.annotation.JsonManagedReference;
    import jakarta.persistence.*;
    import lombok.AllArgsConstructor;
    import lombok.Data;
    import lombok.NoArgsConstructor;

    import java.util.ArrayList;
    import java.util.List;

    @Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class UserModel {

        public enum Role{
            USER,
            ADMIN
        }
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer id;

        private String name;

        @Column(unique = true)
        private String email;

        private String password;

        @Enumerated(EnumType.STRING)
        private Role role;

        private String otp;

        private boolean emailVerified = false;

        @OneToMany(mappedBy = "userModel",cascade = CascadeType.ALL)
        @JsonManagedReference("user-booking")
        private List<Booking> booking = new ArrayList<>();

        @OneToMany(mappedBy = "userModel",cascade = CascadeType.ALL)
        @JsonManagedReference("user-notification")
        private List<Notification> notifications = new ArrayList<>();

    }
