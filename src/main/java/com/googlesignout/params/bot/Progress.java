package com.googlesignout.params.bot;

import com.botmaker.bot.params.Param;
import java.util.List;
import com.googlesignout.plugins.com_github_botmakerdev.botmaker_sdk.Shapes;
import com.botmaker.sdk.api.params.Facts;

/**
 * Parameters of this bot. Each method is one, whole: its name, its type and, as what it returns, its
 * value on this computer. This file is never versioned; its starting copy is.
 */
@Param
@Facts
public class Progress {

    @Param.Shown(changes = Param.Changes.DURING_RUN)
    @GoogleSignOutParam(GoogleSignOutParam.Id.GOOGLE_ACCOUNTS)
    public List<Shapes.GoogleAccount> googleAccounts() {
        return List.of();
    }
}
