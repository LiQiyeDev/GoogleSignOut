package com.googlesignout.params.bot;

import com.botmaker.bot.params.Param;

/**
 * Parameters of this bot. Each method is one, whole: its name, its type and, as what it returns, its
 * value on this computer. This file is never versioned; its starting copy is.
 */
@Param
public class GoogleAccount {

    @Param.Shown(changes = Param.Changes.DURING_RUN)
    public String login() {
        return "";
    }
}
