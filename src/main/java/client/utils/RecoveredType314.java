package client.utils;

import client.modules.misc.AuctionHelper;
import client.modules.misc.BotManager;
import client.settings.TextSetting;
import java.util.Locale;
import lombok.Generated;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Uuids;

public final class RecoveredType314 implements MinecraftAccess {

    private static RecoveredType314 field17000;

    private static final ItemStack[] field17001 = new ItemStack[] { new ItemStack(Items.NETHERITE_BOOTS), new ItemStack(Items.NETHERITE_LEGGINGS), new ItemStack(Items.NETHERITE_CHESTPLATE), new ItemStack(Items.NETHERITE_HELMET), new ItemStack(Items.SHIELD) };

    private RecoveredType220 field17002;

    private boolean field17003;

    private TextSetting field17004;

    private TextSetting field17005;

    private RecoveredType14 field17006;

    private float[] field17007;

    private BotManager.NestedType589 field17008;

    private ItemStack field17009;

    private int field17010;

    private int field17011;

    private float field17012;

    private float field17013;

    private float field17014;

    private float[] field17015;

    private long field17016;

    private static final long field17017 = 300L;

    private static final String field17018 = "Ник бота";

    private static final String field17019 = "Ник аккаунта, который будет подключён";

    private static final String field17020 = "Ник бота";

    private static final String field17021 = "Адрес сервера";

    private static final String field17022 = "Сервер, на который зайдёт бот";

    private static final String field17023 = "Адрес сервера";

    private static final float field17024 = 14.0F;

    private static final float field17025 = 12.0F;

    private static final float field17026 = 12.0F;

    private static final float field17027 = 0.005F;

    private static final float field17028 = 263.0F;

    private static final float field17029 = 126.0F;

    private static final float field17030 = 12.0F;

    private static final float field17031 = 263.0F;

    private static final float field17032 = 126.0F;

    private static final float field17033 = 0.6F;

    private static final float field17034 = 263.0F;

    private static final float field17035 = 126.0F;

    private static final float field17036 = 12.0F;

    private static final float field17037 = 0.6F;

    private static final float field17038 = 263.0F;

    private static final float field17039 = 98.0F;

    private static final float field17040 = 126.0F;

    private static final float field17041 = 12.0F;

    private static final float field17042 = 0.6F;

    private static final float field17043 = 92.0F;

    private static final float field17044 = 126.0F;

    private static final float field17045 = 5.7F;

    private static final float field17046 = 92.0F;

    private static final float field17047 = 126.0F;

    private static final String TEXT_BOTMANAGER = "BotManager";

    private static final float field17048 = 6.67F;

    private static final float field17049 = 6.67F;

    private static final float field17050 = 5.33F;

    private static final float field17051 = 80.33F;

    private static final float field17052 = 3.6F;

    private static final float field17053 = 6.2F;

    private static final float field17054 = 3.6F;

    private static final float field17055 = 5.0F;

    private static final float field17056 = 6.4F;

    private static final float field17057 = 1.8F;

    private static final float field17058 = 82.83F;

    private static final float field17059 = 3.6F;

    private static final float field17060 = 7.4F;

    private static final float field17061 = 3.6F;

    private static final String field17062 = "Сессии и инвентари ботов";

    private static final float field17063 = 6.67F;

    private static final float field17064 = 14.33F;

    private static final float field17065 = 3.6F;

    private static final float field17066 = 0.35F;

    private static final float field17067 = 6.67F;

    private static final float field17068 = 22.0F;

    private static final float field17069 = 78.67F;

    private static final float field17070 = 0.33F;

    private static final float field17071 = 0.03F;

    private static final float field17072 = 26.0F;

    private static final float field17073 = 67.67F;

    private static final float field17074 = 92.0F;

    private static final float field17075 = 16.0F;

    private static final float field17076 = 8.0F;

    private static final String field17077 = "Зайдите на сервер, чтобы добавить сессию";

    private static final String field17078 = "Включите модуль BotManager";

    private static final float field17079 = 3.6F;

    private static final float field17080 = 70.0F;

    private static final float field17081 = 92.0F;

    private static final float field17082 = 3.6F;

    private static final float field17083 = 3.6F;

    private static final float field17084 = 0.2F;

    private static final float field17085 = 4.6F;

    private static final float field17086 = 88.0F;

    private static final float field17087 = 88.0F;

    private static final float field17088 = 88.0F;

    private static final float field17089 = 16.0F;

    private static final float field17090 = 14.0F;

    private static final float field17091 = 6.67F;

    private static final float field17092 = 78.67F;

    private static final float field17093 = 14.0F;

    private static final float field17094 = 2.33F;

    private static final float field17095 = 0.03F;

    private static final float field17096 = 0.03F;

    private static final float field17097 = 6.67F;

    private static final float field17098 = 78.67F;

    private static final float field17099 = 14.0F;

    private static final float field17100 = 0.07F;

    private static final float field17101 = 6.67F;

    private static final float field17102 = 78.67F;

    private static final float field17103 = 14.0F;

    private static final float field17104 = 2.33F;

    private static final float field17105 = 0.35F;

    private static final float field17106 = 0.06F;

    private static final float field17107 = 0.08F;

    private static final float field17108 = 6.67F;

    private static final float field17109 = 78.67F;

    private static final float field17110 = 14.0F;

    private static final float field17111 = 0.31F;

    private static final float field17112 = 9.17F;

    private static final float field17113 = 2.5F;

    private static final float field17114 = 9.0F;

    private static final float field17115 = 21.17F;

    private static final float field17116 = 2.4F;

    private static final float field17117 = 4.0F;

    private static final float field17118 = 0.7F;

    private static final String field17119 = "O";

    private static final float field17120 = 24.67F;

    private static final float field17121 = 4.0F;

    private static final float field17122 = 4.4F;

    private static final float field17123 = 3.6F;

    private static final float field17124 = 22.07F;

    private static final float field17125 = 10.2F;

    private static final float field17126 = 0.9F;

    private static final float field17127 = 1.6F;

    private static final long field17128 = 1400L;

    private static final float field17129 = 1400.0F;

    private static final float field17130 = 0.35F;

    private static final long field17131 = 1400L;

    private static final float field17132 = 1400.0F;

    private static final float field17133 = 22.07F;

    private static final float field17134 = 10.2F;

    private static final float field17135 = 0.9F;

    private static final float field17136 = 24.27F;

    private static final float field17137 = 8.5F;

    private static final float field17138 = 3.3F;

    private static final float field17139 = 0.4F;

    private static final float field17140 = 6.67F;

    private static final float field17141 = 78.67F;

    private static final float field17142 = 14.0F;

    private static final float field17143 = 87.33F;

    private static final float field17144 = 14.0F;

    private static final float field17145 = 0.67F;

    private static final float field17146 = 14.0F;

    private static final float field17147 = 3.0F;

    private static final float field17148 = 0.35F;

    private static final float field17149 = 6.67F;

    private static final float field17150 = 95.67F;

    private static final float field17151 = 78.67F;

    private static final float field17152 = 0.33F;

    private static final float field17153 = 0.03F;

    private static final float field17154 = 6.67F;

    private static final float field17155 = 99.33F;

    private static final float field17156 = 37.83F;

    private static final float field17157 = 9.0F;

    private static final String field17158 = "bm:name";

    private static final float field17159 = 47.5F;

    private static final float field17160 = 99.33F;

    private static final float field17161 = 37.83F;

    private static final float field17162 = 9.0F;

    private static final String field17163 = "bm:address";

    private static final float field17164 = 0.45F;

    private static final float field17165 = 6.67F;

    private static final float field17166 = 110.33F;

    private static final float field17167 = 78.67F;

    private static final float field17168 = 9.0F;

    private static final float field17169 = 0.12F;

    private static final float field17170 = 0.1F;

    private static final String field17171 = "bm:connect";

    private static final float field17172 = 6.67F;

    private static final float field17173 = 110.33F;

    private static final float field17174 = 78.67F;

    private static final float field17175 = 9.0F;

    private static final float field17176 = 6.67F;

    private static final float field17177 = 110.33F;

    private static final float field17178 = 78.67F;

    private static final float field17179 = 9.0F;

    private static final float field17180 = 0.35F;

    private static final float field17181 = 0.2F;

    private static final float field17182 = 0.25F;

    private static final String field17183 = "bm:connect";

    private static final float field17184 = 6.67F;

    private static final float field17185 = 110.33F;

    private static final float field17186 = 78.67F;

    private static final float field17187 = 9.0F;

    private static final String field17188 = "e";

    private static final float field17189 = 48.1F;

    private static final String field17190 = "Подключить";

    private static final float field17191 = 3.8F;

    private static final float field17192 = 6.2F;

    private static final float field17193 = 114.83F;

    private static final float field17194 = 4.2F;

    private static final float field17195 = 0.6F;

    private static final float field17196 = 0.4F;

    private static final String field17197 = "bm:connect";

    private static final float field17198 = 6.67F;

    private static final float field17199 = 110.33F;

    private static final float field17200 = 78.67F;

    private static final float field17201 = 9.0F;

    private static final String field17202 = "Подключить";

    private static final float field17203 = 52.2F;

    private static final String field17204 = "Подключить";

    private static final float field17205 = 3.8F;

    private static final float field17206 = 6.2F;

    private static final float field17207 = 112.93F;

    private static final float field17208 = 3.8F;

    private static final float field17209 = 0.85F;

    private static final float field17210 = 0.15F;

    private static final String field17211 = "bm:connect";

    private static final float field17212 = 6.67F;

    private static final float field17213 = 110.33F;

    private static final float field17214 = 78.67F;

    private static final float field17215 = 9.0F;

    private static final float field17216 = 6.67F;

    private static final float field17217 = 110.33F;

    private static final float field17218 = 78.67F;

    private static final float field17219 = 9.0F;

    private static final float field17220 = 165.0F;

    private static final float field17221 = 126.0F;

    private static final float field17222 = 5.7F;

    private static final float field17223 = 165.0F;

    private static final float field17224 = 126.0F;

    private static final String field17225 = "Выберите сессию слева";

    private static final float field17226 = 165.0F;

    private static final String field17227 = "Выберите сессию слева";

    private static final float field17228 = 4.0F;

    private static final float field17229 = 61.0F;

    private static final float field17230 = 4.0F;

    private static final float field17231 = 0.2F;

    private static final float field17232 = 6.67F;

    private static final float field17233 = 6.67F;

    private static final float field17234 = 18.0F;

    private static final float field17235 = 3.5F;

    private static final float field17236 = 6.67F;

    private static final float field17237 = 6.67F;

    private static final float field17238 = 18.0F;

    private static final float field17239 = 18.0F;

    private static final float field17240 = 3.5F;

    private static final float field17241 = 0.5F;

    private static final float field17242 = 0.5F;

    private static final float field17243 = 29.0F;

    private static final float field17244 = 4.0F;

    private static final float field17245 = 63.0F;

    private static final float field17246 = 24.0F;

    private static final float field17247 = 29.0F;

    private static final float field17248 = 8.33F;

    private static final float field17249 = 5.33F;

    private static final String field17250 = "O";

    private static final float field17251 = 33.5F;

    private static final float field17252 = 5.33F;

    private static final float field17253 = 11.0F;

    private static final float field17254 = 4.4F;

    private static final float field17255 = 30.0F;

    private static final float field17256 = 19.4F;

    private static final float field17257 = 0.9F;

    private static final float field17258 = 32.5F;

    private static final float field17259 = 17.6F;

    private static final float field17260 = 3.6F;

    private static final float field17261 = 0.45F;

    private static final float field17262 = 35.5F;

    private static final float field17263 = 3.6F;

    private static final float field17264 = 17.6F;

    private static final float field17265 = 3.6F;

    private static final float field17266 = 0.25F;

    private static final String field17267 = "На основной";

    private static final String field17268 = "Контроль";

    private static final float field17269 = 93.33F;

    private static final float field17270 = 11.17F;

    private static final float field17271 = 32.0F;

    private static final float field17272 = 9.0F;

    private static final float field17273 = 3.8F;

    private static final String field17274 = "bm:control";

    private static final String field17275 = "Отключить";

    private static final float field17276 = 127.33F;

    private static final float field17277 = 11.17F;

    private static final float field17278 = 31.0F;

    private static final float field17279 = 9.0F;

    private static final float field17280 = 3.8F;

    private static final String field17281 = "bm:disconnect";

    private static final float field17282 = 6.67F;

    private static final float field17283 = 29.67F;

    private static final float field17284 = 151.67F;

    private static final float field17285 = 0.33F;

    private static final float field17286 = 0.03F;

    private static final String field17287 = "Здоровье";

    private static final String field17288 = "-";

    private static final float field17289 = 6.67F;

    private static final float field17290 = 34.0F;

    private static final float field17291 = 48.56F;

    private static final String field17292 = "Монеты";

    private static final String field17293 = "-";

    private static final String field17294 = "-";

    private static final float field17295 = 58.22F;

    private static final float field17296 = 34.0F;

    private static final float field17297 = 48.56F;

    private static final String field17298 = "Уровень";

    private static final String field17299 = "-";

    private static final float field17300 = 109.78F;

    private static final float field17301 = 34.0F;

    private static final float field17302 = 48.56F;

    private static final String field17303 = "Инвентарь";

    private static final float field17304 = 6.67F;

    private static final float field17305 = 56.0F;

    private static final float field17306 = 4.2F;

    private static final String field17307 = "Сессия ещё загружается";

    private static final String field17308 = "ЛКМ - перенести, Q - выкинуть";

    private static final float field17309 = 158.33F;

    private static final float field17310 = 121.33F;

    private static final String field17311 = "Сессия ещё загружается";

    private static final String field17312 = "ЛКМ - перенести, Q - выкинуть";

    private static final float field17313 = 3.4F;

    private static final float field17314 = 56.6F;

    private static final float field17315 = 3.4F;

    private static final float field17316 = 0.25F;

    private static final String field17317 = "Стоп";

    private static final long field17318 = 3000L;

    private static final String field17319 = "Точно?";

    private static final String field17320 = "Выкинуть всё";

    private static final float field17321 = 124.33F;

    private static final float field17322 = 54.5F;

    private static final float field17323 = 34.0F;

    private static final float field17324 = 7.6F;

    private static final float field17325 = 3.4F;

    private static final String field17326 = "bm:throwall";

    private static final float field17327 = 24.5F;

    private static final float field17328 = 64.0F;

    private static final float field17329 = 24.5F;

    private static final float field17330 = 64.0F;

    private static final float field17331 = 12.0F;

    private static final float field17332 = 12.0F;

    private static final float field17333 = 2.33F;

    private static final float field17334 = 0.05F;

    private static final float field17335 = 0.05F;

    private static final float field17336 = 24.5F;

    private static final float field17337 = 64.0F;

    private static final float field17338 = 12.0F;

    private static final float field17339 = 12.0F;

    private static final float field17340 = 24.5F;

    private static final float field17341 = 64.0F;

    private static final float field17342 = 12.0F;

    private static final float field17343 = 12.0F;

    private static final float field17344 = 2.33F;

    private static final float field17345 = 0.35F;

    private static final float field17346 = 0.45F;

    private static final float field17347 = 0.06F;

    private static final float field17348 = 0.14F;

    private static final float field17349 = 24.5F;

    private static final float field17350 = 64.0F;

    private static final float field17351 = 12.0F;

    private static final float field17352 = 12.0F;

    private static final float field17353 = 24.5F;

    private static final float field17354 = 64.0F;

    private static final float field17355 = 12.0F;

    private static final float field17356 = 12.0F;

    private static final float field17357 = 24.5F;

    private static final float field17358 = 2.5F;

    private static final float field17359 = 64.0F;

    private static final float field17360 = 2.4F;

    private static final float field17361 = 7.0F;

    private static final float field17362 = 0.12F;

    private static final float field17363 = 24.5F;

    private static final float field17364 = 2.5F;

    private static final float field17365 = 64.0F;

    private static final float field17366 = 2.4F;

    private static final float field17367 = 7.0F;

    private static final float field17368 = 0.35F;

    private static final float field17369 = 24.5F;

    private static final float field17370 = 64.0F;

    private static final float field17371 = 12.0F;

    private static final float field17372 = 12.0F;

    private static final float field17373 = 24.5F;

    private static final float field17374 = 64.0F;

    private static final float field17375 = 12.0F;

    private static final float field17376 = 12.0F;

    private static final float field17377 = 3.5F;

    private static final float field17378 = 3.5F;

    private static final float field17379 = 7.0F;

    private static final float field17380 = 17.0F;

    private static final float field17381 = 2.33F;

    private static final float field17382 = 0.02F;

    private static final float field17383 = 17.0F;

    private static final float field17384 = 2.33F;

    private static final float field17385 = 0.35F;

    private static final float field17386 = 0.06F;

    private static final float field17387 = 4.0F;

    private static final float field17388 = 3.0F;

    private static final float field17389 = 3.3F;

    private static final float field17390 = 0.35F;

    private static final float field17391 = 4.0F;

    private static final float field17392 = 7.4F;

    private static final float field17393 = 4.2F;

    private static final float field17394 = 4.0F;

    private static final float field17395 = 13.4F;

    private static final float field17396 = 8.0F;

    private static final float field17397 = 0.9F;

    private static final float field17398 = 0.45F;

    private static final float field17399 = 0.05F;

    private static final float field17400 = 4.0F;

    private static final float field17401 = 13.4F;

    private static final float field17402 = 8.0F;

    private static final float field17403 = 0.9F;

    private static final float field17404 = 0.45F;

    private static final float field17405 = 0.125F;

    private static final float field17406 = 0.125F;

    private static final float field17407 = 0.25F;

    private static final float field17408 = 0.25F;

    private static final float field17409 = 0.625F;

    private static final float field17410 = 0.125F;

    private static final float field17411 = 0.75F;

    private static final float field17412 = 0.25F;

    private static final String field17413 = "Подключение...";

    private static final String field17414 = "В мире";

    private static final String field17415 = "Загрузка...";

    private static final String field17416 = "В фоне";

    private static final int field17417 = -9709973;

    private static final float field17418 = 0.08F;

    private static final float field17419 = 0.08F;

    private static final float field17420 = 0.35F;

    private static final float field17421 = 0.1F;

    private static final float field17422 = 0.25F;

    private static final float field17423 = 0.2F;

    private static final float field17424 = 0.85F;

    private static final float field17425 = 0.15F;

    private static final float field17426 = 119.5F;

    private static final float field17427 = 15.5F;

    private static final float field17428 = 13.0F;

    private static final float field17429 = 43.0F;

    private static final float field17430 = 14.33F;

    private static final float field17431 = 13.0F;

    private static final long field17432 = 3000L;

    private static final String field17433 = "%,d";

    public void operation4987() {
        this.field17003 = false;
        this.field17011 = -1;
    }

    private void operation4988(RecoveredType22 value1, float floatValue2, float floatValue3, boolean flag4) {
        RecoveredType214.operation4415(floatValue2, floatValue3, field17220 * value1.field1149, field17221 * value1.field1149, field17222 * value1.field1149, value1.field1149);
        if (flag4) {
            value1.operation838(floatValue2, floatValue3, field17223 * value1.field1149, field17224 * value1.field1149, null, () -> {
            });
        }
        if (this.field17008 == null) {
            RecoveredType267.operation4839(RecoveredType95.SEMI, field17225, floatValue2 + (field17226 * value1.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI, field17227, field17228 * value1.field1149)) / 2.0F, floatValue3 + field17229 * value1.field1149, field17230 * value1.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field17231));
        } else {
            ClientPlayerEntity player5 = this.field17008 == BotManager.getInstance().getField16063() ? DELUXE_CLIENT.player : this.field17008.field16078;
            this.operation5009(this.field17008, floatValue2 + field17232 * value1.field1149, floatValue3 + field17233 * value1.field1149, field17234 * value1.field1149, field17235 * value1.field1149);
            RecoveredType94.operation3397(floatValue2 + field17236 * value1.field1149, floatValue3 + field17237 * value1.field1149, field17238 * value1.field1149, field17239 * value1.field1149, field17240 * value1.field1149, field17241 * value1.field1149, RecoveredType293.operation4922(this.operation5001(this.field17008), field17242));
            RecoveredType94.operation3414(value1.field1148, floatValue2 + field17243 * value1.field1149, floatValue3 + field17244 * value1.field1149, field17245 * value1.field1149, field17246 * value1.field1149);
            RecoveredType267.operation4839(RecoveredType95.SEMI, this.field17008.field16073, floatValue2 + field17247 * value1.field1149, floatValue3 + field17248 * value1.field1149, field17249 * value1.field1149, RecoveredType293.field16518);
            if (this.field17008.field16075) {
                value1.operation822(field17250, floatValue2 + field17251 * value1.field1149 + RecoveredType267.operation4834(RecoveredType95.SEMI, this.field17008.field16073, field17252 * value1.field1149), floatValue3 + field17253 * value1.field1149, field17254 * value1.field1149, RecoveredType293.field16539);
            }
            RecoveredType94.operation3422(floatValue2 + field17255 * value1.field1149, floatValue3 + field17256 * value1.field1149, field17257 * value1.field1149, this.operation5001(this.field17008));
            RecoveredType267.operation4839(RecoveredType95.SEMI, this.operation5003(this.field17008), floatValue2 + field17258 * value1.field1149, floatValue3 + field17259 * value1.field1149, field17260 * value1.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field17261));
            RecoveredType267.operation4839(RecoveredType95.SEMI, this.field17008.field16074, floatValue2 + field17262 * value1.field1149 + RecoveredType267.operation4834(RecoveredType95.SEMI, this.operation5003(this.field17008), field17263 * value1.field1149), floatValue3 + field17264 * value1.field1149, field17265 * value1.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field17266));
            RecoveredType94.operation3311(value1.field1148);
            if (this.field17008 != BotManager.getInstance().getField16063() && this.field17008 != BotManager.getInstance().getField16064()) {
                this.operation5011(value1, this.field17008.field16075 ? field17267 : field17268, floatValue2 + field17269 * value1.field1149, floatValue3 + field17270 * value1.field1149, field17271 * value1.field1149, field17272 * value1.field1149, field17273, field17274, flag4, RecoveredType293.field16524, () -> {
                    this.operation4987();
                    BotManager.getInstance().operation4732(this.field17008);
                });
                this.operation5011(value1, field17275, floatValue2 + field17276 * value1.field1149, floatValue3 + field17277 * value1.field1149, field17278 * value1.field1149, field17279 * value1.field1149, field17280, field17281, flag4, RecoveredType293.field16540, () -> BotManager.getInstance().operation4734(this.field17008));
            }
            RecoveredType94.operation3371(floatValue2 + field17282 * value1.field1149, floatValue3 + field17283 * value1.field1149, field17284 * value1.field1149, field17285 * value1.field1149, 0.0F, RecoveredType293.operation4922(RecoveredType293.field16518, field17286));
            this.operation4996(value1, field17287, player5 == null ? field17288 : (int) Math.ceil(player5.getHealth()) + " / " + (int) player5.getMaxHealth(), player5 == null ? 0.0F : player5.getHealth() / player5.getMaxHealth(), RecoveredType293.field16540, floatValue2 + field17289 * value1.field1149, floatValue3 + field17290 * value1.field1149, field17291 * value1.field1149);
            this.operation4996(value1, field17292, player5 == null ? field17293 : AuctionHelper.getInstance().operation3511(player5.getEntityWorld().getScoreboard()).map(value0 -> String.format(Locale.ROOT, field17433, value0).replace(',', ' ')).orElse(field17294), player5 == null ? 0.0F : AuctionHelper.getInstance().operation3511(player5.getEntityWorld().getScoreboard()).map(value0_2 -> 1.0F).orElse(0.0F), RecoveredType293.field16539, floatValue2 + field17295 * value1.field1149, floatValue3 + field17296 * value1.field1149, field17297 * value1.field1149);
            this.operation4996(value1, field17298, player5 == null ? field17299 : String.valueOf(player5.experienceLevel), player5 == null ? 0.0F : player5.experienceProgress, RecoveredType293.field16524, floatValue2 + field17300 * value1.field1149, floatValue3 + field17301 * value1.field1149, field17302 * value1.field1149);
            RecoveredType267.operation4839(RecoveredType95.SEMI, field17303, floatValue2 + field17304 * value1.field1149, floatValue3 + field17305 * value1.field1149, field17306 * value1.field1149, RecoveredType293.field16518);
            RecoveredType267.operation4839(RecoveredType95.SEMI, player5 == null ? field17307 : field17308, floatValue2 + (player5 == null ? field17309 : field17310) * value1.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI, player5 == null ? field17311 : field17312, field17313 * value1.field1149), floatValue3 + field17314 * value1.field1149, field17315 * value1.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field17316));
            if (player5 != null) {
                this.operation5011(value1, !this.field17008.field16084.isEmpty() ? field17317 : (System.currentTimeMillis() - this.field17016 < field17318 ? field17319 : field17320), floatValue2 + field17321 * value1.field1149, floatValue3 + field17322 * value1.field1149, field17323 * value1.field1149, field17324 * value1.field1149, field17325, field17326, flag4, RecoveredType293.field16540, () -> {
                    if (!this.field17008.field16084.isEmpty()) {
                        this.field17008.field16084.clear();
                    } else if (System.currentTimeMillis() - this.field17016 >= field17432) {
                        this.field17016 = System.currentTimeMillis();
                    } else {
                        this.field17016 = 0L;
                        BotManager.getInstance().operation4735(this.field17008);
                    }
                });
            }
            this.field17012 = floatValue2 + field17327 * value1.field1149;
            this.field17013 = floatValue3 + field17328 * value1.field1149;
            this.field17014 = value1.field1149;
            for (int index6 = 0; index6 <= 40; index6++) {
                RecoveredType94.operation3371(this.operation5010(index6, floatValue2 + field17329 * value1.field1149, value1.field1149), this.operation5008(index6, floatValue3 + field17330 * value1.field1149, value1.field1149), field17331 * value1.field1149, field17332 * value1.field1149, field17333 * value1.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field17334 + field17335 * value1.operation860("bm:slot:" + index6, flag4 && RecoveredType293.operation4920(value1.field1150, value1.field1151, this.operation5010(index6, floatValue2 + field17336 * value1.field1149, value1.field1149), this.operation5008(index6, floatValue3 + field17337 * value1.field1149, value1.field1149), field17338 * value1.field1149, field17339 * value1.field1149))));
                RecoveredType94.operation3397(this.operation5010(index6, floatValue2 + field17340 * value1.field1149, value1.field1149), this.operation5008(index6, floatValue3 + field17341 * value1.field1149, value1.field1149), field17342 * value1.field1149, field17343 * value1.field1149, field17344 * value1.field1149, field17345 * value1.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, player5 != null && index6 == player5.getInventory().getSelectedSlot() ? field17346 : field17347 + field17348 * value1.operation860("bm:slot:" + index6, flag4 && RecoveredType293.operation4920(value1.field1150, value1.field1151, this.operation5010(index6, floatValue2 + field17349 * value1.field1149, value1.field1149), this.operation5008(index6, floatValue3 + field17350 * value1.field1149, value1.field1149), field17351 * value1.field1149, field17352 * value1.field1149))));
                if (flag4 && RecoveredType293.operation4920(value1.field1150, value1.field1151, this.operation5010(index6, floatValue2 + field17353 * value1.field1149, value1.field1149), this.operation5008(index6, floatValue3 + field17354 * value1.field1149, value1.field1149), field17355 * value1.field1149, field17356 * value1.field1149)) {
                    this.field17010 = index6;
                }
                if (player5 != null) {
                    if (player5.getInventory().getStack(index6).isEmpty() && index6 >= 36) {
                        RecoveredType86.operation1554(field17001[index6 - 36], this.operation5010(index6, floatValue2 + field17357 * value1.field1149, value1.field1149) + field17358 * value1.field1149, this.operation5008(index6, floatValue3 + field17359 * value1.field1149, value1.field1149) + field17360 * value1.field1149, field17361 * value1.field1149, RecoveredType63.noDecorations(RecoveredType214.operation4416() * field17362));
                    }
                    if (!player5.getInventory().getStack(index6).isEmpty()) {
                        RecoveredType86.operation1554(player5.getInventory().getStack(index6), this.operation5010(index6, floatValue2 + field17363 * value1.field1149, value1.field1149) + field17364 * value1.field1149, this.operation5008(index6, floatValue3 + field17365 * value1.field1149, value1.field1149) + field17366 * value1.field1149, field17367 * value1.field1149, RecoveredType63.decorated(RecoveredType214.operation4416() * (index6 == this.field17011 ? field17368 : 1.0F)));
                    }
                    if (flag4 && this.field17011 < 0 && !player5.getInventory().getStack(index6).isEmpty() && RecoveredType293.operation4920(value1.field1150, value1.field1151, this.operation5010(index6, floatValue2 + field17369 * value1.field1149, value1.field1149), this.operation5008(index6, floatValue3 + field17370 * value1.field1149, value1.field1149), field17371 * value1.field1149, field17372 * value1.field1149)) {
                        this.field17009 = player5.getInventory().getStack(index6);
                    }
                    int index7 = index6;
                    if (flag4) {
                        value1.operation838(this.operation5010(index6, floatValue2 + field17373 * value1.field1149, value1.field1149), this.operation5008(index6, floatValue3 + field17374 * value1.field1149, value1.field1149), field17375 * value1.field1149, field17376 * value1.field1149, null, () -> {
                            if (!player5.getInventory().getStack(index7).isEmpty()) {
                                if (DELUXE_CLIENT.isShiftPressed()) {
                                    BotManager.getInstance().operation4736(this.field17008, index7, 0, SlotActionType.QUICK_MOVE);
                                } else {
                                    this.field17011 = index7;
                                }
                            }
                        });
                    }
                }
            }
            if (this.field17011 >= 0 && player5 != null && !player5.getInventory().getStack(this.field17011).isEmpty()) {
                RecoveredType86.operation1554(player5.getInventory().getStack(this.field17011), value1.field1150 - field17377 * value1.field1149, value1.field1151 - field17378 * value1.field1149, field17379 * value1.field1149, RecoveredType63.decorated(RecoveredType214.operation4416()));
            }
        }
    }

    @Generated
    public ItemStack getField17009() {
        return this.field17009;
    }

    public boolean isField17003() {
        return this.field17003;
    }

    private RecoveredType314() {
        this.field17002 = new RecoveredType220(field17017).operation4386(0.0);
        this.field17004 = new TextSetting(field17018, field17019).operation5051(field17020);
        this.field17005 = new TextSetting(field17021, field17022).operation5051(field17023);
        this.field17006 = new RecoveredType14();
        this.field17009 = ItemStack.EMPTY;
        this.field17010 = -1;
        this.field17011 = -1;
    }

    private int operation4992(float floatValue1, float floatValue2_2) {
        for (int index3 = 0; index3 <= 40; index3++) {
            if (RecoveredType293.operation4920(floatValue1, floatValue2_2, this.operation5010(index3, this.field17012, this.field17014), this.operation5008(index3, this.field17013, this.field17014), field17025 * this.field17014, field17026 * this.field17014)) {
                return index3;
            }
        }
        return -1;
    }

    private void operation4994(RecoveredType22 value1_2, float floatValue2_3, float floatValue3_2, boolean flag4_2, float floatValue5) {
        RecoveredType214.operation4415(floatValue2_3, floatValue3_2, field17043 * value1_2.field1149, field17044 * value1_2.field1149, field17045 * value1_2.field1149, value1_2.field1149);
        if (flag4_2) {
            value1_2.operation838(floatValue2_3, floatValue3_2, field17046 * value1_2.field1149, field17047 * value1_2.field1149, null, () -> {
            });
        }
        RecoveredType267.operation4839(RecoveredType95.SEMI, TEXT_BOTMANAGER, floatValue2_3 + field17048 * value1_2.field1149, floatValue3_2 + field17049 * value1_2.field1149, field17050 * value1_2.field1149, RecoveredType293.field16518);
        RecoveredType94.operation3371(floatValue2_3 + field17051 * value1_2.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, String.valueOf(BotManager.getInstance().getField16062().size()), field17052 * value1_2.field1149), floatValue3_2 + field17053 * value1_2.field1149, RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, String.valueOf(BotManager.getInstance().getField16062().size()), field17054 * value1_2.field1149) + field17055 * value1_2.field1149, field17056 * value1_2.field1149, field17057 * value1_2.field1149, RecoveredType293.field16533);
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, String.valueOf(BotManager.getInstance().getField16062().size()), floatValue2_3 + field17058 * value1_2.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, String.valueOf(BotManager.getInstance().getField16062().size()), field17059 * value1_2.field1149), floatValue3_2 + field17060 * value1_2.field1149, field17061 * value1_2.field1149, RecoveredType293.field16524);
        RecoveredType267.operation4839(RecoveredType95.SEMI, field17062, floatValue2_3 + field17063 * value1_2.field1149, floatValue3_2 + field17064 * value1_2.field1149, field17065 * value1_2.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field17066));
        RecoveredType94.operation3371(floatValue2_3 + field17067 * value1_2.field1149, floatValue3_2 + field17068 * value1_2.field1149, field17069 * value1_2.field1149, field17070 * value1_2.field1149, 0.0F, RecoveredType293.operation4922(RecoveredType293.field16518, field17071));
        float floatValue6_3 = floatValue3_2 + field17072 * value1_2.field1149;
        float floatValue7_3 = field17073 * value1_2.field1149;
        this.field17007 = new float[] { floatValue2_3, floatValue6_3, field17074 * value1_2.field1149, floatValue7_3 };
        this.field17006.field711 = Math.max(0.0F, BotManager.getInstance().getField16062().size() * field17075 * value1_2.field1149 - 2.0F * value1_2.field1149 - floatValue7_3);
        this.field17006.operation688(floatValue5);
        if (BotManager.getInstance().getField16062().isEmpty()) {
            float floatValue8_2 = floatValue6_3 + field17076 * value1_2.field1149;
            for (String text10 : RecoveredType293.operation4916(RecoveredType95.SEMI, BotManager.getInstance().isEnabled() ? field17077 : field17078, field17079 * value1_2.field1149, field17080 * value1_2.field1149)) {
                RecoveredType267.operation4839(RecoveredType95.SEMI, text10, floatValue2_3 + (field17081 * value1_2.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI, text10, field17082 * value1_2.field1149)) / 2.0F, floatValue8_2, field17083 * value1_2.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field17084));
                floatValue8_2 += field17085 * value1_2.field1149;
            }
        }
        RecoveredType94.operation3414(value1_2.field1148, floatValue2_3 + 2.0F * value1_2.field1149, floatValue6_3, field17086 * value1_2.field1149, floatValue7_3);
        RecoveredType195.operation4257(floatValue2_3 + 2.0F * value1_2.field1149, floatValue6_3, field17087 * value1_2.field1149, floatValue7_3, 2.0F * value1_2.field1149, 2.0F * value1_2.field1149, 2.0F * value1_2.field1149, 2.0F * value1_2.field1149);
        float[] floatValue12 = new float[] { floatValue2_3 + 2.0F * value1_2.field1149, floatValue6_3, field17088 * value1_2.field1149, floatValue7_3 };
        for (int index13 = 0; index13 < BotManager.getInstance().getField16062().size(); index13++) {
            BotManager.NestedType589 value14 = BotManager.getInstance().getField16062().get(index13);
            float floatValue11 = floatValue6_3 + index13 * field17089 * value1_2.field1149 - this.field17006.operation689();
            if (!(floatValue11 + field17090 * value1_2.field1149 < floatValue6_3 - 2.0F) && !(floatValue11 > floatValue6_3 + floatValue7_3 + 2.0F)) {
                RecoveredType94.operation3371(floatValue2_3 + field17091 * value1_2.field1149, floatValue11, field17092 * value1_2.field1149, field17093 * value1_2.field1149, field17094 * value1_2.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field17095 + field17096 * value1_2.operation860("bm:row:" + index13, flag4_2 && RecoveredType293.operation4920(value1_2.field1150, value1_2.field1151, floatValue2_3 + field17097 * value1_2.field1149, floatValue11, field17098 * value1_2.field1149, field17099 * value1_2.field1149) && RecoveredType293.operation4920(value1_2.field1150, value1_2.field1151, floatValue12[0], floatValue12[1], floatValue12[2], floatValue12[3])) + field17100 * value1_2.operation860("bm:selected:" + index13, value14 == this.field17008)));
                RecoveredType94.operation3397(floatValue2_3 + field17101 * value1_2.field1149, floatValue11, field17102 * value1_2.field1149, field17103 * value1_2.field1149, field17104 * value1_2.field1149, field17105 * value1_2.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field17106 + field17107 * value1_2.operation860("bm:row:" + index13, flag4_2 && RecoveredType293.operation4920(value1_2.field1150, value1_2.field1151, floatValue2_3 + field17108 * value1_2.field1149, floatValue11, field17109 * value1_2.field1149, field17110 * value1_2.field1149) && RecoveredType293.operation4920(value1_2.field1150, value1_2.field1151, floatValue12[0], floatValue12[1], floatValue12[2], floatValue12[3])) + field17111 * value1_2.operation860("bm:selected:" + index13, value14 == this.field17008)));
                this.operation5009(value14, floatValue2_3 + field17112 * value1_2.field1149, floatValue11 + field17113 * value1_2.field1149, field17114 * value1_2.field1149, 2.0F * value1_2.field1149);
                RecoveredType267.operation4839(RecoveredType95.SEMI, value14.field16073, floatValue2_3 + field17115 * value1_2.field1149, floatValue11 + field17116 * value1_2.field1149, field17117 * value1_2.field1149, RecoveredType293.operation4911(RecoveredType293.operation4922(RecoveredType293.field16518, field17118), RecoveredType293.field16518, value1_2.operation860("bm:selected:" + index13, value14 == this.field17008)));
                if (value14.field16075) {
                    value1_2.operation822(field17119, floatValue2_3 + field17120 * value1_2.field1149 + RecoveredType267.operation4834(RecoveredType95.SEMI, value14.field16073, field17121 * value1_2.field1149), floatValue11 + field17122 * value1_2.field1149, field17123 * value1_2.field1149, RecoveredType293.field16539);
                }
                if (value14 == BotManager.getInstance().getField16063()) {
                    RecoveredType94.operation3422(floatValue2_3 + field17124 * value1_2.field1149, floatValue11 + field17125 * value1_2.field1149, (field17126 + field17127 * ((float) (System.currentTimeMillis() % field17128) / field17129)) * value1_2.field1149, RecoveredType293.operation4922(this.operation5001(value14), field17130 * (1.0F - (float) (System.currentTimeMillis() % field17131) / field17132)));
                }
                RecoveredType94.operation3422(floatValue2_3 + field17133 * value1_2.field1149, floatValue11 + field17134 * value1_2.field1149, field17135 * value1_2.field1149, this.operation5001(value14));
                RecoveredType267.operation4839(RecoveredType95.SEMI, this.operation5003(value14), floatValue2_3 + field17136 * value1_2.field1149, floatValue11 + field17137 * value1_2.field1149, field17138 * value1_2.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field17139));
                if (flag4_2) {
                    value1_2.operation838(floatValue2_3 + field17140 * value1_2.field1149, floatValue11, field17141 * value1_2.field1149, field17142 * value1_2.field1149, floatValue12, () -> this.field17008 = value14);
                }
            }
        }
        RecoveredType195.operation4250();
        RecoveredType94.operation3311(value1_2.field1148);
        if (this.field17006.field711 > 0.0F) {
            RecoveredType94.operation3371(floatValue2_3 + field17143 * value1_2.field1149, floatValue6_3 + (floatValue7_3 - field17144 * value1_2.field1149) * (this.field17006.operation689() / this.field17006.field711), field17145 * value1_2.field1149, field17146 * value1_2.field1149, field17147 * value1_2.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field17148));
        }
        RecoveredType94.operation3371(floatValue2_3 + field17149 * value1_2.field1149, floatValue3_2 + field17150 * value1_2.field1149, field17151 * value1_2.field1149, field17152 * value1_2.field1149, 0.0F, RecoveredType293.operation4922(RecoveredType293.field16518, field17153));
        RecoveredType214.operation4427(value1_2, this.field17004, floatValue2_3 + field17154 * value1_2.field1149, floatValue3_2 + field17155 * value1_2.field1149, field17156 * value1_2.field1149, field17157 * value1_2.field1149, flag4_2, field17158);
        RecoveredType214.operation4427(value1_2, this.field17005, floatValue2_3 + field17159 * value1_2.field1149, floatValue3_2 + field17160 * value1_2.field1149, field17161 * value1_2.field1149, field17162 * value1_2.field1149, flag4_2, field17163);
        RecoveredType94.operation3339(!this.field17004.getValueRestored5059().isBlank() && !this.field17005.getValueRestored5059().isBlank() ? 1.0F : field17164);
        RecoveredType94.operation3371(floatValue2_3 + field17165 * value1_2.field1149, floatValue3_2 + field17166 * value1_2.field1149, field17167 * value1_2.field1149, field17168 * value1_2.field1149, 2.0F * value1_2.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field17169 + field17170 * value1_2.operation860(field17171, flag4_2 && RecoveredType293.operation4920(value1_2.field1150, value1_2.field1151, floatValue2_3 + field17172 * value1_2.field1149, floatValue3_2 + field17173 * value1_2.field1149, field17174 * value1_2.field1149, field17175 * value1_2.field1149))));
        RecoveredType94.operation3397(floatValue2_3 + field17176 * value1_2.field1149, floatValue3_2 + field17177 * value1_2.field1149, field17178 * value1_2.field1149, field17179 * value1_2.field1149, 2.0F * value1_2.field1149, field17180 * value1_2.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field17181 + field17182 * value1_2.operation860(field17183, flag4_2 && RecoveredType293.operation4920(value1_2.field1150, value1_2.field1151, floatValue2_3 + field17184 * value1_2.field1149, floatValue3_2 + field17185 * value1_2.field1149, field17186 * value1_2.field1149, field17187 * value1_2.field1149))));
        value1_2.operation822(field17188, floatValue2_3 + field17189 * value1_2.field1149 - (RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field17190, field17191 * value1_2.field1149) + field17192 * value1_2.field1149) / 2.0F, floatValue3_2 + field17193 * value1_2.field1149, field17194 * value1_2.field1149, RecoveredType293.operation4911(RecoveredType293.field16520, RecoveredType293.field16518, field17195 + field17196 * value1_2.operation860(field17197, flag4_2 && RecoveredType293.operation4920(value1_2.field1150, value1_2.field1151, floatValue2_3 + field17198 * value1_2.field1149, floatValue3_2 + field17199 * value1_2.field1149, field17200 * value1_2.field1149, field17201 * value1_2.field1149))));
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, field17202, floatValue2_3 + field17203 * value1_2.field1149 - (RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field17204, field17205 * value1_2.field1149) + field17206 * value1_2.field1149) / 2.0F, floatValue3_2 + field17207 * value1_2.field1149, field17208 * value1_2.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field17209 + field17210 * value1_2.operation860(field17211, flag4_2 && RecoveredType293.operation4920(value1_2.field1150, value1_2.field1151, floatValue2_3 + field17212 * value1_2.field1149, floatValue3_2 + field17213 * value1_2.field1149, field17214 * value1_2.field1149, field17215 * value1_2.field1149))));
        RecoveredType94.operation3415();
        if (flag4_2) {
            value1_2.operation838(floatValue2_3 + field17216 * value1_2.field1149, floatValue3_2 + field17217 * value1_2.field1149, field17218 * value1_2.field1149, field17219 * value1_2.field1149, null, () -> {
                if (!this.field17004.getValueRestored5059().isBlank() && !this.field17005.getValueRestored5059().isBlank()) {
                    this.operation4987();
                    BotManager.getInstance().operation4724(this.field17004.getValueRestored5059(), this.field17005.getValueRestored5059());
                    this.field17004.operation5055("");
                }
            });
        }
    }

    public static RecoveredType314 getInstance() {
        if (field17000 == null) {
            field17000 = new RecoveredType314();
        }
        return field17000;
    }

    private void operation4996(RecoveredType22 value1_3, String text2, String text3, float floatValue4, int intValue5, float floatValue6, float floatValue7, float floatValue8) {
        RecoveredType94.operation3371(floatValue6, floatValue7, floatValue8, field17380 * value1_3.field1149, field17381 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field17382));
        RecoveredType94.operation3397(floatValue6, floatValue7, floatValue8, field17383 * value1_3.field1149, field17384 * value1_3.field1149, field17385 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field17386));
        RecoveredType267.operation4839(RecoveredType95.SEMI, text2, floatValue6 + field17387 * value1_3.field1149, floatValue7 + field17388 * value1_3.field1149, field17389 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field17390));
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text3, floatValue6 + field17391 * value1_3.field1149, floatValue7 + field17392 * value1_3.field1149, field17393 * value1_3.field1149, RecoveredType293.field16518);
        RecoveredType94.operation3371(floatValue6 + field17394 * value1_3.field1149, floatValue7 + field17395 * value1_3.field1149, floatValue8 - field17396 * value1_3.field1149, field17397 * value1_3.field1149, field17398 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field17399));
        RecoveredType94.operation3371(floatValue6 + field17400 * value1_3.field1149, floatValue7 + field17401 * value1_3.field1149, (floatValue8 - field17402 * value1_3.field1149) * value1_3.operation849("bm:stat:" + text2, RecoveredType22.operation855(floatValue4, 0.0F, 1.0F)), field17403 * value1_3.field1149, field17404 * value1_3.field1149, intValue5);
    }

    public void operation4997(RecoveredType22 value1_4, float floatValue2_4, float floatValue3_3, float floatValue4_2, float floatValue5_2) {
        this.field17009 = ItemStack.EMPTY;
        this.field17010 = -1;
        if (!(floatValue4_2 < field17027)) {
            this.field17015 = new float[] { (floatValue2_4 - field17028 * value1_4.field1149) / 2.0F, (floatValue3_3 - field17029 * value1_4.field1149) / 2.0F + (1.0F - floatValue4_2) * field17030 * value1_4.field1149, field17031 * value1_4.field1149, field17032 * value1_4.field1149 };
            value1_4.field1161 = value1_4.field1160.size();
            RecoveredType94.operation3371(0.0F, 0.0F, floatValue2_4, floatValue3_3, 0.0F, RecoveredType293.operation4922(RecoveredType24.field1283, floatValue4_2));
            if (this.field17003 && floatValue4_2 > field17033) {
                value1_4.operation838(0.0F, 0.0F, floatValue2_4, floatValue3_3, null, () -> this.operation4987());
            }
            if (this.field17008 == null || !BotManager.getInstance().getField16062().contains(this.field17008)) {
                this.field17008 = BotManager.getInstance().getField16063();
            }
            RecoveredType94.operation3339(floatValue4_2);
            this.operation4994(value1_4, (floatValue2_4 - field17034 * value1_4.field1149) / 2.0F, (floatValue3_3 - field17035 * value1_4.field1149) / 2.0F + (1.0F - floatValue4_2) * field17036 * value1_4.field1149, this.field17003 && floatValue4_2 > field17037, floatValue5_2);
            this.operation4988(value1_4, (floatValue2_4 - field17038 * value1_4.field1149) / 2.0F + field17039 * value1_4.field1149, (floatValue3_3 - field17040 * value1_4.field1149) / 2.0F + (1.0F - floatValue4_2) * field17041 * value1_4.field1149, this.field17003 && floatValue4_2 > field17042);
            RecoveredType94.operation3415();
        }
    }

    public void operation4998() {
        if (!this.field17003) {
            this.field17003 = true;
            if (this.field17005.getValueRestored5059().isEmpty() && DELUXE_CLIENT.getCurrentServerEntry() != null) {
                this.field17005.operation5055(DELUXE_CLIENT.getCurrentServerEntry().address);
            }
        }
    }

    private int operation5001(BotManager.NestedType589 value1_5) {
        return value1_5 != BotManager.getInstance().getField16064() && (value1_5 == BotManager.getInstance().getField16063() || value1_5.field16078 != null) ? (value1_5 == BotManager.getInstance().getField16063() ? field17417 : RecoveredType293.field16525) : -14006;
    }

    private String operation5003(BotManager.NestedType589 value1_6) {
        return value1_6 == BotManager.getInstance().getField16064() ? field17413 : (value1_6 == BotManager.getInstance().getField16063() ? field17414 : (value1_6.field16078 == null ? field17415 : field17416));
    }

    public boolean operation5005(float floatValue1_2, float floatValue2_5) {
        if (this.field17011 < 0) {
            return false;
        } else {
            if (this.field17008 != null && this.operation4992(floatValue1_2, floatValue2_5) >= 0 && this.operation4992(floatValue1_2, floatValue2_5) != this.field17011) {
                BotManager.getInstance().operation4741(this.field17008, this.field17011, this.operation4992(floatValue1_2, floatValue2_5));
            } else if (this.field17008 != null && this.field17015 != null && !RecoveredType293.operation4920(floatValue1_2, floatValue2_5, this.field17015[0], this.field17015[1], this.field17015[2], this.field17015[3])) {
                BotManager.getInstance().operation4736(this.field17008, this.field17011, 1, SlotActionType.THROW);
            }
            this.field17011 = -1;
            return true;
        }
    }

    private float operation5008(int intValue1, float floatValue2_6, float floatValue3_4) {
        return intValue1 == 40 || intValue1 < 9 ? floatValue2_6 + field17429 * floatValue3_4 : (intValue1 >= 36 ? floatValue2_6 + (39 - intValue1) * field17430 * floatValue3_4 : floatValue2_6 + (intValue1 - 9) / 9 * field17431 * floatValue3_4);
    }

    private void operation5009(BotManager.NestedType589 value1_7, float floatValue2_7, float floatValue3_5, float floatValue4_3, float floatValue5_3) {
        RecoveredType94.operation3375(RecoveredType250.operation2469(value1_7.field16073, Uuids.getOfflinePlayerUuid(value1_7.field16073)).body().texturePath().toString(), floatValue2_7, floatValue3_5, floatValue4_3, floatValue4_3, floatValue5_3, 1.0F, field17405, field17406, field17407, field17408, RecoveredType293.field16518);
        RecoveredType94.operation3375(RecoveredType250.operation2469(value1_7.field16073, Uuids.getOfflinePlayerUuid(value1_7.field16073)).body().texturePath().toString(), floatValue2_7, floatValue3_5, floatValue4_3, floatValue4_3, floatValue5_3, 1.0F, field17409, field17410, field17411, field17412, RecoveredType293.field16518);
    }

    private float operation5010(int intValue1_2, float floatValue2_8, float floatValue3_6) {
        return intValue1_2 == 40 ? floatValue2_8 + field17426 * floatValue3_6 : (intValue1_2 >= 36 ? floatValue2_8 - field17427 * floatValue3_6 : floatValue2_8 + (intValue1_2 < 9 ? intValue1_2 : (intValue1_2 - 9) % 9) * field17428 * floatValue3_6);
    }

    private void operation5011(RecoveredType22 value1_8, String text2_2, float floatValue3_7, float floatValue4_4, float floatValue5_4, float floatValue6_2, float floatValue7_2, String text8, boolean flag9, int intValue10, Runnable value11) {
        float floatValue12_2 = value1_8.operation860(text8, flag9 && RecoveredType293.operation4920(value1_8.field1150, value1_8.field1151, floatValue3_7, floatValue4_4, floatValue5_4, floatValue6_2));
        RecoveredType94.operation3371(floatValue3_7, floatValue4_4, floatValue5_4, floatValue6_2, 2.0F * value1_8.field1149, RecoveredType293.operation4922(intValue10, field17418 + field17419 * floatValue12_2));
        RecoveredType94.operation3397(floatValue3_7, floatValue4_4, floatValue5_4, floatValue6_2, 2.0F * value1_8.field1149, field17420 * value1_8.field1149, RecoveredType293.operation4922(intValue10, field17421 + field17422 * floatValue12_2));
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, text2_2, floatValue3_7 + (floatValue5_4 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, text2_2, floatValue7_2 * value1_8.field1149)) / 2.0F, floatValue4_4 + (floatValue6_2 - floatValue7_2 * value1_8.field1149) / 2.0F - field17423 * value1_8.field1149, floatValue7_2 * value1_8.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field17424 + field17425 * floatValue12_2));
        if (flag9) {
            value1_8.operation838(floatValue3_7, floatValue4_4, floatValue5_4, floatValue6_2, null, value11);
        }
    }

    public boolean operation5012() {
        if (!this.field17003) {
            return false;
        } else {
            this.field17003 = false;
            return true;
        }
    }

    public boolean operation5013(boolean flag1) {
        if (this.field17010 >= 0 && this.field17008 != null) {
            BotManager.getInstance().operation4736(this.field17008, this.field17010, flag1 ? 1 : 0, SlotActionType.THROW);
            return true;
        } else {
            return false;
        }
    }

    public boolean operation5016(float floatValue1_3, float floatValue2_9, double doubleValue3, float floatValue5_5) {
        if (this.field17007 != null && RecoveredType293.operation4920(floatValue1_3, floatValue2_9, this.field17007[0], this.field17007[1], this.field17007[2], this.field17007[3])) {
            this.field17006.field709 = RecoveredType22.operation855(this.field17006.field709 - (float) doubleValue3 * field17024 * floatValue5_5, 0.0F, this.field17006.field711);
        }
        return true;
    }

    public float operation5018() {
        this.field17002.operation4384(this.field17003 ? 1.0 : 0.0);
        return (float) this.field17002.operation4387();
    }
}
