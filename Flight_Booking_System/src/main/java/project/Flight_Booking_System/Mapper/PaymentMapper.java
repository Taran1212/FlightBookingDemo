package project.Flight_Booking_System.Mapper;

import org.mapstruct.Mapper;
import project.Flight_Booking_System.DTO.PaymentRequestDTO;
import project.Flight_Booking_System.model.Payment;

@Mapper(componentModel = "spring")
public interface PaymentMapper {

    public Payment mapPaymentRequestDTOToPayment(PaymentRequestDTO paymentRequestDTO);
}
