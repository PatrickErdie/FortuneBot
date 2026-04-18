import Commands.*;
import Events.*;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;
import net.dv8tion.jda.api.requests.GatewayIntent;

public class Main {

    public static void main(String[] args) {
        JDA jda = JDABuilder.createDefault("MTE0NjgwODc0MDA2Mjk3NDAwMg.GIKIJf.WQqLaVngpX_VBx79gPisq_OUH-TyoHgUum90J8")
                .addEventListeners(new VerifyEvent())
                .addEventListeners(new VerifyCommand())
                .addEventListeners(new GuildMemberJoin())
                .addEventListeners(new GuildMemberLeave())
                .addEventListeners(new CommandHandler())
                .addEventListeners(new UserCommand())
                .addEventListeners(new ServerCommand())
                .addEventListeners(new CountEvent())
                .addEventListeners(new TicketEvent())
                .addEventListeners(new ApplicationCommand())
                .addEventListeners(new RoleEvent())
                .addEventListeners(new RoleCommand())
                .addEventListeners(new TicketCommand())
                .addEventListeners(new PollCommand())
                .enableIntents(GatewayIntent.GUILD_MEMBERS)
                .enableIntents(GatewayIntent.MESSAGE_CONTENT)
                .build();
    }
}
