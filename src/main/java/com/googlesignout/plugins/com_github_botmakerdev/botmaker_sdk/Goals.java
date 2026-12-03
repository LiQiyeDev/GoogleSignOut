package com.googlesignout.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.plan.Goal;
import com.botmaker.sdk.api.signin.Accounts;
import com.botmaker.sdk.api.signin.Account;
import com.botmaker.sdk.api.screens.Condition;
import com.botmaker.sdk.api.plan.Need;
import com.googlesignout.params.bot.Progress;
import com.botmaker.sdk.api.signin.GoogleAccount;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.GOALS)
public final class Goals {
    public static final Goal SIGNED_OUT = Goal.of(Condition.not(Need.when(Progress::googleAccounts).has(Shapes.GoogleAccount::email, GoogleAccount::login)));

    private Goals() {
    }
}
