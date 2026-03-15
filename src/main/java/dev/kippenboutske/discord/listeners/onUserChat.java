package dev.kippenboutske.discord.listeners;

import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import net.kyori.adventure.text.Component;
import org.bukkit.configuration.file.FileConfiguration;
import org.jspecify.annotations.NonNull;

public class onUserChat extends ListenerAdapter {
    private final FileConfiguration config;
    public onUserChat(FileConfiguration config) {
        this.config = config;
    }
    @Override
    public void onMessageReceived(@NonNull MessageReceivedEvent event) {
        if (!event.getAuthor().isBot()) {
            if (event.getChannel().equals(event.getJDA().getTextChannelById(config.getLong("Discord_ChatID")))) {
                var mm = MiniMessage.miniMessage();
                Component parsed = mm.deserialize("<bold><blue>Discord</blue></bold> - " + event.getAuthor().getName() + " | " + event.getMessage().getContentDisplay());
                Bukkit.broadcast(parsed);
            }
        }

    }
}
