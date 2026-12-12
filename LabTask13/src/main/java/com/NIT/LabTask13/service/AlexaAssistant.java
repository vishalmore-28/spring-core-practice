package com.NIT.LabTask13.service;

import org.springframework.stereotype.Component;

@Component("alexaAssistant")
public class AlexaAssistant implements VoiceAssistant {

    @Override
    public String voiceController() {
        return "Alexa: Switching on the smart light.";
    }
}
