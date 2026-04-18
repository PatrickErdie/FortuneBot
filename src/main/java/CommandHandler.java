import net.dv8tion.jda.api.events.guild.GuildReadyEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;
import net.dv8tion.jda.api.interactions.commands.OptionType;
import net.dv8tion.jda.api.interactions.commands.build.CommandData;
import net.dv8tion.jda.api.interactions.commands.build.Commands;

import java.util.ArrayList;
import java.util.List;

public class CommandHandler extends ListenerAdapter {

    @Override
    public void onGuildReady(GuildReadyEvent event) {
        List<CommandData> commandData = new ArrayList<>();
        commandData.add(Commands.slash("server-info", "see skyfortune server info"));
        commandData.add(Commands.slash("roles-setup", "setup roles"));
        commandData.add(Commands.slash("ticket", "setup ticket"));
        commandData.add(Commands.slash("poll", "setup ticket").addOption(OptionType.STRING, "title", "set the title of the poll", true).addOption(OptionType.STRING, "description", "set the description of the poll", true));
        commandData.add(Commands.slash("verify-setup", "setup the verification system"));
        commandData.add(Commands.slash("application-setup", "setup the application system"));
        commandData.add(Commands.slash("user-info", "check someones user info").addOption(OptionType.USER, "user", "find someone else info", false));
        event.getGuild().updateCommands().addCommands(commandData).queue();
    }

}
