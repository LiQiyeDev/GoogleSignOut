package com.googlesignout.params.bot;

import com.botmaker.bot.params.Param;
import com.botmaker.sdk.api.params.Facts;

/**
 * Parameters of this bot. Each method is one, whole: its name, its type and, as what it returns, its
 * value on this computer. This file is never versioned; its starting copy is.
 */
@Param
@Facts
public class Switches {

    @Param.Shown(changes = Param.Changes.DURING_RUN)
    @GoogleSignOutParam(GoogleSignOutParam.Id.AUTOMATICALLY_SYNC_APP_DATA)
    public boolean automaticallySyncAppData() {
        return false;
    }

    @Param.Shown(changes = Param.Changes.DURING_RUN)
    @GoogleSignOutParam(GoogleSignOutParam.Id.CONTACTS)
    public boolean contacts() {
        return false;
    }
}
