package fr.obscurfight.client.manager;

import club.minnced.discord.rpc.DiscordEventHandlers;
import club.minnced.discord.rpc.DiscordRPC;
import club.minnced.discord.rpc.DiscordRichPresence;
import net.minecraft.client.Minecraft;

public class DiscordManager {

    public DiscordManager() {
        DiscordRPC lib = DiscordRPC.INSTANCE;

        String applicationId = "781634214285672448";
        String steamId = "";

        DiscordEventHandlers handlers = new DiscordEventHandlers();
        lib.Discord_Initialize(applicationId, handlers, true, steamId);

        DiscordRichPresence presence = new DiscordRichPresence();
        presence.startTimestamp = System.currentTimeMillis() / 1000;
        presence.details = "PvP/Factions";
        presence.largeImageKey = "logo";
        presence.smallImageKey = "steve";
        presence.largeImageText = "www.obscurfight.net";
        presence.smallImageText = Minecraft.getMinecraft().getSession().getUsername();

        lib.Discord_UpdatePresence(presence);

        new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                DiscordRPC.INSTANCE.Discord_RunCallbacks();
                try {
                    if (Minecraft.getMinecraft().isSingleplayer()) {
                        presence.state = "Mode Solo";
                        presence.partySize = 0;
                        presence.partyMax = 0;
                        lib.Discord_UpdatePresence(presence);
                    } else if (!Minecraft.getMinecraft().isSingleplayer() && Minecraft.getMinecraft().theWorld != null
                            && Minecraft.getMinecraft().getNetHandler() != null) {
                        presence.state = "En jeu";
                        presence.partySize = Minecraft.getMinecraft().getNetHandler().getPlayerInfoMap().size();
                        presence.partyMax = Minecraft.getMinecraft().getNetHandler().currentServerMaxPlayers;
                        lib.Discord_UpdatePresence(presence);
                    } else {
                        presence.state = "Non-connecté";
                        presence.partySize = 0;
                        presence.partyMax = 0;
                        lib.Discord_UpdatePresence(presence);
                    }

                    Thread.sleep(4000L); // Maybe update presence only when updated
                } catch (InterruptedException ignored) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "RPC-Callback-Handler").start();
    }
}


