package com.deluxe.lib.discord;

import client.utils.DiscordNative;
import com.sun.jna.Structure;
import java.util.List;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class DiscordHandlers extends Structure {

    public DiscordNative.NestedType448 ready;

    public DiscordNative.NestedType447 disconnected;

    public DiscordNative.NestedType447 errored;

    public DiscordNative.NestedType445 joinGame;

    public DiscordNative.NestedType445 spectateGame;

    public DiscordNative.NestedType446 joinRequest;

    private static final String TEXT_READY = "ready";

    private static final String TEXT_DISCONNECTED = "disconnected";

    private static final String TEXT_ERRORED = "errored";

    private static final String TEXT_JOINGAME = "joinGame";

    private static final String TEXT_SPECTATEGAME = "spectateGame";

    private static final String TEXT_JOINREQUEST = "joinRequest";

    protected List<String> getFieldOrder() {
        return List.of(TEXT_READY, TEXT_DISCONNECTED, TEXT_ERRORED, TEXT_JOINGAME, TEXT_SPECTATEGAME, TEXT_JOINREQUEST);
    }
}
