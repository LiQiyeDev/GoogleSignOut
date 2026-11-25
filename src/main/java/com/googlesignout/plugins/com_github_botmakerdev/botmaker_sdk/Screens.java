package com.googlesignout.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.screens.Screen;
import com.botmaker.sdk.api.screens.Setup;
import com.botmaker.sdk.api.screens.Mark;
import com.botmaker.sdk.api.screens.Button;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.SCREEN_MAP)
public final class Screens {
    public static final class Home extends Screen {
        public final Mark mainContentScrollableContainer = Mark.of(Elements.MAIN_CONTENT_SCROLLABLE_CONTAINE);
        public final Button internet = Button.of(Elements.INTERNET);
        public final Button airplaneMode = Button.of(Elements.AIRPLANE_MODE);
        public final Button hotspotTethering = Button.of(Elements.HOTSPOT_TETHERING);
        public final Button vpn = Button.of(Elements.VPN);
        public final Button privateDns = Button.of(Elements.PRIVATE_DNS);
        public final Button searchActionBarTwoPane = Button.of(Elements.SEARCH_ACTION_BAR_TWO_PANE);
        public final Button networkInternet = Button.of(Elements.NETWORK_INTERNET);
        public final Button connectedDevices = Button.of(Elements.CONNECTED_DEVICES);
        public final Button apps = Button.of(Elements.APPS);
        public final Button notifications = Button.of(Elements.NOTIFICATIONS);
        public final Button battery = Button.of(Elements.BATTERY);
        public final Button storage = Button.of(Elements.STORAGE);
        public final Button soundVibration = Button.of(Elements.SOUND_VIBRATION);
        public final Button display = Button.of(Elements.DISPLAY);
        public final Button wallpaperStyle = Button.of(Elements.WALLPAPER_STYLE);
        public final Button accessibility = Button.of(Elements.ACCESSIBILITY);
        public final Button security = Button.of(Elements.SECURITY);
        public final Button privacy = Button.of(Elements.PRIVACY);
        public final Button location = Button.of(Elements.LOCATION);
        public final Button safetyEmergency = Button.of(Elements.SAFETY_EMERGENCY);
        public final Button passwordsAccounts = Button.of(Elements.PASSWORDS_ACCOUNTS);
        public final Button google = Button.of(Elements.GOOGLE);
        public final Button system = Button.of(Elements.SYSTEM);
        public final Button aboutPhone = Button.of(Elements.ABOUT_PHONE);

        @Override
        public Setup setup() {
            return Setup.named("Home").start();
        }
    }

    public static final Home HOME = new Home();

    private Screens() {
    }
}
