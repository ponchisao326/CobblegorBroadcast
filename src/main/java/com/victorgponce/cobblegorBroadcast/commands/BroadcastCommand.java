package com.victorgponce.cobblegorBroadcast.commands;

import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.command.CommandSource;
import com.victorgponce.cobblegorBroadcast.services.BroadcastService;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;

import java.util.List;

public class BroadcastCommand implements SimpleCommand {

    private final BroadcastService broadcastService;

    // Receive the service on the constructor
    public BroadcastCommand(BroadcastService broadcastService) {
        this.broadcastService = broadcastService;
    }

    @Override
    public void execute(Invocation invocation) {
        CommandSource source = invocation.source();
        String[] args = invocation.arguments();

        // Validation
        if (args.length == 0) {
            source.sendMessage(Component.text("Uso: /gbc <mensaje>", NamedTextColor.RED));
            return;
        }

        // Prepare data
        String mensajeUnido = String.join(" ", args);

        // Delegate logic to the service
        broadcastService.enviarAnuncioGlobal(mensajeUnido);

        // Main Feedback
        source.sendMessage(Component.text("Anuncio enviado correctamente.", NamedTextColor.GREEN));
    }

    @Override
    public boolean hasPermission(final Invocation invocation) {
        return invocation.source().hasPermission("cobblegor.broadcast");
    }
}