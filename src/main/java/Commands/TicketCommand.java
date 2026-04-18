package Commands;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.entities.channel.concrete.Category;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.entities.emoji.Emoji;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;
import net.dv8tion.jda.api.events.interaction.component.StringSelectInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.components.buttons.Button;
import net.dv8tion.jda.api.interactions.components.selections.StringSelectMenu;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Random;

public class TicketCommand extends ListenerAdapter {

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        Member member = event.getMember();
        Guild guild = event.getGuild();

        if (event.getName().equals("ticket")) {
            if (member.hasPermission(Permission.ADMINISTRATOR)) {

                EmbedBuilder builder = new EmbedBuilder();
                builder.setTitle("AtomicMC Support Ticket");
                builder.setColor(Color.RED);
                builder.setDescription("Click the :envelope_with_arrow: to open a ticket");
                builder.setFooter("Made By PEninja", member.getAvatarUrl());
                Button button = Button.secondary("Ticket",  "Open A Ticket").withEmoji(Emoji.fromUnicode("U+1F4E9"));
                guild.getTextChannelById("1146808082807136286").sendMessageEmbeds(builder.build()).setActionRow(button).queue();

            } else {
                return;
            }
        }
    }
}
