package com.deluxe.lib.discord;

import com.sun.jna.Structure;
import java.util.List;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class DiscordUser extends Structure {

    public String userId;

    public String username;

    public String discriminator;

    public String avatar;

    private static final String TEXT_UTF_8 = "UTF-8";

    private static final String TEXT_USERID = "userId";

    private static final String TEXT_USERNAME = "username";

    private static final String TEXT_DISCRIMINATOR = "discriminator";

    private static final String TEXT_AVATAR = "avatar";

    public DiscordUser() {
        this.setStringEncoding(TEXT_UTF_8);
    }

    protected List<String> getFieldOrder() {
        return List.of(TEXT_USERID, TEXT_USERNAME, TEXT_DISCRIMINATOR, TEXT_AVATAR);
    }
}
