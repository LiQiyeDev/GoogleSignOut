package com.googlesignout.plugins.com_github_botmakerdev.botmaker_sdk;

import com.botmaker.sdk.api.bot.GameVm;
import com.botmaker.sdk.api.bot.Launcher;
import com.botmaker.sdk.api.bot.Run;
import com.botmaker.sdk.api.bot.SdkValue;
import com.botmaker.sdk.api.geometry.Size;
import com.botmaker.sdk.api.screens.Shades;
import java.util.List;
import com.botmaker.sdk.api.bot.Rotation;
import com.botmaker.sdk.api.bot.ReferenceVersion;
import com.botmaker.sdk.api.bot.Renderer;
import com.botmaker.sdk.api.bot.GameVersion;
import com.botmaker.sdk.api.bot.GameUpdates;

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
                .of(Launcher.of("emu-app:com.android.settings#accounts"), Launcher.of("emu-app:com.android.settings"));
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

    @SdkValue(SdkValue.Id.LOCALE)
    public static String locale() {
        return "en-US";
    }

    @SdkValue(SdkValue.Id.FONT_SCALE)
    public static Double fontScale() {
        return 1.0;
    }

    @SdkValue(SdkValue.Id.DARK_THEME)
    public static Boolean darkTheme() {
        return true;
    }

    @SdkValue(SdkValue.Id.ROTATION)
    public static Rotation rotation() {
        return Rotation.PORTRAIT;
    }

    @SdkValue(SdkValue.Id.ANIMATIONS)
    public static Double animations() {
        return 1.0;
    }

    @SdkValue(SdkValue.Id.CLOCK_24H)
    public static Boolean clock24h() {
        return false;
    }

    @SdkValue(SdkValue.Id.REFERENCE_DEVICE)
    public static ReferenceVersion referenceDevice() {
        return ReferenceVersion.ANDROID_34_V1;
    }

    @SdkValue(SdkValue.Id.RENDERER)
    public static Renderer renderer() {
        return Renderer.EXACT;
    }

    @SdkValue(SdkValue.Id.MAPPED_ON)
    public static List<GameVersion> mappedOn() {
        return List.of(GameVersion.of("com.android.settings", 34L, "14"));
    }

    @SdkValue(SdkValue.Id.GAME_UPDATES)
    public static GameUpdates gameUpdates() {
        return GameUpdates.FOLLOWS_LATEST;
    }

    private Sdk() {
    }
}
