package Commands;

import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;
import net.dv8tion.jda.api.entities.emoji.Emoji;
import net.dv8tion.jda.api.events.interaction.ModalInteractionEvent;
import net.dv8tion.jda.api.events.interaction.command.SlashCommandInteractionEvent;
import net.dv8tion.jda.api.events.interaction.component.ButtonInteractionEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.components.ActionRow;
import net.dv8tion.jda.api.interactions.components.buttons.Button;
import net.dv8tion.jda.api.interactions.components.text.TextInput;
import net.dv8tion.jda.api.interactions.components.text.TextInputStyle;
import net.dv8tion.jda.api.interactions.modals.Modal;
import org.jetbrains.annotations.NotNull;

import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

public class ApplicationCommand extends ListenerAdapter {

    @Override
    public void onSlashCommandInteraction(@NotNull SlashCommandInteractionEvent event) {
        if (event.getName().equals("application-setup")) {
            Guild guild = event.getGuild();
            TextChannel channel = guild.getTextChannelById("1146826994886131773");
            EmbedBuilder embedBuilder = new EmbedBuilder();
            embedBuilder.setTitle("AtomicMC Application");
            embedBuilder.setColor(Color.lightGray);
            embedBuilder.setDescription("Click the button to apply for staff");
            embedBuilder.setFooter("Staff Application");
            Button button = Button.success("apply", "Apply For Staff").withId("apply").withEmoji(Emoji.fromUnicode("U+1F4C4"));
            channel.sendMessageEmbeds(embedBuilder.build()).addActionRow(button).queue();
        }
    }

    @Override
    public void onButtonInteraction(@NotNull ButtonInteractionEvent event) {
        if (event.getButton().getId().equals("apply")) {
            TextInput role = TextInput.create("role", "What job are you applying for", TextInputStyle.SHORT)
                    .setPlaceholder("I want to be a developer")
                    .setMinLength(1)
                    .setRequired(true)
                    .build();
            TextInput info = TextInput.create("info", "Tell us more about you", TextInputStyle.PARAGRAPH)
                    .setPlaceholder("I am a 13 year old sleep deprived stay home child who wants to come and destroy your server")
                    .setMinLength(1)
                    .setRequired(true)
                    .build();
            TextInput why = TextInput.create("why", "Why should we pick you over everyone else", TextInputStyle.PARAGRAPH)
                    .setPlaceholder("You should pick me because i am 13 with no job and only 1 hour of school work a week")
                    .setMinLength(1)
                    .setRequired(true)
                    .build();
            TextInput when = TextInput.create("when", "When can you play, and how long", TextInputStyle.SHORT)
                    .setPlaceholder("from 8-12 pm pst everyday")
                    .setMinLength(1)
                    .setRequired(true)
                    .build();
            TextInput que = TextInput.create("que", "Why do you want to be a staff member", TextInputStyle.PARAGRAPH)
                    .setPlaceholder("Passionate about Minecraft, seeking to contribute.")
                    .setMinLength(1)
                    .setRequired(true)
                    .build();
            Modal modal = Modal.create("app", "AtomicMC Application")
                    .addComponents(ActionRow.of(role), ActionRow.of(que), ActionRow.of(why), ActionRow.of(when), ActionRow.of(info))
                    .build();
            event.replyModal(modal).queue();
        }
    }

    @Override
    public void onModalInteraction(@NotNull ModalInteractionEvent event) {
        if (event.getModalId().equals("app")) {
            String role = event.getValue("role").getAsString();
            String que = event.getValue("que").getAsString();
            String when = event.getValue("when").getAsString();
            String info = event.getValue("info").getAsString();
            String why = event.getValue("why").getAsString();
            Member member = event.getMember();
            User user = event.getUser();
            EmbedBuilder embedBuilder = new EmbedBuilder();
            embedBuilder.setTitle(user.getName() + " application");
            embedBuilder.setThumbnail(user.getAvatarUrl());
            embedBuilder.setColor(Color.BLUE);
            embedBuilder.addField("What job do you want on the staff team", role, false);
            embedBuilder.addField("Why should we chose you over everyone else", que,false);
            embedBuilder.addField("Why do you want to be part of the AtomicMc staff team", why, false);
            embedBuilder.addField("Tell us more about you", info, false);
            embedBuilder.addField("When can you player", when, false);
            DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM);
            String formattedJoinTime = member.getTimeJoined().format(formatter);
            embedBuilder.addField("Userinfo", "UserID: " + user.getId() + "\nUsername: " + user.getName() + "\nJoined: " + formattedJoinTime, false);
            Guild guild = event.getGuild();
            guild.getTextChannelById("1146628249317806143").sendMessageEmbeds(embedBuilder.build()).queue();
        }
    }

}
