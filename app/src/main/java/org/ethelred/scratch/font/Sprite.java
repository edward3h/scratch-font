package org.ethelred.scratch.font;

import io.avaje.jsonb.Json;
import io.soabase.recordbuilder.core.RecordBuilder;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@Json
@RecordBuilder
@RecordBuilder.Options(useImmutableCollections = true, addSingleItemCollectionBuilders = true)
public record Sprite(
        boolean isStage,
        String name,
        Map<String, Object> variables,
        Map<String, Object> lists,
        Map<String, Object> broadcasts,
        Map<String, Object> blocks,
        Map<String, Object> comments,
        int currentCostume,
        List<Costume> costumes,
        List<Object> sounds,
        int volume,
        boolean visible,
        int x,
        int y,
        int size,
        int direction,
        boolean draggable,
        String rotationStyle
) {
    public Sprite {
        variables = Objects.requireNonNullElse(variables, Map.of());
        lists = Objects.requireNonNullElse(lists, Map.of());
        broadcasts = Objects.requireNonNullElse(broadcasts, Map.of());
        blocks = Objects.requireNonNullElse(blocks, Map.of());
        comments = Objects.requireNonNullElse(comments, Map.of());
        costumes = Objects.requireNonNullElse(costumes, List.of());
        sounds = Objects.requireNonNullElse(sounds, List.of());
        rotationStyle = Objects.requireNonNullElse(rotationStyle, "all around");
    }
}
