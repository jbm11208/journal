package dev.jbm11208.talkTown.actions;

import dev.jbm11208.talkTown.enums.PostCategory;
import dev.jbm11208.talkTown.enums.PostStatus;

import java.util.UUID;

public record TownBoardPost(
        long id,
        UUID townId,
        UUID authorId,
        String title,
        String description,
        PostCategory category,
        PostStatus status,
        long createdAt,
        long updatedAt
) {
}