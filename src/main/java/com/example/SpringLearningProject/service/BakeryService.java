package com.example.SpringLearningProject.service;

import com.example.SpringLearningProject.controller.req.CakeReq;
import org.springframework.http.ResponseEntity;


public interface BakeryService {

    public ResponseEntity<?> prepareCake(CakeReq tokenizeReq);

}
