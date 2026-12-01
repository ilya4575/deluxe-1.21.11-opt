package client.utils;

import client.modules.render.Interface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import ru.dreamix.protection.api.impl.profile.ProfileAPI;

public class RecoveredType236 extends Screen {

    private final RecoveredType48 field15315 = new RecoveredType48();

    private final RecoveredType165 field15316 = new RecoveredType165();

    private boolean field15317 = false;

    private boolean field15318 = false;

    private final RecoveredType220 field15319;

    private final RecoveredType220 field15320;

    private final Map<String, RecoveredType220> field15321;

    private final List<RecoveredType236.NestedType578> field15322;

    private boolean field15323;

    private long field15324;

    private static final String TEXT_DELUXE = "cracked by t.me/readysrs";

    private static final long field15325 = 260L;

    private static final long field15326 = 260L;

    private static final long field15327 = 600L;

    private static final float field15328 = 960.0F;

    private static final float field15329 = 540.0F;

    private static final float field15330 = 540.0F;

    private static final String field15331 = "assets/deluxe/textures/gui/mainmenu/background/menu.png";

    private static final long field15332 = 100L;

    private static final long field15333 = 600L;

    private static final float field15334 = 0.999F;

    private static final String field15335 = "assets/deluxe/textures/gui/mainmenu/background/welcome.png";

    private static final long field15336 = 150L;

    private static final long field15337 = 500L;

    private static final long field15338 = 350L;

    private static final float field15339 = -330.0F;

    private static final float field15340 = 329.5F;

    private static final String field15341 = "assets/deluxe/textures/gui/mainmenu/background/menu_blur.png";

    private static final float field15342 = 329.5F;

    private static final float field15343 = 0.012F;

    private static final float field15344 = 329.5F;

    private static final float field15345 = 0.5F;

    private static final float field15346 = 0.5F;

    private static final float field15347 = 0.03F;

    private static final float field15348 = 0.999F;

    private static final float field15349 = 36.0F;

    private static final float field15350 = 0.001F;

    private static final float field15351 = 36.0F;

    private static final float field15352 = 0.001F;

    private static final float field15353 = 36.0F;

    private static final float field15354 = 0.5F;

    private static final float field15355 = 36.0F;

    private static final long field15356 = 260L;

    private static final long field15357 = 60L;

    private static final long field15358 = 420L;

    private static final String field15359 = "assets/deluxe/textures/gui/mainmenu/icons/logo.png";

    private static final float field15360 = 51.5F;

    private static final float field15361 = 40.0F;

    private static final float field15362 = 8.0F;

    private static final float field15363 = 13.5F;

    private static final float field15364 = 10.5F;

    private static final long field15365 = 700L;

    private static final long field15366 = 300L;

    private static final long field15367 = 420L;

    private static final String TEXT_SOCIALTELEGRAM = "socialTelegram";

    private static final float field15368 = 47.5F;

    private static final float field15369 = 59.0F;

    private static final float field15370 = 16.5F;

    private static final float field15371 = 16.5F;

    private static final String field15372 = "assets/deluxe/textures/gui/mainmenu/icons/telegram.png";

    private static final float field15373 = 55.75F;

    private static final float field15374 = 50.75F;

    private static final float field15375 = 1.5F;

    private static final float field15376 = 8.5F;

    private static final float field15377 = 8.5F;

    private static final String TEXT_SOCIALDISCORD = "socialDiscord";

    private static final float field15378 = 65.0F;

    private static final float field15379 = 59.0F;

    private static final float field15380 = 16.5F;

    private static final float field15381 = 16.5F;

    private static final String field15382 = "assets/deluxe/textures/gui/mainmenu/icons/discord.png";

    private static final float field15383 = 73.25F;

    private static final float field15384 = 50.75F;

    private static final float field15385 = 1.5F;

    private static final float field15386 = 8.5F;

    private static final float field15387 = 8.5F;

    private static final float field15388 = 0.7F;

    private static final float field15389 = 47.5F;

    private static final float field15390 = 59.0F;

    private static final float field15391 = 16.5F;

    private static final float field15392 = 16.5F;

    private static final float field15393 = 65.0F;

    private static final float field15394 = 59.0F;

    private static final float field15395 = 16.5F;

    private static final float field15396 = 16.5F;

    private static final float field15397 = 51.5F;

    private static final float field15398 = 0.5F;

    private static final float field15399 = 16.0F;

    private static final String field15400 = "cracked by t.me/readysrs  /  Главная";

    private static final float field15401 = 127.5F;

    private static final float field15402 = 6.5F;

    private static final String field15403 = "Рады видеть тебя,";

    private static final float field15404 = 142.0F;

    private static final float field15405 = 20.0F;

    private static final float field15406 = 166.2F;

    private static final float field15407 = 20.0F;

    private static final String field15408 = "Всё готово - выбирай режим и начинай играть.";

    private static final float field15409 = 201.0F;

    private static final float field15410 = 7.5F;

    private static final float field15411 = 227.0F;

    private static final float field15412 = 270.0F;

    private static final String field15413 = "assets/deluxe/textures/gui/mainmenu/icons/singleplayer.png";

    private static final float field15414 = 6.0F;

    private static final String field15415 = "Одиночная игра";

    private static final float field15416 = 295.5F;

    private static final String field15417 = "assets/deluxe/textures/gui/mainmenu/icons/accounts.png";

    private static final float field15418 = 6.0F;

    private static final String field15419 = "Ваши аккаунты";

    private static final String field15420 = "assets/deluxe/textures/gui/mainmenu/icons/bell.png";

    private static final float field15421 = 321.0F;

    private static final String field15422 = "assets/deluxe/textures/gui/mainmenu/icons/cos_menu.png";

    private static final float field15423 = 6.5F;

    private static final String field15424 = "Косметика";

    private static final String field15425 = "assets/deluxe/textures/gui/mainmenu/icons/chevron.png";

    private static final float field15426 = 346.5F;

    private static final String field15427 = "assets/deluxe/textures/gui/mainmenu/icons/settings.png";

    private static final float field15428 = 7.0F;

    private static final String field15429 = "Настройки игры";

    private static final float field15430 = 379.5F;

    private static final String field15431 = "assets/deluxe/textures/gui/mainmenu/icons/exit.png";

    private static final float field15432 = 7.0F;

    private static final String field15433 = "Выйти из игры";

    private static final String field15434 = "assets/deluxe/textures/gui/mainmenu/icons/chevron.png";

    private static final long field15435 = 70L;

    private static final long field15436 = 450L;

    private static final float field15437 = 16.0F;

    private static final String field15438 = "rowОнлайн";

    private static final float field15439 = 226.5F;

    private static final float field15440 = 37.0F;

    private static final float field15441 = 226.5F;

    private static final float field15442 = 37.0F;

    private static final float field15443 = 6.0F;

    private static final float field15444 = 0.55F;

    private static final float field15445 = 226.5F;

    private static final float field15446 = 37.0F;

    private static final float field15447 = 6.0F;

    private static final float field15448 = 0.5F;

    private static final String field15449 = "assets/deluxe/textures/gui/mainmenu/icons/pattern.png";

    private static final float field15450 = 173.0F;

    private static final float field15451 = 5.0F;

    private static final float field15452 = 44.0F;

    private static final float field15453 = 32.0F;

    private static final float field15454 = 0.81F;

    private static final float field15455 = 0.25F;

    private static final String field15456 = "Онлайн игра";

    private static final float field15457 = 8.5F;

    private static final float field15458 = 6.5F;

    private static final float field15459 = 7.0F;

    private static final float field15460 = 16.5F;

    private static final String field15461 = "Подключайтесь к серверам и играйте вместе с другими.";

    private static final float field15462 = 5.5F;

    private static final float field15463 = 118.0F;

    private static final float field15464 = 8.5F;

    private static final float field15465 = 5.5F;

    private static final float field15466 = 0.5F;

    private static final float field15467 = 6.65F;

    private static final float field15468 = 0.7F;

    private static final float field15469 = 226.5F;

    private static final float field15470 = 37.0F;

    private static final float field15471 = 16.0F;

    private static final float field15472 = 226.5F;

    private static final float field15473 = 19.5F;

    private static final float field15474 = 226.5F;

    private static final float field15475 = 19.5F;

    private static final float field15476 = 6.0F;

    private static final float field15477 = 0.031F;

    private static final float field15478 = 0.05F;

    private static final float field15479 = 226.5F;

    private static final float field15480 = 19.5F;

    private static final float field15481 = 6.0F;

    private static final float field15482 = 0.5F;

    private static final float field15483 = 0.078F;

    private static final float field15484 = 0.09F;

    private static final float field15485 = 11.0F;

    private static final float field15486 = 9.75F;

    private static final float field15487 = 18.0F;

    private static final float field15488 = 6.25F;

    private static final float field15489 = 7.0F;

    private static final float field15490 = 214.5F;

    private static final float field15491 = 1.5F;

    private static final float field15492 = 9.75F;

    private static final float field15493 = 7.0F;

    private static final float field15494 = 7.0F;

    private static final float field15495 = 0.7F;

    private static final float field15496 = 226.5F;

    private static final float field15497 = 19.5F;

    private static final String TEXT_PLAYER = "Player";

    private static final double field15498 = 0.6;

    private static final double field15499 = 0.6;

    private static final long field15500 = 150L;

    private static final String field15501 = "https://discord.gg/wWsxQkF2tP";

    private static final String field15502 = WindowTitleManager.TELEGRAM_URL;

    public boolean shouldCloseOnEsc() {
        return false;
    }

    protected void init() {
        super.init();
        if (System.currentTimeMillis() - this.field15324 > field15327) {
            this.field15324 = System.currentTimeMillis();
            this.field15323 = false;
            this.field15317 = false;
            this.field15318 = false;
            this.field15319.operation4386(0.0);
            this.field15320.operation4386(0.0);
            this.field15315.operation1144();
            this.field15316.operation3938();
        }
    }

    public boolean mouseDragged(Click value1, double doubleValue2, double doubleValue4) {
        return this.field15318 && value1.button() == 0 && this.field15316.operation3930((float) value1.x() * spaceFactor(), (float) value1.y() * spaceFactor()) ? true : super.mouseDragged(value1, doubleValue2, doubleValue4);
    }

    private void toggleAlt() {
        this.field15317 = !this.field15317;
        if (this.field15317) {
            this.field15315.operation1161(this::toggleAlt);
        } else {
            this.field15315.operation1144();
        }
    }

    private void drawChrome(float floatValue1, float floatValue2, float floatValue3, float floatValue4, float floatValue5) {
        float floatValue6_3 = RecoveredType293.operation4914(RecoveredType293.operation4919(this.field15324, this.field15323 ? field15356 : field15357, field15358));
        RecoveredType94.operation3339(floatValue6_3);
        RecoveredType94.operation3324(field15359, floatValue1 + field15360 * floatValue3, field15361 * floatValue3 - (1.0F - floatValue6_3) * field15362 * floatValue3, field15363 * floatValue3, field15364 * floatValue3, 0.0F, RecoveredType293.field16524);
        RecoveredType94.operation3415();
        float floatValue7 = RecoveredType293.operation4914(RecoveredType293.operation4919(this.field15324, this.field15323 ? field15365 : field15366, field15367));
        RecoveredType94.operation3339(floatValue7);
        float floatValue8 = this.hoverPC(TEXT_SOCIALTELEGRAM, RecoveredType293.operation4920(floatValue4, floatValue5, floatValue1 + field15368 * floatValue3, floatValue2 - field15369 * floatValue3, field15370 * floatValue3, field15371 * floatValue3));
        RecoveredType293.operation4924(field15372, floatValue1 + field15373 * floatValue3, floatValue2 - field15374 * floatValue3 - floatValue8 * field15375 * floatValue3, field15376 * floatValue3, field15377 * floatValue3, RecoveredType293.operation4911(RecoveredType293.field16545, RecoveredType293.field16518, floatValue8));
        float floatValue9 = this.hoverPC(TEXT_SOCIALDISCORD, RecoveredType293.operation4920(floatValue4, floatValue5, floatValue1 + field15378 * floatValue3, floatValue2 - field15379 * floatValue3, field15380 * floatValue3, field15381 * floatValue3));
        RecoveredType293.operation4924(field15382, floatValue1 + field15383 * floatValue3, floatValue2 - field15384 * floatValue3 - floatValue9 * field15385 * floatValue3, field15386 * floatValue3, field15387 * floatValue3, RecoveredType293.operation4911(RecoveredType293.field16545, RecoveredType293.field16518, floatValue9));
        RecoveredType94.operation3415();
        if (floatValue7 > field15388) {
            this.field15322.add(new RecoveredType236.NestedType578(floatValue1 + field15389 * floatValue3, floatValue2 - field15390 * floatValue3, field15391 * floatValue3, field15392 * floatValue3, () -> Util.getOperatingSystem().open(field15502)));
            this.field15322.add(new RecoveredType236.NestedType578(floatValue1 + field15393 * floatValue3, floatValue2 - field15394 * floatValue3, field15395 * floatValue3, field15396 * floatValue3, () -> Util.getOperatingSystem().open(field15501)));
        }
    }

    public RecoveredType236(boolean flag1) {
        super(Text.literal(TEXT_DELUXE));
        this.field15319 = new RecoveredType220(field15325);
        this.field15320 = new RecoveredType220(field15326);
        this.field15321 = new HashMap<>();
        this.field15322 = new ArrayList<>();
        this.field15324 = System.currentTimeMillis();
        this.field15323 = flag1;
    }

    public boolean mouseScrolled(double doubleValue1, double doubleValue3, double doubleValue5, double doubleValue7) {
        float floatValue9_2 = spaceFactor();
        if (this.field15317 && this.field15315.operation1146((float) doubleValue1 * floatValue9_2, (float) doubleValue3 * floatValue9_2, (float) doubleValue7)) {
            return true;
        } else {
            return this.field15318 && this.field15316.operation3910((float) doubleValue1 * floatValue9_2, (float) doubleValue3 * floatValue9_2, (float) doubleValue7) ? true : super.mouseScrolled(doubleValue1, doubleValue3, doubleValue5, doubleValue7);
        }
    }

    public void renderBackground(DrawContext drawContext1, int intValue2, int intValue3, float floatValue4_2) {
    }

    public boolean charTyped(CharInput value1_2) {
        if (this.field15317 && this.field15315.operation1140(value1_2.codepoint())) {
            return true;
        } else {
            return this.field15318 && this.field15316.operation3933(value1_2.codepoint()) ? true : super.charTyped(value1_2);
        }
    }

    private void drawRow(float floatValue1_2, float floatValue2_2, float floatValue3_2, int intValue4, String text5, float floatValue6, String text7, String text8, int intValue9, float floatValue10, float floatValue11, boolean flag12, Runnable value13) {
        float floatValue14 = this.slideInPC(intValue4);
        RecoveredType94.operation3339(floatValue14);
        float floatValue15 = floatValue1_2 - (1.0F - floatValue14) * field15471 * floatValue3_2;
        float floatValue16 = this.hoverPC("row" + text7, flag12 && RecoveredType293.operation4920(floatValue10, floatValue11, floatValue15, floatValue2_2, field15472 * floatValue3_2, field15473 * floatValue3_2));
        floatValue15 += floatValue16 * 2.0F * floatValue3_2;
        RecoveredType94.operation3371(floatValue15, floatValue2_2, field15474 * floatValue3_2, field15475 * floatValue3_2, field15476 * floatValue3_2, RecoveredType293.operation4922(RecoveredType293.field16518, field15477 + field15478 * floatValue16));
        RecoveredType94.operation3397(floatValue15, floatValue2_2, field15479 * floatValue3_2, field15480 * floatValue3_2, field15481 * floatValue3_2, field15482, RecoveredType293.operation4922(RecoveredType293.field16518, field15483 + field15484 * floatValue16));
        RecoveredType293.operation4924(text5, floatValue15 + field15485 * floatValue3_2, floatValue2_2 + field15486 * floatValue3_2, floatValue6 * floatValue3_2, floatValue6 * floatValue3_2, RecoveredType293.operation4911(RecoveredType293.field16545, RecoveredType293.field16518, floatValue16));
        RecoveredType267.operation4839(RecoveredType95.SEMI, text7, floatValue15 + field15487 * floatValue3_2, floatValue2_2 + field15488 * floatValue3_2, field15489 * floatValue3_2, RecoveredType293.operation4911(RecoveredType293.field16545, RecoveredType293.field16518, floatValue16));
        if (text8 != null) {
            RecoveredType293.operation4924(text8, floatValue15 + field15490 * floatValue3_2 + floatValue16 * field15491 * floatValue3_2, floatValue2_2 + field15492 * floatValue3_2, field15493 * floatValue3_2, field15494 * floatValue3_2, intValue9);
        }
        RecoveredType94.operation3415();
        if (flag12 && floatValue14 > field15495) {
            this.field15322.add(new RecoveredType236.NestedType578(floatValue15, floatValue2_2, field15496 * floatValue3_2, field15497 * floatValue3_2, value13));
        }
    }

    public boolean mouseClicked(Click value1_3, boolean flag2) {
        if (value1_3.button() == 0) {
            float floatValue3_5 = spaceFactor();
            float floatValue4_6 = (float) value1_3.x() * floatValue3_5;
            float floatValue5_4 = (float) value1_3.y() * floatValue3_5;
            if (this.field15317 && this.field15319.operation4387() > field15498 && this.field15315.operation1159(floatValue4_6, floatValue5_4)) {
                return true;
            }
            if (this.field15318 && this.field15320.operation4387() > field15499 && this.field15316.operation3907(floatValue4_6, floatValue5_4)) {
                return true;
            }
            for (int index6 = this.field15322.size() - 1; index6 >= 0; index6--) {
                if (RecoveredType293.operation4920(floatValue4_6, floatValue5_4, this.field15322.get(index6).field15503(), this.field15322.get(index6).field15504(), this.field15322.get(index6).field15505(), this.field15322.get(index6).field15506())) {
                    this.field15322.get(index6).action().run();
                    return true;
                }
            }
        }
        return super.mouseClicked(value1_3, flag2);
    }

    public boolean mouseReleased(Click value1_4) {
        return this.field15318 && value1_4.button() == 0 && this.field15316.operation3940() ? true : super.mouseReleased(value1_4);
    }

    private static float spaceFactor() {
        return RecoveredType70.operation3202() / RecoveredType70.operation3203();
    }

    public void render(DrawContext drawContext1_2, int intValue2_2, int intValue3_2, float floatValue4_3) {
        float floatValue5_5 = this.width * spaceFactor();
        float floatValue6_4 = this.height * spaceFactor();
        float floatValue7_2 = Math.min(floatValue5_5 / field15328, floatValue6_4 / field15329);
        float floatValue8_2 = (floatValue6_4 - field15330 * floatValue7_2) / 2.0F;
        float floatValue9_3 = intValue2_2 * spaceFactor();
        float floatValue10_2 = intValue3_2 * spaceFactor();
        this.field15322.clear();
        Interface.getInstance().operation3767();
        RecoveredType293.field16579 = true;
        RecoveredType94.operation3352(drawContext1_2);
        this.field15319.operation4384(this.field15317 ? 1.0 : 0.0);
        this.field15320.operation4384(this.field15318 ? 1.0 : 0.0);
        float floatValue11_2 = (float) this.field15319.operation4387();
        float floatValue12 = (float) this.field15320.operation4387();
        float floatValue13 = Math.max(floatValue11_2, floatValue12);
        RecoveredType293.operation4912(field15331, floatValue5_5, floatValue6_4, 1.0F);
        if (this.field15323) {
            float floatValue14_2 = RecoveredType293.operation4914(RecoveredType293.operation4919(this.field15324, field15332, field15333));
            if (floatValue14_2 < field15334) {
                RecoveredType293.operation4912(field15335, floatValue5_5, floatValue6_4, 1.0F - floatValue14_2);
            }
        }
        float floatValue17 = RecoveredType293.operation4914(RecoveredType293.operation4919(this.field15324, this.field15323 ? field15336 : 0L, this.field15323 ? field15337 : field15338));
        float floatValue15_2 = field15339 * floatValue7_2 * (1.0F - floatValue17);
        float floatValue16_2 = field15340 * floatValue7_2 + Math.min(0.0F, floatValue15_2);
        if (floatValue16_2 > 1.0F) {
            RecoveredType94.operation3414(drawContext1_2, Math.max(0.0F, floatValue15_2), 0.0F, floatValue16_2, floatValue6_4);
            RecoveredType293.operation4912(field15341, floatValue5_5, floatValue6_4, 1.0F);
            RecoveredType94.operation3311(drawContext1_2);
        }
        RecoveredType94.operation3371(floatValue15_2, 0.0F, field15342 * floatValue7_2, floatValue6_4, 0.0F, RecoveredType293.operation4922(RecoveredType293.field16518, field15343));
        RecoveredType94.operation3371(floatValue15_2 + field15344 * floatValue7_2 - field15345 * floatValue7_2, 0.0F, field15346 * floatValue7_2, floatValue6_4, 0.0F, RecoveredType293.operation4922(RecoveredType293.field16518, field15347));
        RecoveredType94.operation3339(floatValue17);
        this.drawChrome(floatValue15_2, floatValue6_4, floatValue7_2, floatValue9_3, floatValue10_2);
        if (floatValue13 < field15348) {
            RecoveredType94.operation3339(1.0F - floatValue13);
            this.drawMenuColumn(floatValue15_2 - field15349 * floatValue7_2 * floatValue13, floatValue7_2, floatValue8_2, floatValue9_3, floatValue10_2, floatValue13);
            RecoveredType94.operation3415();
        }
        if (floatValue11_2 > field15350) {
            RecoveredType94.operation3339(floatValue11_2);
            this.field15315.operation1145(drawContext1_2, floatValue15_2 + field15351 * floatValue7_2 * (1.0F - floatValue11_2), floatValue7_2, floatValue8_2, floatValue9_3, floatValue10_2);
            RecoveredType94.operation3415();
        }
        if (floatValue12 > field15352) {
            RecoveredType94.operation3339(floatValue12);
            this.field15316.operation3925(drawContext1_2, floatValue15_2 + field15353 * floatValue7_2 * (1.0F - floatValue12), floatValue7_2, floatValue8_2, floatValue5_5, floatValue6_4, floatValue9_3, floatValue10_2);
            RecoveredType94.operation3415();
        }
        RecoveredType94.operation3415();
        RecoveredType94.operation3413();
        if (floatValue11_2 > field15354) {
            this.field15315.operation1138(drawContext1_2, floatValue15_2 + field15355 * floatValue7_2 * (1.0F - floatValue11_2), floatValue7_2, floatValue8_2);
        }
    }

    private void toggleCosmetics() {
        this.field15318 = !this.field15318;
        if (this.field15318) {
            this.field15316.operation3911(this::toggleCosmetics);
        } else {
            this.field15316.operation3938();
        }
    }

    private float slideInPC(int intValue1) {
        return RecoveredType293.operation4914(RecoveredType293.operation4919(this.field15324, (this.field15323 ? 300 : 80) + intValue1 * field15435, field15436));
    }

    private void drawMenuColumn(float floatValue1_3, float floatValue2_3, float floatValue3_3, float floatValue4_4, float floatValue5_2, float floatValue6_2) {
        MinecraftClient client7 = this.client != null ? this.client : MinecraftClient.getInstance();
        float floatValue8_3 = floatValue1_3 + field15397 * floatValue2_3;
        boolean flag9 = floatValue6_2 < field15398;
        float floatValue10_3 = this.slideInPC(0);
        RecoveredType94.operation3339(floatValue10_3);
        float floatValue11_3 = floatValue8_3 - (1.0F - floatValue10_3) * field15399 * floatValue2_3;
        RecoveredType267.operation4839(RecoveredType95.SEMI, field15400, floatValue11_3, floatValue3_3 + field15401 * floatValue2_3, field15402 * floatValue2_3, RecoveredType293.field16546);
        RecoveredType267.operation4839(RecoveredType95.SEMI, field15403, floatValue11_3, floatValue3_3 + field15404 * floatValue2_3, field15405 * floatValue2_3, RecoveredType293.field16518);
        String welcomeLabel = this.welcomeName();
        float welcomeFontSize = field15407 * floatValue2_3;
        float welcomeLabelWidth = RecoveredType267.operation4834(RecoveredType95.SEMI, welcomeLabel, welcomeFontSize);
        // Requested menu label is longer than the original nickname; keep it within the menu column.
        float welcomeMaxWidth = 230.0F * floatValue2_3;
        if (welcomeLabelWidth > welcomeMaxWidth) {
            welcomeFontSize *= welcomeMaxWidth / welcomeLabelWidth;
        }
        RecoveredType267.operation4839(RecoveredType95.SEMI, welcomeLabel, floatValue11_3, floatValue3_3 + field15406 * floatValue2_3, welcomeFontSize, RecoveredType293.field16518);
        RecoveredType267.operation4839(RecoveredType95.SEMI, field15408, floatValue11_3, floatValue3_3 + field15409 * floatValue2_3, field15410 * floatValue2_3, RecoveredType293.field16546);
        RecoveredType94.operation3415();
        this.drawOnlineButton(floatValue8_3, floatValue3_3 + field15411 * floatValue2_3, floatValue2_3, floatValue4_4, floatValue5_2, flag9, () -> client7.setScreen(new MultiplayerScreen(this)));
        this.drawRow(floatValue8_3, floatValue3_3 + field15412 * floatValue2_3, floatValue2_3, 2, field15413, field15414, field15415, null, 0, floatValue4_4, floatValue5_2, flag9, () -> client7.setScreen(new SelectWorldScreen(this)));
        this.drawRow(floatValue8_3, floatValue3_3 + field15416 * floatValue2_3, floatValue2_3, 3, field15417, field15418, field15419, field15420, RecoveredType293.field16552, floatValue4_4, floatValue5_2, flag9, this::toggleAlt);
        this.drawRow(floatValue8_3, floatValue3_3 + field15421 * floatValue2_3, floatValue2_3, 4, field15422, field15423, field15424, field15425, RecoveredType293.field16546, floatValue4_4, floatValue5_2, flag9, this::toggleCosmetics);
        this.drawRow(floatValue8_3, floatValue3_3 + field15426 * floatValue2_3, floatValue2_3, 5, field15427, field15428, field15429, null, 0, floatValue4_4, floatValue5_2, flag9, () -> client7.setScreen(new OptionsScreen(this, client7.options)));
        this.drawRow(floatValue8_3, floatValue3_3 + field15430 * floatValue2_3, floatValue2_3, 6, field15431, field15432, field15433, field15434, RecoveredType293.field16546, floatValue4_4, floatValue5_2, flag9, client7::scheduleStop);
    }

    public boolean shouldPause() {
        return false;
    }

    public boolean keyPressed(KeyInput value1_5) {
        if (this.field15317) {
            if (this.field15315.operation1162(value1_5.key())) {
                return true;
            }
            if (value1_5.key() == 256) {
                this.toggleAlt();
                return true;
            }
        }
        if (this.field15318) {
            if (this.field15316.operation3919(value1_5.key())) {
                return true;
            }
            if (value1_5.key() == 256) {
                this.toggleCosmetics();
                return true;
            }
        }
        return super.keyPressed(value1_5);
    }

    private void drawOnlineButton(float floatValue1_4, float floatValue2_4, float floatValue3_4, float floatValue4_5, float floatValue5_3, boolean flag6, Runnable value7) {
        float floatValue8_4 = this.slideInPC(1);
        RecoveredType94.operation3339(floatValue8_4);
        float floatValue9_4 = floatValue1_4 - (1.0F - floatValue8_4) * field15437 * floatValue3_4;
        float floatValue10_4 = this.hoverPC(field15438, flag6 && RecoveredType293.operation4920(floatValue4_5, floatValue5_3, floatValue9_4, floatValue2_4, field15439 * floatValue3_4, field15440 * floatValue3_4));
        RecoveredType94.operation3371(floatValue9_4, floatValue2_4, field15441 * floatValue3_4, field15442 * floatValue3_4, field15443 * floatValue3_4, RecoveredType293.operation4911(RecoveredType293.field16524, RecoveredType293.field16525, floatValue10_4 * field15444));
        RecoveredType94.operation3397(floatValue9_4, floatValue2_4, field15445 * floatValue3_4, field15446 * floatValue3_4, field15447 * floatValue3_4, field15448, RecoveredType293.field16551);
        RecoveredType94.operation3375(field15449, floatValue9_4 + field15450 * floatValue3_4 + floatValue10_4 * 2.0F * floatValue3_4, floatValue2_4 + field15451 * floatValue3_4, field15452 * floatValue3_4, field15453 * floatValue3_4, 0.0F, 1.0F, 0.0F, 0.0F, 1.0F, field15454, RecoveredType293.operation4922(RecoveredType293.field16518, field15455));
        RecoveredType267.operation4839(RecoveredType95.SEMI, field15456, floatValue9_4 + field15457 * floatValue3_4, floatValue2_4 + field15458 * floatValue3_4, field15459 * floatValue3_4, RecoveredType293.field16527);
        float floatValue11_4 = floatValue2_4 + field15460 * floatValue3_4;
        for (String text13 : RecoveredType293.operation4916(RecoveredType95.SEMI, field15461, field15462 * floatValue3_4, field15463 * floatValue3_4)) {
            RecoveredType267.operation4839(RecoveredType95.SEMI, text13, floatValue9_4 + field15464 * floatValue3_4, floatValue11_4, field15465 * floatValue3_4, RecoveredType293.operation4922(RecoveredType293.field16527, field15466));
            floatValue11_4 += field15467 * floatValue3_4;
        }
        RecoveredType94.operation3415();
        if (flag6 && floatValue8_4 > field15468) {
            this.field15322.add(new RecoveredType236.NestedType578(floatValue9_4, floatValue2_4, field15469 * floatValue3_4, field15470 * floatValue3_4, value7));
        }
    }

    public RecoveredType236() {
        this(false);
    }

    private String welcomeName() {
        // Requested display label; the profile name and its access checks remain independent.
        return WindowTitleManager.BRAND_NAME;
    }

    private float hoverPC(String text1, boolean flag2_2) {
        RecoveredType220 value3 = this.field15321.computeIfAbsent(text1, value0 -> new RecoveredType220(field15500));
        value3.operation4384(flag2_2 ? 1.0 : 0.0);
        return (float) value3.operation4387();
    }

    private record NestedType578(float x, float y, float field15505, float field15506, Runnable action) {

        public float field15504() {
            return this.y;
        }

        public float field15503() {
            return this.x;
        }
    }
}
