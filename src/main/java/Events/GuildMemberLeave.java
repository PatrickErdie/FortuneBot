package Events;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.events.guild.member.GuildMemberRemoveEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

import java.awt.*;
import java.time.LocalDateTime;
import java.util.Random;

public class GuildMemberLeave extends ListenerAdapter {
    @Override
    public void onGuildMemberRemove(GuildMemberRemoveEvent event) {
        EmbedBuilder embedBuilder = new EmbedBuilder();
        Member member = event.getMember();
        User user = event.getUser();
        Guild guild = event.getGuild();
        embedBuilder.setTitle("Farewell " + user.getName());
        Random random = new Random();
        Random random1 = new Random();
        Random random2 = new Random();
        int color = random.nextInt(255) + 1;
        int color1 = random1.nextInt(255) + 1;
        int color2 = random2.nextInt(255) + 1;
        embedBuilder.setColor(new Color(color, color1, color2));
        embedBuilder.setDescription("> We now have **" + guild.getMemberCount() + "** members\n> **Invite** https://discord.gg/4wU4HqNcEW");
        LocalDateTime currentDateTime = LocalDateTime.now();
        embedBuilder.setThumbnail(member.getAvatarUrl());
        int year = currentDateTime.getYear();
        int month = currentDateTime.getMonthValue();
        int day = currentDateTime.getDayOfMonth();
        int hour = currentDateTime.getHour();
        int minute = currentDateTime.getMinute();
        embedBuilder.setFooter("User Left | " + minute + ":" + hour + ":" + day + "/" + month + "/" + year);
        guild.getTextChannelById(GuildMemberJoin.joinchannelid).sendMessageEmbeds(embedBuilder.build()).queue();
    }


}
