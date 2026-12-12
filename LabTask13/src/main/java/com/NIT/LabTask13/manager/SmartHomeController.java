package com.NIT.LabTask13.manager;

import com.NIT.LabTask13.service.VoiceAssistant;
import com.NIT.LabTask13.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class SmartHomeController {

    private VoiceAssistant voiceAssistant;

    @Autowired
    @Qualifier("googleAssistant")
    public void setVoiceAssistant(VoiceAssistant voiceAssistant) {
        this.voiceAssistant = BeanValidator.requireNonNull(voiceAssistant, "voiceAssistant");
    }

    public String switchOnLight() {
        return "Selected Assistant: Google Assistant | "
                + BeanValidator.requireNonNull(voiceAssistant, "voiceAssistant").voiceController();
    }
}
