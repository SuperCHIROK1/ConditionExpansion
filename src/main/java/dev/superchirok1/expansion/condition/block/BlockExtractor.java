package dev.superchirok1.expansion.condition.block;

import dev.superchirok1.expansion.condition.bracket.BracketReader;
import lombok.experimental.UtilityClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

@UtilityClass
public class BlockExtractor {
    public @Nullable String[] extract(@NotNull String input) {
        if (input.isEmpty()) return null;

        List<String> parts = new ArrayList<>(3);
        boolean valid = BracketReader.read(input, '(', ')', ((text, start, end, inside) -> {
            if (inside) parts.add(text.substring(start, end));
        }));

        if (!valid) return null;
        return parts.toArray(String[]::new);
    }
}
