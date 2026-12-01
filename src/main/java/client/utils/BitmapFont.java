package client.utils;

import java.util.Arrays;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.util.Identifier;

// Role-based name inferred from the supplied bytecode; author spelling is unavailable.
public final class BitmapFont {

    private static final BitmapGlyph field10718 = BitmapGlyph.nonDrawable(0.0F);

    private final Identifier field10719;

    private final int field10720;

    private final int field10721;

    private final float field10722;

    private final float field10723;

    private final float field10724;

    private final float field10725;

    private final Map<Integer, BitmapGlyph> field10726;

    private final Map<Long, Float> field10727;

    private final BitmapGlyph field10728;

    private static final int field10729 = 1536;

    private final BitmapGlyph[] field10730 = new BitmapGlyph[1536];

    private static final long field10731 = 4294967295L;

    private static final float field10732 = Float.MAX_VALUE;

    private static final float field10733 = -Float.MAX_VALUE;

    private static final float field10734 = Float.MAX_VALUE;

    private static final float field10735 = -Float.MAX_VALUE;

    private static final float field10736 = 0.74F;

    BitmapFont(Identifier value1, int intValue2, int intValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, Map<Integer, BitmapGlyph> map8, Map<Long, Float> map9) {
        this.field10719 = value1;
        this.field10720 = intValue2;
        this.field10721 = intValue3;
        this.field10722 = floatValue4;
        this.field10723 = floatValue5;
        this.field10724 = floatValue6;
        this.field10725 = floatValue7;
        this.field10726 = map8;
        this.field10727 = map9;
        BitmapGlyph value10 = (BitmapGlyph) map8.get(63);
        this.field10728 = value10 != null ? value10 : field10718;
        for (Entry entry12 : map8.entrySet()) {
            if ((Integer) entry12.getKey() >= 0 && (Integer) entry12.getKey() < 1536) {
                this.field10730[(Integer) entry12.getKey()] = (BitmapGlyph) entry12.getValue();
            }
        }
    }

    public int getField10721() {
        return this.field10721;
    }

    public float operation3643(float floatValue1) {
        return this.field10723 * floatValue1;
    }

    float operation3644(int intValue1, int intValue2_2) {
        if (this.field10727.isEmpty()) {
            return 0.0F;
        } else {
            Float value3 = this.field10727.get((long) intValue1 << 32 | intValue2_2 & field10731);
            return value3 == null ? 0.0F : value3;
        }
    }

    public float[] operation3645(String text1, float floatValue2) {
        if (text1 != null && !text1.isEmpty()) {
            float[] floatValue3 = new float[text1.length() * 8];
            float floatValue4_2 = 0.0F;
            float floatValue5_2 = this.operation3649(floatValue2);
            byte byteValue6 = 0;
            int intValue7 = -1;
            int intValue8 = 0;
            while (intValue8 < text1.length()) {
                int intValue9 = text1.codePointAt(intValue8);
                intValue8 += Character.charCount(intValue9);
                BitmapGlyph value10_2 = this.operation3648(intValue9);
                if (intValue7 != -1) {
                    floatValue4_2 += this.operation3644(intValue7, intValue9) * floatValue2;
                }
                if (value10_2.drawable()) {
                    floatValue3[byteValue6] = floatValue4_2 + value10_2.planeLeft() * floatValue2;
                    floatValue3[byteValue6 + 1] = floatValue5_2 - value10_2.planeTop() * floatValue2;
                    floatValue3[byteValue6 + 2] = floatValue4_2 + value10_2.planeRight() * floatValue2;
                    floatValue3[byteValue6 + 3] = floatValue5_2 - value10_2.planeBottom() * floatValue2;
                    floatValue3[byteValue6 + 4] = value10_2.field14639();
                    floatValue3[byteValue6 + 5] = value10_2.field14640();
                    floatValue3[byteValue6 + 6] = value10_2.field14641();
                    floatValue3[byteValue6 + 7] = value10_2.field14642();
                    byteValue6 += 8;
                }
                floatValue4_2 += value10_2.advance() * floatValue2;
                intValue7 = intValue9;
            }
            return Arrays.copyOf(floatValue3, byteValue6);
        } else {
            return new float[0];
        }
    }

    public Identifier getField10719() {
        return this.field10719;
    }

    public int getField10720() {
        return this.field10720;
    }

    BitmapGlyph operation3648(int intValue1_2) {
        BitmapGlyph value2 = intValue1_2 >= 0 && intValue1_2 < 1536 ? this.field10730[intValue1_2] : null;
        if (value2 == null) {
            value2 = this.field10726.get(intValue1_2);
        }
        if (value2 != null) {
            return value2;
        } else {
            return intValue1_2 > 32 && !Character.isWhitespace(intValue1_2) && Character.isDefined(intValue1_2) ? this.field10728 : field10718;
        }
    }

    public float operation3649(float floatValue1_2) {
        return this.field10724 * floatValue1_2;
    }

    public float operation3650(float floatValue1_3) {
        return this.field10725 * floatValue1_3;
    }

    public boolean operation3651(int intValue1_3) {
        return intValue1_3 >= 0 && intValue1_3 < 1536 && this.field10730[intValue1_3] != null ? true : this.field10726.containsKey(intValue1_3);
    }

    public float operation3652(String text1_2, float floatValue2_2) {
        if (text1_2 != null && !text1_2.isEmpty()) {
            float floatValue3_2 = 0.0F;
            float floatValue4_3 = 0.0F;
            int intValue5 = -1;
            int intValue6 = 0;
            while (intValue6 < text1_2.length()) {
                int intValue7_2 = text1_2.codePointAt(intValue6);
                intValue6 += Character.charCount(intValue7_2);
                if (intValue7_2 == 10) {
                    floatValue3_2 = Math.max(floatValue3_2, floatValue4_3);
                    floatValue4_3 = 0.0F;
                    intValue5 = -1;
                } else {
                    BitmapGlyph value8 = this.operation3648(intValue7_2);
                    if (intValue5 != -1) {
                        floatValue4_3 += this.operation3644(intValue5, intValue7_2) * floatValue2_2;
                    }
                    floatValue4_3 += (!this.operation3651(intValue7_2) && FontAtlas.operation555(intValue7_2) ? FontAtlas.operation583(intValue7_2) : value8.advance()) * floatValue2_2;
                    intValue5 = intValue7_2;
                }
            }
            return Math.max(floatValue3_2, floatValue4_3);
        } else {
            return 0.0F;
        }
    }

    public float getField10722() {
        return this.field10722;
    }

    public float[] operation3654(String text1_3, float floatValue2_3) {
        if (text1_3 != null && !text1_3.isEmpty()) {
            float floatValue3_3 = this.field10724 * floatValue2_3;
            float floatValue4_4 = field10732;
            float floatValue5_3 = field10733;
            float floatValue6_2 = field10734;
            float floatValue7_2 = field10735;
            boolean flag8 = false;
            float floatValue9 = 0.0F;
            int intValue10 = -1;
            int intValue11 = 0;
            while (intValue11 < text1_3.length()) {
                int intValue12 = text1_3.codePointAt(intValue11);
                intValue11 += Character.charCount(intValue12);
                if (intValue12 == 10) {
                    intValue10 = -1;
                } else {
                    BitmapGlyph value13 = this.operation3648(intValue12);
                    if (intValue10 != -1) {
                        floatValue9 += this.operation3644(intValue10, intValue12) * floatValue2_3;
                    }
                    if (!this.operation3651(intValue12) && FontAtlas.operation555(intValue12)) {
                        floatValue4_4 = Math.min(floatValue4_4, floatValue9);
                        floatValue5_3 = Math.max(floatValue5_3, floatValue9 + FontAtlas.operation583(intValue12) * floatValue2_3);
                        floatValue6_2 = Math.min(floatValue6_2, floatValue3_3 - field10736 * floatValue2_3);
                        floatValue7_2 = Math.max(floatValue7_2, floatValue3_3);
                        flag8 = true;
                    } else if (value13.drawable()) {
                        floatValue4_4 = Math.min(floatValue4_4, floatValue9 + value13.planeLeft() * floatValue2_3);
                        floatValue5_3 = Math.max(floatValue5_3, floatValue9 + value13.planeRight() * floatValue2_3);
                        floatValue6_2 = Math.min(floatValue6_2, floatValue3_3 - value13.planeTop() * floatValue2_3);
                        floatValue7_2 = Math.max(floatValue7_2, floatValue3_3 - value13.planeBottom() * floatValue2_3);
                        flag8 = true;
                    }
                    floatValue9 += (!this.operation3651(intValue12) && FontAtlas.operation555(intValue12) ? FontAtlas.operation583(intValue12) : value13.advance()) * floatValue2_3;
                    intValue10 = intValue12;
                }
            }
            return flag8 ? new float[] { floatValue4_4, floatValue6_2, floatValue5_3, floatValue7_2 } : new float[] { 0.0F, 0.0F, 0.0F, 0.0F };
        } else {
            return new float[] { 0.0F, 0.0F, 0.0F, 0.0F };
        }
    }
}
