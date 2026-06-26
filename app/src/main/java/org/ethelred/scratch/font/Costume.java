package org.ethelred.scratch.font;

import io.avaje.jsonb.Json;
import io.soabase.recordbuilder.core.RecordBuilder;

@Json
@RecordBuilder
public record Costume(
        String assetId,
        String name,
        String md5ext,
        String dataFormat
) {
}
