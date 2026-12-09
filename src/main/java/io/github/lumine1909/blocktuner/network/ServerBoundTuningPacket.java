/*
 *     Copyright (c) 2022, xwjcool.
 *     Copyright (c) 2025, Lumine1909.
 *
 *     This program is free software: you can redistribute it and/or modify
 *     it under the terms of the GNU Lesser General Public License as published by
 *     the Free Software Foundation, either version 3 of the License, or
 *     (at your option) any later version.
 *
 *     This program is distributed in the hope that it will be useful,
 *     but WITHOUT ANY WARRANTY; without even the implied warranty of
 *     MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *     GNU Lesser General Public License for more details.
 *
 *     You should have received a copy of the GNU Lesser General Public License
 *     along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package io.github.lumine1909.blocktuner.network;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.game.ClientboundBlockEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import org.jspecify.annotations.NullMarked;

import static io.github.lumine1909.blocktuner.BlockTuner.id;

@NullMarked
public record ServerBoundTuningPacket(BlockPos blockPos, int note) implements CustomPacketPayload {

    public static final Identifier ID = id("server_bound_tuning");
    public static final CustomPacketPayload.Type<ServerBoundTuningPacket> TYPE = new CustomPacketPayload.Type<>(ID);
    public static final StreamCodec<RegistryFriendlyByteBuf, ServerBoundTuningPacket> CODEC = StreamCodec.composite(
        BlockPos.STREAM_CODEC,
        ServerBoundTuningPacket::blockPos,
        ByteBufCodecs.INT,
        ServerBoundTuningPacket::note,
        ServerBoundTuningPacket::new
    );

    public static void receive(ServerBoundTuningPacket payload, ServerPlayNetworking.Context context) {
        BlockPos pos = payload.blockPos();
        if (!context.player().isWithinBlockInteractionRange(pos, 1.0F)) {
            return;
        }
        int note = payload.note();
        ServerLevel world = context.player().level();

        if (world.getBlockState(pos).getBlock() != Blocks.NOTE_BLOCK) {
            return;
        }
        world.setBlock(pos, world.getBlockState(pos).setValue(NoteBlock.NOTE, note), 2 | 16);
        if (world.getBlockState(pos.above()).isAir()) {
            BlockState blockState = world.getBlockState(pos);
            doBlockEvent(context.server(), world, pos, blockState);
            world.gameEvent(context.player(), GameEvent.NOTE_BLOCK_PLAY, pos);
        }
        context.player().swing(InteractionHand.MAIN_HAND, SwingAnimation.DEFAULT, false);
    }

    private static void doBlockEvent(MinecraftServer server, Level world, BlockPos pos, BlockState state) {
        if (state.triggerEvent(world, pos, 0, 0)) {
            server.getPlayerList().broadcast(null, pos.getX(), pos.getY(), pos.getZ(), 64.0, world.dimension(), new ClientboundBlockEventPacket(pos, Blocks.NOTE_BLOCK, 0, 0));
        }
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}