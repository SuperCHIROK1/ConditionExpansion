package dev.superchirok1.expansion.condition.bracket;

@FunctionalInterface
public interface PartConsumer {
    void accept(String text, int start, int end, boolean inside);
}
