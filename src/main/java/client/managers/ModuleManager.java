package client.managers;

import client.modules.Category;
import client.modules.Module;
import client.modules.combat.AimAssist;
import client.modules.combat.AttackAura;
import client.modules.combat.AutoSwap;
import client.modules.combat.AutoTotem;
import client.modules.combat.BackTrack;
import client.modules.combat.BlockSlot;
import client.modules.combat.HitBoxes;
import client.modules.combat.ItemHelper;
import client.modules.combat.MaceHelper;
import client.modules.combat.NoEntityTrace;
import client.modules.combat.NoServerPack;
import client.modules.combat.TriggerBot;
import client.modules.combat.Velocity;
import client.modules.misc.AdminNewRecord;
import client.modules.misc.AdminRecord;
import client.modules.misc.AuctionHelper;
import client.modules.misc.AutoAccept;
import client.modules.misc.AutoAppleFarm;
import client.modules.misc.AutoBuy;
import client.modules.misc.AutoCollector;
import client.modules.misc.AutoDeliver;
import client.modules.misc.AutoEat;
import client.modules.misc.AutoLeave;
import client.modules.misc.AutoMessage;
import client.modules.misc.AutoMine;
import client.modules.misc.AutoRegister;
import client.modules.misc.AutoSell;
import client.modules.misc.AutoTool;
import client.modules.misc.AutoVillager;
import client.modules.misc.AutoWarden;
import client.modules.misc.BassBoost;
import client.modules.misc.BotManager;
import client.modules.misc.ChestStealer;
import client.modules.misc.ClanUpgrader;
import client.modules.misc.Dev;
import client.modules.misc.DiscordRPC;
import client.modules.misc.DuelHelper;
import client.modules.misc.Globals;
import client.modules.misc.InfoReplace;
import client.modules.misc.NameProtect;
import client.modules.misc.Party;
import client.modules.misc.PotionCombiner;
import client.modules.misc.StreamerMod;
import client.modules.misc.YTMODE;
import client.modules.movement.AirStuck;
import client.modules.movement.AutoSprint;
import client.modules.movement.Flight;
import client.modules.movement.NoFall;
import client.modules.movement.NoSlow;
import client.modules.movement.ScreenWalk;
import client.modules.movement.Spider;
import client.modules.player.AutoExp;
import client.modules.player.ClickAction;
import client.modules.player.ElytraHelper;
import client.modules.player.GodMode;
import client.modules.player.ItemScroller;
import client.modules.player.NoPlayerDelay;
import client.modules.player.NoPush;
import client.modules.player.PotionThrower;
import client.modules.player.ServerHelper;
import client.modules.player.UseTracker;
import client.modules.render.ArmorBar;
import client.modules.render.Arrows;
import client.modules.render.AspectRatio;
import client.modules.render.BlockEsp;
import client.modules.render.BlockOverlay;
import client.modules.render.Brightness;
import client.modules.render.CameraFeature;
import client.modules.render.Chams;
import client.modules.render.Crosshair;
import client.modules.render.CustomWorld;
import client.modules.render.FreeCamera;
import client.modules.render.Interface;
import client.modules.render.JumpCircle;
import client.modules.render.MotionBlur;
import client.modules.render.NoRender;
import client.modules.render.Particles;
import client.modules.render.ProjectilePrediction;
import client.modules.render.SeeInvisible;
import client.modules.render.ShulkerPreview;
import client.modules.render.SkeletonEsp;
import client.modules.render.SmoothFeature;
import client.modules.render.StructureInfo;
import client.modules.render.SwordAnimations;
import client.modules.render.Tags;
import client.modules.render.Torus;
import client.modules.render.TotemGhost;
import client.modules.render.ViewModel;
import client.modules.render.WardenEsp;
import java.util.ArrayList;
import java.util.List;
import ru.dreamix.protection.api.impl.profile.ProfileAPI;
import ru.dreamix.protection.api.impl.profile.objects.RoleObject;

public final class ModuleManager {

    private static final List<Module> modules = new ArrayList<>();

    private static boolean initialized;

    private static final String TEXT_SMDXYXZ = "smdxyxz";

    private static final String TEXT_SMDXYXZ_2 = "smdxyxz";

    public static List<Module> getModules() {
        return modules;
    }

    private ModuleManager() {
    }

    public static Module findByName(String text0) {
        for (Module module2 : modules) {
            if (module2.name.equalsIgnoreCase(text0)) {
                return module2;
            }
        }
        return null;
    }

    public static void register(Module module0) {
        if (module0 != null && !modules.contains(module0)) {
            if (!(module0 instanceof YTMODE) || ProfileAPI.get().getModel().getRole().priorityHigherOrEquals(RoleObject.YOUTUBE)) {
                if (!(module0 instanceof BotManager) || ProfileAPI.get().getModel().getRole().priorityHigherOrEquals(RoleObject.YOUTUBE)) {
                    if (!(module0 instanceof AdminRecord) || ProfileAPI.get().getModel().getName().equals(TEXT_SMDXYXZ)) {
                        if (!(module0 instanceof AdminNewRecord) || ProfileAPI.get().getModel().getName().equals(TEXT_SMDXYXZ_2)) {
                            modules.add(module0);
                        }
                    }
                }
            }
        }
    }

    public static List<Module> getByCategory(Category value0) {
        ArrayList list1 = new ArrayList();
        for (Module module3 : modules) {
            if (module3.category == value0) {
                list1.add(module3);
            }
        }
        return list1;
    }

    public static void initialize() {
        if (!initialized) {
            initialized = true;
            register(AttackAura.getInstance());
            register(MaceHelper.getInstance());
            register(AutoSwap.getInstance());
            register(AutoTotem.getInstance());
            register(TriggerBot.getInstance());
            register(ItemHelper.getInstance());
            register(AimAssist.getInstance());
            register(NoEntityTrace.getInstance());
            register(NoServerPack.getInstance());
            register(HitBoxes.getInstance());
            register(BackTrack.getInstance());
            register(AutoRegister.getInstance());
            register(AuctionHelper.getInstance());
            register(AutoLeave.getInstance());
            register(AutoTool.getInstance());
            register(AutoEat.getInstance());
            register(AutoAccept.getInstance());
            register(AutoDeliver.getInstance());
            register(ClanUpgrader.getInstance());
            register(AutoMine.getInstance().requireBeta());
            register(AutoBuy.getInstance().requireBeta());
            register(AutoVillager.getInstance().requireBeta());
            register(AutoAppleFarm.getInstance().requireBeta());
            register(AutoWarden.getInstance().requireBeta());
            register(AutoSell.getInstance());
            register(PotionCombiner.getInstance());
            register(AutoCollector.getInstance());
            register(BotManager.getInstance());
            register(ChestStealer.getInstance());
            register(InfoReplace.getInstance());
            if (ProfileAPI.get().getModel().getRole().priorityHigherOrEquals(RoleObject.ADMIN)) {
                register(Dev.getInstance());
            }
            register(StreamerMod.getInstance());
            register(YTMODE.getInstance());
            register(AdminRecord.getInstance());
            register(AdminNewRecord.getInstance());
            register(NameProtect.getInstance());
            register(Globals.getInstance());
            register(Party.getInstance());
            register(DiscordRPC.getInstance());
            register(DuelHelper.getInstance());
            register(AutoMessage.getInstance());
            register(AirStuck.getInstance());
            register(AutoSprint.getInstance());
            register(Flight.getInstance());
            register(NoFall.getInstance());
            register(ScreenWalk.getInstance());
            register(Velocity.getInstance());
            register(NoSlow.getInstance());
            register(Spider.getInstance());
            register(ItemScroller.getInstance());
            register(NoPush.getInstance());
            register(BlockSlot.getInstance());
            register(NoRender.getInstance());
            ProjectilePrediction.getInstance();
            register(Tags.getInstance());
            register(ArmorBar.getInstance());
            register(ShulkerPreview.getInstance());
            register(SkeletonEsp.getInstance());
            register(Chams.getInstance());
            register(BlockEsp.getInstance());
            register(SeeInvisible.getInstance());
            register(Torus.getInstance());
            TotemGhost.getInstance();
            register(Crosshair.getInstance());
            register(Arrows.getInstance());
            register(BassBoost.getInstance());
            register(ClickAction.getInstance());
            register(AutoExp.getInstance());
            register(ElytraHelper.getInstance());
            register(GodMode.getInstance());
            register(NoPlayerDelay.getInstance());
            register(FreeCamera.getInstance());
            register(CameraFeature.getInstance());
            register(SwordAnimations.getInstance());
            register(ViewModel.getInstance());
            register(Interface.getInstance());
            SmoothFeature.getInstance();
            register(AspectRatio.getInstance());
            register(StructureInfo.getInstance());
            register(WardenEsp.getInstance());
            register(JumpCircle.getInstance());
            register(BlockOverlay.getInstance());
            register(Particles.getInstance());
            register(MotionBlur.getInstance());
            register(CustomWorld.getInstance());
            register(Brightness.getInstance());
            register(ServerHelper.getInstance());
            register(PotionThrower.getInstance());
            register(UseTracker.getInstance());
            // Requested registry completeness: expose these original ModuleInfo classes without changing their implementations.
            register(client.modules.combat.ProjectileHelper.getInstance());
            register(client.modules.misc.WardenHelper.getInstance());
            register(SmoothFeature.getInstance());
            register(TotemGhost.getInstance());
        }
    }

    public static void unregister(Module module0_2) {
        modules.remove(module0_2);
    }
}

