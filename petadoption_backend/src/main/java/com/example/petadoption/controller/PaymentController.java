package com.example.petadoption.controller;

import com.example.petadoption.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:5173")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // ✅ Create Razorpay order
    @PostMapping("/create-order/{petId}")
    public ResponseEntity<?> createOrder(@PathVariable Long petId) {
        try {
            String order = paymentService.createOrder(petId);
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error creating order: " + e.getMessage());
        }
    }

    // ✅ Verify payment and finalize adoption
    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(@RequestBody Map<String, String> data) {
        try {
            boolean isValid = paymentService.verifyPayment(
                    data.get("razorpay_order_id"),
                    data.get("razorpay_payment_id"),
                    data.get("razorpay_signature")
            );

            if (isValid) {
                Long petId = Long.valueOf(data.get("petId"));
                Long userId = Long.valueOf(data.get("userId"));
                paymentService.finalizeAdoption(petId, userId);
                return ResponseEntity.ok("✅ Payment verified and adoption finalized");
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("❌ Invalid signature");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Verification failed: " + e.getMessage());
        }
    }
}
