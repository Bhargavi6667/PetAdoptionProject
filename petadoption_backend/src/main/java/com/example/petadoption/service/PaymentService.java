package com.example.petadoption.service;

import com.example.petadoption.model.Pet;
import com.example.petadoption.model.User;
import com.example.petadoption.repository.PetRepository;
import com.example.petadoption.repository.UserRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.Utils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PaymentService {

    @Value("${razorpay.key_id}")
    private String razorpayKey;

    @Value("${razorpay.key_secret}")
    private String razorpaySecret;

    private final PetRepository petRepository;
    private final UserRepository userRepository;

    public PaymentService(PetRepository petRepository, UserRepository userRepository) {
        this.petRepository = petRepository;
        this.userRepository = userRepository;
    }

    // ✅ Create Razorpay order using pet cost
    public String createOrder(Long petId) throws Exception {
        Pet pet = petRepository.findById(petId)
                .orElseThrow(() -> new Exception("Pet not found"));

        double cost = pet.getCost();
        if (cost <= 0) throw new Exception("Invalid pet cost");

        RazorpayClient client = new RazorpayClient(razorpayKey, razorpaySecret);

        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", (int) (cost * 100)); // amount in paise
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", "txn_" + petId);

        Order order = client.orders.create(orderRequest);
        return order.toString();
    }

    // ✅ Verify Razorpay signature
    public boolean verifyPayment(String orderId, String paymentId, String signature) {
        try {
            JSONObject attributes = new JSONObject();
            attributes.put("razorpay_order_id", orderId);
            attributes.put("razorpay_payment_id", paymentId);
            attributes.put("razorpay_signature", signature);

            Utils.verifyPaymentSignature(attributes, razorpaySecret);
            return true;
        } catch (Exception e) {
            System.out.println("❌ Signature verification failed: " + e.getMessage());
            return false;
        }
    }

    // ✅ Fix: handle adoption and persist correctly
    @Transactional
    public void finalizeAdoption(Long petId, Long userId) throws Exception {
        Pet pet = petRepository.findById(petId)
                .orElseThrow(() -> new Exception("Pet not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new Exception("User not found"));

        // Mark pet as adopted
        pet.setAdopted(true);
        petRepository.save(pet);

        // Add pet to user's adopted pets
        user.getAdoptedPets().add(pet);
        userRepository.save(user);
    }
}
