package Events;

import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.Role;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.events.message.react.MessageReactionAddEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class VerifyEvent extends ListenerAdapter {

    private String channelID = "1146637657712107602";
    private String roleID = "1146627432988811395";

    @Override
    public void onMessageReactionAdd(MessageReactionAddEvent event) {
        if (event.getChannel().getId().equals(channelID) && event.getReaction().getEmoji().getName().equals("✅")) {
            Guild guild = event.getGuild();
            User member = event.getUser();
            Role roleToAdd = guild.getRoleById(roleID);
            if (!(event.getUser().isBot())) {
                guild.addRoleToMember(member, roleToAdd).queue();
                event.getReaction().removeReaction(event.getUser()).queue();
            }
        }
    }
}
