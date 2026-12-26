package com.modularmc.mixinsplice.loader.forge.platform;

import com.modularmc.mixinsplice.api.condition.ConditionResult;
import com.modularmc.mixinsplice.core.platform.MavenModVersion;
import com.modularmc.mixinsplice.core.platform.PlatformEnvironment;

import net.minecraftforge.fml.loading.LoadingModList;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public final class ForgeEnvironment implements PlatformEnvironment {

    @Override
    public List<Path> classpathRoots() {
        return LoadingModList.getModFiles().stream().map(info -> info.getFile().getSecureJar().getRootPath()).distinct().toList();
    }

    @Override
    public ConditionResult mod(String modId, String versionPredicate) {
        return ConditionResult.of(LoadingModList.getMods().stream()
                .anyMatch(mod -> mod.getModId().equals(modId) && MavenModVersion.matches(mod.getVersion(), versionPredicate)));
    }

    @Override
    public Optional<String> modVersion(String modId) {
        return LoadingModList.getMods().stream().filter(mod -> mod.getModId().equals(modId))
                .map(mod -> mod.getVersion().toString()).findFirst();
    }

    @Override
    public boolean matchesVersion(String version, String predicate) {
        return MavenModVersion.matches(version, predicate);
    }
}
