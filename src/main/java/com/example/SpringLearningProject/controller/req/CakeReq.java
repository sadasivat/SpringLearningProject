package com.example.SpringLearningProject.controller.req;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CakeReq {

    @NotBlank(message = "merchantId should be present")
    private String merchantId;

    @Size(min=0, max=128, message="authRef should be in the range 0 to 128")
    private String authRefNum;

    @Valid
    private EncryptedData encryptedData;

    @Data
    public static class EncryptedData {

        @NotBlank(message = "cardNum can not be empty")
        String cardNum;

        @NotBlank(message = "expiry can not be empty")
        String expiry;
    }
}
