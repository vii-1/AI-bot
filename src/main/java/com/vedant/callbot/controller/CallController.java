package com.vedant.callbot.controller;

import com.vedant.callbot.dto.CallRequest;
import com.vedant.callbot.service.CallService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CallController {

    @Autowired
    private CallService callService;

    @PostMapping("/call")
    public String call(@RequestBody CallRequest request) {
        return callService.makeCall(request);
    }
}
