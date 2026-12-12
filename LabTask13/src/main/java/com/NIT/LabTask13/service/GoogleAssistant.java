package com.NIT.LabTask13.service;

import org.springframework.stereotype.Component;

@Component("googleAssistant")
public class GoogleAssistant implements VoiceAssistant {

    @Override
    public String voiceController() {
        return "Google Assistant: Switching on the smart light.";
    }
}
