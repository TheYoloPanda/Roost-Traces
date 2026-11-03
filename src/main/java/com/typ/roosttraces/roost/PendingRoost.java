package com.typ.roosttraces.roost;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;

public record PendingRoost(
        String key,
        RoostType type,
        long pivotLong,
        long chunkLong,
        long placementSeed,
        int attempts,
        long nextAttemptGameTime) {

    public static final Codec<PendingRoost> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("key").forGetter(PendingRoost::key),
            RoostType.CODEC.fieldOf("type").forGetter(PendingRoost::type),
            Codec.LONG.fieldOf("pivot").forGetter(PendingRoost::pivotLong),
            Codec.LONG.fieldOf("chunk").forGetter(PendingRoost::chunkLong),
            Codec.LONG.fieldOf("seed").forGetter(PendingRoost::placementSeed),
            Codec.INT.fieldOf("attempts").forGetter(PendingRoost::attempts),
            Codec.LONG.fieldOf("next_attempt").forGetter(PendingRoost::nextAttemptGameTime))
            .apply(instance, PendingRoost::new));

    public BlockPos pivot() {
        return BlockPos.of(pivotLong);
    }

    public ChunkPos chunkPos() {
        return new ChunkPos(chunkLong);
    }

    public PendingRoost withRetry(long nextAttemptGameTime) {
        return new PendingRoost(key, type, pivotLong, chunkLong, placementSeed, attempts + 1, nextAttemptGameTime);
    }

    public PendingRoost withNextAttempt(long nextAttemptGameTime) {
        return new PendingRoost(key, type, pivotLong, chunkLong, placementSeed, attempts, nextAttemptGameTime);
    }
}
