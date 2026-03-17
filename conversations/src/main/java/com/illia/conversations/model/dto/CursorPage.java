package com.illia.conversations.model.dto;

import java.time.Instant;
import java.util.List;

public record CursorPage<T>(List<T> items,
                            Instant nextCursor,
                            boolean hasMore) {
}
