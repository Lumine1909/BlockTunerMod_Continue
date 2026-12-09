package io.github.lumine1909.blocktuner.mixin;

import com.mojang.brigadier.arguments.ArgumentType;
import net.minecraft.commands.arguments.FloatArgument;
import net.minecraft.server.commands.PlaySoundCommand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(PlaySoundCommand.class)
public class PlaySoundCommandMixin {

    @Redirect(
        method = "source",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/commands/arguments/FloatArgument;floatArg(FF)Lcom/mojang/brigadier/arguments/ArgumentType;",
            ordinal = 0
        )
    )
    private static ArgumentType<Float> source(float min, float max) {
        return FloatArgument.floatArg(0);
    }
}
