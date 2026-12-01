package client.utils;

import client.events.RecoveredType145;
import client.events.RecoveredType290;
import client.mixins.MinecraftClientAccessor;
import client.modules.misc.AutoRegister;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.session.Session;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.Formatting;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public final class AccountManager {

    private static final AccountManager field3585 = new AccountManager();

    private ArrayList<Account> field3586 = new ArrayList<>();

    private Account field3587;

    private long field3588;

    private Path field3589;

    private final EventListener<RecoveredType145> field3590 = value1 -> {
        MinecraftClient client2 = MinecraftClient.getInstance();
        if (client2 != null) {
            if (value1.operation1876() && value1.getField4685() instanceof CommandExecutionC2SPacket packet3) {
                String[] text7 = packet3.command().trim().split(field3601);
                if (text7.length >= 2 && (text7[0].equalsIgnoreCase(TEXT_REG) || text7[0].equalsIgnoreCase(TEXT_REGISTER) || text7[0].equalsIgnoreCase(field3602) || text7[0].equalsIgnoreCase(TEXT_LOGIN))) {
                    client2.execute(() -> AutoRegister.getInstance().field4273.operation5055(text7[1]));
                }
            }
            if (this.field3587 != null) {
                Account value6 = this.field3587;
                if (value1.operation1876() && value1.getField4685() instanceof ChatMessageC2SPacket packet8) {
                    client2.execute(() -> value6.operation4287(packet8.chatMessage()));
                } else if (value1.operation1880() && value1.getField4685() instanceof GameJoinS2CPacket) {
                    client2.execute(() -> {
                        if (client2.getCurrentServerEntry() != null) {
                            value6.setField12938(operation1471(client2.getCurrentServerEntry().address));
                            this.operation1469();
                        }
                    });
                }
            }
        }
    };

    private final EventListener<RecoveredType290> field3591 = value1_2 -> {
        MinecraftClient client2_2 = MinecraftClient.getInstance();
        if (client2_2 != null && this.field3587 != null && client2_2.player != null && client2_2.world != null) {
            Team value3 = client2_2.world.getScoreboard().getScoreHolderTeam(client2_2.player.getNameForScoreboard());
            String text4 = value3 != null && value3.getPrefix() != null ? Formatting.strip(value3.getPrefix().getString()).replaceAll(field3600, "") : "";
            if (!text4.isEmpty() && !text4.equals(this.field3587.getField12939())) {
                this.field3587.setField12939(text4);
                this.operation1469();
            }
        }
    };

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_ALTMANAGER_TXT = "altmanager.txt";

    private static final String field3592 = "—";

    private static final String field3593 = ":";

    private static final String field3594 = "\\.";

    private static final String field3595 = "—";

    private static final String field3596 = "\t";

    private static final String TEXT_MICROSOFT = "MICROSOFT";

    private static final long field3597 = 24L;

    private static final long field3598 = 60L;

    private static final long field3599 = 60000L;

    private static final String field3600 = "[^\\p{L}\\p{N}]";

    private static final String field3601 = "\\s+";

    private static final String TEXT_REG = "reg";

    private static final String TEXT_REGISTER = "register";

    private static final String field3602 = "l";

    private static final String TEXT_LOGIN = "login";

    public void operation1444(Account value1_3) {
        MinecraftClient client2_3 = MinecraftClient.getInstance();
        if (client2_3 != null && value1_3 != null) {
            ((MinecraftClientAccessor) client2_3).setUser(new Session(value1_3.getField12935(), value1_3.getField12936(), "", Optional.empty(), Optional.empty()));
            this.operation1448();
            this.field3587 = value1_3;
            this.field3588 = System.currentTimeMillis();
            this.operation1469();
        }
    }

    public void operation1445(Account value1_4) {
        value1_4.setField12942(!value1_4.isField12942());
        this.operation1469();
    }

    public ArrayList<Account> getField3586() {
        return this.field3586;
    }

    private AccountManager() {
        this.field3589 = FabricLoader.getInstance().getConfigDir().resolve(TEXT_DELUXE).resolve(TEXT_ALTMANAGER_TXT);
        this.operation1457();
        this.operation1459();
    }

    public void operation1448() {
        if (this.field3587 != null && this.field3588 > 0L) {
            this.field3587.operation4291(System.currentTimeMillis() - this.field3588);
        }
        this.field3588 = System.currentTimeMillis();
    }

    public int operation1450(Account.NestedType557 value1_5) {
        int intValue2_2 = 0;
        for (Account value4 : this.field3586) {
            if (value4.getField12937() == value1_5) {
                intValue2_2++;
            }
        }
        return intValue2_2;
    }

    public Account getField3587() {
        return this.field3587;
    }

    public void operation1453(Account value1_6) {
        if (value1_6 == this.field3587) {
            this.operation1448();
            this.field3587 = null;
        }
        this.field3586.remove(value1_6);
        this.operation1469();
    }

    private static long operation1454(long longValue0, long longValue2, long longValue4) {
        return ((longValue0 * field3597 + longValue2) * field3598 + longValue4) * field3599;
    }

    private static String operation1455(String text0) {
        return text0 == null ? "" : text0.replace('\t', ' ').replace('\n', ' ');
    }

    public ArrayList<Account> operation1456(String text1) {
        String text2_3 = text1 == null ? "" : text1.trim().toLowerCase(Locale.ROOT);
        ArrayList<Account> list3 = new ArrayList<>();
        for (Account value5 : this.field3586) {
            if (text2_3.isEmpty() || value5.getField12935().toLowerCase(Locale.ROOT).contains(text2_3)) {
                list3.add(value5);
            }
        }
        list3.sort((value0, value1x) -> value0.isField12942() != value1x.isField12942() ? (value0.isField12942() ? -1 : 1) : Long.compare(value1x.getField12940(), value0.getField12940()));
        return list3;
    }

    private void operation1457() {
        this.field3586.clear();
        try {
            if (Files.exists(this.field3589)) {
                for (String text2_4 : Files.readAllLines(this.field3589, StandardCharsets.UTF_8)) {
                    Account value3_2 = operation1470(text2_4);
                    if (value3_2 != null) {
                        this.field3586.add(value3_2);
                    }
                }
            }
        } catch (IOException exception4) {
        }
        if (this.field3586.isEmpty()) {
            this.operation1468();
            this.operation1469();
        }
    }

    public static AccountManager getField3585() {
        return field3585;
    }

    private void operation1459() {
        MinecraftClient client1 = MinecraftClient.getInstance();
        Session value2 = client1 != null ? client1.getSession() : null;
        if (value2 != null) {
            for (Account value4_2 : this.field3586) {
                if (value4_2.getField12935().equalsIgnoreCase(value2.getUsername())) {
                    this.field3587 = value4_2;
                    this.field3588 = System.currentTimeMillis();
                    return;
                }
            }
        }
    }

    public Account operation1460(String text1_2) {
        String text2_5 = text1_2.trim();
        if (text2_5.isEmpty()) {
            return null;
        } else {
            for (Account value4_3 : this.field3586) {
                if (value4_3.getField12935().equalsIgnoreCase(text2_5)) {
                    return value4_3;
                }
            }
            Account value5_2 = Account.operation4282(text2_5);
            this.field3586.add(value5_2);
            this.operation1469();
            return value5_2;
        }
    }

    public long operation1461(Account value1_7) {
        return value1_7.getField12941() + (value1_7 == this.field3587 && this.field3588 > 0L ? Math.max(0L, System.currentTimeMillis() - this.field3588) : 0L);
    }

    public void operation1462(Account value1_8, String text2) {
        String text3_2 = text2 == null ? "" : text2.trim();
        if (value1_8 != null && !text3_2.isEmpty() && !text3_2.equals(value1_8.getField12935())) {
            for (Account value5_3 : this.field3586) {
                if (value5_3 != value1_8 && value5_3.getField12935().equalsIgnoreCase(text3_2)) {
                    return;
                }
            }
            value1_8.setField12935(text3_2);
            if (value1_8.getField12937() == Account.NestedType557.CRACKED) {
                value1_8.setField12936(Account.operation4295(text3_2));
            }
            if (value1_8 == this.field3587) {
                this.operation1444(value1_8);
            }
            this.operation1469();
        }
    }

    private void operation1463(String text1_3, String text2_2, String text3, long longValue4_2, long longValue6, boolean flag8) {
        this.field3586.add(new Account(text1_3, Account.operation4295(text1_3), Account.NestedType557.CRACKED, text3, text2_2, longValue4_2, longValue6, flag8));
    }

    public boolean operation1464(Account value1_9) {
        return value1_9 != null && value1_9 == this.field3587;
    }

    private static long operation1467(int intValue0, int intValue1, int intValue2) {
        return LocalDate.of(intValue0, intValue1, intValue2).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    private void operation1468() {
    }

    public void operation1469() {
        try {
            Files.createDirectories(this.field3589.getParent());
            StringBuilder text1_4 = new StringBuilder();
            for (Account value3_3 : this.field3586) {
                text1_4.append(operation1455(value3_3.getField12935())).append('\t').append(value3_3.getField12936()).append('\t').append(value3_3.getField12937()).append('\t').append(operation1455(value3_3.getField12938())).append('\t').append(operation1455(value3_3.getField12939())).append('\t').append(value3_3.getField12940()).append('\t').append(value3_3 == this.field3587 ? this.operation1461(value3_3) : value3_3.getField12941()).append('\t').append(value3_3.isField12942()).append('\t').append('1').append('\n');
            }
            Files.writeString(this.field3589, text1_4.toString(), StandardCharsets.UTF_8);
        } catch (IOException exception4_2) {
        }
    }

    private static Account operation1470(String text0_2) {
        if (text0_2 != null && !text0_2.isBlank()) {
            String[] text1_5 = text0_2.split(field3596, -1);
            if (text1_5.length < 9) {
                return null;
            } else {
                try {
                    return new Account(text1_5[0], UUID.fromString(text1_5[1]), TEXT_MICROSOFT.equals(text1_5[2]) ? Account.NestedType557.MICROSOFT : Account.NestedType557.CRACKED, text1_5[3], text1_5[4], Long.parseLong(text1_5[5]), Long.parseLong(text1_5[6]), Boolean.parseBoolean(text1_5[7]));
                } catch (RuntimeException exception3) {
                    return null;
                }
            }
        } else {
            return null;
        }
    }

    public static String operation1471(String text0_3) {
        if (text0_3 != null && !text0_3.isBlank()) {
            String text1_6 = text0_3.trim().toLowerCase(Locale.ROOT).split(field3593, 2)[0];
            String[] text2_6 = text1_6.split(field3594);
            String text3_3 = text2_6.length >= 2 ? text2_6[text2_6.length - 2] : text2_6[0];
            return text3_3.isEmpty() ? field3595 : Character.toUpperCase(text3_3.charAt(0)) + text3_3.substring(1);
        } else {
            return field3592;
        }
    }
}
