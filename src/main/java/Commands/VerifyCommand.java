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

public class VerifyCommand extends ListenerAdapter {

    private String channelID = "1146637657712107602";

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if (event.getName().equals("verify-setup")) {
            Member member = event.getMember();
            if (!(member.hasPermission(Permission.ADMINISTRATOR))) {
                return;
            }
            EmbedBuilder embedBuilder = new EmbedBuilder();
            embedBuilder.setTitle("SkyFortune Verification System");
            embedBuilder.setColor(Color.CYAN);
            embedBuilder.addField("How to verify", "Click the ✅ to get access to the server", true);
            embedBuilder.setFooter("Made by SkyFortune Staff");
            Guild guild = event.getGuild();
            guild.getTextChannelById(channelID).sendMessageEmbeds(embedBuilder.build()).complete().addReaction(Emoji.fromUnicode("U+2705")).queue();
        }
    }
}
