package client.utils;

import java.util.ArrayList;
import java.util.HashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import org.lwjgl.glfw.GLFW;

public final class RecoveredType48 {

    private AccountManager field2089 = AccountManager.getField3585();

    private RecoveredType48.NestedType474 field2090 = RecoveredType48.NestedType474.NONE;

    private String field2091 = "";

    private String field2092 = "";

    private boolean field2093;

    private RecoveredType103 field2094 = new RecoveredType103();

    private HashMap<String, RecoveredType220> field2095 = new HashMap<>();

    private float field2096;

    private float field2097;

    private float field2098;

    private long field2099;

    private long field2100;

    private long field2101;

    private String field2102;

    private Runnable field2103;

    private float field2104;

    private float field2105;

    private float field2106;

    private ArrayList<RecoveredType48.NestedType473> field2107;

    private ArrayList<Account> field2108;

    private static final long field2109 = 1000000L;

    private static final float field2110 = 0.05F;

    private static final long field2111 = 1000000L;

    private static final float field2112 = 1000.0F;

    private static final long field2113 = 1000000L;

    private static final float field2114 = 51.5F;

    private static final float field2115 = 14.0F;

    private static final String TEXT_ALTBACK = "altBack";

    private static final float field2116 = 4.0F;

    private static final float field2117 = 105.0F;

    private static final float field2118 = 18.0F;

    private static final float field2119 = 18.0F;

    private static final String field2120 = "assets/deluxe/textures/gui/mainmenu/icons/back.png";

    private static final float field2121 = 4.75F;

    private static final float field2122 = 1.5F;

    private static final float field2123 = 113.75F;

    private static final float field2124 = 9.5F;

    private static final float field2125 = 9.5F;

    private static final float field2126 = 4.0F;

    private static final float field2127 = 105.0F;

    private static final float field2128 = 18.0F;

    private static final float field2129 = 18.0F;

    private static final String field2130 = "cracked by t.me/readysrs  /  Главная  /  Аккаунты";

    private static final float field2131 = 15.5F;

    private static final float field2132 = 110.5F;

    private static final float field2133 = 6.5F;

    private static final String field2134 = "Управление аккаунтами.";

    private static final float field2135 = 124.5F;

    private static final float field2136 = 20.0F;

    private static final String field2137 = "Создавайте и выбирайте игровые профили";

    private static final float field2138 = 159.5F;

    private static final float field2139 = 7.5F;

    private static final float field2140 = 14.0F;

    private static final float field2141 = 184.5F;

    private static final String TEXT_ALTFIELDFOCUS = "altFieldFocus";

    private static final float field2142 = 226.5F;

    private static final float field2143 = 19.5F;

    private static final float field2144 = 6.0F;

    private static final float field2145 = 0.031F;

    private static final float field2146 = 226.5F;

    private static final float field2147 = 19.5F;

    private static final float field2148 = 6.0F;

    private static final float field2149 = 0.5F;

    private static final float field2150 = 0.8F;

    private static final String field2151 = "assets/deluxe/textures/gui/mainmenu/icons/plus.png";

    private static final String field2152 = "assets/deluxe/textures/gui/mainmenu/icons/rename.png";

    private static final String field2153 = "assets/deluxe/textures/gui/mainmenu/icons/search.png";

    private static final float field2154 = 8.5F;

    private static final float field2155 = 9.75F;

    private static final float field2156 = 6.5F;

    private static final float field2157 = 6.5F;

    private static final float field2158 = 0.95F;

    private static final String field2159 = "Введите ник нового аккаунта...";

    private static final String field2160 = "Новый ник аккаунта...";

    private static final String field2161 = "Найти аккаунт...";

    private static final float field2162 = 19.0F;

    private static final float field2163 = 5.5F;

    private static final float field2164 = 7.0F;

    private static final float field2165 = 9.0F;

    private static final float field2166 = 0.3F;

    private static final long field2167 = 1000L;

    private static final long field2168 = 500L;

    private static final String field2169 = "|";

    private static final float field2170 = 19.0F;

    private static final float field2171 = 6.25F;

    private static final float field2172 = 7.0F;

    private static final float field2173 = 19.0F;

    private static final String field2174 = "|";

    private static final float field2175 = 7.0F;

    private static final float field2176 = 1.5F;

    private static final float field2177 = 6.25F;

    private static final float field2178 = 7.0F;

    private static final float field2179 = 0.16F;

    private static final float field2180 = 226.5F;

    private static final float field2181 = 19.5F;

    private static final float field2182 = 210.0F;

    private static final String field2183 = "Ваши аккаунты";

    private static final float field2184 = 6.0F;

    private static final float field2185 = 51.5F;

    private static final float field2186 = 3.5F;

    private static final float field2187 = 175.0F;

    private static final float field2188 = 0.5F;

    private static final float field2189 = 0.25F;

    private static final float field2190 = 14.0F;

    private static final float field2191 = 223.5F;

    private static final float field2192 = 138.5F;

    private static final float field2193 = 22.5F;

    private static final float field2194 = 4.5F;

    private static final float field2195 = 138.5F;

    private static final float field2196 = 227.0F;

    private static final float field2197 = 138.5F;

    private static final String field2198 = "Аккаунтов пока нет";

    private static final String field2199 = "Ничего не найдено";

    private static final float field2200 = 227.0F;

    private static final float field2201 = 7.0F;

    private static final float field2202 = 64.0F;

    private static final float field2203 = 7.0F;

    private static final float field2204 = 16.5F;

    private static final float field2205 = 6.0F;

    private static final float field2206 = 6.0F;

    private static final float field2207 = 22.5F;

    private static final float field2208 = 0.5F;

    private static final float field2209 = 16.619999F;

    private static final float field2210 = 138.5F;

    private static final float field2211 = 138.5F;

    private static final float field2212 = 22.5F;

    private static final float field2213 = 4.5F;

    private static final float field2214 = 226.5F;

    private static final float field2215 = 0.5F;

    private static final float field2216 = 138.5F;

    private static final float field2217 = 0.25F;

    private static final float field2218 = 0.05F;

    private static final float field2219 = 226.5F;

    private static final float field2220 = 138.5F;

    private static final float field2221 = 0.5F;

    private static final float field2222 = 0.25F;

    private static final long field2223 = 200L;

    private static final long field2224 = 45L;

    private static final long field2225 = 380L;

    private static final float field2226 = 260.0F;

    private static final float field2227 = 8.0F;

    private static final float field2228 = 8.0F;

    private static final float field2229 = 0.5F;

    private static final float field2230 = 218.5F;

    private static final float field2231 = 16.5F;

    private static final float field2232 = 218.5F;

    private static final float field2233 = 16.5F;

    private static final float field2234 = 5.0F;

    private static final float field2235 = 0.031F;

    private static final float field2236 = 0.045F;

    private static final float field2237 = 218.5F;

    private static final float field2238 = 16.5F;

    private static final float field2239 = 5.0F;

    private static final float field2240 = 0.5F;

    private static final float field2241 = 0.078F;

    private static final float field2242 = 0.09F;

    private static final float field2243 = 0.5F;

    private static final float field2244 = 20.5F;

    private static final float field2245 = 5.25F;

    private static final float field2246 = 6.0F;

    private static final float field2247 = 218.5F;

    private static final float field2248 = 16.5F;

    private static final float field2249 = 14.0F;

    private static final float field2250 = 372.5F;

    private static final float field2251 = 226.5F;

    private static final float field2252 = 32.0F;

    private static final float field2253 = 6.0F;

    private static final float field2254 = 0.031F;

    private static final float field2255 = 226.5F;

    private static final float field2256 = 32.0F;

    private static final float field2257 = 6.0F;

    private static final float field2258 = 0.5F;

    private static final String field2259 = "Выберите аккаунт из списка";

    private static final float field2260 = 226.5F;

    private static final float field2261 = 7.0F;

    private static final float field2262 = 12.5F;

    private static final float field2263 = 7.0F;

    private static final long field2264 = 340L;

    private static final float field2265 = 226.5F;

    private static final float field2266 = 32.0F;

    private static final float field2267 = 6.0F;

    private static final float field2268 = 226.5F;

    private static final float field2269 = 32.0F;

    private static final float field2270 = 6.0F;

    private static final float field2271 = 0.5F;

    private static final float field2272 = 4.0F;

    private static final String field2273 = "assets/deluxe/textures/gui/mainmenu/icons/user.png";

    private static final float field2274 = 39.75F;

    private static final float field2275 = 10.0F;

    private static final float field2276 = 5.5F;

    private static final float field2277 = 5.5F;

    private static final float field2278 = 0.7F;

    private static final String field2279 = "Выбранный аккаунт";

    private static final float field2280 = 44.0F;

    private static final float field2281 = 7.0F;

    private static final float field2282 = 6.0F;

    private static final float field2283 = 0.7F;

    private static final float field2284 = 38.0F;

    private static final float field2285 = 16.0F;

    private static final float field2286 = 7.0F;

    private static final String TEXT_ALTRENAME = "altRename";

    private static final float field2287 = 185.0F;

    private static final float field2288 = 10.5F;

    private static final float field2289 = 11.0F;

    private static final float field2290 = 11.0F;

    private static final String field2291 = "assets/deluxe/textures/gui/mainmenu/icons/rename.png";

    private static final float field2292 = 190.5F;

    private static final float field2293 = 16.0F;

    private static final float field2294 = 7.0F;

    private static final float field2295 = 7.0F;

    private static final float field2296 = 0.72F;

    private static final float field2297 = 0.28F;

    private static final float field2298 = 185.0F;

    private static final float field2299 = 10.5F;

    private static final float field2300 = 11.0F;

    private static final float field2301 = 11.0F;

    private static final String TEXT_ALTDELETE = "altDelete";

    private static final float field2302 = 203.0F;

    private static final float field2303 = 10.5F;

    private static final float field2304 = 11.0F;

    private static final float field2305 = 11.0F;

    private static final String field2306 = "assets/deluxe/textures/gui/mainmenu/icons/delete.png";

    private static final float field2307 = 208.75F;

    private static final float field2308 = 16.0F;

    private static final float field2309 = 7.5F;

    private static final float field2310 = 7.0F;

    private static final float field2311 = 0.72F;

    private static final float field2312 = 203.0F;

    private static final float field2313 = 10.5F;

    private static final float field2314 = 11.0F;

    private static final float field2315 = 11.0F;

    private static final float field2316 = 14.0F;

    private static final float field2317 = 411.5F;

    private static final String TEXT_ALTGENERATE = "altGenerate";

    private static final float field2318 = 109.5F;

    private static final float field2319 = 19.5F;

    private static final float field2320 = 109.5F;

    private static final float field2321 = 19.5F;

    private static final float field2322 = 6.0F;

    private static final float field2323 = 0.031F;

    private static final float field2324 = 0.05F;

    private static final float field2325 = 109.5F;

    private static final float field2326 = 19.5F;

    private static final float field2327 = 6.0F;

    private static final float field2328 = 0.5F;

    private static final float field2329 = 0.078F;

    private static final float field2330 = 0.09F;

    private static final String field2331 = "assets/deluxe/textures/gui/mainmenu/icons/dice.png";

    private static final float field2332 = 13.75F;

    private static final float field2333 = 9.75F;

    private static final float field2334 = 7.5F;

    private static final float field2335 = 7.5F;

    private static final String field2336 = "Сгенерировать аккаунт";

    private static final float field2337 = 21.5F;

    private static final float field2338 = 6.25F;

    private static final float field2339 = 7.0F;

    private static final float field2340 = 109.5F;

    private static final float field2341 = 19.5F;

    private static final float field2342 = 117.0F;

    private static final String TEXT_ALTCREATE = "altCreate";

    private static final float field2343 = 109.5F;

    private static final float field2344 = 19.5F;

    private static final String TEXT_ALTCREATEACTIVE = "altCreateActive";

    private static final float field2345 = 109.5F;

    private static final float field2346 = 19.5F;

    private static final float field2347 = 6.0F;

    private static final float field2348 = 0.031F;

    private static final float field2349 = 0.05F;

    private static final float field2350 = 0.85F;

    private static final float field2351 = 109.5F;

    private static final float field2352 = 19.5F;

    private static final float field2353 = 6.0F;

    private static final float field2354 = 0.5F;

    private static final float field2355 = 0.078F;

    private static final float field2356 = 0.09F;

    private static final String field2357 = "assets/deluxe/textures/gui/mainmenu/icons/plus.png";

    private static final float field2358 = 25.75F;

    private static final float field2359 = 9.75F;

    private static final float field2360 = 6.5F;

    private static final float field2361 = 6.5F;

    private static final String field2362 = "Подтвердить";

    private static final String field2363 = "Создать аккаунт";

    private static final float field2364 = 32.5F;

    private static final float field2365 = 6.25F;

    private static final float field2366 = 7.0F;

    private static final float field2367 = 109.5F;

    private static final float field2368 = 19.5F;

    private static final float field2369 = 0.05F;

    private static final float field2370 = 51.5F;

    private static final float field2371 = 14.0F;

    private static final float field2372 = 16.5F;

    private static final float field2373 = 1.5F;

    private static final float field2374 = 15.0F;

    private static final float field2375 = 3.5F;

    private static final float field2376 = 19.5F;

    private static final float field2377 = 11.5F;

    private static final float field2378 = 16.5F;

    private static final float field2379 = 19.0F;

    private static final float field2380 = 22.5F;

    private static final float field2381 = 0.05F;

    private static final long field2382 = 340L;

    private static final float field2383 = 14.0F;

    private static final float field2384 = 372.5F;

    private static final float field2385 = 34.0F;

    private static final float field2386 = 0.75F;

    private static final float field2387 = 0.25F;

    private static final float field2388 = 4.5F;

    private static final float field2389 = 33.5F;

    private static final float field2390 = 31.5F;

    private static final float field2391 = 19.0F;

    private static final float field2392 = 0.8F;

    private static final long field2393 = 40L;

    private static final long field2394 = 55L;

    private static final long field2395 = 420L;

    private static final float field2396 = 30.0F;

    private static final float field2397 = 10.0F;

    private static final float field2398 = 22.5F;

    private static final int field2399 = 65535;

    private static final String field2400 = "[\\r\\n\\t]";

    private static final float field2401 = 22.0F;

    private static final float field2402 = 0.1F;

    private static final float field2403 = 1.0E-4F;

    private static final long field2404 = 140L;

    public void operation1138(DrawContext drawContext1, float floatValue2, float floatValue3, float floatValue4) {
        float floatValue5_4 = this.operation1143(2);
        if (!(floatValue5_4 < field2369)) {
            float floatValue6_4 = RecoveredType70.operation3202() / RecoveredType70.operation3203();
            float floatValue7 = floatValue2 + field2370 * floatValue3;
            float floatValue8 = floatValue7 - (1.0F - floatValue5_4) * field2371 * floatValue3;
            float floatValue9 = this.field2104 - this.operation1158(this.field2097) * floatValue3;
            for (Account value11 : this.field2108) {
                if (floatValue9 + field2372 * floatValue3 >= this.field2104 - 2.0F * floatValue3 && floatValue9 <= this.field2105 + 2.0F * floatValue3) {
                    float floatValue12 = Math.max(floatValue9 + field2373 * floatValue3, this.field2104);
                    float floatValue13 = Math.min(floatValue9 + field2374 * floatValue3, this.field2105);
                    if (floatValue13 - floatValue12 > 2.0F * floatValue3) {
                        drawContext1.enableScissor(RecoveredType70.operation3206(floatValue8 + field2375 * floatValue3), RecoveredType70.operation3206(floatValue12), RecoveredType70.operation3206(floatValue8 + field2376 * floatValue3), RecoveredType70.operation3206(floatValue13));
                        try {
                            RecoveredType250.operation2475(drawContext1, value11, floatValue6_4, floatValue8 + field2377 * floatValue3, floatValue9 + field2378 * floatValue3, field2379 * floatValue3 * floatValue5_4);
                        } catch (RuntimeException exception18) {
                        }
                        drawContext1.disableScissor();
                    }
                }
                floatValue9 += field2380 * floatValue3;
            }
            Account value19 = this.field2089.getField3587();
            if (value19 != null) {
                float floatValue20 = this.operation1143(3);
                if (!(floatValue20 < field2381)) {
                    float floatValue21 = this.field2101 == 0L ? 1.0F : RecoveredType293.operation4914(RecoveredType293.operation4919(this.field2101, 0L, field2382));
                    float floatValue22 = floatValue7 - (1.0F - floatValue20) * field2383 * floatValue3;
                    float floatValue14 = floatValue4 + field2384 * floatValue3;
                    float floatValue15 = field2385 * floatValue3 * floatValue20 * (field2386 + field2387 * floatValue21);
                    drawContext1.enableScissor(RecoveredType70.operation3206(floatValue22 + field2388 * floatValue3), RecoveredType70.operation3206(floatValue14 + 1.0F * floatValue3), RecoveredType70.operation3206(floatValue22 + field2389 * floatValue3), RecoveredType70.operation3206(floatValue14 + field2390 * floatValue3));
                    try {
                        RecoveredType250.operation2475(drawContext1, value19, floatValue6_4, floatValue22 + field2391 * floatValue3, floatValue14 + 2.0F * floatValue3 + floatValue15 * field2392, floatValue15);
                    } catch (RuntimeException exception17) {
                    }
                    drawContext1.disableScissor();
                }
            }
        }
    }

    private void operation1139() {
        if (this.field2090 == RecoveredType48.NestedType474.CREATE && !this.field2092.isBlank()) {
            this.field2089.operation1444(this.field2089.operation1460(this.field2092));
        }
        if (this.field2090 == RecoveredType48.NestedType474.RENAME && !this.field2092.isBlank()) {
            this.field2089.operation1462(this.field2089.getField3587(), this.field2092);
        }
        this.field2092 = "";
        this.field2093 = false;
        this.field2090 = RecoveredType48.NestedType474.NONE;
    }

    public boolean operation1140(int intValue1) {
        if (intValue1 >= 32 && intValue1 <= field2399 && this.field2090 != RecoveredType48.NestedType474.NONE) {
            char character2 = (char) intValue1;
            if (this.field2090 == RecoveredType48.NestedType474.SEARCH) {
                if (this.field2093) {
                    this.field2091 = "";
                    this.field2093 = false;
                }
                if (this.field2091.length() < 24) {
                    this.field2091 = this.field2091 + character2;
                }
            } else {
                if (this.field2093) {
                    this.field2092 = "";
                    this.field2093 = false;
                }
                if (this.field2092.length() < 16) {
                    this.field2092 = this.field2092 + character2;
                }
            }
            return true;
        } else {
            return false;
        }
    }

    private float operation1143(int intValue1_2) {
        return RecoveredType293.operation4914(RecoveredType293.operation4919(this.field2100, field2393 + intValue1_2 * field2394, field2395));
    }

    public void operation1144() {
        this.field2090 = RecoveredType48.NestedType474.NONE;
        this.field2093 = false;
    }

    public RecoveredType48() {
        this.field2099 = System.nanoTime() / field2109;
        this.field2103 = () -> {
        };
        this.field2106 = 1.0F;
        this.field2107 = new ArrayList<>();
        this.field2108 = new ArrayList<>();
    }

    public void operation1145(DrawContext drawContext1_2, float floatValue2_2, float floatValue3_2, float floatValue4_2, float floatValue5, float floatValue6) {
        this.field2106 = floatValue3_2;
        float floatValue7_2 = Math.min(field2110, (float) (System.nanoTime() / field2111 - this.field2099) / field2112);
        this.field2099 = System.nanoTime() / field2113;
        this.field2107.clear();
        Account value8 = this.field2089.getField3587();
        String text9 = value8 == null ? null : value8.getField12935();
        if (text9 != null && !text9.equals(this.field2102)) {
            this.field2102 = text9;
            this.field2101 = System.currentTimeMillis();
        }
        float floatValue10 = floatValue2_2 + field2114 * floatValue3_2;
        this.operation1163(floatValue10, floatValue4_2, floatValue5, floatValue6);
        this.operation1153(floatValue10, floatValue4_2);
        this.operation1160(drawContext1_2, floatValue10, floatValue4_2, floatValue5, floatValue6, floatValue7_2);
        this.operation1148(floatValue10, floatValue4_2, floatValue5, floatValue6, value8);
        this.operation1154(floatValue10, floatValue4_2, floatValue5, floatValue6);
    }

    public boolean operation1146(float floatValue1, float floatValue2_3, float floatValue3_3) {
        if (floatValue2_3 >= this.field2104 - field2396 * this.field2106 && floatValue2_3 <= this.field2105 + field2397 * this.field2106) {
            this.field2096 = operation1151(this.field2096 - floatValue3_3 * field2398, 0.0F, this.field2098);
            return true;
        } else {
            return false;
        }
    }

    private void operation1147(Account value1, float floatValue2_4, float floatValue3_4, int intValue4, float floatValue5_2, float floatValue6_2) {
        float floatValue7_3 = RecoveredType293.operation4914(RecoveredType293.operation4919(this.field2100, field2223 + Math.min(intValue4, 8) * field2224, field2225));
        float floatValue8_2 = RecoveredType293.operation4914(Math.min(1.0F, (float) (System.currentTimeMillis() - value1.getField12940()) / field2226));
        RecoveredType94.operation3339(floatValue7_3 * floatValue8_2);
        float floatValue9_2 = floatValue2_4 + (1.0F - floatValue7_3) * field2227 * this.field2106 + (1.0F - floatValue8_2) * field2228 * this.field2106;
        float floatValue10_2 = this.operation1150("altRowActive" + value1.getField12935(), this.field2089.operation1464(value1));
        float floatValue11 = this.operation1150("altRow" + value1.getField12935(), floatValue10_2 < field2229 && RecoveredType293.operation4920(floatValue5_2, floatValue6_2, floatValue9_2, floatValue3_4, field2230 * this.field2106, field2231 * this.field2106) && floatValue6_2 >= this.field2104 && floatValue6_2 <= this.field2105);
        RecoveredType94.operation3371(floatValue9_2, floatValue3_4, field2232 * this.field2106, field2233 * this.field2106, field2234 * this.field2106, RecoveredType293.operation4911(RecoveredType293.operation4922(RecoveredType293.field16518, field2235 + field2236 * floatValue11), RecoveredType293.field16524, floatValue10_2));
        RecoveredType94.operation3397(floatValue9_2, floatValue3_4, field2237 * this.field2106, field2238 * this.field2106, field2239 * this.field2106, field2240, RecoveredType293.operation4911(RecoveredType293.operation4922(RecoveredType293.field16518, field2241 + field2242 * floatValue11), RecoveredType293.field16551, floatValue10_2));
        RecoveredType267.operation4839(floatValue10_2 > field2243 ? RecoveredType95.SEMI_BOLD : RecoveredType95.SEMI, value1.getField12935(), floatValue9_2 + field2244 * this.field2106, floatValue3_4 + field2245 * this.field2106, field2246 * this.field2106, RecoveredType293.operation4911(RecoveredType293.operation4911(RecoveredType293.field16545, RecoveredType293.field16518, floatValue11), RecoveredType293.field16518, floatValue10_2));
        this.field2107.add(new RecoveredType48.NestedType473(floatValue9_2, floatValue3_4, field2247 * this.field2106, field2248 * this.field2106, true, () -> this.field2089.operation1444(value1)));
        RecoveredType94.operation3415();
    }

    private void operation1148(float floatValue1_2, float floatValue2_5, float floatValue3_5, float floatValue4_3, Account value5) {
        float floatValue6_5 = this.operation1143(3);
        RecoveredType94.operation3339(floatValue6_5);
        float floatValue7_4 = floatValue1_2 - (1.0F - floatValue6_5) * field2249 * this.field2106;
        float floatValue8_3 = floatValue2_5 + field2250 * this.field2106;
        if (value5 == null) {
            RecoveredType94.operation3371(floatValue7_4, floatValue8_3, field2251 * this.field2106, field2252 * this.field2106, field2253 * this.field2106, RecoveredType293.operation4922(RecoveredType293.field16518, field2254));
            RecoveredType94.operation3397(floatValue7_4, floatValue8_3, field2255 * this.field2106, field2256 * this.field2106, field2257 * this.field2106, field2258, RecoveredType293.field16550);
            String text13 = field2259;
            RecoveredType267.operation4839(RecoveredType95.SEMI, text13, floatValue7_4 + (field2260 * this.field2106 - RecoveredType267.operation4834(RecoveredType95.SEMI, text13, field2261 * this.field2106)) / 2.0F, floatValue8_3 + field2262 * this.field2106, field2263 * this.field2106, RecoveredType293.field16547);
            RecoveredType94.operation3415();
        } else {
            float floatValue9_3 = this.field2101 == 0L ? 1.0F : RecoveredType293.operation4914(RecoveredType293.operation4919(this.field2101, 0L, field2264));
            RecoveredType94.operation3371(floatValue7_4, floatValue8_3, field2265 * this.field2106, field2266 * this.field2106, field2267 * this.field2106, RecoveredType293.field16524);
            RecoveredType94.operation3397(floatValue7_4, floatValue8_3, field2268 * this.field2106, field2269 * this.field2106, field2270 * this.field2106, field2271, RecoveredType293.field16551);
            RecoveredType94.operation3339(floatValue9_3);
            float floatValue10_3 = (1.0F - floatValue9_3) * field2272 * this.field2106;
            RecoveredType293.operation4924(field2273, floatValue7_4 + field2274 * this.field2106, floatValue8_3 + field2275 * this.field2106 + floatValue10_3, field2276 * this.field2106, field2277 * this.field2106, RecoveredType293.operation4922(RecoveredType293.field16527, field2278));
            RecoveredType267.operation4839(RecoveredType95.SEMI, field2279, floatValue7_4 + field2280 * this.field2106, floatValue8_3 + field2281 * this.field2106 + floatValue10_3, field2282 * this.field2106, RecoveredType293.operation4922(RecoveredType293.field16527, field2283));
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, value5.getField12935(), floatValue7_4 + field2284 * this.field2106, floatValue8_3 + field2285 * this.field2106 + floatValue10_3, field2286 * this.field2106, RecoveredType293.field16527);
            RecoveredType94.operation3415();
            float floatValue11_2 = this.operation1150(TEXT_ALTRENAME, RecoveredType293.operation4920(floatValue3_5, floatValue4_3, floatValue7_4 + field2287 * this.field2106, floatValue8_3 + field2288 * this.field2106, field2289 * this.field2106, field2290 * this.field2106));
            RecoveredType293.operation4924(field2291, floatValue7_4 + field2292 * this.field2106, floatValue8_3 + field2293 * this.field2106, field2294 * this.field2106, field2295 * this.field2106, RecoveredType293.operation4922(RecoveredType293.field16527, field2296 + field2297 * floatValue11_2));
            this.field2107.add(new RecoveredType48.NestedType473(floatValue7_4 + field2298 * this.field2106, floatValue8_3 + field2299 * this.field2106, field2300 * this.field2106, field2301 * this.field2106, false, () -> {
                this.field2090 = RecoveredType48.NestedType474.RENAME;
                this.field2092 = value5.getField12935();
                this.field2093 = true;
            }));
            float floatValue12_2 = this.operation1150(TEXT_ALTDELETE, RecoveredType293.operation4920(floatValue3_5, floatValue4_3, floatValue7_4 + field2302 * this.field2106, floatValue8_3 + field2303 * this.field2106, field2304 * this.field2106, field2305 * this.field2106));
            RecoveredType293.operation4924(field2306, floatValue7_4 + field2307 * this.field2106, floatValue8_3 + field2308 * this.field2106, field2309 * this.field2106, field2310 * this.field2106, RecoveredType293.operation4911(RecoveredType293.operation4922(RecoveredType293.field16527, field2311), RecoveredType293.field16552, floatValue12_2));
            this.field2107.add(new RecoveredType48.NestedType473(floatValue7_4 + field2312 * this.field2106, floatValue8_3 + field2313 * this.field2106, field2314 * this.field2106, field2315 * this.field2106, false, () -> this.field2089.operation1453(value5)));
            RecoveredType94.operation3415();
        }
    }

    private float operation1150(String text1, boolean flag2) {
        RecoveredType220 value3 = this.field2095.computeIfAbsent(text1, value0 -> new RecoveredType220(field2404));
        value3.operation4384(flag2 ? 1.0 : 0.0);
        return (float) value3.operation4387();
    }

    private static float operation1151(float floatValue0, float floatValue1_3, float floatValue2_6) {
        return Math.max(floatValue1_3, Math.min(floatValue2_6, floatValue0));
    }

    private void operation1153(float floatValue1_4, float floatValue2_7) {
        float floatValue3_9 = this.operation1143(1);
        RecoveredType94.operation3339(floatValue3_9);
        float floatValue4_7 = floatValue1_4 - (1.0F - floatValue3_9) * field2140 * this.field2106;
        float floatValue5_5 = floatValue2_7 + field2141 * this.field2106;
        boolean flag6 = this.field2090 != RecoveredType48.NestedType474.NONE;
        float floatValue7_5 = this.operation1150(TEXT_ALTFIELDFOCUS, flag6);
        RecoveredType94.operation3371(floatValue4_7, floatValue5_5, field2142 * this.field2106, field2143 * this.field2106, field2144 * this.field2106, RecoveredType293.operation4922(RecoveredType293.field16518, field2145));
        RecoveredType94.operation3397(floatValue4_7, floatValue5_5, field2146 * this.field2106, field2147 * this.field2106, field2148 * this.field2106, field2149, RecoveredType293.operation4911(RecoveredType293.field16550, RecoveredType293.operation4922(RecoveredType293.field16551, field2150), floatValue7_5));
        RecoveredType293.operation4924(this.field2090 == RecoveredType48.NestedType474.CREATE ? field2151 : (this.field2090 == RecoveredType48.NestedType474.RENAME ? field2152 : field2153), floatValue4_7 + field2154 * this.field2106, floatValue5_5 + field2155 * this.field2106, field2156 * this.field2106, field2157 * this.field2106, RecoveredType293.operation4911(RecoveredType293.field16547, RecoveredType293.operation4922(RecoveredType293.field16551, field2158), floatValue7_5));
        String text8 = this.field2090 != RecoveredType48.NestedType474.SEARCH && this.field2090 != RecoveredType48.NestedType474.NONE ? this.field2092 : this.field2091;
        String text9_2 = this.field2090 == RecoveredType48.NestedType474.CREATE ? field2159 : (this.field2090 == RecoveredType48.NestedType474.RENAME ? field2160 : field2161);
        if (flag6 && this.field2093 && !text8.isEmpty()) {
            RecoveredType94.operation3371(floatValue4_7 + field2162 * this.field2106, floatValue5_5 + field2163 * this.field2106, RecoveredType267.operation4834(RecoveredType95.SEMI, text8, field2164 * this.field2106) + 1.0F * this.field2106, field2165 * this.field2106, 2.0F * this.field2106, RecoveredType293.operation4922(RecoveredType293.field16524, field2166));
        }
        RecoveredType267.operation4839(RecoveredType95.SEMI, (text8.isEmpty() && !flag6 ? text9_2 : text8) + (flag6 && System.currentTimeMillis() % field2167 < field2168 ? field2169 : ""), floatValue4_7 + field2170 * this.field2106, floatValue5_5 + field2171 * this.field2106, field2172 * this.field2106, text8.isEmpty() ? RecoveredType293.field16547 : RecoveredType293.field16518);
        if (text8.isEmpty() && flag6) {
            RecoveredType267.operation4839(RecoveredType95.SEMI, text9_2, floatValue4_7 + field2173 * this.field2106 + RecoveredType267.operation4834(RecoveredType95.SEMI, field2174, field2175 * this.field2106) + field2176 * this.field2106, floatValue5_5 + field2177 * this.field2106, field2178 * this.field2106, RecoveredType293.operation4922(RecoveredType293.field16518, field2179));
        }
        this.field2107.add(new RecoveredType48.NestedType473(floatValue4_7, floatValue5_5, field2180 * this.field2106, field2181 * this.field2106, false, () -> {
            if (this.field2090 == RecoveredType48.NestedType474.NONE) {
                this.field2090 = RecoveredType48.NestedType474.SEARCH;
            }
        }));
        float floatValue10_4 = floatValue2_7 + field2182 * this.field2106;
        RecoveredType267.operation4839(RecoveredType95.SEMI, field2183, floatValue4_7, floatValue10_4, field2184 * this.field2106, RecoveredType293.field16546);
        RecoveredType94.operation3371(floatValue4_7 + field2185 * this.field2106, floatValue10_4 + field2186 * this.field2106, field2187 * this.field2106, field2188 * this.field2106, field2189 * this.field2106, RecoveredType293.field16548);
        RecoveredType94.operation3415();
    }

    private void operation1154(float floatValue1_5, float floatValue2_8, float floatValue3_6, float floatValue4_4) {
        float floatValue5_6 = this.operation1143(4);
        RecoveredType94.operation3339(floatValue5_6);
        float floatValue6_6 = floatValue1_5 - (1.0F - floatValue5_6) * field2316 * this.field2106;
        float floatValue7_6 = floatValue2_8 + field2317 * this.field2106;
        float floatValue8_4 = this.operation1150(TEXT_ALTGENERATE, RecoveredType293.operation4920(floatValue3_6, floatValue4_4, floatValue6_6, floatValue7_6, field2318 * this.field2106, field2319 * this.field2106));
        RecoveredType94.operation3371(floatValue6_6, floatValue7_6, field2320 * this.field2106, field2321 * this.field2106, field2322 * this.field2106, RecoveredType293.operation4922(RecoveredType293.field16518, field2323 + field2324 * floatValue8_4));
        RecoveredType94.operation3397(floatValue6_6, floatValue7_6, field2325 * this.field2106, field2326 * this.field2106, field2327 * this.field2106, field2328, RecoveredType293.operation4922(RecoveredType293.field16518, field2329 + field2330 * floatValue8_4));
        RecoveredType293.operation4924(field2331, floatValue6_6 + field2332 * this.field2106, floatValue7_6 + field2333 * this.field2106, field2334 * this.field2106, field2335 * this.field2106, RecoveredType293.operation4911(RecoveredType293.field16545, RecoveredType293.field16518, floatValue8_4));
        RecoveredType267.operation4839(RecoveredType95.SEMI, field2336, floatValue6_6 + field2337 * this.field2106, floatValue7_6 + field2338 * this.field2106, field2339 * this.field2106, RecoveredType293.operation4911(RecoveredType293.field16545, RecoveredType293.field16518, floatValue8_4));
        this.field2107.add(new RecoveredType48.NestedType473(floatValue6_6, floatValue7_6, field2340 * this.field2106, field2341 * this.field2106, false, () -> this.field2089.operation1444(this.field2089.operation1460(this.field2094.operation3624()))));
        float floatValue9_4 = floatValue6_6 + field2342 * this.field2106;
        float floatValue10_5 = this.operation1150(TEXT_ALTCREATE, RecoveredType293.operation4920(floatValue3_6, floatValue4_4, floatValue9_4, floatValue7_6, field2343 * this.field2106, field2344 * this.field2106));
        float floatValue11_3 = this.operation1150(TEXT_ALTCREATEACTIVE, this.field2090 == RecoveredType48.NestedType474.CREATE);
        RecoveredType94.operation3371(floatValue9_4, floatValue7_6, field2345 * this.field2106, field2346 * this.field2106, field2347 * this.field2106, RecoveredType293.operation4911(RecoveredType293.operation4922(RecoveredType293.field16518, field2348 + field2349 * floatValue10_5), RecoveredType293.operation4922(RecoveredType293.field16524, field2350), floatValue11_3));
        RecoveredType94.operation3397(floatValue9_4, floatValue7_6, field2351 * this.field2106, field2352 * this.field2106, field2353 * this.field2106, field2354, RecoveredType293.operation4911(RecoveredType293.operation4922(RecoveredType293.field16518, field2355 + field2356 * floatValue10_5), RecoveredType293.field16551, floatValue11_3));
        RecoveredType293.operation4924(field2357, floatValue9_4 + field2358 * this.field2106, floatValue7_6 + field2359 * this.field2106, field2360 * this.field2106, field2361 * this.field2106, RecoveredType293.operation4911(RecoveredType293.field16545, RecoveredType293.field16518, Math.max(floatValue10_5, floatValue11_3)));
        RecoveredType267.operation4839(RecoveredType95.SEMI, this.field2090 == RecoveredType48.NestedType474.CREATE ? field2362 : field2363, floatValue9_4 + field2364 * this.field2106, floatValue7_6 + field2365 * this.field2106, field2366 * this.field2106, RecoveredType293.operation4911(RecoveredType293.field16545, RecoveredType293.field16518, Math.max(floatValue10_5, floatValue11_3)));
        this.field2107.add(new RecoveredType48.NestedType473(floatValue9_4, floatValue7_6, field2367 * this.field2106, field2368 * this.field2106, false, () -> {
            if (this.field2090 != RecoveredType48.NestedType474.CREATE) {
                this.field2090 = RecoveredType48.NestedType474.CREATE;
                this.field2092 = "";
                this.field2093 = false;
            } else {
                this.operation1139();
            }
        }));
        RecoveredType94.operation3415();
    }

    private static float operation1155(float floatValue0_2, float floatValue1_6, float floatValue2_9) {
        floatValue0_2 += (floatValue1_6 - floatValue0_2) * (1.0F - (float) Math.exp(-floatValue2_9 * field2401));
        return Math.abs(floatValue1_6 - floatValue0_2) < field2402 ? floatValue1_6 : floatValue0_2;
    }

    private float operation1158(float floatValue1_7) {
        float floatValue2_13 = this.field2106 * RecoveredType70.operation3203() / RecoveredType70.operation3202();
        return floatValue2_13 > field2403 ? Math.round(floatValue1_7 * floatValue2_13) / floatValue2_13 : floatValue1_7;
    }

    public boolean operation1159(float floatValue1_8, float floatValue2_10) {
        boolean flag3 = this.field2090 != RecoveredType48.NestedType474.NONE;
        this.field2090 = this.field2090 == RecoveredType48.NestedType474.SEARCH ? RecoveredType48.NestedType474.NONE : this.field2090;
        for (int index4 = this.field2107.size() - 1; index4 >= 0; index4--) {
            RecoveredType48.NestedType473 value5_2 = this.field2107.get(index4);
            if ((!value5_2.clipped() || !(floatValue2_10 < this.field2104) && !(floatValue2_10 > this.field2105)) && RecoveredType293.operation4920(floatValue1_8, floatValue2_10, value5_2.field2405(), value5_2.field2406(), value5_2.field2407(), value5_2.field2408())) {
                value5_2.action().run();
                return true;
            }
        }
        if (flag3) {
            this.field2090 = RecoveredType48.NestedType474.NONE;
            this.field2093 = false;
            return true;
        } else {
            return false;
        }
    }

    private void operation1160(DrawContext drawContext1_3, float floatValue2_11, float floatValue3_7, float floatValue4_5, float floatValue5_3, float floatValue6_3) {
        float floatValue7_7 = this.operation1143(2);
        RecoveredType94.operation3339(floatValue7_7);
        float floatValue8_5 = floatValue2_11 - (1.0F - floatValue7_7) * field2190 * this.field2106;
        this.field2104 = floatValue3_7 + field2191 * this.field2106;
        this.field2105 = this.field2104 + field2192 * this.field2106;
        ArrayList list9 = this.field2089.operation1456(this.field2091);
        this.field2108 = list9;
        this.field2098 = Math.max(0.0F, list9.size() * field2193 - field2194 - field2195);
        this.field2096 = operation1151(this.field2096, 0.0F, this.field2098);
        this.field2097 = operation1155(this.field2097, this.field2096, floatValue6_3);
        RecoveredType94.operation3414(drawContext1_3, floatValue8_5, this.field2104, field2196 * this.field2106, field2197 * this.field2106);
        if (list9.isEmpty()) {
            String text10 = this.field2091.isEmpty() ? field2198 : field2199;
            RecoveredType267.operation4839(RecoveredType95.SEMI, text10, floatValue8_5 + (field2200 * this.field2106 - RecoveredType267.operation4834(RecoveredType95.SEMI, text10, field2201 * this.field2106)) / 2.0F, this.field2104 + field2202 * this.field2106, field2203 * this.field2106, RecoveredType293.field16547);
        }
        float floatValue14_2 = this.field2104 - this.operation1158(this.field2097) * this.field2106;
        int intValue11 = 0;
        for (Account value13 : (Iterable<Account>) (Iterable<?>) (list9)) {
            if (floatValue14_2 + field2204 * this.field2106 >= this.field2104 - field2205 * this.field2106 && floatValue14_2 <= this.field2105 + field2206 * this.field2106) {
                this.operation1147(value13, floatValue8_5, floatValue14_2, intValue11, floatValue4_5, floatValue5_3);
            }
            floatValue14_2 += field2207 * this.field2106;
            intValue11++;
        }
        RecoveredType94.operation3311(drawContext1_3);
        if (this.field2098 > field2208) {
            float floatValue15_2 = Math.max(field2209, field2210 * (field2211 / (list9.size() * field2212 - field2213))) * this.field2106;
            RecoveredType94.operation3371(floatValue8_5 + field2214 * this.field2106, this.field2104, field2215 * this.field2106, field2216 * this.field2106, field2217 * this.field2106, RecoveredType293.operation4922(RecoveredType293.field16518, field2218));
            RecoveredType94.operation3371(floatValue8_5 + field2219 * this.field2106, this.field2104 + this.field2097 / this.field2098 * (field2220 * this.field2106 - floatValue15_2), field2221 * this.field2106, floatValue15_2, field2222 * this.field2106, RecoveredType293.field16548);
        }
        RecoveredType94.operation3415();
    }

    public void operation1161(Runnable value1_2) {
        this.field2100 = System.currentTimeMillis();
        this.field2103 = value1_2;
        this.field2090 = RecoveredType48.NestedType474.NONE;
        this.field2093 = false;
        this.field2092 = "";
        this.field2101 = 0L;
        this.field2102 = this.field2089.getField3587() == null ? null : this.field2089.getField3587().getField12935();
    }

    public boolean operation1162(int intValue1_3) {
        if (this.field2090 == RecoveredType48.NestedType474.NONE) {
            return false;
        } else {
            boolean flag2_2 = this.field2090 == RecoveredType48.NestedType474.SEARCH;
            if (GLFW.glfwGetKey(MinecraftClient.getInstance().getWindow().getHandle(), 341) == 1 || GLFW.glfwGetKey(MinecraftClient.getInstance().getWindow().getHandle(), 345) == 1) {
                if (intValue1_3 == 65) {
                    this.field2093 = true;
                    return true;
                }
                if (intValue1_3 == 67) {
                    String text10001 = flag2_2 ? this.field2091 : this.field2092;
                    MinecraftClient.getInstance().keyboard.setClipboard(text10001);
                    return true;
                }
                if (intValue1_3 == 86) {
                    String text3 = MinecraftClient.getInstance().keyboard.getClipboard().replaceAll(field2400, "");
                    if (this.field2093) {
                        if (flag2_2) {
                            this.field2091 = "";
                        } else {
                            this.field2092 = "";
                        }
                        this.field2093 = false;
                    }
                    if (flag2_2) {
                        this.field2091 = (this.field2091 + text3).length() > 24 ? (this.field2091 + text3).substring(0, 24) : this.field2091 + text3;
                    } else {
                        this.field2092 = (this.field2092 + text3).length() > 16 ? (this.field2092 + text3).substring(0, 16) : this.field2092 + text3;
                    }
                    return true;
                }
            }
            if (intValue1_3 == 259) {
                if (this.field2093) {
                    if (flag2_2) {
                        this.field2091 = "";
                    } else {
                        this.field2092 = "";
                    }
                    this.field2093 = false;
                    return true;
                } else {
                    if (flag2_2 && !this.field2091.isEmpty()) {
                        this.field2091 = this.field2091.substring(0, this.field2091.length() - 1);
                    } else if (!flag2_2 && !this.field2092.isEmpty()) {
                        this.field2092 = this.field2092.substring(0, this.field2092.length() - 1);
                    }
                    return true;
                }
            } else if (intValue1_3 != 257 && intValue1_3 != 335) {
                if (intValue1_3 == 256) {
                    this.field2090 = RecoveredType48.NestedType474.NONE;
                    this.field2093 = false;
                    return true;
                } else {
                    return false;
                }
            } else {
                if (flag2_2) {
                    this.field2090 = RecoveredType48.NestedType474.NONE;
                    this.field2093 = false;
                } else {
                    this.operation1139();
                }
                return true;
            }
        }
    }

    private void operation1163(float floatValue1_9, float floatValue2_12, float floatValue3_8, float floatValue4_6) {
        float floatValue5_7 = this.operation1143(0);
        RecoveredType94.operation3339(floatValue5_7);
        float floatValue6_7 = floatValue1_9 - (1.0F - floatValue5_7) * field2115 * this.field2106;
        float floatValue7_8 = this.operation1150(TEXT_ALTBACK, RecoveredType293.operation4920(floatValue3_8, floatValue4_6, floatValue6_7 - field2116 * this.field2106, floatValue2_12 + field2117 * this.field2106, field2118 * this.field2106, field2119 * this.field2106));
        RecoveredType293.operation4924(field2120, floatValue6_7 + field2121 * this.field2106 - floatValue7_8 * field2122 * this.field2106, floatValue2_12 + field2123 * this.field2106, field2124 * this.field2106, field2125 * this.field2106, RecoveredType293.operation4911(RecoveredType293.field16546, RecoveredType293.field16518, floatValue7_8));
        this.field2107.add(new RecoveredType48.NestedType473(floatValue6_7 - field2126 * this.field2106, floatValue2_12 + field2127 * this.field2106, field2128 * this.field2106, field2129 * this.field2106, false, this.field2103));
        RecoveredType267.operation4839(RecoveredType95.SEMI, field2130, floatValue6_7 + field2131 * this.field2106, floatValue2_12 + field2132 * this.field2106, field2133 * this.field2106, RecoveredType293.field16546);
        RecoveredType267.operation4839(RecoveredType95.SEMI, field2134, floatValue6_7, floatValue2_12 + field2135 * this.field2106, field2136 * this.field2106, RecoveredType293.field16518);
        RecoveredType267.operation4839(RecoveredType95.SEMI, field2137, floatValue6_7, floatValue2_12 + field2138 * this.field2106, field2139 * this.field2106, RecoveredType293.field16546);
        RecoveredType94.operation3415();
    }

    private record NestedType473(float x, float y, float field2407, float field2408, boolean clipped, Runnable action) {

        public float field2405() {
            return this.x;
        }

        public float field2406() {
            return this.y;
        }
    }

    public static enum NestedType474 {

        NONE, SEARCH, CREATE, RENAME
    }
}
