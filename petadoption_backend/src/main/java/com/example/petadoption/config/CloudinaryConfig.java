package com.example.petadoption.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", "dcxcla7bw",       // ✅ your cloud name
                "api_key", "969368821264886",    // ✅ your API key
                "api_secret", "TTvsVwt74QRk0Ju6EDhk2qGpt3U", // ✅ your API secret
                "secure", true
        ));
    }
}
