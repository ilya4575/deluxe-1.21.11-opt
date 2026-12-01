package client.ui;

import client.modules.Category;
import client.modules.render.Interface;
import client.settings.TextSetting;
import client.utils.RecoveredType14;
import client.utils.RecoveredType174;
import client.utils.Keybind;
import client.utils.RecoveredType22;
import client.utils.RecoveredType24;
import client.utils.RecoveredType267;
import client.utils.RecoveredType293;
import client.utils.RecoveredType323;
import client.utils.RecoveredType335;
import client.utils.RecoveredType60;
import client.utils.RecoveredType68;
import client.utils.RecoveredType70;
import client.utils.RecoveredType94;
import client.utils.RecoveredType95;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class ClickGuiScreen extends Screen implements RecoveredType174.NestedType536 {

    private static final float field1971 = 640.0F;

    private static final float field1972 = 460.0F;

    private static final float field1973 = 112.5F;

    private static final float field1974 = 266.5F;

    private static final float field1975 = 9.0F;

    private final RecoveredType22 field1976 = new RecoveredType22();

    private final Category[] field1977 = Category.values();

    private final RecoveredType14[] field1978;

    private final float[][] field1979;

    private float field1980;

    private float field1981;

    private long field1982;

    private boolean field1983;

    private boolean field1984;

    private boolean field1985;

    private boolean field1986;

    private long field1987;

    private boolean field1988;

    private final TextSetting field1989;

    private long field1990;

    private static ClickGuiScreen field1991;

    private static final String TEXT_DELUXE_CLICKGUI = "cracked by t.me/readysrs";

    private static final long field1992 = 1000000L;

    private static final String field1993 = "Поиск";

    private static final float field1994 = 1.13F;

    private static final float field1995 = 640.0F;

    private static final float field1996 = 460.0F;

    private static final float field1997 = 0.05F;

    private static final long field1998 = 1000000L;

    private static final float field1999 = 1000.0F;

    private static final long field2000 = 1000000L;

    private static final long field2001 = 1000000L;

    private static final long field2002 = 1000000L;

    private static final float field2003 = 300.0F;

    private static final float field2004 = 6.0F;

    private static final float field2005 = 15.0F;

    private static final float field2006 = 10.0F;

    private static final float field2007 = 0.003F;

    private static final float field2008 = 8.0F;

    private static final float field2009 = 266.5F;

    private static final float field2010 = 60.0F;

    private static final float field2011 = 112.5F;

    private static final float field2012 = 9.0F;

    private static final float field2013 = 121.5F;

    private static final float field2014 = 112.5F;

    private static final float field2015 = 0.003F;

    private static final String TEXT_TIP_SHOW = "tip.show";

    private static final float field2016 = 0.01F;

    private static final float field2017 = 6.0F;

    private static final float field2018 = 240.0F;

    private static final float field2019 = 6.95F;

    private static final float field2020 = 5.0F;

    private static final float field2021 = 29.6F;

    private static final float field2022 = 13.9F;

    private static final float field2023 = 6.0F;

    private static final float field2024 = 6.0F;

    private static final float field2025 = 6.95F;

    private static final float field2026 = 74.8F;

    private static final float field2027 = 19.31F;

    private static final float field2028 = 30.8F;

    private static final float field2029 = 5.0F;

    private static final float field2030 = 0.5F;

    private static final float field2031 = 0.5F;

    private static final float field2032 = 2.26F;

    private static final float field2033 = 0.5F;

    private static final float field2034 = 30.0F;

    private static final float field2035 = 2.26F;

    private static final float field2036 = 2.26F;

    private static final float field2037 = 0.5F;

    private static final float field2038 = 2.26F;

    private static final float field2039 = 2.26F;

    private static final String field2040 = "assets/deluxe/textures/gui/mainmenu/icons/logo.png";

    private static final float field2041 = 3.4F;

    private static final float field2042 = 2.65F;

    private static final float field2043 = 6.8F;

    private static final float field2044 = 5.3F;

    private static final String field2045 = "assets/deluxe/textures/gui/clickgui/search.png";

    private static final float field2046 = 10.4F;

    private static final float field2047 = 2.65F;

    private static final float field2048 = 5.3F;

    private static final float field2049 = 5.3F;

    private static final String TEXT_SEARCH___ = "Search...";

    private static final float field2050 = 25.4F;

    private static final float field2051 = 6.0F;

    private static final float field2052 = 25.4F;

    private static final float field2053 = 12.0F;

    private static final float field2054 = 6.0F;

    private static final float field2055 = 6.0F;

    private static final float field2056 = 6.0F;

    private static final float field2057 = 8.0F;

    private static final float field2058 = 6.0F;

    private static final long field2059 = 1000000L;

    private static final long field2060 = 530L;

    private static final long field2061 = 2L;

    private static final float field2062 = 6.0F;

    private static final float field2063 = 0.4F;

    private static final float field2064 = 0.5F;

    private static final float field2065 = 0.6F;

    private static final float field2066 = 7.0F;

    private static final float field2067 = 0.3F;

    private static final float field2068 = 0.5F;

    private static final float field2069 = 0.5F;

    private static final float field2070 = 17.86F;

    private static final float field2071 = 24.0F;

    private static final String TEXT_TYPING7 = "typing7";

    private static final String TEXT_TYPING8 = "typing8";

    private static final long field2072 = 1000000L;

    private static final String TEXT_TYPING7_2 = "typing7";

    private static final String TEXT_TYPING8_2 = "typing8";

    private static final long field2073 = 1000000L;

    private static final String TEXT_TYPING1 = "typing1";

    private static final String TEXT_TYPING1_2 = "typing1";

    private static final long field2074 = 1000000L;

    private static final long field2075 = 1000000L;

    private void finishOverlay() {
        RecoveredType68.setField3691(false);
        this.field1986 = false;
        this.field1984 = false;
        this.field1985 = false;
        this.field1980 = 0.0F;
        this.field1981 = 0.0F;
        this.field1983 = false;
        this.field1982 = 0L;
    }

    public boolean keyPressed(KeyInput value1) {
        if (this.field1984) {
            return true;
        } else {
            int intValue2_3 = value1.key();
            if (this.field1976.field1167 != null) {
                this.field1976.field1167.withKeyCode(intValue2_3 != 256 && intValue2_3 != 261 && intValue2_3 != 344 ? intValue2_3 : -1);
                this.field1976.field1167 = null;
                return true;
            } else if (this.field1976.field1166 != null) {
                this.field1976.field1166.operation1980(intValue2_3 != 256 && intValue2_3 != 261 ? intValue2_3 : -1);
                this.field1976.field1166 = null;
                return true;
            } else if (this.field1976.field1168 != null) {
                if (intValue2_3 == 256) {
                    this.field1976.field1168 = null;
                } else {
                    this.field1976.field1168.operation863(intValue2_3);
                }
                return true;
            } else if (this.field1976.field1165 != null) {
                if ((value1.modifiers() & 2) != 0 && intValue2_3 == 65) {
                    this.field1976.field1165.operation5060();
                } else if ((value1.modifiers() & 2) != 0 && intValue2_3 == 67 && this.field1976.field1165.operation5045()) {
                    MinecraftClient.getInstance().keyboard.setClipboard(this.field1976.field1165.operation5043());
                } else if ((value1.modifiers() & 2) != 0 && intValue2_3 == 88 && this.field1976.field1165.operation5045()) {
                    MinecraftClient.getInstance().keyboard.setClipboard(this.field1976.field1165.operation5043());
                    this.field1976.field1165.operation5049();
                } else if ((value1.modifiers() & 2) != 0 && intValue2_3 == 86) {
                    this.field1976.field1165.operation3184(MinecraftClient.getInstance().keyboard.getClipboard());
                } else if (intValue2_3 == 259) {
                    this.field1976.field1165.operation5049();
                } else if (intValue2_3 == 261) {
                    this.field1976.field1165.operation5061();
                } else if (intValue2_3 == 263) {
                    this.field1976.field1165.operation5050(-1, (value1.modifiers() & 1) != 0);
                } else if (intValue2_3 == 262) {
                    this.field1976.field1165.operation5050(1, (value1.modifiers() & 1) != 0);
                } else if (intValue2_3 == 268) {
                    this.field1976.field1165.operation5054((value1.modifiers() & 1) != 0);
                } else if (intValue2_3 == 269) {
                    this.field1976.field1165.operation5053((value1.modifiers() & 1) != 0);
                }
                if (intValue2_3 == 259 || intValue2_3 == 261) {
                    RecoveredType60.operation1334(TEXT_TYPING7);
                } else if (intValue2_3 == 263 || intValue2_3 == 262 || intValue2_3 == 268 || intValue2_3 == 269) {
                    RecoveredType60.operation1334(TEXT_TYPING8);
                } else if (intValue2_3 == 257 || intValue2_3 == 256) {
                    this.field1976.field1165 = null;
                }
                return true;
            } else if (this.field1976.field1170 != null && intValue2_3 == 256) {
                this.field1976.field1170 = null;
                return true;
            } else if ((value1.modifiers() & 2) != 0 && intValue2_3 == 70) {
                this.field1988 = !this.field1988;
                if (!this.field1988) {
                    this.field1989.operation5055("");
                    this.field1976.field1169 = "";
                }
                this.field1990 = System.nanoTime() / field2072;
                return true;
            } else if (!this.field1988) {
                if (intValue2_3 != 344 && intValue2_3 != 256) {
                    return super.keyPressed(value1);
                } else {
                    this.close();
                    return true;
                }
            } else if (intValue2_3 != 256 && intValue2_3 != 257) {
                boolean flag3 = (value1.modifiers() & 2) != 0;
                boolean flag4 = (value1.modifiers() & 1) != 0;
                String text5 = this.field1989.getValue();
                if (flag3 && intValue2_3 == 65) {
                    this.field1989.operation5060();
                } else if (flag3 && intValue2_3 == 67 && this.field1989.operation5045()) {
                    MinecraftClient.getInstance().keyboard.setClipboard(this.field1989.operation5043());
                } else if (flag3 && intValue2_3 == 88 && this.field1989.operation5045()) {
                    MinecraftClient.getInstance().keyboard.setClipboard(this.field1989.operation5043());
                    this.field1989.operation5049();
                } else if (flag3 && intValue2_3 == 86) {
                    this.field1989.operation3184(MinecraftClient.getInstance().keyboard.getClipboard());
                } else if (intValue2_3 == 259) {
                    if (flag3 && !this.field1989.operation5045()) {
                        this.field1989.operation5050(this.searchWordHop(-1), true);
                    }
                    this.field1989.operation5049();
                } else if (intValue2_3 == 261) {
                    if (flag3 && !this.field1989.operation5045()) {
                        this.field1989.operation5050(this.searchWordHop(1), true);
                    }
                    this.field1989.operation5061();
                } else if (intValue2_3 == 263) {
                    this.field1989.operation5050(flag3 ? this.searchWordHop(-1) : -1, flag4);
                } else if (intValue2_3 == 262) {
                    this.field1989.operation5050(flag3 ? this.searchWordHop(1) : 1, flag4);
                } else if (intValue2_3 == 268) {
                    this.field1989.operation5054(flag4);
                } else if (intValue2_3 == 269) {
                    this.field1989.operation5053(flag4);
                }
                if (intValue2_3 == 259 || intValue2_3 == 261) {
                    RecoveredType60.operation1334(TEXT_TYPING7_2);
                } else if (intValue2_3 == 263 || intValue2_3 == 262 || intValue2_3 == 268 || intValue2_3 == 269) {
                    RecoveredType60.operation1334(TEXT_TYPING8_2);
                }
                if (!text5.equals(this.field1989.getValue())) {
                    this.field1976.field1169 = this.field1989.getValue().toLowerCase();
                    this.field1990 = System.nanoTime() / field2073;
                }
                return true;
            } else {
                this.field1988 = false;
                this.field1989.operation5055("");
                this.field1976.field1169 = "";
                return true;
            }
        }
    }

    private void drawSearchBar(float floatValue1, float floatValue2, float floatValue3) {
        float floatValue4_3 = this.field1976.field1149;
        float floatValue5 = field2026 * floatValue4_3;
        float floatValue6 = field2027 * floatValue4_3;
        float floatValue7 = (floatValue1 - floatValue5) / 2.0F;
        float floatValue8 = Math.min(floatValue3 + field2028 * floatValue4_3, floatValue2 - floatValue6 - field2029 * floatValue4_3);
        RecoveredType94.operation3405(floatValue7 + field2030 * floatValue4_3, floatValue8 + field2031 * floatValue4_3, floatValue5 - 1.0F * floatValue4_3, floatValue6 - 1.0F * floatValue4_3, floatValue6 / field2032 - field2033 * floatValue4_3, field2034, 1.0F, -1);
        RecoveredType94.operation3371(floatValue7, floatValue8, floatValue5, floatValue6, floatValue6 / field2035, RecoveredType24.field1244);
        RecoveredType94.operation3397(floatValue7, floatValue8, floatValue5, floatValue6, floatValue6 / field2036, field2037, RecoveredType24.field1245);
        RecoveredType94.operation3391(floatValue7, floatValue8, floatValue6, floatValue6, floatValue6 / field2038, 0.0F, 0.0F, floatValue6 / field2039, RecoveredType24.field1281);
        RecoveredType94.operation3324(field2040, floatValue7 + floatValue6 / 2.0F - field2041 * floatValue4_3, floatValue8 + floatValue6 / 2.0F - field2042 * floatValue4_3, field2043 * floatValue4_3, field2044 * floatValue4_3, 0.0F, RecoveredType24.field1243);
        RecoveredType94.operation3324(field2045, floatValue7 + floatValue5 - field2046 * floatValue4_3, floatValue8 + floatValue6 / 2.0F - field2047 * floatValue4_3, field2048 * floatValue4_3, field2049 * floatValue4_3, 0.0F, RecoveredType24.field1246);
        String text9 = this.field1989.getValue();
        String text10 = text9.isEmpty() ? (this.field1988 ? "" : TEXT_SEARCH___) : text9;
        float floatValue11 = floatValue7 + field2050 * floatValue4_3;
        float floatValue12 = floatValue8 + (floatValue6 - field2051 * floatValue4_3) / 2.0F;
        float floatValue13 = floatValue5 - field2052 * floatValue4_3 - field2053 * floatValue4_3;
        RecoveredType94.operation3414(this.field1976.field1148, floatValue11 - 1.0F * floatValue4_3, floatValue8, floatValue13 + 2.0F * floatValue4_3, floatValue6);
        float floatValue14 = RecoveredType267.operation4834(RecoveredType95.field9917, text10, field2054 * floatValue4_3);
        float floatValue15 = Math.max(0.0F, floatValue14 - floatValue13);
        if (this.field1989.operation5045() && !text9.isEmpty()) {
            RecoveredType94.operation3371(floatValue11 - floatValue15 + RecoveredType267.operation4834(RecoveredType95.field9917, text9.substring(0, this.field1989.operation5062()), field2055 * floatValue4_3), floatValue12 - 1.0F * floatValue4_3, RecoveredType267.operation4834(RecoveredType95.field9917, text9.substring(this.field1989.operation5062(), this.field1989.operation5044()), field2056 * floatValue4_3), field2057 * floatValue4_3, 1.0F * floatValue4_3, RecoveredType323.operation2930(-1, 56));
        }
        if (!text10.isEmpty()) {
            RecoveredType267.operation4839(RecoveredType95.field9917, text10, floatValue11 - floatValue15, floatValue12, field2058 * floatValue4_3, text9.isEmpty() ? RecoveredType24.field1249 : RecoveredType323.operation2930(-1, 210));
        }
        if (this.field1988 && System.nanoTime() / field2059 / field2060 % field2061 == 0L) {
            float floatValue16 = floatValue11 - floatValue15 + RecoveredType267.operation4834(RecoveredType95.field9917, text9.substring(0, this.field1989.getField17487()), field2062 * floatValue4_3);
            RecoveredType94.operation3371(floatValue16 + field2063 * floatValue4_3, floatValue12 - field2064 * floatValue4_3, field2065 * floatValue4_3, field2066 * floatValue4_3, field2067 * floatValue4_3, RecoveredType323.operation2930(-1, 200));
        }
        RecoveredType94.operation3311(this.field1976.field1148);
        this.field1976.operation838(floatValue7, floatValue8, floatValue5, floatValue6, null, () -> {
            this.field1988 = true;
            this.field1989.operation5053(false);
            this.field1990 = System.nanoTime() / field2075;
        });
    }

    public static ClickGuiScreen instance() {
        if (field1991 == null) {
            field1991 = new ClickGuiScreen();
        }
        return field1991;
    }

    private int searchWordHop(int intValue1) {
        String text2 = this.field1989.getValue();
        int intValue3_3 = this.field1989.getField17487();
        if (intValue1 < 0) {
            while (intValue3_3 > 0 && text2.charAt(intValue3_3 - 1) == ' ') {
                intValue3_3--;
            }
            while (intValue3_3 > 0 && text2.charAt(intValue3_3 - 1) != ' ') {
                intValue3_3--;
            }
            return intValue3_3 - this.field1989.getField17487();
        } else {
            while (intValue3_3 < text2.length() && text2.charAt(intValue3_3) != ' ') {
                intValue3_3++;
            }
            while (intValue3_3 < text2.length() && text2.charAt(intValue3_3) == ' ') {
                intValue3_3++;
            }
            return intValue3_3 - this.field1989.getField17487();
        }
    }

    public boolean mouseClicked(Click value1_2, boolean flag2) {
        if (this.field1984) {
            return true;
        } else if (this.field1976.field1166 != null) {
            if (value1_2.button() != 0) {
                this.field1976.field1166.operation1979(Keybind.operation4003(value1_2.button()));
            }
            this.field1976.field1166 = null;
            return true;
        } else {
            if (value1_2.button() == 0 || value1_2.button() == 1 || value1_2.button() == 2) {
                float floatValue3_2 = operation1125();
                float floatValue4_4 = (float) value1_2.x() * floatValue3_2;
                float floatValue5_2 = (float) value1_2.y() * floatValue3_2;
                if (value1_2.button() == 0) {
                    this.field1976.field1165 = null;
                    this.field1976.field1168 = null;
                    this.field1976.field1167 = null;
                }
                for (int index6 = this.field1976.field1160.size() - 1; index6 >= this.field1976.field1161; index6--) {
                    RecoveredType22.NestedType459 value7 = this.field1976.field1160.get(index6);
                    if (RecoveredType293.operation4920(floatValue4_4, floatValue5_2, value7.field1239(), value7.field1240(), value7.field1241(), value7.field1242())) {
                        if (value1_2.button() == 0) {
                            value7.action().run();
                            return true;
                        }
                        if (value1_2.button() == 1 && value7.rightAction() != null) {
                            value7.rightAction().run();
                            return true;
                        }
                        if (value1_2.button() == 2 && value7.middleAction() != null) {
                            value7.middleAction().run();
                            return true;
                        }
                    }
                }
                if (this.field1976.field1161 > 0) {
                    return true;
                }
            }
            return super.mouseClicked(value1_2, flag2);
        }
    }

    public void removed() {
        RecoveredType68.setField3691(false);
        if (!this.field1986) {
            this.field1984 = false;
            this.field1985 = false;
            this.field1980 = 0.0F;
            this.field1981 = 0.0F;
            this.field1983 = false;
            this.field1982 = 0L;
        }
        this.field1976.field1165 = null;
        this.field1976.field1168 = null;
        this.field1976.field1166 = null;
        this.field1976.field1170 = null;
        this.field1976.field1167 = null;
        this.field1988 = false;
        this.field1989.operation5055("");
        this.field1976.field1169 = "";
        super.removed();
    }

    private ClickGuiScreen() {
        super(Text.literal(TEXT_DELUXE_CLICKGUI));
        this.field1987 = System.nanoTime() / field1992;
        this.field1989 = new TextSetting(field1993, "").operation5052(0, 28);
        this.field1978 = new RecoveredType14[this.field1977.length];
        this.field1979 = new float[this.field1977.length][4];
        for (int index1 = 0; index1 < this.field1977.length; index1++) {
            this.field1978[index1] = new RecoveredType14();
        }
    }

    @Generated
    public RecoveredType22 getCtx() {
        return this.field1976;
    }

    protected void init() {
        super.init();
        if (this.field1986) {
            RecoveredType174.operation4031(this);
            this.field1986 = false;
            this.field1984 = false;
            this.field1985 = false;
        }
    }

    public void renderBackground(DrawContext drawContext1, int intValue2, int intValue3, float floatValue4) {
    }

    public void render(DrawContext drawContext1_2, int intValue2_2, int intValue3_2, float floatValue4_2) {
        float floatValue5_3 = operation1125();
        float floatValue6_2 = intValue2_2 * floatValue5_3;
        float floatValue7_2 = intValue3_2 * floatValue5_3;
        this.field1976.operation841(drawContext1_2, field1994 * Math.min(1.0F, Math.min(this.width * floatValue5_3 / field1995, this.height * floatValue5_3 / field1996)), floatValue6_2, floatValue7_2);
        floatValue5_3 = Math.min(field1997, (float) (System.nanoTime() / field1998 - this.field1987) / field1999);
        this.field1987 = System.nanoTime() / field2000;
        Interface.getInstance().operation3767();
        RecoveredType94.operation3352(drawContext1_2);
        boolean flag8 = !this.field1984;
        if (flag8 != this.field1983) {
            this.field1981 = this.field1980;
            this.field1982 = System.nanoTime() / field2001;
            this.field1983 = flag8;
        }
        floatValue6_2 = Math.min(1.0F, (float) (System.nanoTime() / field2002 - this.field1982) / field2003);
        floatValue7_2 = floatValue6_2 * floatValue6_2 * floatValue6_2 * (floatValue6_2 * (floatValue6_2 * field2004 - field2005) + field2006);
        this.field1980 = this.field1981 + ((flag8 ? 1.0F : 0.0F) - this.field1981) * floatValue7_2;
        if (this.field1984 && this.field1980 <= field2007) {
            RecoveredType68.setField3691(false);
            RecoveredType94.operation3413();
            if (!this.field1985) {
                this.field1985 = true;
                MinecraftClient.getInstance().execute(() -> {
                    if (MinecraftClient.getInstance().currentScreen == this) {
                        MinecraftClient.getInstance().setScreen(null);
                    }
                });
            }
        } else {
            float floatValue9 = this.width * operation1125();
            float floatValue10 = this.height * operation1125();
            RecoveredType68.setField3691(true);
            RecoveredType68.operation1492(field2008);
            RecoveredType68.operation1490(0.0F);
            drawContext1_2.createNewRootLayer();
            if (this.field1986) {
                try {
                    drawContext1_2.applyBlur();
                } catch (IllegalStateException exception14) {
                }
            }
            RecoveredType94.operation3339(this.field1980);
            float floatValue11_2 = Math.min(field2009 * this.field1976.field1149, floatValue10 - field2010 * this.field1976.field1149);
            float floatValue12_2 = (floatValue10 - floatValue11_2) / 2.0F;
            for (int index13 = 0; index13 < this.field1977.length; index13++) {
                this.field1979[index13][0] = (floatValue9 - (this.field1977.length * field2011 * this.field1976.field1149 + (this.field1977.length - 1) * field2012 * this.field1976.field1149)) / 2.0F + index13 * field2013 * this.field1976.field1149;
                this.field1979[index13][1] = floatValue12_2;
                this.field1979[index13][2] = field2014 * this.field1976.field1149;
                this.field1979[index13][3] = floatValue11_2;
                RecoveredType335.operation3036(this.field1976, this.field1977[index13], this.field1978[index13], this.field1979[index13][0], this.field1979[index13][1], this.field1979[index13][2], this.field1979[index13][3], floatValue5_3);
            }
            this.drawTip(floatValue9, floatValue12_2);
            this.drawSearchBar(floatValue9, floatValue10, floatValue12_2 + floatValue11_2);
            this.field1976.operation830();
            RecoveredType94.operation3415();
            this.updateDrag(intValue2_2 * operation1125(), intValue3_2 * operation1125());
            RecoveredType94.operation3413();
        }
    }

    private void drawTip(float floatValue1_2, float floatValue2_2) {
        if (this.field1976.field1171 != null) {
            this.field1976.field1172 = this.field1976.field1171;
        }
        float floatValue3_3 = this.field1976.operation849(TEXT_TIP_SHOW, this.field1976.field1171 != null ? 1.0F : 0.0F);
        if (this.field1976.field1171 != null) {
            floatValue3_3 = 1.0F;
        }
        if (!(floatValue3_3 < field2016) && !this.field1976.field1172.isEmpty()) {
            float floatValue4_5 = this.field1976.field1149;
            List list5 = RecoveredType293.operation4916(RecoveredType95.field9917, this.field1976.field1172, field2017 * floatValue4_5, field2018 * floatValue4_5);
            float floatValue6_3 = list5.size() * field2019 * floatValue4_5;
            float floatValue7_3 = Math.max(field2020 * floatValue4_5, floatValue2_2 - field2021 * floatValue4_5 + (field2022 * floatValue4_5 - floatValue6_3) / 2.0F);
            RecoveredType94.operation3339(floatValue3_3);
            for (String text9_2 : (Iterable<String>) (Iterable<?>) (list5)) {
                RecoveredType267.operation4839(RecoveredType95.field9917, text9_2, (floatValue1_2 - RecoveredType267.operation4834(RecoveredType95.field9917, text9_2, field2023 * floatValue4_5)) / 2.0F, floatValue7_3, field2024 * floatValue4_5, RecoveredType24.field1282);
                floatValue7_3 += field2025 * floatValue4_5;
            }
            RecoveredType94.operation3415();
        }
    }

    private void updateDrag(float floatValue1_3, float floatValue2_3) {
        if (this.field1976.field1162 != null || this.field1976.field1163 != null) {
            float floatValue3_4 = GLFW.glfwGetMouseButton(MinecraftClient.getInstance().getWindow().getHandle(), 0) == 1 ? 1.0F : 0.0F;
            if (this.field1976.field1162 != null) {
                if (floatValue3_4 < field2068) {
                    this.field1976.field1162 = null;
                } else if (this.field1976.field1158.get(this.field1976.field1162) != null) {
                    this.field1976.field1162.operation2126(RecoveredType22.operation855((floatValue1_3 - this.field1976.field1158.get(this.field1976.field1162)[0]) / this.field1976.field1158.get(this.field1976.field1162)[1], 0.0F, 1.0F));
                }
            }
            if (this.field1976.field1163 != null) {
                if (floatValue3_4 < field2069) {
                    this.field1976.field1163 = null;
                } else if (this.field1976.field1159.get(this.field1976.field1163) != null) {
                    float[] floatValue4_6 = this.field1976.operation839(this.field1976.field1163);
                    float[] floatValue5_4 = this.field1976.field1159.get(this.field1976.field1163);
                    if (this.field1976.field1164 == 0) {
                        floatValue4_6[1] = RecoveredType22.operation855((floatValue1_3 - floatValue5_4[0]) / floatValue5_4[2], 0.0F, 1.0F);
                        floatValue4_6[2] = RecoveredType22.operation855(1.0F - (floatValue2_3 - floatValue5_4[1]) / floatValue5_4[3], 0.0F, 1.0F);
                    } else {
                        floatValue4_6[0] = RecoveredType22.operation855((floatValue1_3 - floatValue5_4[4]) / floatValue5_4[6], 0.0F, 1.0F);
                    }
                    this.field1976.operation845(this.field1976.field1163, floatValue4_6);
                }
            }
        }
    }

    @Override
    public boolean renderClosing(DrawContext drawContext1_3) {
        MinecraftClient client2 = MinecraftClient.getInstance();
        if (this.field1986 && client2.player != null) {
            this.render(drawContext1_3, (int) client2.mouse.getScaledX(client2.getWindow()), (int) client2.mouse.getScaledY(client2.getWindow()), 0.0F);
            if (this.field1980 <= field2015) {
                this.finishOverlay();
                return false;
            } else {
                return true;
            }
        } else {
            this.finishOverlay();
            return false;
        }
    }

    public boolean charTyped(CharInput value1_3) {
        if (this.field1976.field1168 != null) {
            if (value1_3.codepoint() >= 32) {
                this.field1976.field1168.operation862((char) value1_3.codepoint());
            }
            return true;
        } else if (this.field1976.field1165 != null) {
            if (value1_3.codepoint() >= 32) {
                this.field1976.field1165.operation3184(String.valueOf((char) value1_3.codepoint()));
                RecoveredType60.operation1334(value1_3.codepoint() == 32 ? TEXT_TYPING1 : "typing" + (2 + Math.floorMod(Character.toLowerCase(value1_3.codepoint()), 5)));
            }
            return true;
        } else if (this.field1988) {
            if (value1_3.codepoint() >= 32) {
                this.field1989.operation3184(String.valueOf((char) value1_3.codepoint()));
                RecoveredType60.operation1334(value1_3.codepoint() == 32 ? TEXT_TYPING1_2 : "typing" + (2 + Math.floorMod(Character.toLowerCase(value1_3.codepoint()), 5)));
                this.field1976.field1169 = this.field1989.getValue().toLowerCase();
                this.field1990 = System.nanoTime() / field2074;
            }
            return true;
        } else {
            return super.charTyped(value1_3);
        }
    }

    public boolean shouldPause() {
        return false;
    }

    private static float operation1125() {
        return RecoveredType70.operation3202() / RecoveredType70.operation3203();
    }

    public boolean mouseScrolled(double doubleValue1, double doubleValue3, double doubleValue5, double doubleValue7) {
        if (this.field1984) {
            return true;
        } else {
            float floatValue9_2 = operation1125();
            float floatValue10_2 = (float) doubleValue1 * floatValue9_2;
            float floatValue11_3 = (float) doubleValue3 * floatValue9_2;
            if (this.field1976.field1177 != null && RecoveredType293.operation4920(floatValue10_2, floatValue11_3, this.field1976.field1177[0], this.field1976.field1177[1], this.field1976.field1177[2], this.field1976.field1177[3])) {
                this.field1976.field1175.put(this.field1976.field1176, RecoveredType22.operation855(this.field1976.field1175.getOrDefault(this.field1976.field1176, 0.0F) - (float) doubleValue7 * field2070 * this.field1976.field1149, 0.0F, this.field1976.field1178));
                return true;
            } else if (this.field1976.field1161 > 0) {
                return true;
            } else {
                for (int index12 = 0; index12 < this.field1977.length; index12++) {
                    if (this.field1979[index12] != null && RecoveredType293.operation4920(floatValue10_2, floatValue11_3, this.field1979[index12][0], this.field1979[index12][1], this.field1979[index12][2], this.field1979[index12][3])) {
                        this.field1978[index12].field709 = RecoveredType22.operation855(this.field1978[index12].field709 - (float) doubleValue7 * field2071 * this.field1976.field1149, 0.0F, this.field1978[index12].field711);
                        return true;
                    }
                }
                return super.mouseScrolled(doubleValue1, doubleValue3, doubleValue5, doubleValue7);
            }
        }
    }

    public void close() {
        if (!this.field1984) {
            this.field1984 = true;
            this.field1976.field1165 = null;
            this.field1976.field1168 = null;
            this.field1976.field1166 = null;
            this.field1976.field1170 = null;
            this.field1976.field1167 = null;
            this.field1986 = true;
            RecoveredType174.operation4030(this);
            if (MinecraftClient.getInstance().currentScreen == this) {
                MinecraftClient.getInstance().setScreen(null);
            }
        }
    }
}
