package com.modularmc.mixinsplice.gametest.forge;

import com.modularmc.mixinsplice.gametest.RuntimeAssertions;

import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;

@Mod("mixinsplice_runtime_test")
public final class ForgeTransformationGameTest {

    public ForgeTransformationGameTest(FMLJavaModLoadingContext context) {
        var functions = DeferredRegister.create(Registries.TEST_FUNCTION, "mixinsplice");
        functions.register("runtime_transformations", () -> ForgeTransformationGameTest::verifyRuntimeTransformations);
        functions.register(context.getModBusGroup());
    }

    private static void verifyRuntimeTransformations(GameTestHelper helper) {
        RuntimeAssertions.verify();
        helper.succeed();
    }
}
