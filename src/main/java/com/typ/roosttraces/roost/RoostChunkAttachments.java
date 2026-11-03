package com.typ.roosttraces.roost;

import java.util.List;
import java.util.function.Supplier;

import com.typ.roosttraces.RoostTraces;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

// Worldgen results are stored on the generated chunk and picked up when it loads on the server thread,
// so they are saved together with the node block.
public final class RoostChunkAttachments {
    private static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, RoostTraces.MODID);

    public static final Supplier<AttachmentType<List<PlacedRoost>>> WORLDGEN_PLACED = ATTACHMENT_TYPES.register(
            "worldgen_placed",
            () -> AttachmentType.<List<PlacedRoost>>builder(() -> List.of())
                    .serialize(PlacedRoost.CODEC.listOf())
                    .build());
    public static final Supplier<AttachmentType<List<PendingRoost>>> WORLDGEN_PENDING = ATTACHMENT_TYPES.register(
            "worldgen_pending",
            () -> AttachmentType.<List<PendingRoost>>builder(() -> List.of())
                    .serialize(PendingRoost.CODEC.listOf())
                    .build());

    private RoostChunkAttachments() {}

    public static void register(IEventBus modEventBus) {
        ATTACHMENT_TYPES.register(modEventBus);
    }
}
