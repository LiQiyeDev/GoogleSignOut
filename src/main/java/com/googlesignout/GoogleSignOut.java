package com.googlesignout;

import com.botmaker.sdk.api.bot.Bot;
import com.googlesignout.plugins.com_github_botmakerdev.botmaker_sdk.Sdk;
import com.googlesignout.params.com_github_botmakerdev.botmaker_sdk.Running;
import com.googlesignout.params.com_github_botmakerdev.botmaker_sdk.Game;
import com.googlesignout.params.com_github_botmakerdev.botmaker_sdk.Settings;

/**
 * Your project.
 *
 * <p>BotMaker wrote this file once, when the project was created, and will never touch it
 * again. Every line of it is yours — rename it, split it up, throw it away.
 *
 * <p>This is a plain Java project: it has a pom, a source folder and this main(). To make it
 * a bot, add the BotMaker SDK from <b>Project ▸ Manage Plugins</b> — it is a plugin like any
 * other, and installing it brings the palette, the pictures, the capture tools and the rest.
 */
public class GoogleSignOut {

    public static void main(String[] args) {
        Bot.run(Sdk.class, Running.class, Game.class, Settings.class);
    }
}
