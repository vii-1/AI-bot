package com.vedant.callbot.service;

import com.vedant.callbot.dto.CallRequest;
import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Call;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URI;

@Service
public class CallService {

    @Value("${twilio.account.sid}")
    private String accountSid;

    @Value("${twilio.auth.token}")
    private String authToken;

    @Value("${twilio.phone.number}")
    private String twilioNumber;

    public String makeCall(CallRequest request) {

        Twilio.init(accountSid, authToken);

        Call call = Call.creator(
                new PhoneNumber(request.getPhoneNumber()),
                new PhoneNumber(twilioNumber),
                URI.create("http://demo.twilio.com/docs/voice.xml")
        ).create();

        return "Call initiated. SID: " + call.getSid();
    }
}
