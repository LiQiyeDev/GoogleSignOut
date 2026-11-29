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
    public static final Element INTERNET = Element.byHolding(Texts.INTERNET);
    public static final Element AIRPLANE_MODE = Element.byHolding(Texts.AIRPLANE_MODE);
    public static final Element HOTSPOT_TETHERING = Element.byHolding(Texts.HOTSPOT_TETHERING);
    public static final Element VPN = Element.byHolding(Texts.VPN);
    public static final Element PRIVATE_DNS = Element.byHolding(Texts.PRIVATE_DNS);
    public static final Element SEARCH_ACTION_BAR_TWO_PANE = Element.byId("search_action_bar_two_pane");
    public static final Element NETWORK_INTERNET = Element.byHolding(Texts.NETWORK_INTERNET);
    public static final Element CONNECTED_DEVICES = Element.byHolding(Texts.CONNECTED_DEVICES);
    public static final Element APPS = Element.byHolding(Texts.APPS);
    public static final Element NOTIFICATIONS = Element.byHolding(Texts.NOTIFICATIONS);
    public static final Element BATTERY = Element.byHolding(Texts.BATTERY);
    public static final Element STORAGE = Element.byHolding(Texts.STORAGE);
    public static final Element SOUND_VIBRATION = Element.byHolding(Texts.SOUND_VIBRATION);
    public static final Element DISPLAY = Element.byHolding(Texts.DISPLAY);
    public static final Element WALLPAPER_STYLE = Element.byHolding(Texts.WALLPAPER_STYLE);
    public static final Element ACCESSIBILITY = Element.byHolding(Texts.ACCESSIBILITY);
    public static final Element SECURITY = Element.byHolding(Texts.SECURITY);
    public static final Element PRIVACY = Element.byHolding(Texts.PRIVACY);
    public static final Element LOCATION = Element.byHolding(Texts.LOCATION);
    public static final Element SAFETY_EMERGENCY = Element.byHolding(Texts.SAFETY_EMERGENCY);
    public static final Element PASSWORDS_ACCOUNTS = Element.byHolding(Texts.PASSWORDS_ACCOUNTS);
    public static final Element GOOGLE = Element.byHolding(Texts.GOOGLE);
    public static final Element SYSTEM = Element.byHolding(Texts.SYSTEM);
    public static final Element ABOUT_PHONE = Element.byHolding(Texts.ABOUT_PHONE);
    public static final Element NAVIGATE_UP = Element.byLabel(Texts.NAVIGATE_UP);
    public static final Element SEARCH_SRC_TEXT = Element.byId("search_src_text");
    public static final Element MORE_OPTIONS = Element.byLabel(Texts.MORE_OPTIONS);
    public static final Element ACCOUNTS_FOR_OWNER = Element.byId("title").text(Texts.ACCOUNTS_FOR_OWNER)
            .shot("elements/accounts_for_owner.png");
    public static final Element ADD_ACCOUNT = Element.byHolding(Texts.ADD_ACCOUNT).shot("elements/add_account.png");
    public static final Element SWITCH_WIDGET = Element.byId("switch_widget").shot("elements/switch_widget.png");
    public static final Element BUTTON = Element.byId("button").shot("elements/button.png");
    public static final Element INFO_SECURITY_PERSONALIZATION = Element.byId("summary")
            .text(Texts.INFO_SECURITY_PERSONALIZATION).shot("elements/info_security_personalization.png");
    public static final Element ACCOUNT_SYNC = Element.byHolding(Texts.ACCOUNT_SYNC).shot("elements/account_sync.png");
    public static final Element GOOGLE_ACCOUNT = Element.byHolding(Texts.GOOGLE_ACCOUNT)
            .shot("elements/google_account.png");
    public static final Element CONTACTS = Element.byHolding(Texts.CONTACTS).shot("elements/contacts.png");
    public static final Element SYNC_NOW = Element.byHolding(Texts.SYNC_NOW).shot("elements/sync_now.png");
    public static final Element BUTTON2 = Element.byId("button2").shot("elements/button2.png");
    public static final Element BUTTON1 = Element.byId("button1").shot("elements/button1.png");

    private Elements() {
    }
}
