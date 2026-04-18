package Events;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.Permission;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.entities.channel.concrete.Category;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.entities.emoji.Emoji;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;
import net.dv8tion.jda.api.events.interaction.component.StringSelectInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.components.selections.StringSelectMenu;

import java.awt.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Random;

public class TicketEvent extends ListenerAdapter {

    @Override
    public void onButtonInteraction(ButtonInteractionEvent event) {

        if (event.getButton().getId().equalsIgnoreCase("Ticket")) {

            Guild guild = event.getGuild();
            User user = event.getUser();
            Long userID = user.getIdLong();
            Random random = new Random();
            int ran = random.nextInt(999999999);
            String catagory = "-" + ran;
            String channelnname = user.getName() + ran;

            Collection<Permission> permissions = new ArrayList<>();
            permissions.add(Permission.MESSAGE_SEND);
            permissions.add(Permission.MESSAGE_HISTORY);
            permissions.add(Permission.VIEW_CHANNEL);

            Category category = guild.getCategoryById("1146804947745247363");
            TextChannel newChannel = category.createTextChannel(channelnname).addMemberPermissionOverride(userID, permissions, null).complete();

            Emoji bugEmoji = Emoji.fromUnicode("\uD83D\uDC1B"); // 🐞
            Emoji tebexEmoji = Emoji.fromUnicode("\uD83D\uDCB0"); // 💰
            Emoji playerEmoji = Emoji.fromUnicode("\uD83D\uDC64"); // 👤
            Emoji discordEmoji = Emoji.fromUnicode("\uD83D\uDCBB"); // 💻

            event.reply("A Ticket Has Been Opened " + newChannel.getAsMention()).setEphemeral(true).queue();

            StringSelectMenu menu = StringSelectMenu.create("Ticket Support")
                    .addOption("Bug", "bug", "A bug", bugEmoji)
                    .addOption("Tebex", "tebex", "Tebex Issue", tebexEmoji)
                    .addOption("Player", "player", "Player Issue", playerEmoji)
                    .addOption("Discord", "discord", "Discord Issue", discordEmoji)
                    .build();

            newChannel.sendMessage("Click Below What Issue You are having today to help us better").setActionRow(menu).queue();
        }
    }

    @Override
    public void onStringSelectInteraction(StringSelectInteractionEvent event) {
        String selectedValue = event.getValues().get(0); // Get the selected value

        TextChannel channel = event.getChannel().asTextChannel();
        EmbedBuilder embedBuilder = new EmbedBuilder();
        embedBuilder.setTitle("Issue");

        switch (selectedValue) {
            case "bug":
                embedBuilder.setDescription("Member has a bug issue");
                break;
            case "tebex":
                embedBuilder.setDescription("Member has a Tebex issue");
                break;
            case "player":
                embedBuilder.setDescription("Member has a player issue");
                break;
            case "discord":
                embedBuilder.setDescription("Member has a Discord issue");
                break;
            default:
                embedBuilder.setDescription("Unknown issue");
        }

        embedBuilder.setColor(Color.BLUE);
        channel.sendMessageEmbeds(embedBuilder.build()).queue();
    }

}
