package Events;

import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.Role;
import net.dv8tion.jda.api.entities.emoji.Emoji;
import net.dv8tion.jda.api.events.message.react.MessageReactionAddEvent;
import net.dv8tion.jda.api.events.message.react.MessageReactionRemoveEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class RoleEvent extends ListenerAdapter {

    @Override
    public void onMessageReactionAdd(MessageReactionAddEvent event) {
        if (event.getMessageId().equals("1146814220382523465") && event.getReaction().getEmoji().equals(Emoji.fromFormatted("U+1F514"))) {
            Guild guild = event.getGuild();
            Role role = guild.getRoleById("1146627919041531964");
            Member member = event.getMember();

            if (role != null && member != null && !member.getRoles().contains(role)) {
                guild.addRoleToMember(member, role).queue();
            }
        }
    }

    @Override
    public void onMessageReactionRemove(MessageReactionRemoveEvent event) {
        if (event.getMessageId().equals("1146814220382523465") && event.getReaction().getEmoji().equals(Emoji.fromFormatted("U+1F514"))) {
            Guild guild = event.getGuild();
            Role role = guild.getRoleById("1146627919041531964");
            Member member = event.getMember();

            if (role != null && member != null && member.getRoles().contains(role)) {
                guild.removeRoleFromMember(member, role).queue();
            }
        }
    }
}
