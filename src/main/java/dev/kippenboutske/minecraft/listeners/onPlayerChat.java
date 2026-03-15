package dev.kippenboutske.minecraft.listeners;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.JDA;

import net.dv8tion.jda.api.entities.emoji.Emoji;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.awt.*;

public class onPlayerChat implements Listener {
    private final JDA jda;
    private final FileConfiguration config;
    public onPlayerChat(JDA jda, FileConfiguration config) {
        this.jda = jda;
        this.config = config;
    }

    @EventHandler
    public void onMessage(AsyncPlayerChatEvent event) {
        EmbedBuilder embed = new EmbedBuilder();

        embed.setDescription(event.getMessage());
        embed.setColor(Color.BLUE);
        embed.setAuthor(Emoji.fromUnicode("U+1F4AC").getFormatted() + " ・ " + event.getPlayer().getName(), null ,"https://mc-heads.net/avatar/" + event.getPlayer().getUniqueId() + "/avatar.png");

    }

}
