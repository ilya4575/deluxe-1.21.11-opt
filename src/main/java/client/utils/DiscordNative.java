package client.utils;

import com.deluxe.lib.discord.DiscordUser;
import com.deluxe.lib.discord.DiscordHandlers;
import com.deluxe.lib.discord.DiscordPresence;
import com.sun.jna.Callback;
import com.sun.jna.Library;
import com.sun.jna.Native;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public interface DiscordNative extends Library {

    DiscordNative field279 = (DiscordNative) Native.load("discord-rpc", DiscordNative.class);

    void Discord_Initialize(String text1, DiscordHandlers value2, boolean flag3, String text4);

    void Discord_Shutdown();

    void Discord_RunCallbacks();

    void Discord_UpdatePresence(DiscordPresence value1);

    void Discord_ClearPresence();

    public interface NestedType445 extends Callback {

        void apply(String text1_2);
    }

    public interface NestedType446 extends Callback {

        void apply(DiscordUser value1_2);
    }

    public interface NestedType447 extends Callback {

        void apply(int intValue1, String text2);
    }

    public interface NestedType448 extends Callback {

        void apply(DiscordUser value1_3);
    }
}
