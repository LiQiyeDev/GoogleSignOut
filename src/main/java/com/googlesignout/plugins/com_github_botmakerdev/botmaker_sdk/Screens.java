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
import com.botmaker.sdk.api.screens.ShapeField;
import com.botmaker.sdk.api.screens.Area;
import com.googlesignout.params.com_github_botmakerdev.botmaker_sdk.Game;
import com.botmaker.sdk.api.screens.Do;
import com.googlesignout.params.bot.Progress;
import com.botmaker.sdk.api.signin.Account;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
@SdkValue(SdkValue.Id.SCREEN_MAP)
public final class Screens {
    public static final class Accounts extends Screen {
        public final Mark passwordsAccountsTitle = Mark.of(Pictures.PASSWORDS_ACCOUNTS_TITLE);
        public final Button navigateUpArrow = Button.of(Pictures.NAVIGATE_UP_ARROW).free();
        public final Button accountRowIcon = Button.of(Pictures.ACCOUNT_ROW_ICON).free().repeated();
        public final Button addAccountPlus = Button
                .of(Pictures.ADD_ACCOUNT_PLUS)
                .never("adds a Google account, GoogleSignIn's work");
        public final Readout accounts2 = Readout
                .each(Pictures.ACCOUNT_ROW_ICON)
                .fields(ShapeField
                        .of(Shapes.GoogleAccount::email,
                                Readout.text(Area.of(Pictures.ACCOUNT_ROW_ICON, 1.388, -0.425, 11.0, 1.125))))
                .into(Progress::googleAccounts)
                .staleAfter(Duration.ofMillis(60000L));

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
        public final Mark googleTitle = Mark.of(Pictures.GOOGLE_TITLE);
        public final Button navigateUpArrow = Button.of(Pictures.NAVIGATE_UP_ARROW).free();
        public final Button removeAccountButton = Button.of(Pictures.REMOVE_ACCOUNT_BUTTON).free();
        public final Button accountSyncRow = Button.of(Pictures.ACCOUNT_SYNC_ROW).free();
        public final Button googleAccountRow = Button
                .of(Pictures.GOOGLE_ACCOUNT_ROW)
                .never("opens the account's web pages, whose close leads to a sign-in page Back cannot leave");

        @Override
        public Setup setup() {
            return Setup
                    .named("Account")
                    .allCut()
                    .alsoFrom(List
                            .of(Way
                                    .of(Screens.ACCOUNTS.accountRowIcon)
                                    .pick(Pick
                                            .where(Shapes.GoogleAccount::email,
                                                    com.botmaker.sdk.api.signin.Account::login))))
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
        public final Mark accountSyncTitle = Mark.of(Pictures.ACCOUNT_SYNC_TITLE);
        public final Button navigateUpArrow = Button.of(Pictures.NAVIGATE_UP_ARROW).free();
        public final Button moreOptionsDots = Button.of(Pictures.MORE_OPTIONS_DOTS).free();
        public final Button contactsSwitch = Button.of(Pictures.CONTACTS_SWITCH).never("a switch that changes what the account syncs");

        @Override
        public Setup setup() {
            return Setup
                    .named("Account sync")
                    .allCut()
                    .back(Screens.ACCOUNT_SYNC.navigateUpArrow)
                    .notes("Sync switches and the overflow menu only.")
                    .reached(Reached.SURVEYED)
                    .shot("screens/ACCOUNT_SYNC.png")
                    .takes(Duration.ofMillis(17600L))
                    .from(Screens.ACCOUNT.accountSyncRow);
        }
    }

    public static final AccountSync ACCOUNT_SYNC = new AccountSync();

    public static final class MoreOptions extends Screen {
        public final Mark syncNow3 = Mark.of(Pictures.SYNC_NOW);
        public final Hotkey keyEsc = Hotkey.of(Key.ESCAPE).free();

        @Override
        public Setup setup() {
            return Setup
                    .named("More options")
                    .allCut()
                    .back(Screens.MORE_OPTIONS.keyEsc)
                    .notes("Account sync's overflow menu: Sync now only; it closes the menu and syncs.")
                    .panelOf(Screens.ACCOUNT_SYNC)
                    .reached(Reached.SURVEYED)
                    .shot("screens/MORE_OPTIONS.png")
                    .takes(Duration.ofMillis(19500L))
                    .from(Screens.ACCOUNT_SYNC.moreOptionsDots);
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
                    .allCut()
                    .notes("Never entered by a run.")
                    .reached(Reached.SURVEYED)
                    .shot("screens/GOOGLE_ACCOUNT.png")
                    .takes(Duration.ofMillis(7400L))
                    .from(Screens.ACCOUNT.googleAccountRow);
        }
    }

    public static final GoogleAccount GOOGLE_ACCOUNT = new GoogleAccount();

    public static final class RemoveAccount extends Screen {
        public final Mark removeAccountTitle = Mark.of(Pictures.REMOVE_ACCOUNT_TITLE);
        public final Button removeCancel = Button.of(Pictures.REMOVE_CANCEL).free();
        public final Button removeConfirm = Button.of(Pictures.REMOVE_CONFIRM)
                .never("removes the Google account from the device; only the bot's own goal presses it");
        public final Do removeIt = Do.press(removeConfirm).serves(Goals.SIGNED_OUT);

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
