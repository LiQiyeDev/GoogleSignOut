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
    public static final ImageTemplate REMOVE_ACCOUNT_TITLE = new ImageTemplate("images/remove_account_title.png").at(new Rect(130, 735, 430, 60));
    public static final ImageTemplate PASSWORDS_ACCOUNTS_TITLE = new ImageTemplate(
            "images/passwords_accounts_title.png").at(new Rect(60, 290, 560, 230));
    public static final ImageTemplate NAVIGATE_UP_ARROW = new ImageTemplate("images/navigate_up_arrow.png")
            .at(new Rect(50, 50, 50, 50));
    public static final ImageTemplate ACCOUNT_ROW_ICON = new ImageTemplate("images/account_row_icon.png")
            .at(new Rect(64, 1412, 80, 80));
    public static final ImageTemplate ADD_ACCOUNT_PLUS = new ImageTemplate("images/add_account_plus.png")
            .at(new Rect(70, 1812, 50, 50));
    public static final ImageTemplate GOOGLE_TITLE = new ImageTemplate("images/google_title.png")
            .at(new Rect(60, 310, 310, 100));
    public static final ImageTemplate REMOVE_ACCOUNT_BUTTON = new ImageTemplate("images/remove_account_button.png")
            .at(new Rect(350, 1272, 380, 100));
    public static final ImageTemplate ACCOUNT_SYNC_ROW = new ImageTemplate("images/account_sync_row.png")
            .at(new Rect(60, 1050, 480, 110));
    public static final ImageTemplate GOOGLE_ACCOUNT_ROW = new ImageTemplate("images/google_account_row.png")
            .at(new Rect(60, 840, 520, 110));
    public static final ImageTemplate REMOVE_CANCEL = new ImageTemplate("images/remove_cancel.png")
            .at(new Rect(480, 1015, 145, 60));
    public static final ImageTemplate REMOVE_CONFIRM = new ImageTemplate("images/remove_confirm.png")
            .at(new Rect(660, 1015, 300, 60));
    public static final ImageTemplate ACCOUNT_SYNC_TITLE = new ImageTemplate("images/account_sync_title.png")
            .at(new Rect(60, 310, 570, 95));
    public static final ImageTemplate MORE_OPTIONS_DOTS = new ImageTemplate("images/more_options_dots.png")
            .at(new Rect(995, 40, 60, 75));
    public static final ImageTemplate CONTACTS_SWITCH = new ImageTemplate("images/contacts_switch.png")
            .at(new Rect(885, 910, 160, 80));
    public static final ImageTemplate SYNC_NOW = new ImageTemplate("images/sync_now.png")
            .at(new Rect(592, 50, 192, 54));

    private Pictures() {
    }
}
