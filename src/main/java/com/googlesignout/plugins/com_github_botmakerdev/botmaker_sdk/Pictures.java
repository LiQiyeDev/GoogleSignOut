package com.googlesignout.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.vision.ImageTemplate;
import com.botmaker.sdk.api.geometry.Rect;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.PICTURES)
public final class Pictures {
    public static final ImageTemplate SEARCH_HINT = new ImageTemplate("images/search_hint.png")
            .at(new Rect(99, 27, 200, 41));
    public static final ImageTemplate GOOGLE_ACCOUNT_TITLE = new ImageTemplate("images/google_account_title.png")
            .at(new Rect(55, 17, 170, 36));
    public static final ImageTemplate GOOGLE_ACCOUNT_CLOSE = new ImageTemplate("images/google_account_close.png")
            .at(new Rect(12, 17, 32, 36));
    public static final ImageTemplate REMOVE_ACCOUNT_TITLE = new ImageTemplate("images/remove_account_title.png")
            .at(new Rect(450, 848, 250, 44));

    private Pictures() {
    }
}
