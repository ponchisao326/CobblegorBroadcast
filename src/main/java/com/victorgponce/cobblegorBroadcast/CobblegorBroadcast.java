package com.victorgponce.cobblegorBroadcast;

import com.google.inject.Inject;
import com.velocitypowered.api.command.CommandManager;
import com.velocitypowered.api.command.CommandMeta;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.proxy.ProxyServer;
import com.victorgponce.cobblegorBroadcast.commands.BroadcastCommand;
import com.victorgponce.cobblegorBroadcast.services.BroadcastService;
import org.slf4j.Logger;

@Plugin(id = "cobblegorbroadcast", name = "CobblegorBroadcast", version = "1.0", url = "https://victorgponce.com", authors = {"Ponchisao326"})
public class CobblegorBroadcast {

    private final ProxyServer server;
    private final Logger logger;

    @Inject
    public CobblegorBroadcast(ProxyServer server, Logger logger) {
        this.server = server;
        this.logger = logger;
    }

    @Subscribe
    public void onProxyInitialization(ProxyInitializeEvent event) {
        // Instance the service
        BroadcastService broadcastService = new BroadcastService(server);

        // Instance the command and inject the service
        BroadcastCommand broadcastCommand = new BroadcastCommand(broadcastService);

        // Register the command
        CommandManager commandManager = server.getCommandManager();

        CommandMeta commandMeta = commandManager.metaBuilder("gbc")
                .aliases("alerta", "aviso")
                .plugin(this)
                .build();

        commandManager.register(commandMeta, broadcastCommand);

        logger.info("CobblegorBroadcast cargado correctamente.");
    }
}