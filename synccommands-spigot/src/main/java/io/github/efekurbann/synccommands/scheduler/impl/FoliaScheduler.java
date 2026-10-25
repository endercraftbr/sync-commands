package io.github.efekurbann.synccommands.scheduler.impl;

import io.github.efekurbann.synccommands.SyncCommandsSpigot;
import io.github.efekurbann.synccommands.scheduler.Scheduler;
import io.papermc.paper.threadedregions.scheduler.AsyncScheduler;
import io.papermc.paper.threadedregions.scheduler.GlobalRegionScheduler;
import org.bukkit.Bukkit;

/**
 * Folia-compatible scheduler implementation.
 * Uses Folia's GlobalRegionScheduler for sync tasks (console commands are global)
 * and AsyncScheduler for async tasks.
 * 
 * IMPORTANT: This class should only be loaded when running on Folia!
 * Use isFolia() check in SyncCommandsSpigot before instantiating.
 */
public class FoliaScheduler implements Scheduler {

    private final SyncCommandsSpigot plugin;

    public FoliaScheduler(SyncCommandsSpigot plugin) {
        this.plugin = plugin;
    }

    private AsyncScheduler getAsyncScheduler() {
        return Bukkit.getAsyncScheduler();
    }

    private GlobalRegionScheduler getGlobalRegionScheduler() {
        return Bukkit.getGlobalRegionScheduler();
    }

    @Override
    public void runAsync(Runnable runnable) {
        getAsyncScheduler().runNow(plugin, scheduledTask -> runnable.run());
    }

    @Override
    public void runSync(Runnable runnable) {
        // Console commands are global in Folia, so we use the GlobalRegionScheduler
        getGlobalRegionScheduler().run(plugin, scheduledTask -> runnable.run());
    }
}
