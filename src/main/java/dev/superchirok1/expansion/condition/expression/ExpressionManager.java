package dev.superchirok1.expansion.condition.expression;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.googlecode.aviator.AviatorEvaluator;
import com.googlecode.aviator.AviatorEvaluatorInstance;
import com.googlecode.aviator.Expression;
import com.googlecode.aviator.Options;
import dev.superchirok1.expansion.condition.block.BlockExtractor;
import dev.superchirok1.expansion.condition.placeholder.Placeholder;
import lombok.experimental.UtilityClass;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.concurrent.TimeUnit;

@UtilityClass
public class ExpressionManager {
    private static final AviatorEvaluatorInstance ENGINE = createEngine();
    private static final Cache<String, Expression> CACHE = Caffeine.newBuilder()
            .maximumSize(500)
            .expireAfterAccess(10, TimeUnit.MINUTES)
            .build();

    private AviatorEvaluatorInstance createEngine() {
        final AviatorEvaluatorInstance instance = AviatorEvaluator.newInstance();

        instance.setOption(Options.FEATURE_SET, Collections.emptySet());
        instance.setOption(Options.ALLOWED_CLASS_SET, Collections.emptySet());
        instance.setOption(Options.OPTIMIZE_LEVEL, AviatorEvaluator.EVAL);

        return instance;
    }

    public @Nullable String result(@Nullable OfflinePlayer player, @NotNull String input) {
        String[] parts = BlockExtractor.extract(input);
        if (parts == null || parts.length == 0) return "false";

        String rawCondition = parts[0];
        String trueBranch = parts.length > 1 ? parts[1] : "true";
        String falseBranch = parts.length > 2 ? parts[2] : "false";

        String resolvedCondition = Placeholder.resolve(player, rawCondition);
        if (resolvedCondition == null) return falseBranch;

        boolean matched = evaluateBoolean(resolvedCondition);
        String chosenBranch = matched ? trueBranch : falseBranch;

        return Placeholder.resolve(player, chosenBranch);
    }

    private boolean evaluateBoolean(@NotNull String expressionString) {
        try {
            Expression compiled = CACHE.get(expressionString, ENGINE::compile);
            if (compiled == null) return false;
            return (boolean) compiled.execute();
        } catch (Exception e) {
            return false;
        }
    }
}