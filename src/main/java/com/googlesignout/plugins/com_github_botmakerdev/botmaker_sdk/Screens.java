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
        public final Button internet = Button.of(Elements.INTERNET).free();
        public final Button airplaneMode = Button.of(Elements.AIRPLANE_MODE).never("a switch that changes a setting");
        public final Button hotspotTethering = Button.of(Elements.HOTSPOT_TETHERING).free();
        public final Button vpn = Button.of(Elements.VPN).free();
        public final Button privateDns = Button.of(Elements.PRIVATE_DNS).free();
        public final Button searchActionBarTwoPane = Button.of(Elements.SEARCH_ACTION_BAR_TWO_PANE).free();
        public final Button networkInternet = Button.of(Elements.NETWORK_INTERNET).free();
        public final Button connectedDevices = Button.of(Elements.CONNECTED_DEVICES).free();
        public final Button apps = Button.of(Elements.APPS).free();
        public final Button notifications = Button.of(Elements.NOTIFICATIONS).free();
        public final Button battery = Button.of(Elements.BATTERY).free();
        public final Button storage = Button.of(Elements.STORAGE).free();
        public final Button soundVibration = Button.of(Elements.SOUND_VIBRATION).free();
        public final Button display = Button.of(Elements.DISPLAY).free();
        public final Button wallpaperStyle = Button.of(Elements.WALLPAPER_STYLE).free();
        public final Button accessibility = Button.of(Elements.ACCESSIBILITY).free();
        public final Button security = Button.of(Elements.SECURITY).free();
        public final Button privacy = Button.of(Elements.PRIVACY).free();
        public final Button location = Button.of(Elements.LOCATION).free();
        public final Button safetyEmergency = Button.of(Elements.SAFETY_EMERGENCY).free();
        public final Button passwordsAccounts = Button.of(Elements.PASSWORDS_ACCOUNTS).free();
        public final Button google = Button.of(Elements.GOOGLE).free();
        public final Button system = Button.of(Elements.SYSTEM).free();
        public final Button aboutPhone = Button.of(Elements.ABOUT_PHONE).free();

        @Override
        public Setup setup() {
            return Setup.named("Home").start();
        }
    }

    public static final Home HOME = new Home();

    public static final class Search extends Screen {
        public final Mark searchHint = Mark.of(Pictures.SEARCH_HINT);
        public final Button navigateUp = Button.of(Elements.NAVIGATE_UP).free();
        public final Button searchSrcText = Button.of(Elements.SEARCH_SRC_TEXT).free();
        public final Button moreOptions = Button.of(Elements.MORE_OPTIONS).tried().free();

        @Override
        public Setup setup() {
            return Setup
                    .named("SEARCH")
                    .notes(
                            "moreOptions: Changes holding \"Clear history\" shown; \"Navigate up\" hidden; #search_src_text hidden; \"More options\" hidden")
                    .from(Screens.HOME.searchActionBarTwoPane);
        }
    }

    public static final Search SEARCH = new Search();

    private Screens() {
    }
}
