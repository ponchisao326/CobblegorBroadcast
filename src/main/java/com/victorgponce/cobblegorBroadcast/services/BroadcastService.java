package com.victorgponce.cobblegorBroadcast.services;

import com.velocitypowered.api.proxy.ProxyServer;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

public class BroadcastService {

    private final ProxyServer server;
    private final MiniMessage mm;

    // Injection by constructor
    public BroadcastService(ProxyServer server) {
        this.server = server;
        this.mm = MiniMessage.miniMessage();
    }

    public void enviarAnuncioGlobal(String mensajeRaw) {
        // We define the view, using modern tags: <red>, <bold>, <rainbow>, etc.
        String formato = "<dark_gray>[<red><bold>AVISO<reset><dark_gray>] <white>" + mensajeRaw;

        // Parse the string to an adventure component
        Component mensajeFinal = mm.deserialize(formato);

        // Sending Logic
        server.getAllPlayers().forEach(player -> {
            player.sendMessage(mensajeFinal);
        });

        // Console log
        server.getConsoleCommandSource().sendMessage(mensajeFinal);
    }
}