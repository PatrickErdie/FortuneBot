package Commands;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Role;
import net.dv8tion.jda.api.entities.emoji.RichCustomEmoji;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import java.awt.*;
import java.util.List;

public class ServerCommand extends ListenerAdapter {

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if (event.getName().equals("server-info")) {
            Guild guild = event.getGuild();
            EmbedBuilder embedBuilder = new EmbedBuilder();
            embedBuilder.setTitle("SkyFortune Server Info");
            embedBuilder.setColor(Color.RED);
            embedBuilder.setThumbnail(guild.getIconUrl());
            embedBuilder.addField("Server Name", guild.getName(), true);
            embedBuilder.addField("Server Date", "8/30/2023", true);
            embedBuilder.addField("Owners", "PEninja", true);
            embedBuilder.addField("Member Count", String.valueOf(guild.getMemberCount()), true);
            embedBuilder.addField("Text Channels", String.valueOf(guild.getTextChannels().size()), true);
            embedBuilder.addField("Voice Channels", String.valueOf(guild.getVoiceChannels().size()), true);
            java.util.List<RichCustomEmoji> emojis = guild.getEmojis();
            StringBuilder emojistring = new StringBuilder();
            for (RichCustomEmoji emoji : emojis) {
                emojistring.append(emoji.getFormatted());
            }
            embedBuilder.addField("Emojis", emojistring.toString(), false);
            List<Role> roles = guild.getRoles();
            StringBuilder rolesStringBuilder = new StringBuilder();
            for (Role role : roles) {
                rolesStringBuilder.append(role.getAsMention());
            }
            embedBuilder.addField("Roles",rolesStringBuilder.toString(), false);
            event.replyEmbeds(embedBuilder.build()).queue();
        }
    }
}
