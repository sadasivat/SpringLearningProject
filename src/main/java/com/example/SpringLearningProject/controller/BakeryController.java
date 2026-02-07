package com.example.SpringLearningProject.controller;

import com.example.SpringLearningProject.controller.req.CakeReq;
import com.example.SpringLearningProject.service.BakeryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/v1")
public class BakeryController {

    @Autowired
    BakeryService bakeryService;

    @GetMapping("/initiate/{var}")
    @Operation(summary = "Initiate API", responses = {
            @ApiResponse(responseCode="200", description = "User Initiated Successfully"),
            @ApiResponse(responseCode = "400", description = "Not Found"),
            @ApiResponse(responseCode="404", description = "Invalid Input"),
    })
    public ResponseEntity<?> initiateAPI(@RequestParam(name = "data") String data,
                                         @PathVariable(name = "var") String var){ //,
                                         //@RequestBody Object obj) {


        return new ResponseEntity<>("Sucessful", HttpStatus.OK);
    }

    @PostMapping("/cake")
    public ResponseEntity<?> prepareCake(@Valid @RequestBody CakeReq cakeReq) {
        return bakeryService.prepareCake(cakeReq);
    }
}
