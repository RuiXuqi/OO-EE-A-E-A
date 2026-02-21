package com.buuz135.oo_ee_a_e_a;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

import java.util.List;

@Mod(
        modid = Tags.MOD_ID,
        name = Tags.MOD_NAME,
        version = Tags.VERSION,
        dependencies = "required-after:mixinbooter@[8.0,)",
        customProperties = {
                @Mod.CustomProperty(k = "license", v = "MIT"),
                @Mod.CustomProperty(k = "issueTrackerUrl", v = "https://github.com/RuiXuqi/OO-EE-A-E-A/issues")
        }
)
public class Oo_ee_a_e_a {
    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(this);
    }

    public static SoundEvent FAST;
    public static SoundEvent SLOW;

    static {
        ResourceLocation fastLocation = new ResourceLocation(Tags.MOD_ID, "oo_ee_a_e_a_fast");
        FAST = new SoundEvent(fastLocation).setRegistryName(fastLocation);
        ResourceLocation slowLocation = new ResourceLocation(Tags.MOD_ID, "oo_ee_a_e_a_slow");
        SLOW = new SoundEvent(slowLocation).setRegistryName(slowLocation);
    }

    @SubscribeEvent
    public void registerSounds(RegistryEvent.Register<SoundEvent> event) {
        event.getRegistry().registerAll(FAST, SLOW);
    }

    public static long lastSpin = -1;
    public static boolean fast = true;

    @SubscribeEvent
    public void clientTickEvent(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.START) return;
        final Minecraft mc = Minecraft.getMinecraft();
        final WorldClient level = mc.world;
        if (mc.isGamePaused() || level == null) return;
        final long gameTime = level.getTotalWorldTime();
        if (lastSpin == -1) {
            lastSpin = gameTime;
        }
        if (gameTime > lastSpin + ModConfig.cooldownBetweenSpins * 20L && level.rand.nextFloat() < 0.05) {
            lastSpin = gameTime;
            fast = level.rand.nextBoolean();
            List<EntityOcelot> entities = level.getEntitiesWithinAABB(EntityOcelot.class, new AxisAlignedBB(mc.player.getPosition()).grow(32));
            entities.forEach(cat -> level.playSound(cat.getPosition(), fast ? FAST : SLOW, SoundCategory.NEUTRAL, 1,1, false));
        }
    }

    public static void rotateCat(Entity entity, float partialTick) {
        if (entity.world.getTotalWorldTime() - Oo_ee_a_e_a.lastSpin < 2 * 20) {
            GlStateManager.rotate((float) Math.toDegrees(entity.world.getTotalWorldTime() % (Oo_ee_a_e_a.fast ? 90 : 180) + partialTick), 0, 1, 0);
        }
    }
}
