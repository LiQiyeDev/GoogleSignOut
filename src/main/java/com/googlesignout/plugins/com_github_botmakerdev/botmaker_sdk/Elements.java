package com.googlesignout.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.screens.Element;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.ELEMENTS)
public final class Elements {
    public static final Element MAIN_CONTENT_SCROLLABLE_CONTAINE = Element.byId("main_content_scrollable_container")
            .shot("elements/main_content_scrollable_containe.png");

    private Elements() {
    }
}
