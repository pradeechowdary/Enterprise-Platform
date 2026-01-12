package com.enterprise.voice;

import com.enterprise.voice.model.CallSession;
import com.enterprise.voice.service.VoiceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Tests the voice service flows.  Ensures sessions are created and prompts
 * return expected values.
 */
@DataJpaTest
@Import(VoiceService.class)
class VoiceServiceTest {
    @Autowired
    private VoiceService voiceService;

    @Test
    void startCallAndHandleInput() {
        CallSession session = voiceService.startCall("+15550000000");
        assertNotNull(session.getSessionId());
        String prompt = voiceService.handleInput(session.getSessionId(), "1");
        assertEquals("Your account balance is $100. Press 9 to end call.", prompt);
    }
}
