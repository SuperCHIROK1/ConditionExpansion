package dev.superchirok1.expansion.condition.placeholder;

import dev.superchirok1.expansion.condition.bracket.BracketReader;
import lombok.experimental.UtilityClass;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@UtilityClass
public class Placeholder {
    public @Nullable String resolve(@NotNull OfflinePlayer player, @NotNull String input) {
        if (input.isEmpty()) return null;

        StringBuilder builder = new StringBuilder(input.length() + 16);
        boolean valid = BracketReader.read(input, '{', '}', ((text, start, end, inside) -> {
            if (!inside) {
                builder.append(text, start, end);
                return;
            }
            String placeholder = "%" + text.substring(start, end) + "%";
            builder.append(PlaceholderAPI.setPlaceholders(player, placeholder));
        }));

        return valid ? builder.toString() : input;
    }
}
