package com.deluxe.lib.discord;

import com.sun.jna.Structure;
import java.util.List;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public class DiscordPresence extends Structure {

    public String state;

    public String details;

    public long startTimestamp;

    public long endTimestamp;

    public String largeImageKey;

    public String largeImageText;

    public String smallImageKey;

    public String smallImageText;

    public String partyId;

    public int partySize;

    public int partyMax;

    public String partyPrivacy;

    public String matchSecret;

    public String joinSecret;

    public String spectateSecret;

    public String button_label_1;

    public String button_url_1;

    public String button_label_2;

    public String button_url_2;

    public int instance;

    private static final String TEXT_UTF_8 = "UTF-8";

    private static final String TEXT_STATE = "state";

    private static final String TEXT_DETAILS = "details";

    private static final String TEXT_STARTTIMESTAMP = "startTimestamp";

    private static final String TEXT_ENDTIMESTAMP = "endTimestamp";

    private static final String TEXT_LARGEIMAGEKEY = "largeImageKey";

    private static final String TEXT_LARGEIMAGETEXT = "largeImageText";

    private static final String TEXT_SMALLIMAGEKEY = "smallImageKey";

    private static final String TEXT_SMALLIMAGETEXT = "smallImageText";

    private static final String TEXT_PARTYID = "partyId";

    private static final String TEXT_PARTYSIZE = "partySize";

    private static final String TEXT_PARTYMAX = "partyMax";

    private static final String TEXT_PARTYPRIVACY = "partyPrivacy";

    private static final String TEXT_MATCHSECRET = "matchSecret";

    private static final String TEXT_JOINSECRET = "joinSecret";

    private static final String TEXT_SPECTATESECRET = "spectateSecret";

    private static final String TEXT_BUTTON_LABEL_1 = "button_label_1";

    private static final String TEXT_BUTTON_URL_1 = "button_url_1";

    private static final String TEXT_BUTTON_LABEL_2 = "button_label_2";

    private static final String TEXT_BUTTON_URL_2 = "button_url_2";

    private static final String TEXT_INSTANCE = "instance";

    public DiscordPresence() {
        this.setStringEncoding(TEXT_UTF_8);
    }

    protected List<String> getFieldOrder() {
        return List.of(TEXT_STATE, TEXT_DETAILS, TEXT_STARTTIMESTAMP, TEXT_ENDTIMESTAMP, TEXT_LARGEIMAGEKEY, TEXT_LARGEIMAGETEXT, TEXT_SMALLIMAGEKEY, TEXT_SMALLIMAGETEXT, TEXT_PARTYID, TEXT_PARTYSIZE, TEXT_PARTYMAX, TEXT_PARTYPRIVACY, TEXT_MATCHSECRET, TEXT_JOINSECRET, TEXT_SPECTATESECRET, TEXT_BUTTON_LABEL_1, TEXT_BUTTON_URL_1, TEXT_BUTTON_LABEL_2, TEXT_BUTTON_URL_2, TEXT_INSTANCE);
    }
}
