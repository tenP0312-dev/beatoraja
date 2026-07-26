package bms.player.beatoraja.play;

import bms.model.Mode;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BMSPlayerRuleTest {
    @Test
    void usesNativeBeatorajaRuleForSevenKeyPlay() {
        assertEquals(
                BMSPlayerRule.Beatoraja_7,
                BMSPlayerRule.getBMSPlayerRule(Mode.BEAT_7K)
        );
    }

    @Test
    void usesNativeBeatorajaRuleForDoublePlay() {
        assertEquals(
                BMSPlayerRule.Beatoraja_7,
                BMSPlayerRule.getBMSPlayerRule(Mode.BEAT_14K)
        );
    }
}
