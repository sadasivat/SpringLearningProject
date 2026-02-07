package com.example.SpringLearningProject.controller.resp;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class CakeResp {

    @NotBlank(message = "tokenRefNum can't be null")
    private String tokenRefNum;

    @NotBlank(message = "par can't be null")
    private String par;

    @NotBlank(message = "panLastFourDigits can't be null")
    private String panLastFourDigits;

    @NotBlank(message = "cardRefNum can't be null")
    private String cardRefNum;

    private String trId;

}
