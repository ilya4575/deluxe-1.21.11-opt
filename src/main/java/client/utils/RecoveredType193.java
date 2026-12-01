package client.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
import net.minecraft.particle.ParticlesMode;
import net.minecraft.util.Arm;

public class RecoveredType193 implements MinecraftAccess {

    private final Random field12729 = new Random();

    private final ArrayList<RecoveredType188> field12730;

    private final ArrayList<String> field12731;

    private static final String TEXT_VANILLA = "Vanilla";

    private static final String TEXT_VANILLA_2 = "vanilla";

    private static final String field12732 = "1.21.11";

    private static final String field12733 = "1.21.10";

    private static final String field12734 = "1.21.9";

    private static final String field12735 = "1.21.8";

    private static final String TEXT_OPTIFINE = "OptiFine";

    private static final String TEXT_VANILLA_3 = "vanilla";

    private static final String field12736 = "1.21.11_HD_U_J7";

    private static final String field12737 = "1.21.9_HD_U_J6";

    private static final String field12738 = "1.21.8_HD_U_J5";

    private static final String TEXT_FABRIC = "Fabric";

    private static final String TEXT_FABRIC_2 = "fabric";

    private static final String field12739 = "0.18.0";

    private static final String field12740 = "0.17.2";

    private static final String field12741 = "0.16.14";

    private static final String TEXT_FORGE = "Forge";

    private static final String TEXT_FORGE_2 = "forge";

    private static final String field12742 = "58.0.12";

    private static final String field12743 = "57.1.4";

    private static final String field12744 = "56.0.34";

    private static final String TEXT_NEOFORGE = "NeoForge";

    private static final String TEXT_NEOFORGE_2 = "neoforge";

    private static final String field12745 = "21.11.14";

    private static final String field12746 = "21.11.7";

    private static final String field12747 = "21.10.29";

    private static final String TEXT_QUILT = "Quilt";

    private static final String TEXT_QUILT_2 = "quilt";

    private static final String field12748 = "0.29.1";

    private static final String field12749 = "0.28.3";

    private static final String TEXT_LUNAR_CLIENT = "Lunar Client";

    private static final String field12750 = "lunarclient:v%s";

    private static final String field12751 = "3.4.11-8f21a0c";

    private static final String field12752 = "3.4.9-b7d1a02";

    private static final String field12753 = "3.3.7-c40e91d";

    private static final String TEXT_LABYMOD = "LabyMod";

    private static final String field12754 = "labymod:%s";

    private static final String field12755 = "4.2.41";

    private static final String field12756 = "4.2.35";

    private static final String field12757 = "4.2.28";

    private static final String TEXT_FEATHER = "Feather";

    private static final String field12758 = "feather:%s";

    private static final String field12759 = "1.9.4";

    private static final String field12760 = "1.9.1";

    private static final String field12761 = "1.8.7";

    private static final String TEXT_CHEATBREAKER = "CheatBreaker";

    private static final String TEXT_CHEATBREAKER_2 = "cheatbreaker";

    private static final String field12762 = "1.8.9";

    private static final String field12763 = "1.12.2";

    private static final String TEXT_RU_RU = "ru_ru";

    private static final String TEXT_RU_RU_2 = "ru_ru";

    private static final String TEXT_RU_RU_3 = "ru_ru";

    private static final String TEXT_RU_RU_4 = "ru_ru";

    private static final String TEXT_RU_RU_5 = "ru_ru";

    private static final String TEXT_RU_RU_6 = "ru_ru";

    private static final String TEXT_RU_RU_7 = "ru_ru";

    private static final String TEXT_EN_US = "en_us";

    private static final String TEXT_EN_US_2 = "en_us";

    private static final String TEXT_UK_UA = "uk_ua";

    private static final String TEXT_BE_BY = "be_by";

    private static final String TEXT_KK_KZ = "kk_kz";

    private static final String TEXT_EN_GB = "en_gb";

    public RecoveredType204 operation4234() {
        RecoveredType188 value1 = this.field12730.get(this.field12729.nextInt(this.field12730.size()));
        SyncedClientOptions value2 = DELUXE_CLIENT.options == null ? SyncedClientOptions.createDefault() : DELUXE_CLIENT.options.getSyncedOptions();
        int intValue3 = value2.playerModelParts();
        if (this.field12729.nextInt(3) == 0) {
            for (PlayerModelPart value7 : PlayerModelPart.values()) {
                intValue3 = this.field12729.nextInt(4) == 0 ? intValue3 & ~value7.getBitFlag() : intValue3 | value7.getBitFlag();
            }
        }
        return new RecoveredType204(value1, value1.getField5061().get(this.field12729.nextInt(value1.getField5061().size())), new SyncedClientOptions(this.field12731.get(this.field12729.nextInt(this.field12731.size())), Math.min(32, value2.viewDistance() + this.field12729.nextInt(5)), value2.chatVisibility(), value2.chatColorsEnabled(), intValue3, this.field12729.nextInt(9) == 0 ? Arm.LEFT : Arm.RIGHT, this.field12729.nextBoolean(), this.field12729.nextBoolean(), ParticlesMode.values()[this.field12729.nextInt(ParticlesMode.values().length)]));
    }

    public RecoveredType193() {
        this.field12730 = new ArrayList<>(Arrays.asList(new RecoveredType188(TEXT_VANILLA, TEXT_VANILLA_2, field12732, field12733, field12734, field12735), new RecoveredType188(TEXT_OPTIFINE, TEXT_VANILLA_3, field12736, field12737, field12738), new RecoveredType188(TEXT_FABRIC, TEXT_FABRIC_2, field12739, field12740, field12741), new RecoveredType188(TEXT_FORGE, TEXT_FORGE_2, field12742, field12743, field12744), new RecoveredType188(TEXT_NEOFORGE, TEXT_NEOFORGE_2, field12745, field12746, field12747), new RecoveredType188(TEXT_QUILT, TEXT_QUILT_2, field12748, field12749), new RecoveredType188(TEXT_LUNAR_CLIENT, field12750, field12751, field12752, field12753), new RecoveredType188(TEXT_LABYMOD, field12754, field12755, field12756, field12757), new RecoveredType188(TEXT_FEATHER, field12758, field12759, field12760, field12761), new RecoveredType188(TEXT_CHEATBREAKER, TEXT_CHEATBREAKER_2, field12762, field12763)));
        this.field12731 = new ArrayList<>(Arrays.asList(TEXT_RU_RU, TEXT_RU_RU_2, TEXT_RU_RU_3, TEXT_RU_RU_4, TEXT_RU_RU_5, TEXT_RU_RU_6, TEXT_RU_RU_7, TEXT_EN_US, TEXT_EN_US_2, TEXT_UK_UA, TEXT_BE_BY, TEXT_KK_KZ, TEXT_EN_GB));
    }
}
