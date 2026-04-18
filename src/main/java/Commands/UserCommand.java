package Commands;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import java.awt.*;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.Random;

public class UserCommand extends ListenerAdapter {

    @Override
    public void onSlashCommandInteraction(SlashCommandInteractionEvent event) {
        if (event.getName().equals("user-info")) {
            if (event.getOption("user") == null) {
                int r = new Random().nextInt(255) + 1;
                int g = new Random().nextInt(255) + 1;
                int b = new Random().nextInt(255) + 1;
                Color color = new Color(r, g, b);
                User user = event.getUser();
                Member member = event.getMember();
                EmbedBuilder embed = new EmbedBuilder();
                embed.setTitle(user.getName() + " user's info");
                embed.setThumbnail(user.getAvatarUrl());
                embed.setColor(color);
                embed.addField("Display Name", Objects.requireNonNull(user.getGlobalName()), true);
                embed.addField("Username", Objects.requireNonNull(user.getName()), true);
                OffsetDateTime joinTime = member.getTimeJoined();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                String formattedJoinTime = joinTime.format(formatter);
                embed.addField("Joined", formattedJoinTime, true);
                embed.addField("UserID", member.getId(), true);
                embed.addField("Status", member.getOnlineStatus().getKey(), true);
                event.replyEmbeds(embed.build()).queue();
            } else {
                int r = new Random().nextInt(255) + 1;
                int g = new Random().nextInt(255) + 1;
                int b = new Random().nextInt(255) + 1;
                Color color = new Color(r, g, b);
                User userOption = event.getOption("user").getAsUser();
                Member member = event.getOption("user").getAsMember();
                EmbedBuilder embed = new EmbedBuilder();
                embed.setTitle(userOption.getName() + " user's info");
                embed.setThumbnail(userOption.getAvatarUrl());
                embed.setColor(color);
                embed.addField("Display Name", Objects.requireNonNull(userOption.getGlobalName()), true);
                embed.addField("Username", Objects.requireNonNull(userOption.getName()), true);
                OffsetDateTime joinTime = member.getTimeJoined();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                String formattedJoinTime = joinTime.format(formatter);
                embed.addField("Joined", formattedJoinTime, true);
                embed.addField("UserID", member.getId(), true);
                embed.addField("Status", member.getOnlineStatus().getKey(), true);
                event.replyEmbeds(embed.build()).queue();
            }
        }
    }
}
