package Commands;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.entities.emoji.Emoji;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import java.awt.*;

public class PollCommand extends ListenerAdapter {

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if (event.getName().equals("poll")) {
            Member member = event.getMember();
            if (member.hasPermission(Permission.ADMINISTRATOR)) {
                EmbedBuilder embedBuilder = new EmbedBuilder();
                Guild guild = event.getGuild();
                embedBuilder.setAuthor("SkyFortune Poll", guild.getIconUrl());
                String title = event.getOption("title").getAsString();
                String description = event.getOption("description").getAsString();
                embedBuilder.setTitle(title);
                embedBuilder.setColor(Color.blue);
                embedBuilder.setDescription(description);
                embedBuilder.addField("Reaction", "Click the ✔ for yes and ❌ for no", false);
                TextChannel channel = guild.getTextChannelById("1146626945484861531");
                channel.sendMessageEmbeds(embedBuilder.build()).queue(message -> {
                    message.addReaction(Emoji.fromUnicode("U+2714")).queue();
                    message.addReaction(Emoji.fromUnicode("U+274C")).queue();
                });
            }
        }
    }
}
