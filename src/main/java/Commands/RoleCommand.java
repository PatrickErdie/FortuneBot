package Commands;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.Role;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.entities.emoji.Emoji;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import java.awt.*;

public class RoleCommand extends ListenerAdapter {

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if (event.getName().equals("roles-setup")) {
            Member member = event.getMember();
            if (member.hasPermission(Permission.ADMINISTRATOR)) {
                Guild guild = event.getGuild();
                EmbedBuilder embed = new EmbedBuilder();
                embed.setTitle("Roles");
                Role noti = guild.getRoleById("1146627919041531964");
                embed.setDescription("🔔 ｜ " + noti.getAsMention());
                embed.setColor(Color.RED);
                TextChannel channel = guild.getTextChannelById("1146626807911698442");
                channel.sendMessageEmbeds(embed.build()).queue(message -> {
                    message.addReaction(Emoji.fromFormatted("U+1F514")).queue();
                });
            }
        }
    }
}
