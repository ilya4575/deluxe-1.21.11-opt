package client.utils;

import java.util.ArrayList;

public record RecoveredType229(String kind, String anchor, float x, float y, float field6215, float rotationX, float rotationY, float rotationZ, float scale, float alignX, float alignY, float alignScale, boolean flying, ArrayList<String> targets) {

    public boolean isAnimatedHead() {
        return this.kind.equals("animated_head");
    }

    public float field6213() {
        return this.x;
    }

    public boolean isPet() {
        return this.kind.equals("pet");
    }

    public float field6214() {
        return this.y;
    }

    public boolean onBody() {
        return this.anchor.equals("body") || this.anchor.equals("shoulder");
    }
}
