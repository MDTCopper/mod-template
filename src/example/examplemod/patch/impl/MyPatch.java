package example.examplemod.patch.impl;

import arc.util.*;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import mindustry.*;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(Vars.class)
public abstract class MyPatch {
    @Inject(method = "finishLaunch", at = @At("RETURN"))
    private static void addInjectedLog(CallbackInfo ci) {
        Log.info("Injected into Vars::finishLaunch by example mod.");
    }

    // Example MixinExtras usage (bundled with Copper Mixin 0.2.4+):
    @ModifyExpressionValue(
        method = "finishLaunch",
        at = @At(value = "INVOKE", target = "Lmindustry/core/Version;buildString()Ljava/lang/String;")
    )
    private static String modifyBuildString(String original) {
        return original;
    }
}
