package com.googlesignout.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.screens.Screen;
import com.botmaker.sdk.api.screens.Setup;
import com.botmaker.sdk.api.screens.Mark;
import com.botmaker.sdk.api.screens.Button;
import com.botmaker.sdk.api.screens.Readout;
import com.googlesignout.params.bot.Switches;
import java.time.Duration;
import com.botmaker.sdk.api.screens.Reached;
import java.util.List;
import com.botmaker.sdk.api.screens.Way;
import com.botmaker.sdk.api.screens.Pick;
import com.botmaker.sdk.api.screens.Order;
import com.botmaker.sdk.api.screens.Hotkey;
import com.botmaker.sdk.api.input.Key;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.SCREEN_MAP)
public final class Screens {
    public static final class Accounts extends Screen {
        public final Mark accountsForOwner = Mark.of(Elements.ACCOUNTS_FOR_OWNER);
        public final Button automaticallySyncAppData = Button
                .of(Elements.SWITCH_WIDGET)
                .never("a switch that changes a setting");
        public final Readout automaticallySyncAppDataOn = Readout
                .checked(Elements.SWITCH_WIDGET)
                .into(Switches::automaticallySyncAppData);
        public final Mark passwordsAccountsTitle = Mark.of(Pictures.PASSWORDS_ACCOUNTS_TITLE);
        public final Button navigateUpArrow = Button.of(Pictures.NAVIGATE_UP_ARROW);
        public final Button accountRowIcon = Button.of(Pictures.ACCOUNT_ROW_ICON).free().repeated();
        public final Button addAccountPlus = Button
                .of(Pictures.ADD_ACCOUNT_PLUS)
                .never("adds a Google account, GoogleSignIn's work");

        @Override
        public Setup setup() {
            return Setup
                    .named("Accounts")
                    .back(Screens.ACCOUNTS.navigateUpArrow)
                    .notes(
                            "The device's accounts list. Its Add account belongs to GoogleSignIn, and its row for an account shows the user's address.")
                    .reached(Reached.SURVEYED)
                    .shot("screens/ACCOUNTS.png")
                    .start();
        }
    }

    public static final Accounts ACCOUNTS = new Accounts();

    public static final class Account extends Screen {
        public final Mark infoSecurityPersonalization = Mark.of(Elements.INFO_SECURITY_PERSONALIZATION);
        public final Button accountSync = Button.of(Elements.ACCOUNT_SYNC).free();
        public final Button googleAccount = Button
                .of(Elements.GOOGLE_ACCOUNT)
                .never("opens the account's web pages, whose close leads to a sign-in page Back cannot leave");
        public final Mark googleTitle = Mark.of(Pictures.GOOGLE_TITLE);
        public final Button navigateUpArrow = Button.of(Pictures.NAVIGATE_UP_ARROW);
        public final Button removeAccountButton = Button.of(Pictures.REMOVE_ACCOUNT_BUTTON).free();
        public final Button accountSyncRow = Button.of(Pictures.ACCOUNT_SYNC_ROW).free();
        public final Button googleAccountRow = Button.of(Pictures.GOOGLE_ACCOUNT_ROW)
                .never("opens the account's web pages, whose close leads to a sign-in page Back cannot leave");

        @Override
        public Setup setup() {
            return Setup
                    .named("Account")
                    .allCut()
                    .alsoFrom(List.of(Way.of(Screens.ACCOUNTS.accountRowIcon).pick(Pick.nth(1, Order.NORTH))))
                    .back(Screens.ACCOUNT.navigateUpArrow)
                    .notes("Remove account opens its confirm dialog; Account sync its sync switches; Google Account the web pages.")
                    .reached(Reached.SURVEYED)
                    .shot("screens/ACCOUNT.png")
                    .takes(Duration.ofMillis(2100L))
                    .after(Screens.ACCOUNTS);
        }
    }

    public static final Account ACCOUNT = new Account();

    public static final class AccountSync extends Screen {
        public final Button contacts = Button
                .of(Elements.SWITCH_WIDGET)
                .never("a switch that changes what the account syncs");
        public final Readout contactsOn = Readout.checked(Elements.SWITCH_WIDGET).into(Switches::contacts);
        public final Button moreOptions = Button.of(Elements.MORE_OPTIONS).free();
        public final Button navigateUp = Button.of(Elements.NAVIGATE_UP).free();
        public final Mark contacts2 = Mark.of(Elements.CONTACTS);
        public final Mark accountSyncTitle = Mark.of(Pictures.ACCOUNT_SYNC_TITLE);
        public final Button navigateUpArrow = Button.of(Pictures.NAVIGATE_UP_ARROW).free();
        public final Button moreOptionsDots = Button.of(Pictures.MORE_OPTIONS_DOTS).free();
        public final Button contactsSwitch = Button.of(Pictures.CONTACTS_SWITCH).never("a switch that changes what the account syncs");

        @Override
        public Setup setup() {
            return Setup
                    .named("Account sync")
                    .allCut()
                    .alsoFrom(List.of(Way.of(Screens.ACCOUNT.accountSyncRow)))
                    .back(Screens.ACCOUNT_SYNC.navigateUpArrow)
                    .notes("Sync switches and the overflow menu only.")
                    .reached(Reached.SURVEYED)
                    .shot("screens/ACCOUNT_SYNC.png")
                    .takes(Duration.ofMillis(17600L))
                    .from(Screens.ACCOUNT.accountSync);
        }
    }

    public static final AccountSync ACCOUNT_SYNC = new AccountSync();

    public static final class MoreOptions extends Screen {
        public final Mark syncNow = Mark.of(Elements.SYNC_NOW);
        public final Button syncNow2 = Button.of(Elements.SYNC_NOW).free();
        public final Mark syncNow3 = Mark.of(Pictures.SYNC_NOW);
        public final Hotkey keyEsc = Hotkey.of(Key.ESCAPE).leaving();

        @Override
        public Setup setup() {
            return Setup
                    .named("More options")
                    .allCut()
                    .alsoFrom(List.of(Way.of(Screens.ACCOUNT_SYNC.moreOptionsDots)))
                    .back(Screens.MORE_OPTIONS.syncNow2)
                    .notes("Account sync's overflow menu: Sync now only; it closes the menu and syncs.")
                    .panelOf(Screens.ACCOUNT_SYNC)
                    .reached(Reached.SURVEYED)
                    .shot("screens/MORE_OPTIONS.png")
                    .takes(Duration.ofMillis(19500L))
                    .from(Screens.ACCOUNT_SYNC.moreOptions);
        }
    }

    public static final MoreOptions MORE_OPTIONS = new MoreOptions();

    public static final class GoogleAccount extends Screen {
        public final Mark googleAccountTitle = Mark.of(Pictures.GOOGLE_ACCOUNT_TITLE);
        public final Button googleAccountClose = Button.of(Pictures.GOOGLE_ACCOUNT_CLOSE)
                .never("opens Google's web sign-in page (MinuteMaid), which Back cannot leave");

        @Override
        public Setup setup() {
            return Setup
                    .named("Google Account")
                    .notes("Never entered by a run.")
                    .reached(Reached.SURVEYED)
                    .takes(Duration.ofMillis(7400L))
                    .shot("screens/GOOGLE_ACCOUNT.png")
                    .allCut()
                    .from(Screens.ACCOUNT.googleAccount);
        }
    }

    public static final GoogleAccount GOOGLE_ACCOUNT = new GoogleAccount();

    public static final class RemoveAccount extends Screen {
        public final Mark removeAccountTitle = Mark.of(Pictures.REMOVE_ACCOUNT_TITLE);
        public final Button removeCancel = Button.of(Pictures.REMOVE_CANCEL);
        public final Button removeConfirm = Button.of(Pictures.REMOVE_CONFIRM)
                .never("removes the Google account from the device; only the bot's own goal presses it");

        @Override
        public Setup setup() {
            return Setup
                    .named("Remove account?")
                    .allCut()
                    .back(Screens.REMOVE_ACCOUNT.removeCancel)
                    .notes("Confirm or cancel the removal.")
                    .panelOf(Screens.ACCOUNT)
                    .reached(Reached.SURVEYED)
                    .shot("screens/REMOVE_ACCOUNT.png")
                    .takes(Duration.ofMillis(6600L))
                    .from(Screens.ACCOUNT.removeAccountButton);
        }
    }

    public static final RemoveAccount REMOVE_ACCOUNT = new RemoveAccount();

    private Screens() {
    }
}
