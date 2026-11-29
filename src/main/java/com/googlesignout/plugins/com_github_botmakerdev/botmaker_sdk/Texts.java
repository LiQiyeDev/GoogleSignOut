package com.googlesignout.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.text.Words;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.TEXTS)
public final class Texts {
    public static final Words INTERNET = Words.of("Internet");
    public static final Words AIRPLANE_MODE = Words.of("Airplane mode");
    public static final Words HOTSPOT_TETHERING = Words.of("Hotspot & tethering");
    public static final Words VPN = Words.of("VPN");
    public static final Words PRIVATE_DNS = Words.of("Private DNS");
    public static final Words NETWORK_INTERNET = Words.of("Network & internet");
    public static final Words CONNECTED_DEVICES = Words.of("Connected devices");
    public static final Words APPS = Words.of("Apps");
    public static final Words NOTIFICATIONS = Words.of("Notifications");
    public static final Words BATTERY = Words.of("Battery");
    public static final Words STORAGE = Words.of("Storage");
    public static final Words SOUND_VIBRATION = Words.of("Sound & vibration");
    public static final Words DISPLAY = Words.of("Display");
    public static final Words WALLPAPER_STYLE = Words.of("Wallpaper & style");
    public static final Words ACCESSIBILITY = Words.of("Accessibility");
    public static final Words SECURITY = Words.of("Security");
    public static final Words PRIVACY = Words.of("Privacy");
    public static final Words LOCATION = Words.of("Location");
    public static final Words SAFETY_EMERGENCY = Words.of("Safety & emergency");
    public static final Words PASSWORDS_ACCOUNTS = Words.of("Passwords & accounts");
    public static final Words GOOGLE = Words.of("Google");
    public static final Words SYSTEM = Words.of("System");
    public static final Words ABOUT_PHONE = Words.of("About phone");
    public static final Words NAVIGATE_UP = Words.of("Navigate up");
    public static final Words MORE_OPTIONS = Words.of("More options");
    public static final Words ACCOUNTS_FOR_OWNER = Words.of("Accounts for Owner");
    public static final Words ADD_ACCOUNT = Words.of("Add account");
    public static final Words INFO_SECURITY_PERSONALIZATION = Words.of("Info, security & personalization");
    public static final Words ACCOUNT_SYNC = Words.of("Account sync");
    public static final Words GOOGLE_ACCOUNT = Words.of("Google Account");
    public static final Words CONTACTS = Words.of("Contacts");
    public static final Words SYNC_NOW = Words.of("Sync now");

    private Texts() {
    }
}
