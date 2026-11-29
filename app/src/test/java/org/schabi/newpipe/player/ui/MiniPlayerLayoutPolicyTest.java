package org.schabi.newpipe.player.ui;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.schabi.newpipe.player.PlayerType;

public class MiniPlayerLayoutPolicyTest {
    @Test
    public void miniPlayerBottomMatchesNavigationTop() {
        assertEquals(80, MiniPlayerLayoutPolicy.getBottomMargin(800, 720));
    }

    @Test
    public void unmeasuredParentDoesNotCreateNegativeMargin() {
        assertEquals(0, MiniPlayerLayoutPolicy.getBottomMargin(0, 40));
    }

    @Test
    public void mainPlayerUsesFloatingMiniPlayerWhenOpen() {
        assertTrue(MiniPlayerLayoutPolicy.shouldUseFloatingMiniPlayer(PlayerType.MAIN, true));
    }

    @Test
    public void closedOrBackgroundPlayersDoNotUseFloatingMiniPlayer() {
        assertFalse(MiniPlayerLayoutPolicy.shouldUseFloatingMiniPlayer(PlayerType.MAIN, false));
        assertFalse(MiniPlayerLayoutPolicy.shouldUseFloatingMiniPlayer(PlayerType.AUDIO, true));
        assertFalse(MiniPlayerLayoutPolicy.shouldUseFloatingMiniPlayer(null, true));
    }
}
