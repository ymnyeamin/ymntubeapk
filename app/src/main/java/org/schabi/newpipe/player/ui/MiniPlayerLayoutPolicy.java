package org.schabi.newpipe.player.ui;

import org.schabi.newpipe.player.PlayerType;

public final class MiniPlayerLayoutPolicy {
    private MiniPlayerLayoutPolicy() {
    }

    public static int getBottomMargin(final int parentHeight, final int navigationTop) {
        return Math.max(0, parentHeight - navigationTop);
    }

    public static boolean shouldUseFloatingMiniPlayer(final PlayerType playerType,
                                                      final boolean playerOpen) {
        return playerOpen && playerType == PlayerType.MAIN;
    }
}
