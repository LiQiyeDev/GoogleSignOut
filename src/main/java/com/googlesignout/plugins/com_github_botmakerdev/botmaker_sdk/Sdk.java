package com.googlesignout.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.GameVm;
import com.botmaker.sdk.api.bot.Launcher;
import com.botmaker.sdk.api.bot.Run;
import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.geometry.Size;
import com.botmaker.sdk.api.screens.Shades;
import java.util.List;

/**
 * Values com.github.BotMakerDev:botmaker-sdk keeps in step with its own windows.
 * <p>Written by BotMaker because this project had none, and <b>yours from that moment</b>:
 * it is never rewritten. BotMaker changes the expression a {@code @SdkValue} method returns and nothing else.
 */
public final class Sdk {
    @SdkValue(SdkValue.Id.RUN)
    public static Run run() {
        return Run.NONE;
    }

    @SdkValue(SdkValue.Id.SCREEN)
    public static Size screen() {
        return new Size(1080, 1920);
    }

    @SdkValue(SdkValue.Id.SHADES)
    public static Shades shades() {
        return Shades.of();
    }

    @SdkValue(SdkValue.Id.LAUNCH_TARGETS)
    public static List<Launcher> launchTargets() {
        return List
                .of(Launcher.of("emu-app:com.android.settings"), Launcher.of("emu-app:com.android.settings#accounts"));
    }

    @SdkValue(SdkValue.Id.VM)
    public static GameVm vm() {
        return GameVm.of("");
    }

    @SdkValue(SdkValue.Id.GUARD_WORDS)
    public static List<String> guardWords() {
        return List.of();
    }

    @SdkValue(SdkValue.Id.DENSITY)
    public static Integer density() {
        return 420;
    }

    private Sdk() {
    }
}
