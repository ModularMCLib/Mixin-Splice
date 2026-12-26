package com.modularmc.mixinsplice.gametest;

import com.modularmc.mixinsplice.gametest.target.ExtrasScopeTarget;
import com.modularmc.mixinsplice.gametest.target.ExtrasScopeTarget.Child;

import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod("mixinsplice")
public final class TransformationGameTest {

    public TransformationGameTest(IEventBus modBus) {
        var functions = DeferredRegister.create(Registries.TEST_FUNCTION, "mixinsplice");
        functions.register("runtime_transformations", () -> TransformationGameTest::verifyRuntimeTransformations);
        functions.register("mixin_extras", () -> TransformationGameTest::verifyMixinExtras);
        functions.register(modBus);
    }

    private static void verifyRuntimeTransformations(GameTestHelper helper) {
        RuntimeAssertions.verify();
        helper.succeed();
    }

    private static void verifyMixinExtras(GameTestHelper helper) {
        var parent = new ExtrasScopeTarget();
        var child = new Child();
        helper.assertTrue(parent.value() == 12 && parent.onlyParent() == 13 && parent.guard() == 9, "声明类应应用两种注入器");
        helper.assertTrue(child.value() == 15 && child.onlyParent() == 13, "副本应在只有一个匹配注入点时成功应用");
        helper.succeed();
    }
}
