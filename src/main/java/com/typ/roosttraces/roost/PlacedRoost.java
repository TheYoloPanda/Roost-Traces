package com.typ.roosttraces.roost;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.resources.ResourceLocation;

public record PlacedRoost(
        String key,
        RoostType type,
        long pivotLong,
        long traceLong,
        long nodeLong,
        ResourceLocation nodeId) {

    public static final Codec<PlacedRoost> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("key").forGetter(PlacedRoost::key),
            RoostType.CODEC.fieldOf("type").forGetter(PlacedRoost::type),
            Codec.LONG.fieldOf("pivot").forGetter(PlacedRoost::pivotLong),
            Codec.LONG.fieldOf("trace").forGetter(PlacedRoost::traceLong),
            Codec.LONG.fieldOf("node").forGetter(PlacedRoost::nodeLong),
            ResourceLocation.CODEC.fieldOf("node_id").forGetter(PlacedRoost::nodeId))
            .apply(instance, PlacedRoost::new));
}
