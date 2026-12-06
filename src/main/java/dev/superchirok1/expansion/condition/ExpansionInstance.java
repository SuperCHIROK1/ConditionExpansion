package dev.superchirok1.expansion.condition;

import dev.superchirok1.expansion.condition.expression.ExpressionManager;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ExpansionInstance extends PlaceholderExpansion {
    @Override
    public @NotNull String getIdentifier() {
        return "if";
    }

    @Override
    public @NotNull String getAuthor() {
        return "SuperCHIROK1";
    }

    @Override
    public @NotNull String getVersion() {
        return "2.0";
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public @Nullable String onRequest(OfflinePlayer player, @NotNull String params) {
        return ExpressionManager.result(player, params);
    }
}
