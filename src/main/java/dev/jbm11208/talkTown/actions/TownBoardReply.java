package dev.jbm11208.talkTown.actions;

import java.util.UUID;

public record TownBoardReply(
        long id,
        long postId,
        UUID authorId,
        String content,
        long createdAt
) {
}