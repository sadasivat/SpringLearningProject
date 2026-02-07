package com.example.SpringLearningProject.service.impl;

import com.example.SpringLearningProject.controller.req.CakeReq;
import com.example.SpringLearningProject.controller.resp.CakeResp;
import com.example.SpringLearningProject.service.BakeryService;
import com.example.SpringLearningProject.util.Utility;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Random;

@Service
public class BakeryServiceImpl implements BakeryService {

    private static final boolean stubEnabled = true;

    @Override
    public ResponseEntity<?> prepareCake(CakeReq tokenizeReq) {

        CakeResp resp = new CakeResp();

        if(stubEnabled) {
            String time = "" + System.currentTimeMillis();
            String tRef = "DNITHE3"+ time + time.substring(time.length() - 5);
            resp.setTokenRefNum(tRef);
            resp.setPanLastFourDigits("1008");

            String date = LocalDate.now().toString();
            date = date.replace("-", "");
            Random rnd = new Random();
            Integer n = 10000000 + rnd.nextInt(90000000);
            String par = "V" + date + time + n.toString();
            resp.setPar(par);

            resp.setCardRefNum("VM4MMC" + time + Utility.genRandomString(29));
            resp.setTrId("TRID12345");
        }

        return new ResponseEntity<>(resp, new HttpHeaders(), HttpStatus.CREATED);
    }
}
