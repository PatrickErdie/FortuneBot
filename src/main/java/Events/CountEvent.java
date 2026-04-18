package Events;

import net.dv8tion.jda.api.entities.channel.middleman.MessageChannel;
import net.dv8tion.jda.api.entities.emoji.Emoji;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class CountEvent extends ListenerAdapter {

    private int currentNumber = 1;
    private int highestNumber = 0;
    private String lastUser = null;

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        if (event.getAuthor().isBot()) return;
        MessageChannel channel = event.getChannel();
        String countingChannelId = "1146627178113531944";
        if (!channel.getId().equals(countingChannelId)) return;
        String content = event.getMessage().getContentRaw();
        if (!content.matches("\\d+")) return;
        int number = Integer.parseInt(content);
        if (event.getAuthor().getId().equals(lastUser)) {
            channel.sendMessage("Sorry, you can't count twice in a row!").queue();
            return;
        }
        if (number == currentNumber) {
            Emoji emoji = Emoji.fromUnicode("U+2705");
            event.getMessage().addReaction(emoji).queue();
            if (currentNumber > highestNumber) {
                highestNumber = currentNumber;
            }
            currentNumber++;
            lastUser = event.getAuthor().getId();
        } else {
            channel.sendMessage("Oops, wrong number! Counting reset to 1. Highest number reached: " + highestNumber).queue();
            currentNumber = 1;
            lastUser = null;
        }
    }

}