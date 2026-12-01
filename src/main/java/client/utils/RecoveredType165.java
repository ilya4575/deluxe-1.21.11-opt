package client.utils;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

public final class RecoveredType165 {

    private static final float field11466 = 56.0F;

    private static final float field11467 = 80.0F;

    private static final float field11468 = 7.0F;

    private static final float field11469 = 38.0F;

    private static final int field11470 = 9;

    private static final float field11471 = 344.0F;

    private static final float field11472 = 92.0F;

    private static final float field11473 = 592.0F;

    private static final float field11474 = 396.0F;

    private static final float field11475 = 16.0F;

    private static final String field11476 = "Z";

    private static final String field11477 = "c";

    private final HashMap<String, RecoveredType220> field11478 = new HashMap<>();

    private final HashMap<Integer, RecoveredType220> field11479 = new HashMap<>();

    private final HashMap<Integer, RecoveredType220> field11480 = new HashMap<>();

    private final EnumMap<RecoveredType34, RecoveredType220> field11481 = new EnumMap<>(RecoveredType34.class);

    private final EnumMap<RecoveredType34, RecoveredType220> field11482 = new EnumMap<>(RecoveredType34.class);

    private final EnumMap<RecoveredType34, List<RecoveredType271>> field11483 = new EnumMap<>(RecoveredType34.class);

    private final EnumMap<RecoveredType34, String> field11484 = new EnumMap<>(RecoveredType34.class);

    private final HashMap<Integer, RecoveredType165.NestedType528> field11485 = new HashMap<>();

    private final ArrayList<RecoveredType165.NestedType526> field11486 = new ArrayList<>();

    private final RecoveredType165.NestedType527 field11487 = new RecoveredType165.NestedType527();

    private final RecoveredType165.NestedType527 field11488 = new RecoveredType165.NestedType527();

    private final RecoveredType165.NestedType527 field11489 = new RecoveredType165.NestedType527();

    private String field11490;

    private int field11491 = -1;

    private float field11492;

    private boolean field11493;

    private String field11494 = "";

    private float field11495;

    private float field11496;

    private float field11497;

    private long field11498;

    private long field11499;

    private Runnable field11500;

    private float field11501;

    private float field11502;

    private float field11503;

    private float field11504;

    private float field11505;

    private float field11506;

    private float field11507;

    private float field11508;

    private float field11509;

    private RecoveredType34 field11510;

    private RecoveredType34 field11511;

    private long field11512;

    private RecoveredType271 field11513;

    private RecoveredType271 field11514;

    private boolean field11515;

    private float field11516;

    private static final long field11517 = 1000000L;

    private static final float field11518 = -1.0F;

    private static final float field11519 = 0.05F;

    private static final long field11520 = 1000000L;

    private static final float field11521 = 1000.0F;

    private static final long field11522 = 1000000L;

    private static final String field11523 = "Надеть";

    private static final float field11524 = 5.5F;

    private static final String field11525 = "Снять";

    private static final float field11526 = 5.5F;

    private static final float field11527 = 51.5F;

    private static final float field11528 = 14.0F;

    private static final String TEXT_COSBACK = "cosBack";

    private static final float field11529 = 4.0F;

    private static final float field11530 = 105.0F;

    private static final float field11531 = 18.0F;

    private static final float field11532 = 18.0F;

    private static final String field11533 = "assets/deluxe/textures/gui/mainmenu/icons/back.png";

    private static final float field11534 = 4.75F;

    private static final float field11535 = 1.5F;

    private static final float field11536 = 113.75F;

    private static final float field11537 = 9.5F;

    private static final float field11538 = 9.5F;

    private static final float field11539 = 4.0F;

    private static final float field11540 = 105.0F;

    private static final float field11541 = 18.0F;

    private static final float field11542 = 18.0F;

    private static final String field11543 = "cracked by t.me/readysrs  /  Главная  /  Косметика";

    private static final float field11544 = 15.5F;

    private static final float field11545 = 110.5F;

    private static final float field11546 = 6.5F;

    private static final String field11547 = "Косметика.";

    private static final float field11548 = 124.5F;

    private static final float field11549 = 20.0F;

    private static final String field11550 = "Собирайте образ - предметы применяются сразу";

    private static final float field11551 = 159.5F;

    private static final float field11552 = 7.5F;

    private static final float field11553 = 14.0F;

    private static final float field11554 = 184.5F;

    private static final String TEXT_COSFIELDFOCUS = "cosFieldFocus";

    private static final float field11555 = 226.5F;

    private static final float field11556 = 19.5F;

    private static final float field11557 = 6.0F;

    private static final float field11558 = 0.031F;

    private static final float field11559 = 226.5F;

    private static final float field11560 = 19.5F;

    private static final float field11561 = 6.0F;

    private static final float field11562 = 0.5F;

    private static final float field11563 = 0.8F;

    private static final String field11564 = "assets/deluxe/textures/gui/mainmenu/icons/search.png";

    private static final float field11565 = 8.5F;

    private static final float field11566 = 9.75F;

    private static final float field11567 = 6.5F;

    private static final float field11568 = 6.5F;

    private static final float field11569 = 0.95F;

    private static final String field11570 = "Найти предмет во всех категориях...";

    private static final long field11571 = 1000L;

    private static final long field11572 = 500L;

    private static final String field11573 = "|";

    private static final float field11574 = 19.0F;

    private static final float field11575 = 6.25F;

    private static final float field11576 = 7.0F;

    private static final float field11577 = 226.5F;

    private static final float field11578 = 19.5F;

    private static final String TEXT_COSSEARCHCLEARSHOWN = "cosSearchClearShown";

    private static final float field11579 = 0.01F;

    private static final String TEXT_COSSEARCHCLEAR = "cosSearchClear";

    private static final float field11580 = 207.0F;

    private static final float field11581 = 19.5F;

    private static final float field11582 = 19.5F;

    private static final String field11583 = "c";

    private static final float field11584 = 216.75F;

    private static final float field11585 = 9.75F;

    private static final float field11586 = 5.5F;

    private static final float field11587 = 207.0F;

    private static final float field11588 = 19.5F;

    private static final float field11589 = 19.5F;

    private static final float field11590 = 14.0F;

    private static final float field11591 = 214.0F;

    private static final String field11592 = "Образ";

    private static final float field11593 = 13.0F;

    private static final float field11594 = 5.0F;

    private static final String field11595 = "Оружие";

    private static final float field11596 = 13.0F;

    private static final float field11597 = 22.5F;

    private static final float field11598 = 6.0F;

    private static final float field11599 = 226.5F;

    private static final String field11600 = "Снять всё";

    private static final float field11601 = 6.0F;

    private static final String TEXT_COSCLEAR = "cosClear";

    private static final float field11602 = 226.5F;

    private static final float field11603 = 9.0F;

    private static final float field11604 = 4.0F;

    private static final float field11605 = 9.0F;

    private static final float field11606 = 14.0F;

    private static final String field11607 = "c";

    private static final float field11608 = 226.5F;

    private static final float field11609 = 5.5F;

    private static final float field11610 = 3.0F;

    private static final float field11611 = 5.0F;

    private static final float field11612 = 226.5F;

    private static final float field11613 = 6.0F;

    private static final float field11614 = 226.5F;

    private static final float field11615 = 9.0F;

    private static final float field11616 = 4.0F;

    private static final float field11617 = 9.0F;

    private static final float field11618 = 14.0F;

    private static final float field11619 = 11.0F;

    private static final float field11620 = 6.0F;

    private static final float field11621 = 6.0F;

    private static final float field11622 = 3.0F;

    private static final float field11623 = 0.5F;

    private static final float field11624 = 0.25F;

    private static final float field11625 = 0.12F;

    private static final float field11626 = 226.5F;

    private static final float field11627 = 19.5F;

    private static final float field11628 = 226.5F;

    private static final float field11629 = 19.5F;

    private static final float field11630 = 6.0F;

    private static final float field11631 = 0.031F;

    private static final float field11632 = 0.04F;

    private static final float field11633 = 0.16F;

    private static final float field11634 = 0.078F;

    private static final float field11635 = 0.08F;

    private static final float field11636 = 0.6F;

    private static final float field11637 = 11.0F;

    private static final float field11638 = 9.75F;

    private static final float field11639 = 7.0F;

    private static final float field11640 = 7.0F;

    private static final float field11641 = 20.0F;

    private static final float field11642 = 6.25F;

    private static final float field11643 = 7.0F;

    private static final String field11644 = "0";

    private static final float field11645 = 6.0F;

    private static final float field11646 = 218.5F;

    private static final float field11647 = 6.75F;

    private static final float field11648 = 6.0F;

    private static final float field11649 = 0.34F;

    private static final float field11650 = 0.3F;

    private static final float field11651 = 218.5F;

    private static final float field11652 = 19.0F;

    private static final float field11653 = 4.0F;

    private static final float field11654 = 11.5F;

    private static final float field11655 = 11.5F;

    private static final float field11656 = 226.5F;

    private static final float field11657 = 19.5F;

    private static final float field11658 = 344.0F;

    private static final float field11659 = 14.0F;

    private static final float field11660 = 92.0F;

    private static final float field11661 = 592.0F;

    private static final float field11662 = 396.0F;

    private static final float field11663 = 54.0F;

    private static final float field11664 = 16.0F;

    private static final float field11665 = 15.0F;

    private static final long field11666 = 280L;

    private static final float field11667 = 0.999F;

    private static final float field11668 = 13.5F;

    private static final float field11669 = 13.5F;

    private static final float field11670 = 15.0F;

    private static final float field11671 = 0.4F;

    private static final float field11672 = 15.0F;

    private static final float field11673 = 0.4F;

    private static final float field11674 = 13.5F;

    private static final float field11675 = 13.5F;

    private static final float field11676 = 15.0F;

    private static final float field11677 = 0.6F;

    private static final float field11678 = 0.4F;

    private static final float field11679 = 15.0F;

    private static final float field11680 = 0.6F;

    private static final float field11681 = 0.4F;

    private static final float field11682 = 36.0F;

    private static final float field11683 = 0.5F;

    private static final float field11684 = 13.0F;

    private static final float field11685 = 7.0F;

    private static final long field11686 = 280L;

    private static final String field11687 = "0";

    private static final String field11688 = " по запросу";

    private static final float field11689 = 36.0F;

    private static final float field11690 = 17.0F;

    private static final float field11691 = 6.5F;

    private static final float field11692 = 0.85F;

    private static final float field11693 = 3.0F;

    private static final long field11694 = 170L;

    private static final float field11695 = 16.0F;

    private static final float field11696 = 158.0F;

    private static final float field11697 = 8.0F;

    private static final float field11698 = 10.0F;

    private static final float field11699 = 87.0F;

    private static final float field11700 = 7.0F;

    private static final float field11701 = 8.0F;

    private static final float field11702 = 4.0F;

    private static final float field11703 = 568.0F;

    private static final float field11704 = 8.0F;

    private static final float field11705 = 63.0F;

    private static final float field11706 = 4.0F;

    private static final String field11707 = "Здесь пока пусто";

    private static final String field11708 = "Ничего не найдено";

    private static final String field11709 = "assets/deluxe/textures/gui/mainmenu/icons/search.png";

    private static final float field11710 = 120.0F;

    private static final float field11711 = 14.0F;

    private static final float field11712 = 14.0F;

    private static final float field11713 = 0.22F;

    private static final float field11714 = 7.5F;

    private static final float field11715 = 137.0F;

    private static final float field11716 = 7.5F;

    private static final float field11717 = 9.0F;

    private static final float field11718 = 0.5F;

    private static final float field11719 = 24.0F;

    private static final String TEXT_COSTHUMB = "cosThumb";

    private static final float field11720 = 3.0F;

    private static final float field11721 = 8.0F;

    private static final float field11722 = 0.05F;

    private static final float field11723 = 0.5F;

    private static final float field11724 = 1.5F;

    private static final float field11725 = 0.9F;

    private static final float field11726 = 158.0F;

    private static final float field11727 = 29.0F;

    private static final String field11728 = "Ничего не надето";

    private static final float field11729 = 30.0F;

    private static final float field11730 = 14.5F;

    private static final float field11731 = 6.5F;

    private static final float field11732 = 4.0F;

    private static final long field11733 = 240L;

    private static final String field11734 = "Выберите предмет";

    private static final String field11735 = "Надето";

    private static final float field11736 = 30.0F;

    private static final float field11737 = 5.5F;

    private static final float field11738 = 5.5F;

    private static final float field11739 = 14.5F;

    private static final float field11740 = 14.5F;

    private static final float field11741 = 9.0F;

    private static final float field11742 = 9.0F;

    private static final float field11743 = 0.2F;

    private static final float field11744 = 18.0F;

    private static final float field11745 = 0.5F;

    private static final float field11746 = 14.5F;

    private static final float field11747 = 14.5F;

    private static final String TEXT_COSTAKEOFF = "cosTakeOff";

    private static final float field11748 = 22.0F;

    private static final float field11749 = 4.5F;

    private static final float field11750 = 18.0F;

    private static final float field11751 = 20.0F;

    private static final String field11752 = "c";

    private static final float field11753 = 13.0F;

    private static final float field11754 = 14.5F;

    private static final float field11755 = 5.5F;

    private static final float field11756 = 22.0F;

    private static final float field11757 = 4.5F;

    private static final float field11758 = 18.0F;

    private static final float field11759 = 20.0F;

    private static final float field11760 = 80.0F;

    private static final float field11761 = 14.0F;

    private static final float field11762 = 14.0F;

    private static final float field11763 = 0.01F;

    private static final float field11764 = 56.0F;

    private static final float field11765 = 80.0F;

    private static final long field11766 = 9L;

    private static final long field11767 = 240L;

    private static final float field11768 = 0.999F;

    private static final float field11769 = 38.0F;

    private static final float field11770 = 56.0F;

    private static final float field11771 = 5.0F;

    private static final float field11772 = 0.5F;

    private static final float field11773 = 8.0F;

    private static final float field11774 = 8.0F;

    private static final float field11775 = 16.0F;

    private static final float field11776 = 16.0F;

    private static final float field11777 = 5.0F;

    private static final float field11778 = 0.03F;

    private static final float field11779 = 0.025F;

    private static final long field11780 = 1400L;

    private static final float field11781 = 1400.0F;

    private static final double field11782 = Math.PI;

    private static final double field11783 = 2.0;

    private static final float field11784 = 56.0F;

    private static final float field11785 = 47.0F;

    private static final float field11786 = 5.5F;

    private static final float field11787 = 0.42F;

    private static final float field11788 = 4.0F;

    private static final float field11789 = 62.0F;

    private static final float field11790 = 48.0F;

    private static final float field11791 = 14.0F;

    private static final float field11792 = 5.0F;

    private static final float field11793 = 0.07F;

    private static final float field11794 = 0.2F;

    private static final String field11795 = "Бета";

    private static final float field11796 = 5.5F;

    private static final float field11797 = 56.0F;

    private static final float field11798 = 8.0F;

    private static final String field11799 = "Z";

    private static final float field11800 = 2.5F;

    private static final float field11801 = 7.0F;

    private static final float field11802 = 5.0F;

    private static final String field11803 = "Бета";

    private static final float field11804 = 8.0F;

    private static final float field11805 = 4.5F;

    private static final float field11806 = 5.5F;

    private static final float field11807 = 5.0F;

    private static final float field11808 = 0.031F;

    private static final float field11809 = 0.05F;

    private static final float field11810 = 0.078F;

    private static final float field11811 = 0.09F;

    private static final String field11812 = "Снять";

    private static final String field11813 = "Надеть";

    private static final float field11814 = 56.0F;

    private static final float field11815 = 4.5F;

    private static final float field11816 = 5.5F;

    private static final float field11817 = 56.0F;

    private static final float field11818 = 80.0F;

    private static final String field11819 = "^[^—]+ — ";

    private static final float field11820 = 51.0F;

    private static final float field11821 = 5.5F;

    private static final float field11822 = 100.0F;

    private static final float field11823 = 6.5F;

    private static final String field11824 = "предметов";

    private static final String field11825 = "предмет";

    private static final String field11826 = "предмета";

    private static final String field11827 = "предметов";

    private static final long field11828 = 40L;

    private static final long field11829 = 55L;

    private static final long field11830 = 420L;

    private static final float field11831 = 0.5F;

    private static final float field11832 = 4.0F;

    private static final float field11833 = 10.0F;

    private static final float field11834 = 24.0F;

    private static final float field11835 = 24.0F;

    private static final float field11836 = 592.0F;

    private static final float field11837 = 396.0F;

    private static final float field11838 = 87.0F;

    private static final int field11839 = 65535;

    private static final String field11840 = "[\\r\\n\\t]";

    private static final float field11841 = 22.0F;

    private static final float field11842 = 0.1F;

    private static final long field11843 = 140L;

    private static final long field11844 = 160L;

    private static final long field11845 = 140L;

    private String operation3903(RecoveredType271 value1) {
        RecoveredType165.NestedType528 value2_2 = this.field11485.get(-value1.field16361() - 1);
        if (value2_2 != null) {
            return value2_2.text();
        } else {
            String text3 = value1.name();
            float floatValue4_11 = field11822 * this.field11506;
            float floatValue5_8 = field11823 * this.field11506;
            while (RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text3, floatValue5_8) > floatValue4_11 && text3.length() > 3) {
                text3 = text3.substring(0, text3.length() - 2) + "…";
            }
            this.field11485.put(-value1.field16361() - 1, new RecoveredType165.NestedType528(text3, 0.0F));
            return text3;
        }
    }

    private void operation3904(float floatValue1, float floatValue2, float floatValue3, float floatValue4) {
        float floatValue5_9 = this.operation3908(2);
        RecoveredType94.operation3339(floatValue5_9);
        float floatValue6_3 = floatValue1 - (1.0F - floatValue5_9) * field11590 * this.field11506;
        float floatValue7_4 = floatValue2 + field11591 * this.field11506;
        this.operation3931(field11592, floatValue6_3, floatValue7_4, floatValue3, floatValue4, true);
        floatValue7_4 += field11593 * this.field11506;
        boolean flag8 = false;
        for (RecoveredType34 value12 : RecoveredType34.values()) {
            if (value12.isField1516() && !flag8) {
                flag8 = true;
                floatValue7_4 += field11594 * this.field11506;
                this.operation3931(field11595, floatValue6_3, floatValue7_4, floatValue3, floatValue4, false);
                floatValue7_4 += field11596 * this.field11506;
            }
            this.operation3917(value12, floatValue6_3, floatValue7_4, floatValue3, floatValue4);
            floatValue7_4 += field11597 * this.field11506;
        }
        RecoveredType94.operation3415();
    }

    private static String operation3906(int intValue0) {
        int intValue1_4 = intValue0 % 100;
        int intValue2_2 = intValue0 % 10;
        return intValue1_4 >= 11 && intValue1_4 <= 14 ? field11824 : (intValue2_2 == 1 ? field11825 : (intValue2_2 >= 2 && intValue2_2 <= 4 ? field11826 : field11827));
    }

    public boolean operation3907(float floatValue1_2, float floatValue2_2) {
        boolean flag3_3 = this.field11493;
        this.field11493 = false;
        if (this.field11497 > field11831 && RecoveredType293.operation4920(floatValue1_2, floatValue2_2, this.field11505 - field11832 * this.field11506, this.field11501, field11833 * this.field11506, this.field11502 - this.field11501)) {
            float floatValue8_3 = this.field11502 - this.field11501;
            float floatValue9 = floatValue8_3 / this.field11506;
            float floatValue6_4 = Math.max(field11834 * this.field11506, floatValue8_3 * (floatValue9 / Math.max(floatValue9, this.field11492)));
            float floatValue7_5 = this.field11501 + this.field11496 / this.field11497 * (floatValue8_3 - floatValue6_4);
            this.field11516 = floatValue2_2 >= floatValue7_5 && floatValue2_2 <= floatValue7_5 + floatValue6_4 ? floatValue2_2 - floatValue7_5 : floatValue6_4 / 2.0F;
            this.field11515 = true;
            this.operation3930(floatValue1_2, floatValue2_2);
            return true;
        } else {
            for (int index4 = this.field11486.size() - 1; index4 >= 0; index4--) {
                RecoveredType165.NestedType526 value5 = this.field11486.get(index4);
                if ((!value5.clipped() || !(floatValue2_2 < this.field11501) && !(floatValue2_2 > this.field11502)) && RecoveredType293.operation4920(floatValue1_2, floatValue2_2, value5.field11846(), value5.field11847(), value5.field11848(), value5.field11849())) {
                    value5.action().run();
                    return true;
                }
            }
            return flag3_3;
        }
    }

    private float operation3908(int intValue1) {
        return RecoveredType293.operation4914(RecoveredType293.operation4919(this.field11499, field11828 + intValue1 * field11829, field11830));
    }

    private static float operation3909(float floatValue0, float floatValue1_3, float floatValue2_3) {
        floatValue0 += (floatValue1_3 - floatValue0) * (1.0F - (float) Math.exp(-floatValue2_3 * field11841));
        return Math.abs(floatValue1_3 - floatValue0) < field11842 ? floatValue1_3 : floatValue0;
    }

    public boolean operation3910(float floatValue1_4, float floatValue2_4, float floatValue3_2) {
        if (!RecoveredType293.operation4920(floatValue1_4, floatValue2_4, this.field11503, this.field11504, field11836 * this.field11506, field11837 * this.field11506)) {
            return false;
        } else {
            this.field11495 = operation3939(this.field11495 - floatValue3_2 * field11838, 0.0F, this.field11497);
            return true;
        }
    }

    public void operation3911(Runnable value1_2) {
        this.field11499 = System.currentTimeMillis();
        this.field11512 = this.field11499;
        this.field11500 = value1_2;
        this.field11493 = false;
        this.field11515 = false;
    }

    private void operation3914(RecoveredType34 value1_3) {
        if (value1_3 != this.field11510) {
            this.field11511 = this.field11510;
            this.field11510 = value1_3;
            this.field11495 = this.field11496 = 0.0F;
            this.field11512 = System.currentTimeMillis();
        }
    }

    private void operation3917(RecoveredType34 value1_4, float floatValue2_5, float floatValue3_3, float floatValue4_2, float floatValue5) {
        float floatValue6_5 = this.operation3937(this.field11481, value1_4, RecoveredType293.operation4920(floatValue4_2, floatValue5, floatValue2_5, floatValue3_3, field11626 * this.field11506, field11627 * this.field11506));
        float floatValue7_6 = this.operation3937(this.field11482, value1_4, value1_4 == this.field11510);
        RecoveredType293.operation4913(floatValue2_5, floatValue3_3, field11628 * this.field11506, field11629 * this.field11506, field11630 * this.field11506, RecoveredType293.operation4911(RecoveredType293.operation4922(RecoveredType293.field16518, field11631 + field11632 * floatValue6_5), RecoveredType293.operation4922(RecoveredType293.field16524, field11633), floatValue7_6), RecoveredType293.operation4911(RecoveredType293.operation4922(RecoveredType293.field16518, field11634 + field11635 * floatValue6_5), RecoveredType293.operation4922(RecoveredType293.field16551, field11636), floatValue7_6));
        RecoveredType293.operation4924(value1_4.getField1515(), floatValue2_5 + field11637 * this.field11506, floatValue3_3 + field11638 * this.field11506, field11639 * this.field11506, field11640 * this.field11506, RecoveredType293.operation4911(RecoveredType293.operation4911(RecoveredType293.field16546, RecoveredType293.field16518, floatValue6_5), RecoveredType293.field16525, floatValue7_6));
        RecoveredType267.operation4839(RecoveredType95.SEMI, value1_4.getField1512(), floatValue2_5 + field11641 * this.field11506, floatValue3_3 + field11642 * this.field11506, field11643 * this.field11506, RecoveredType293.operation4911(RecoveredType293.field16545, RecoveredType293.field16518, Math.max(floatValue6_5, floatValue7_6)));
        String text8 = this.field11484.getOrDefault(value1_4, field11644);
        float floatValue9_2 = RecoveredType267.operation4834(RecoveredType95.SEMI, text8, field11645 * this.field11506);
        RecoveredType267.operation4839(RecoveredType95.SEMI, text8, floatValue2_5 + field11646 * this.field11506 - floatValue9_2, floatValue3_3 + field11647 * this.field11506, field11648 * this.field11506, RecoveredType293.operation4922(RecoveredType293.field16518, field11649 + field11650 * floatValue7_6));
        RecoveredType271 value10 = RecoveredType32.operation953(value1_4);
        if (value10 != null) {
            float floatValue11 = floatValue2_5 + field11651 * this.field11506 - floatValue9_2 - field11652 * this.field11506;
            RecoveredType288.NestedType602 value12_2 = RecoveredType288.operation4851(value10);
            if (value12_2 != null) {
                RecoveredType94.operation3303(value12_2.atlasTexture(), floatValue11 + 1.0F * this.field11506, floatValue3_3 + field11653 * this.field11506, field11654 * this.field11506, field11655 * this.field11506, 0.0F, value12_2.field16400(), value12_2.field16401(), value12_2.field16402(), value12_2.field16403(), RecoveredType293.field16518);
            }
        }
        this.field11486.add(new RecoveredType165.NestedType526(floatValue2_5, floatValue3_3, field11656 * this.field11506, field11657 * this.field11506, false, () -> this.operation3914(value1_4)));
    }

    private float operation3918(HashMap<Integer, RecoveredType220> map1, int intValue2, boolean flag3) {
        RecoveredType220 value4 = map1.computeIfAbsent(intValue2, value0 -> new RecoveredType220(field11845));
        value4.operation4384(flag3 ? 1.0 : 0.0);
        return (float) value4.operation4387();
    }

    public boolean operation3919(int intValue1_2) {
        if (!this.field11493) {
            return false;
        } else if (GLFW.glfwGetKey(MinecraftClient.getInstance().getWindow().getHandle(), 341) == 1 && intValue1_2 == 86) {
            this.field11494 = this.field11494 + MinecraftClient.getInstance().keyboard.getClipboard().replaceAll(field11840, "");
            if (this.field11494.length() > 24) {
                this.field11494 = this.field11494.substring(0, 24);
            }
            return true;
        } else if (intValue1_2 == 259) {
            if (!this.field11494.isEmpty()) {
                this.field11494 = this.field11494.substring(0, this.field11494.length() - 1);
            }
            this.field11495 = 0.0F;
            return true;
        } else if (intValue1_2 != 257 && intValue1_2 != 335 && intValue1_2 != 256) {
            return false;
        } else {
            this.field11493 = false;
            return true;
        }
    }

    private void operation3920(RecoveredType271 value1_5, float floatValue2_6, float floatValue3_4, float floatValue4_3, float floatValue5_2) {
        float floatValue6_6 = field11726 * this.field11506;
        float floatValue7_7 = field11727 * this.field11506;
        float floatValue8_4 = this.field11489.operation3941(RecoveredType95.SEMI_BOLD, value1_5 == null ? field11728 : this.operation3903(value1_5), floatValue2_6 + field11729 * this.field11506, floatValue3_4 + field11730 * this.field11506, field11731 * this.field11506, value1_5 == null ? RecoveredType293.field16547 : RecoveredType293.field16518, field11732 * this.field11506, field11733);
        RecoveredType267.operation4839(RecoveredType95.SEMI, value1_5 == null ? field11734 : field11735, floatValue2_6 + field11736 * this.field11506, floatValue3_4 + field11737 * this.field11506, field11738 * this.field11506, RecoveredType293.field16547);
        float floatValue9_3 = value1_5 == null ? 0.0F : RecoveredType293.operation4917(floatValue8_4);
        if (value1_5 == null) {
            RecoveredType293.operation4924(this.field11510.getField1515(), floatValue2_6 + field11739 * this.field11506, floatValue3_4 + field11740 * this.field11506, field11741 * this.field11506, field11742 * this.field11506, RecoveredType293.operation4922(RecoveredType293.field16518, field11743));
        } else {
            RecoveredType288.NestedType602 value10_2 = RecoveredType288.operation4851(value1_5);
            float floatValue11_2 = field11744 * this.field11506 * Math.max(0.0F, floatValue9_3);
            if (value10_2 != null && floatValue11_2 > field11745) {
                RecoveredType94.operation3303(value10_2.atlasTexture(), floatValue2_6 + field11746 * this.field11506 - floatValue11_2 / 2.0F, floatValue3_4 + field11747 * this.field11506 - floatValue11_2 / 2.0F, floatValue11_2, floatValue11_2, 0.0F, value10_2.field16400(), value10_2.field16401(), value10_2.field16402(), value10_2.field16403(), RecoveredType293.field16518);
            }
            float floatValue12 = this.operation3926(TEXT_COSTAKEOFF, RecoveredType293.operation4920(floatValue4_3, floatValue5_2, floatValue2_6 + floatValue6_6 - field11748 * this.field11506, floatValue3_4 + field11749 * this.field11506, field11750 * this.field11506, field11751 * this.field11506));
            RecoveredType293.operation4915(field11752, floatValue2_6 + floatValue6_6 - field11753 * this.field11506, floatValue3_4 + field11754 * this.field11506, field11755 * this.field11506, RecoveredType293.operation4911(RecoveredType293.field16546, RecoveredType293.field16540, floatValue12));
            this.field11486.add(new RecoveredType165.NestedType526(floatValue2_6 + floatValue6_6 - field11756 * this.field11506, floatValue3_4 + field11757 * this.field11506, field11758 * this.field11506, field11759 * this.field11506, false, () -> RecoveredType32.operation954(this.field11510)));
        }
    }

    private void operation3921() {
        if (!this.field11494.equals(this.field11490) || this.field11491 != RecoveredType283.getField7636()) {
            boolean flag1 = !this.field11494.equals(this.field11490);
            this.field11490 = this.field11494;
            this.field11491 = RecoveredType283.getField7636();
            this.field11483.clear();
            for (RecoveredType34 value5_2 : RecoveredType34.values()) {
                List list6 = this.operation3934(value5_2);
                this.field11483.put(value5_2, list6);
                this.field11484.put(value5_2, String.valueOf(list6.size()));
            }
            if (flag1 && !this.field11494.isBlank() && this.field11483.get(this.field11510).isEmpty()) {
                for (RecoveredType34 value10_3 : RecoveredType34.values()) {
                    if (!this.field11483.get(value10_3).isEmpty()) {
                        this.operation3914(value10_3);
                        break;
                    }
                }
            }
        }
    }

    private void operation3923(float floatValue1_5, float floatValue2_7, float floatValue3_5, float floatValue4_4) {
        float floatValue5_10 = this.operation3908(0);
        RecoveredType94.operation3339(floatValue5_10);
        float floatValue6_7 = floatValue1_5 - (1.0F - floatValue5_10) * field11528 * this.field11506;
        float floatValue7_8 = this.operation3926(TEXT_COSBACK, RecoveredType293.operation4920(floatValue3_5, floatValue4_4, floatValue6_7 - field11529 * this.field11506, floatValue2_7 + field11530 * this.field11506, field11531 * this.field11506, field11532 * this.field11506));
        RecoveredType293.operation4924(field11533, floatValue6_7 + field11534 * this.field11506 - floatValue7_8 * field11535 * this.field11506, floatValue2_7 + field11536 * this.field11506, field11537 * this.field11506, field11538 * this.field11506, RecoveredType293.operation4911(RecoveredType293.field16546, RecoveredType293.field16518, floatValue7_8));
        this.field11486.add(new RecoveredType165.NestedType526(floatValue6_7 - field11539 * this.field11506, floatValue2_7 + field11540 * this.field11506, field11541 * this.field11506, field11542 * this.field11506, false, this.field11500));
        RecoveredType267.operation4839(RecoveredType95.SEMI, field11543, floatValue6_7 + field11544 * this.field11506, floatValue2_7 + field11545 * this.field11506, field11546 * this.field11506, RecoveredType293.field16546);
        RecoveredType267.operation4839(RecoveredType95.SEMI, field11547, floatValue6_7, floatValue2_7 + field11548 * this.field11506, field11549 * this.field11506, RecoveredType293.field16518);
        RecoveredType267.operation4839(RecoveredType95.SEMI, field11550, floatValue6_7, floatValue2_7 + field11551 * this.field11506, field11552 * this.field11506, RecoveredType293.field16546);
        RecoveredType94.operation3415();
    }

    private void operation3924(RecoveredType271 value1_6, float floatValue2_8, float floatValue3_6, float floatValue4_5, float floatValue5_3, boolean flag6, int intValue7) {
        float floatValue8_5 = Math.min(operation3939((floatValue3_6 + field11760 * this.field11506 - this.field11501) / (field11761 * this.field11506), 0.0F, 1.0F), operation3939((this.field11502 - floatValue3_6) / (field11762 * this.field11506), 0.0F, 1.0F));
        if (!(floatValue8_5 <= field11763)) {
            boolean flag9 = value1_6.beta() && !flag6;
            boolean flag10 = RecoveredType32.operation950(value1_6);
            boolean flag11 = !this.field11515 && RecoveredType293.operation4920(floatValue4_5, floatValue5_3, floatValue2_8, floatValue3_6, field11764 * this.field11506, field11765 * this.field11506) && floatValue5_3 >= this.field11501 && floatValue5_3 <= this.field11502;
            if (flag11) {
                this.field11513 = value1_6;
            }
            float floatValue12_2 = this.operation3918(this.field11479, value1_6.field16361(), flag11 && !flag9);
            float floatValue13 = this.operation3918(this.field11480, value1_6.field16361(), flag10);
            float floatValue14 = RecoveredType293.operation4914(RecoveredType293.operation4919(this.field11512, Math.min(Math.max(intValue7, 0), 27) * field11766, field11767)) * floatValue8_5;
            boolean flag15 = floatValue14 < field11768;
            if (flag15) {
                RecoveredType94.operation3339(floatValue14);
            }
            float floatValue16 = field11769 * this.field11506;
            float floatValue17 = floatValue2_8 + (field11770 * this.field11506 - floatValue16) / 2.0F;
            float floatValue18 = floatValue3_6 + field11771 * this.field11506;
            RecoveredType288.NestedType602 value19 = RecoveredType288.operation4851(value1_6);
            if (value19 != null) {
                RecoveredType94.operation3303(value19.atlasTexture(), floatValue17, floatValue18, floatValue16, floatValue16, 0.0F, value19.field16400(), value19.field16401(), value19.field16402(), value19.field16403(), RecoveredType293.operation4922(RecoveredType293.field16518, flag9 ? field11772 : 1.0F));
            } else {
                RecoveredType94.operation3371(floatValue17 + field11773 * this.field11506, floatValue18 + field11774 * this.field11506, floatValue16 - field11775 * this.field11506, floatValue16 - field11776 * this.field11506, field11777 * this.field11506, RecoveredType293.operation4922(RecoveredType293.field16518, field11778 + field11779 * (float) Math.sin((float) (System.currentTimeMillis() % field11780) / field11781 * field11782 * field11783)));
            }
            RecoveredType165.NestedType528 value20 = this.operation3929(value1_6);
            RecoveredType267.operation4839(RecoveredType95.SEMI, value20.text(), floatValue2_8 + (field11784 * this.field11506 - value20.width()) / 2.0F, floatValue3_6 + field11785 * this.field11506, field11786 * this.field11506, flag9 ? RecoveredType293.operation4922(RecoveredType293.field16518, field11787) : RecoveredType293.field16518);
            float floatValue21 = floatValue2_8 + field11788 * this.field11506;
            float floatValue22 = floatValue3_6 + field11789 * this.field11506;
            float floatValue23 = field11790 * this.field11506;
            float floatValue24 = field11791 * this.field11506;
            if (flag9) {
                RecoveredType293.operation4913(floatValue21, floatValue22, floatValue23, floatValue24, field11792 * this.field11506, RecoveredType293.operation4922(RecoveredType293.field16539, field11793), RecoveredType293.operation4922(RecoveredType293.field16539, field11794));
                float floatValue25 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field11795, field11796 * this.field11506);
                float floatValue26 = floatValue2_8 + (field11797 * this.field11506 - floatValue25 - field11798 * this.field11506) / 2.0F;
                RecoveredType293.operation4915(field11799, floatValue26 + field11800 * this.field11506, floatValue22 + field11801 * this.field11506, field11802 * this.field11506, RecoveredType293.field16539);
                RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, field11803, floatValue26 + field11804 * this.field11506, floatValue22 + field11805 * this.field11506, field11806 * this.field11506, RecoveredType293.field16539);
            } else {
                RecoveredType293.operation4913(floatValue21, floatValue22, floatValue23, floatValue24, field11807 * this.field11506, RecoveredType293.operation4911(RecoveredType293.operation4922(RecoveredType293.field16518, field11808 + field11809 * floatValue12_2), RecoveredType293.field16524, floatValue13), RecoveredType293.operation4911(RecoveredType293.operation4922(RecoveredType293.field16518, field11810 + field11811 * floatValue12_2), RecoveredType293.field16551, floatValue13));
                RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, flag10 ? field11812 : field11813, floatValue2_8 + (field11814 * this.field11506 - (flag10 ? this.field11509 : this.field11508)) / 2.0F, floatValue22 + field11815 * this.field11506, field11816 * this.field11506, RecoveredType293.operation4911(RecoveredType293.operation4911(RecoveredType293.field16545, RecoveredType293.field16518, floatValue12_2), RecoveredType293.field16527, floatValue13));
                this.field11486.add(new RecoveredType165.NestedType526(floatValue2_8, floatValue3_6, field11817 * this.field11506, field11818 * this.field11506, true, () -> RecoveredType32.operation952(value1_6)));
            }
            if (flag15) {
                RecoveredType94.operation3415();
            }
        }
    }

    public RecoveredType165() {
        this.field11498 = System.nanoTime() / field11517;
        this.field11500 = () -> {
        };
        this.field11506 = 1.0F;
        this.field11507 = field11518;
        this.field11510 = RecoveredType34.HAT;
        this.field11511 = RecoveredType34.HAT;
    }

    public void operation3925(DrawContext drawContext1, float floatValue2_9, float floatValue3_7, float floatValue4_6, float floatValue5_4, float floatValue6, float floatValue7, float floatValue8) {
        this.field11506 = floatValue3_7;
        float floatValue9_4 = Math.min(field11519, (float) (System.nanoTime() / field11520 - this.field11498) / field11521);
        this.field11498 = System.nanoTime() / field11522;
        this.field11486.clear();
        this.field11514 = this.field11513;
        this.field11513 = null;
        if (this.field11507 != floatValue3_7) {
            this.field11485.clear();
            this.field11507 = floatValue3_7;
            this.field11508 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field11523, field11524 * floatValue3_7);
            this.field11509 = RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field11525, field11526 * floatValue3_7);
        }
        float floatValue10 = floatValue2_9 + field11527 * floatValue3_7;
        this.operation3921();
        this.operation3923(floatValue10, floatValue4_6, floatValue7, floatValue8);
        this.operation3927(floatValue10, floatValue4_6, floatValue7, floatValue8);
        this.operation3904(floatValue10, floatValue4_6, floatValue7, floatValue8);
        this.operation3928(drawContext1, floatValue2_9, floatValue4_6, floatValue5_4, floatValue6, floatValue7, floatValue8, floatValue9_4);
    }

    private float operation3926(String text1, boolean flag2) {
        RecoveredType220 value3 = this.field11478.computeIfAbsent(text1, value0_2 -> new RecoveredType220(field11843));
        value3.operation4384(flag2 ? 1.0 : 0.0);
        return (float) value3.operation4387();
    }

    private void operation3927(float floatValue1_6, float floatValue2_10, float floatValue3_8, float floatValue4_7) {
        float floatValue5_11 = this.operation3908(1);
        RecoveredType94.operation3339(floatValue5_11);
        float floatValue6_8 = floatValue1_6 - (1.0F - floatValue5_11) * field11553 * this.field11506;
        float floatValue7_9 = floatValue2_10 + field11554 * this.field11506;
        float floatValue8_6 = this.operation3926(TEXT_COSFIELDFOCUS, this.field11493);
        RecoveredType94.operation3371(floatValue6_8, floatValue7_9, field11555 * this.field11506, field11556 * this.field11506, field11557 * this.field11506, RecoveredType293.operation4922(RecoveredType293.field16518, field11558));
        RecoveredType94.operation3397(floatValue6_8, floatValue7_9, field11559 * this.field11506, field11560 * this.field11506, field11561 * this.field11506, field11562, RecoveredType293.operation4911(RecoveredType293.field16550, RecoveredType293.operation4922(RecoveredType293.field16551, field11563), floatValue8_6));
        RecoveredType293.operation4924(field11564, floatValue6_8 + field11565 * this.field11506, floatValue7_9 + field11566 * this.field11506, field11567 * this.field11506, field11568 * this.field11506, RecoveredType293.operation4911(RecoveredType293.field16547, RecoveredType293.operation4922(RecoveredType293.field16551, field11569), floatValue8_6));
        String text9 = this.field11494;
        boolean flag10_2 = text9.isEmpty() && !this.field11493;
        RecoveredType267.operation4839(RecoveredType95.SEMI, flag10_2 ? field11570 : text9 + (this.field11493 && System.currentTimeMillis() % field11571 < field11572 ? field11573 : ""), floatValue6_8 + field11574 * this.field11506, floatValue7_9 + field11575 * this.field11506, field11576 * this.field11506, text9.isEmpty() ? RecoveredType293.field16547 : RecoveredType293.field16518);
        this.field11486.add(new RecoveredType165.NestedType526(floatValue6_8, floatValue7_9, field11577 * this.field11506, field11578 * this.field11506, false, () -> this.field11493 = true));
        float floatValue11_3 = this.operation3926(TEXT_COSSEARCHCLEARSHOWN, !text9.isEmpty());
        if (floatValue11_3 > field11579) {
            float floatValue12_3 = this.operation3926(TEXT_COSSEARCHCLEAR, RecoveredType293.operation4920(floatValue3_8, floatValue4_7, floatValue6_8 + field11580 * this.field11506, floatValue7_9, field11581 * this.field11506, field11582 * this.field11506));
            RecoveredType293.operation4915(field11583, floatValue6_8 + field11584 * this.field11506, floatValue7_9 + field11585 * this.field11506, field11586 * this.field11506 * floatValue11_3, RecoveredType293.operation4922(RecoveredType293.operation4911(RecoveredType293.field16546, RecoveredType293.field16518, floatValue12_3), floatValue11_3));
            if (!text9.isEmpty()) {
                this.field11486.add(new RecoveredType165.NestedType526(floatValue6_8 + field11587 * this.field11506, floatValue7_9, field11588 * this.field11506, field11589 * this.field11506, false, () -> {
                    this.field11494 = "";
                    this.field11495 = 0.0F;
                }));
            }
        }
        RecoveredType94.operation3415();
    }

    private void operation3928(DrawContext drawContext1_2, float floatValue2_11, float floatValue3_9, float floatValue4_8, float floatValue5_5, float floatValue6_2, float floatValue7_2, float floatValue8_2) {
        float floatValue9_5 = this.operation3908(3);
        RecoveredType94.operation3339(floatValue9_5);
        this.field11503 = floatValue2_11 + field11658 * this.field11506 + (1.0F - floatValue9_5) * field11659 * this.field11506;
        this.field11504 = floatValue3_9 + field11660 * this.field11506;
        float floatValue10_2 = field11661 * this.field11506;
        float floatValue11_4 = field11662 * this.field11506;
        float floatValue12_4 = this.field11504 + field11663 * this.field11506;
        float floatValue13_2 = this.field11503 + field11664 * this.field11506;
        float floatValue14_2 = this.field11504 + field11665 * this.field11506;
        List list15 = this.field11483.getOrDefault(this.field11510, List.of());
        RecoveredType271 value16 = RecoveredType32.operation953(this.field11510);
        float floatValue17_2 = RecoveredType293.operation4914(RecoveredType293.operation4919(this.field11512, 0L, field11666));
        if (floatValue17_2 < field11667 && this.field11511 != this.field11510) {
            RecoveredType293.operation4924(this.field11511.getField1515(), floatValue13_2 + field11668 * this.field11506, floatValue14_2 + field11669 * this.field11506, field11670 * this.field11506 * (1.0F - floatValue17_2 * field11671), field11672 * this.field11506 * (1.0F - floatValue17_2 * field11673), RecoveredType293.operation4922(RecoveredType293.field16525, 1.0F - floatValue17_2));
        }
        RecoveredType293.operation4924(this.field11510.getField1515(), floatValue13_2 + field11674 * this.field11506, floatValue14_2 + field11675 * this.field11506, field11676 * this.field11506 * (field11677 + field11678 * floatValue17_2), field11679 * this.field11506 * (field11680 + field11681 * floatValue17_2), RecoveredType293.operation4922(RecoveredType293.field16525, floatValue17_2));
        this.field11487.operation3941(RecoveredType95.SEMI, this.field11510.getField1512(), floatValue13_2 + field11682 * this.field11506, floatValue14_2 + field11683 * this.field11506, field11684 * this.field11506, RecoveredType293.field16518, field11685 * this.field11506, field11686);
        String text18 = this.field11514 != null ? this.field11514.name() : this.field11484.getOrDefault(this.field11510, field11687) + " " + operation3906(list15.size()) + (this.field11494.isBlank() ? "" : field11688);
        this.field11488.operation3941(RecoveredType95.SEMI, text18, floatValue13_2 + field11689 * this.field11506, floatValue14_2 + field11690 * this.field11506, field11691 * this.field11506, this.field11514 != null ? RecoveredType293.operation4922(RecoveredType293.field16518, field11692) : RecoveredType293.field16546, field11693 * this.field11506, field11694);
        this.operation3920(value16, this.field11503 + floatValue10_2 - field11695 * this.field11506 - field11696 * this.field11506, floatValue14_2 - 1.0F * this.field11506, floatValue6_2, floatValue7_2);
        this.field11501 = floatValue12_4 + field11697 * this.field11506;
        this.field11502 = this.field11504 + floatValue11_4 - field11698 * this.field11506;
        float floatValue19 = (this.field11502 - this.field11501) / this.field11506;
        float floatValue20 = field11699;
        int intValue21 = (list15.size() + 9 - 1) / 9;
        this.field11492 = Math.max(0.0F, intValue21 * floatValue20 - field11700 + field11701);
        this.field11497 = Math.max(0.0F, this.field11492 - floatValue19);
        this.field11495 = operation3939(this.field11495, 0.0F, this.field11497);
        this.field11496 = this.field11515 ? this.field11495 : operation3909(this.field11496, this.field11495, floatValue8_2);
        RecoveredType94.operation3414(drawContext1_2, floatValue13_2 - field11702 * this.field11506, this.field11501, field11703 * this.field11506, this.field11502 - this.field11501);
        int intValue22 = Math.max(0, (int) Math.floor((this.field11496 - field11704) / floatValue20));
        int intValue23 = Math.min(intValue21 - 1, (int) Math.ceil((this.field11496 + floatValue19) / floatValue20));
        boolean flag24 = RecoveredType350.operation5117();
        for (int index25 = intValue22; index25 <= intValue23; index25++) {
            for (int index26 = 0; index26 < 9; index26++) {
                int index27 = index25 * 9 + index26;
                if (index27 >= list15.size()) {
                    break;
                }
                this.operation3924((RecoveredType271) list15.get(index27), floatValue13_2 + index26 * field11705 * this.field11506, this.field11501 + (field11706 + index25 * floatValue20 - this.field11496) * this.field11506, floatValue6_2, floatValue7_2, flag24, index27 - intValue22 * 9);
            }
        }
        if (list15.isEmpty()) {
            String text29 = this.field11494.isBlank() ? field11707 : field11708;
            float floatValue31 = this.field11503 + floatValue10_2 / 2.0F;
            RecoveredType293.operation4924(field11709, floatValue31, this.field11501 + field11710 * this.field11506, field11711 * this.field11506, field11712 * this.field11506, RecoveredType293.operation4922(RecoveredType293.field16518, field11713));
            RecoveredType267.operation4839(RecoveredType95.SEMI, text29, floatValue31 - RecoveredType267.operation4834(RecoveredType95.SEMI, text29, field11714 * this.field11506) / 2.0F, this.field11501 + field11715 * this.field11506, field11716 * this.field11506, RecoveredType293.field16547);
        }
        RecoveredType94.operation3311(drawContext1_2);
        this.field11505 = this.field11503 + floatValue10_2 - field11717 * this.field11506;
        if (this.field11497 > field11718) {
            float floatValue30 = this.field11502 - this.field11501;
            float floatValue32 = Math.max(field11719 * this.field11506, floatValue30 * (floatValue19 / Math.max(floatValue19, this.field11492)));
            float floatValue33 = this.field11501 + this.field11496 / this.field11497 * (floatValue30 - floatValue32);
            float floatValue28 = this.operation3926(TEXT_COSTHUMB, this.field11515 || RecoveredType293.operation4920(floatValue6_2, floatValue7_2, this.field11505 - field11720 * this.field11506, this.field11501, field11721 * this.field11506, floatValue30));
            RecoveredType94.operation3371(this.field11505, this.field11501, 2.0F * this.field11506, floatValue30, 1.0F * this.field11506, RecoveredType293.operation4922(RecoveredType293.field16518, field11722));
            RecoveredType94.operation3371(this.field11505 - floatValue28 * field11723 * this.field11506, floatValue33, (2.0F + floatValue28) * this.field11506, floatValue32, field11724 * this.field11506, RecoveredType293.operation4911(RecoveredType293.field16548, RecoveredType293.operation4922(RecoveredType293.field16551, field11725), floatValue28));
        }
        RecoveredType94.operation3415();
    }

    private RecoveredType165.NestedType528 operation3929(RecoveredType271 value1_7) {
        RecoveredType165.NestedType528 value2_3 = this.field11485.get(value1_7.field16361());
        if (value2_3 != null) {
            return value2_3;
        } else {
            String text3_2 = value1_7.name().replaceFirst(field11819, "");
            float floatValue4_12 = field11820 * this.field11506;
            float floatValue5_12 = field11821 * this.field11506;
            while (RecoveredType267.operation4834(RecoveredType95.SEMI, text3_2, floatValue5_12) > floatValue4_12 && text3_2.length() > 3) {
                text3_2 = text3_2.substring(0, text3_2.length() - 2) + "…";
            }
            RecoveredType165.NestedType528 value6 = new RecoveredType165.NestedType528(text3_2, RecoveredType267.operation4834(RecoveredType95.SEMI, text3_2, floatValue5_12));
            this.field11485.put(value1_7.field16361(), value6);
            return value6;
        }
    }

    public boolean operation3930(float floatValue1_7, float floatValue2_12) {
        if (!this.field11515) {
            return false;
        } else {
            float floatValue3_12 = this.field11502 - this.field11501;
            float floatValue4_13 = floatValue3_12 / this.field11506;
            float floatValue5_13 = Math.max(field11835 * this.field11506, floatValue3_12 * (floatValue4_13 / Math.max(floatValue4_13, this.field11492)));
            this.field11495 = this.field11496 = operation3939((floatValue2_12 - this.field11516 - this.field11501) / Math.max(1.0F, floatValue3_12 - floatValue5_13), 0.0F, 1.0F) * this.field11497;
            return true;
        }
    }

    private void operation3931(String text1_2, float floatValue2_13, float floatValue3_10, float floatValue4_9, float floatValue5_6, boolean flag6_2) {
        RecoveredType267.operation4839(RecoveredType95.SEMI, text1_2, floatValue2_13, floatValue3_10, field11598 * this.field11506, RecoveredType293.field16547);
        float floatValue7_10 = floatValue2_13 + field11599 * this.field11506;
        if (flag6_2) {
            String text8_2 = field11600;
            float floatValue9_6 = RecoveredType267.operation4834(RecoveredType95.SEMI, text8_2, field11601 * this.field11506);
            float floatValue10_3 = this.operation3926(TEXT_COSCLEAR, RecoveredType293.operation4920(floatValue4_9, floatValue5_6, floatValue2_13 + field11602 * this.field11506 - floatValue9_6 - field11603 * this.field11506, floatValue3_10 - field11604 * this.field11506, floatValue9_6 + field11605 * this.field11506, field11606 * this.field11506));
            RecoveredType293.operation4915(field11607, floatValue2_13 + field11608 * this.field11506 - floatValue9_6 - field11609 * this.field11506, floatValue3_10 + field11610 * this.field11506, field11611 * this.field11506, RecoveredType293.operation4911(RecoveredType293.field16546, RecoveredType293.field16518, floatValue10_3));
            RecoveredType267.operation4839(RecoveredType95.SEMI, text8_2, floatValue2_13 + field11612 * this.field11506 - floatValue9_6, floatValue3_10, field11613 * this.field11506, RecoveredType293.operation4911(RecoveredType293.field16546, RecoveredType293.field16518, floatValue10_3));
            this.field11486.add(new RecoveredType165.NestedType526(floatValue2_13 + field11614 * this.field11506 - floatValue9_6 - field11615 * this.field11506, floatValue3_10 - field11616 * this.field11506, floatValue9_6 + field11617 * this.field11506, field11618 * this.field11506, false, RecoveredType32::operation949));
            floatValue7_10 -= floatValue9_6 + field11619 * this.field11506;
        }
        float floatValue11_5 = floatValue2_13 + RecoveredType267.operation4834(RecoveredType95.SEMI, text1_2, field11620 * this.field11506) + field11621 * this.field11506;
        if (floatValue7_10 - floatValue11_5 > 2.0F * this.field11506) {
            RecoveredType94.operation3371(floatValue11_5, floatValue3_10 + field11622 * this.field11506, floatValue7_10 - floatValue11_5, field11623 * this.field11506, field11624 * this.field11506, RecoveredType293.operation4922(RecoveredType293.field16518, field11625));
        }
    }

    public boolean operation3933(int intValue1_3) {
        if (this.field11493 && intValue1_3 >= 32 && intValue1_3 <= field11839) {
            if (this.field11494.length() < 24) {
                this.field11494 = this.field11494 + (char) intValue1_3;
            }
            this.field11495 = 0.0F;
            return true;
        } else {
            return false;
        }
    }

    private List<RecoveredType271> operation3934(RecoveredType34 value1_8) {
        List list2 = RecoveredType283.operation2703(value1_8);
        if (this.field11494.isBlank()) {
            return list2;
        } else {
            String text3_3 = this.field11494.toLowerCase(Locale.ROOT);
            ArrayList list4 = new ArrayList();
            for (RecoveredType271 value6_2 : (Iterable<RecoveredType271>) (Iterable<?>) (list2)) {
                if (value6_2.name().toLowerCase(Locale.ROOT).contains(text3_3)) {
                    list4.add(value6_2);
                }
            }
            return list4;
        }
    }

    private float operation3937(EnumMap<RecoveredType34, RecoveredType220> map1_2, RecoveredType34 value2, boolean flag3_2) {
        RecoveredType220 value4_2 = map1_2.computeIfAbsent(value2, value0_3 -> new RecoveredType220(field11844));
        value4_2.operation4384(flag3_2 ? 1.0 : 0.0);
        return (float) value4_2.operation4387();
    }

    public void operation3938() {
        this.field11493 = false;
        this.field11515 = false;
    }

    private static float operation3939(float floatValue0_2, float floatValue1_8, float floatValue2_14) {
        return Math.max(floatValue1_8, Math.min(floatValue2_14, floatValue0_2));
    }

    public boolean operation3940() {
        boolean flag1_2 = this.field11515;
        this.field11515 = false;
        return flag1_2;
    }

    private record NestedType526(float x, float y, float field11848, float field11849, boolean clipped, Runnable action) {

        public float field11847() {
            return this.y;
        }

        public float field11846() {
            return this.x;
        }
    }

    private static final class NestedType527 {

        private String field11850;

        private String field11851;

        private long field11852;

        private static final float field11853 = 0.999F;

        private float operation3941(RecoveredType95 value1_9, String text2, float floatValue3_11, float floatValue4_10, float floatValue5_7, int intValue6, float floatValue7_3, long longValue8) {
            if (!text2.equals(this.field11850)) {
                this.field11851 = this.field11850;
                this.field11850 = text2;
                this.field11852 = System.currentTimeMillis();
            }
            float floatValue10_4 = RecoveredType293.operation4914(RecoveredType293.operation4919(this.field11852, 0L, longValue8));
            if (floatValue10_4 < field11853 && this.field11851 != null) {
                RecoveredType94.operation3339(1.0F - floatValue10_4);
                RecoveredType267.operation4839(value1_9, this.field11851, floatValue3_11, floatValue4_10 - floatValue7_3 * floatValue10_4, floatValue5_7, intValue6);
                RecoveredType94.operation3415();
            }
            RecoveredType94.operation3339(floatValue10_4);
            RecoveredType267.operation4839(value1_9, this.field11850, floatValue3_11, floatValue4_10 + floatValue7_3 * (1.0F - floatValue10_4), floatValue5_7, intValue6);
            RecoveredType94.operation3415();
            return floatValue10_4;
        }
    }

    private record NestedType528(String text, float width) {
    }
}
