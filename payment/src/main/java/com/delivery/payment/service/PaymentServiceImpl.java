package com.delivery.payment.service;

import com.delivery.payment.constant.PaymentStatus;
import com.delivery.payment.constant.PaymentType;
import com.delivery.payment.model.Payment;
import com.delivery.payment.dto.PaymentRequestDTO;
import com.delivery.payment.producer.PaymentFailedProducer;
import com.delivery.payment.producer.PaymentSuccessProducer;
import com.delivery.payment.repository.PaymentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.UUID;

@Service
public class PaymentServiceImpl implements PaymentService{
    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private PaymentSuccessProducer paymentSuccessProducer;
    @Autowired
    private PaymentFailedProducer paymentFailedProducer;

    private static final Logger logger =
            LoggerFactory.getLogger(PaymentServiceImpl.class);

    @Override
    public String storeTransaction(PaymentRequestDTO paymentRequestDTO) {
        String reference =
                "PAY-" +
                        LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE) +
                        "-" +
                        UUID.randomUUID()
                                .toString()
                                .substring(0, 6)
                                .toUpperCase();
        try{
            Random random = new Random();
            boolean isSuccessful = random.nextBoolean();
            Payment payment = new Payment();

            payment.setPrice(paymentRequestDTO.getPrice());
            payment.setOrderId(paymentRequestDTO.getOrderId());
            payment.setRestaurantId(paymentRequestDTO.getRestaurantId());
            payment.setPaymentType(
                    PaymentType.valueOf(paymentRequestDTO.getPaymentType())
            );
            payment.setPaymentReference(reference);
            if (isSuccessful){
                payment.setStatus(PaymentStatus.SUCCESS);
                Payment storedPayment = paymentRepository.save(payment);

                paymentSuccessProducer.paymentSuccess(storedPayment);
            }else {
                payment.setStatus(PaymentStatus.FAILED);
                Payment storedPayment = paymentRepository.save(payment);

                paymentFailedProducer.paymentFailed(storedPayment);
            }
        }catch (Exception exception){
            logger.error("Exception: "+exception.getMessage());
            return "Something Went Wrong! "+ exception.getMessage();
        }

        return "Payment Successful! Ref: "+reference;
    }
}
