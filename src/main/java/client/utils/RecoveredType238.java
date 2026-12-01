package client.utils;

import client.events.EventBus;
import client.events.RecoveredType202;
import client.modules.Category;

public final class RecoveredType238 {

    private static final int field6586 = 5;

    private static final RecoveredType238 field6587 = new RecoveredType238();

    private static volatile int field6588 = 5;

    private static volatile boolean field6589;

    private static final int field6590 = 33554431;

    private static final float field6591 = -4000.0F;

    private static final String field6592 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 .,:;!?-_()[]{}<>/\\|@#$%^&*+=\"'`~";

    private static final String field6593 = "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯабвгдеёжзийклмнопрстуфхцчшщъыьэюя";

    private static final String field6594 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789αβγδεζηθικλμνξ";

    private final EventListener<RecoveredType202> field6595 = value1 -> {
        if (field6588 > 0) {
            field6588--;
            if (!field6589) {
                operation2414();
            }
            try {
                this.operation2412();
            } catch (Throwable exception4) {
            }
            try {
                this.operation2409();
            } catch (Throwable exception3) {
            }
            if (field6588 <= 0) {
                EventBus.getInstance().unsubscribe(field6587);
            }
        }
    };

    private static final String field6596 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789 .,:;!?-_()[]{}<>/\\|@#$%^&*+=\"'`~АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯабвгдеёжзийклмнопрстуфхцчшщъыьэюя";

    private static final String field6597 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789αβγδεζηθικλμνξ";

    private static final float field6598 = 8.0F;

    private static final float field6599 = -4000.0F;

    private static final int field6600 = 33554431;

    private static final float field6601 = -4000.0F;

    private static final int field6602 = 33554431;

    private static final int field6603 = 33554431;

    private static final int field6604 = 33554431;

    private static final int field6605 = 33554431;

    private static final float field6606 = -4000.0F;

    private static final float field6607 = 0.5F;

    private static final int field6608 = 33554431;

    private static final float field6609 = -4000.0F;

    private static final float field6610 = 0.5F;

    private static final int field6611 = 33554431;

    private static final float field6612 = -4000.0F;

    private static final int field6613 = 33554431;

    private static final float field6614 = -4000.0F;

    private static final float field6615 = 0.5F;

    private static final int field6616 = 33554431;

    private static final float field6617 = -4000.0F;

    private static final float field6618 = 0.25F;

    private static final int field6619 = 33554431;

    private static final float field6620 = -4000.0F;

    private static final float field6621 = 4.0F;

    private static final float field6622 = 4.0F;

    private static final float field6623 = 3.0F;

    private static final int field6624 = 33554431;

    private static final float field6625 = -4000.0F;

    private static final float field6626 = 0.003921569F;

    private static final float field6627 = -4000.0F;

    private static final int field6628 = 33554431;

    private static final float field6629 = 0.003921569F;

    private static final float field6630 = -4000.0F;

    private static final float field6631 = 8.0F;

    private static final float field6632 = -4000.0F;

    private static final float field6633 = 8.0F;

    private static final int field6634 = 33554431;

    private static final float field6635 = -4000.0F;

    private static final float field6636 = -4000.0F;

    private static final float field6637 = 0.5F;

    private static final float field6638 = 0.5F;

    private static final int field6639 = 33554431;

    private static final float field6640 = -4000.0F;

    private static final float field6641 = 0.5F;

    private static final float field6642 = 0.5F;

    private static final float field6643 = 0.5F;

    private static final int field6644 = 33554431;

    private static final float field6645 = -4000.0F;

    private static final int field6646 = 33554431;

    private static final float field6647 = 0.5F;

    private static final float field6648 = -4000.0F;

    private static final int field6649 = 33554431;

    private static final float field6650 = 0.5F;

    private static final float field6651 = 0.5F;

    private static final float field6652 = -4000.0F;

    private static final float field6653 = 0.5F;

    private static final int field6654 = 33554431;

    private static final int field6655 = 33554431;

    private static final float field6656 = -4000.0F;

    private static final int field6657 = 33554431;

    private static final int field6658 = 33554431;

    private static final String TEXT_ICONS = "icons";

    private static final String field6659 = "keyCodec";

    private static final String field6660 = "Ag";

    private static final float field6661 = -4000.0F;

    private static final float field6662 = 6.0F;

    private static final float field6663 = 0.5F;

    private static final float field6664 = 0.35F;

    private static final float field6665 = 0.5F;

    private static final float field6666 = 0.003921569F;

    private static final String field6667 = "aM";

    private static final String field6668 = "Ag";

    private static final float field6669 = -4000.0F;

    private static final float field6670 = 6.0F;

    private static final int field6671 = 33554431;

    private static final float field6672 = -4000.0F;

    private static final int field6673 = 33554431;

    private static final String field6674 = "assets/deluxe/textures/gui/clickgui/search.png";

    private static final String field6675 = "assets/deluxe/textures/gui/clickgui/chev.png";

    private static final String field6676 = "assets/deluxe/textures/gui/clickgui/chevright.png";

    private static final String field6677 = "assets/deluxe/textures/gui/clickgui/check.png";

    private static final String field6678 = "assets/deluxe/textures/gui/clickgui/picker.png";

    private static final String field6679 = "assets/deluxe/textures/gui/clickgui/bindkey.png";

    private static final float field6680 = -4000.0F;

    private static final int field6681 = 33554431;

    private void operation2409() {
        for (Category value4 : Category.values()) {
            RecoveredType94.operation3324(RecoveredType24.operation866(value4), field6672, 0.0F, 2.0F, 2.0F, 0.0F, field6673);
        }
        for (String text8 : new String[] { field6674, field6675, field6676, field6677, field6678, field6679 }) {
            RecoveredType94.operation3324(text8, field6680, 0.0F, 2.0F, 2.0F, 0.0F, field6681);
        }
    }

    public static void operation2410() {
        EventBus.getInstance().subscribe(field6587);
    }

    public static void operation2411() {
        field6588 = 5;
        field6589 = false;
        EventBus.getInstance().unsubscribe(field6587);
        EventBus.getInstance().subscribe(field6587);
    }

    private void operation2412() {
        RecoveredType94.operation3371(field6599, 0.0F, 2.0F, 2.0F, 1.0F, field6600);
        RecoveredType94.operation3312(field6601, 0.0F, 2.0F, 2.0F, 1.0F, field6602, field6603, field6604, field6605);
        RecoveredType94.operation3397(field6606, 0.0F, 2.0F, 2.0F, 1.0F, field6607, field6608);
        RecoveredType94.operation3362(field6609, 0.0F, 2.0F, 2.0F, 1.0F, field6610, field6611);
        RecoveredType94.operation3422(field6612, 1.0F, 1.0F, field6613);
        RecoveredType94.operation3316(field6614, 1.0F, 1.0F, field6615, field6616);
        RecoveredType94.operation3333(field6617, 0.0F, 2.0F, 1.0F, field6618, 2, field6619);
        RecoveredType94.operation3399(field6620, 0.0F, field6621, field6622, 2.0F, 2.0F, 2.0F, 2.0F, field6623, 1.0F, 0.0F, 0.0F, 1.0F, field6624);
        RecoveredType94.operation3425(field6625, 0.0F, 2.0F, 2.0F, field6626);
        RecoveredType94.operation3325(field6627, 0.0F, 2.0F, 2.0F, field6628, field6629);
        RecoveredType94.operation3323(field6630, 0.0F, 2.0F, 2.0F, 1.0F, field6631);
        RecoveredType94.operation3405(field6632, 0.0F, 2.0F, 2.0F, 1.0F, field6633, 1.0F, field6634);
        RecoveredType94.operation3354(field6635, 0.0F, 2.0F, 2.0F, 1.0F);
        RecoveredType94.operation3407(field6636, 0.0F, 2.0F, 2.0F, field6637, field6638, 1.0F, field6639);
        RecoveredType94.operation3392(field6640, 0.0F, 2.0F, 2.0F, field6641, field6642, 1.0F, field6643, field6644);
        RecoveredType94.operation3315(field6645, 0.0F, 2.0F, 2.0F, 1.0F, field6646, field6647);
        RecoveredType94.operation3347(field6648, 1.0F, field6649, field6650, field6651);
        RecoveredType94.operation3329(field6652, 0.0F, 2.0F, 2.0F, 1.0F, 1.0F, 1.0F, field6653, field6654, field6655);
        RecoveredType94.operation3292(field6656, 0.0F, 2.0F, 2.0F, 1.0F, field6657, field6658, TEXT_ICONS, field6659, 1.0F, 2.0F, 2.0F, 0.0F);
        RecoveredType94.operation3388(RecoveredType95.SEMI_BOLD.getField9918(), field6660, field6661, 0.0F, field6662, field6663, field6664, field6665, field6666);
        for (RecoveredType95 value4_2 : RecoveredType95.values()) {
            RecoveredType267.operation4839(value4_2, value4_2 == RecoveredType95.ICONS ? field6667 : field6668, field6669, 0.0F, field6670, field6671);
        }
    }

    private RecoveredType238() {
    }

    public static void operation2414() {
        String text0 = field6596;
        for (RecoveredType95 value4_3 : RecoveredType95.values()) {
            try {
                RecoveredType267.operation4834(value4_3, value4_3 == RecoveredType95.ICONS ? field6597 : text0, field6598);
            } catch (Throwable exception6) {
            }
        }
        field6589 = true;
    }
}
