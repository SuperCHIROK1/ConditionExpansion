package dev.superchirok1.expansion.condition.bracket;

import lombok.experimental.UtilityClass;
import org.jetbrains.annotations.NotNull;

@UtilityClass
public class BracketReader {
    public boolean read(@NotNull String input, char open, char close, PartConsumer consumer) {
        if (input.isEmpty()) return false;

        int len = input.length();
        int depth = 0;
        int outerStart = 0;
        int innerStart = -1;

        for (int i = 0; i < len; i++) {
            char c = input.charAt(i);
            if (c == open) {
                if (depth++ == 0) {
                    if (outerStart < i) {
                        consumer.accept(input, outerStart, i, false);
                    }
                    innerStart = i + 1;
                }
            } else if (c == close) {
                if (--depth < 0) return false;
                if (depth == 0 && innerStart != -1) {
                    consumer.accept(input, innerStart, i, true);
                    innerStart = -1;
                    outerStart = i + 1;
                }
            }
        }

        if (depth != 0) return false;
        if (outerStart < len) {
            consumer.accept(input, outerStart, len, false);
        }
        return true;
    }
}