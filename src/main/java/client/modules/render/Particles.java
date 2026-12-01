package client.modules.render;

import client.DeluxeClient;
import client.events.RecoveredType145;
import client.events.RecoveredType277;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.RecoveredType197;
import client.settings.RecoveredType2;
import client.settings.RecoveredType311;
import client.settings.ColorSetting;
import client.settings.SeparatorSetting;
import client.utils.MinecraftAccess;
import client.utils.EventListener;
import client.utils.RecoveredType133;
import client.utils.RecoveredType242;
import client.utils.RecoveredType305;
import client.utils.RecoveredType323;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.HashMap;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.BufferAllocator.CloseableBuffer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;

@ModuleInfo(name = "Particles", description = "Частицы вокруг игрока: метеоры, фигуры и хит эффекты.", category = Category.RENDER)
public final class Particles extends Module {

    private static Particles field14094;

    private static final Vector4f field14095 = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);

    private static final Vector3f field14096 = new Vector3f();

    private static final Matrix4f field14097 = new Matrix4f();

    private static final RenderPipeline field14098 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(Particles.field14546)).withVertexShader(Identifier.ofVanilla(Particles.field14547)).withFragmentShader(Identifier.ofVanilla(Particles.field14548)).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(Particles.TEXT_SAMPLER0_2).build();

    private static final RenderPipeline field14099 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(Particles.field14549)).withVertexShader(Identifier.ofVanilla(Particles.field14550)).withFragmentShader(Identifier.ofVanilla(Particles.field14551)).withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).build();

    private static final int[] field14100 = new int[] { 0, 1, 2, 3, 4, 5, 6, 7, 0, 2, 1, 3, 4, 6, 5, 7, 0, 4, 1, 5, 2, 6, 3, 7 };

    private static final int[] field14101 = new int[] { 0, 1, 1, 2, 2, 3, 3, 0, 0, 4, 1, 4, 2, 4, 3, 4 };

    private static final int[] field14102 = new int[] { 0, 2, 0, 3, 0, 4, 0, 5, 1, 2, 1, 3, 1, 4, 1, 5, 2, 5, 5, 3, 3, 4, 4, 2 };

    private static final int[] field14103 = new int[] { 0, 1, 0, 2, 0, 3, 1, 2, 2, 3, 3, 1 };

    public RecoveredType197 field14104;

    public RecoveredType2 field14105;

    public RecoveredType2 field14106;

    public RecoveredType2 field14107;

    public RecoveredType2 field14108;

    public RecoveredType2 field14109;

    public RecoveredType2 field14110;

    public RecoveredType2 field14111;

    public RecoveredType311 field14112;

    public RecoveredType197 field14113;

    public RecoveredType2 field14114;

    public RecoveredType2 field14115;

    public RecoveredType2 field14116;

    public RecoveredType2 field14117;

    public RecoveredType2 field14118;

    public BooleanSetting field14119;

    public RecoveredType197 field14120;

    public RecoveredType2 field14121;

    public RecoveredType2 field14122;

    public BooleanSetting field14123;

    public BooleanSetting field14124;

    public ColorSetting field14125;

    private final ArrayList<Particles.NestedType568> field14126 = new ArrayList<>();

    private final ArrayList<Particles.NestedType568> field14127 = new ArrayList<>();

    private final ArrayList<Particles.NestedType568> field14128 = new ArrayList<>();

    private final ArrayList<Particles.NestedType568> field14129 = new ArrayList<>();

    private final ArrayList<Particles.NestedType568> field14130 = new ArrayList<>();

    private final ArrayList<Particles.NestedType568> field14131 = new ArrayList<>();

    private final ArrayList<Particles.NestedType568> field14132 = new ArrayList<>();

    private final ArrayList<Particles.NestedType569> field14133 = new ArrayList<>();

    private final ArrayList<Particles.NestedType569> field14134 = new ArrayList<>();

    private final ConcurrentLinkedQueue<Particles.NestedType570> field14135 = new ConcurrentLinkedQueue<>();

    private long field14136;

    private final HashMap<String, GpuBuffer> field14137 = new HashMap<>();

    private GpuBuffer field14138;

    private final Matrix3f field14139 = new Matrix3f();

    private final Vector3f[] field14140 = new Vector3f[8];

    private final Vector3f field14141 = new Vector3f();

    private final Vector3f field14142 = new Vector3f();

    private float[] field14143;

    private float[] field14144;

    private float[] field14145;

    private float[] field14146;

    private float[] field14147;

    private boolean field14148;

    private boolean field14149;

    private boolean field14150;

    private boolean field14151;

    private volatile boolean field14152;

    private BufferAllocator field14153;

    private final int[] field14154;

    private final ArrayList<Particles.NestedType569> field14155;

    private final EventListener<RecoveredType145> field14156;

    private final EventListener<RecoveredType290> field14157;

    private final EventListener<RecoveredType277> field14158;

    private static final String[] field14159 = new String[] { Particles.field14552, Particles.field14553, Particles.field14554, Particles.field14555, Particles.field14556 };

    private static final String field14160 = "Эффекты";

    private static final String field14161 = "Какие частицы живут вокруг игрока.";

    private static final String field14162 = "Мир";

    private static final String field14163 = "Кубы";

    private static final String field14164 = "Пирамиды";

    private static final String field14165 = "Тотем";

    private static final String field14166 = "Полумесяц";

    private static final String field14167 = "Сердце";

    private static final String field14168 = "Звёзды";

    private static final String field14169 = "Делюкс";

    private static final String field14170 = "Мир";

    private static final String field14171 = "Количество";

    private static final String field14172 = "Сколько частиц каждой фигуры держать вокруг.";

    private static final double field14173 = 14.0;

    private static final double field14174 = 80.0;

    private static final String field14175 = "Жизнь";

    private static final String field14176 = "Время жизни частицы в миллисекундах.";

    private static final double field14177 = 1600.0;

    private static final double field14178 = 500.0;

    private static final double field14179 = 5000.0;

    private static final double field14180 = 100.0;

    private static final String field14181 = "Размер";

    private static final String field14182 = "Множитель размера фигур.";

    private static final double field14183 = 0.45;

    private static final double field14184 = 0.1;

    private static final double field14185 = 1.5;

    private static final double field14186 = 0.05;

    private static final String field14187 = "Спавн от";

    private static final String field14188 = "Ближе этой дистанции фигуры не спавнятся.";

    private static final double field14189 = 4.0;

    private static final double field14190 = 0.5;

    private static final double field14191 = 80.0;

    private static final double field14192 = 0.5;

    private static final String field14193 = "Спавн до";

    private static final String field14194 = "Дальше этой дистанции фигуры не спавнятся.";

    private static final double field14195 = 10.0;

    private static final double field14196 = 80.0;

    private static final double field14197 = 0.5;

    private static final String field14198 = "Высота фигур";

    private static final String field14199 = "Вертикальный разброс спавна фигур вверх и вниз.";

    private static final double field14200 = 6.0;

    private static final double field14201 = 0.5;

    private static final double field14202 = 40.0;

    private static final double field14203 = 0.5;

    private static final String field14204 = "Свечение";

    private static final String field14205 = "Сила свечения фигур и картинок.";

    private static final double field14206 = 3.0;

    private static final double field14207 = 0.1;

    private static final String field14208 = "Мир";

    private static final String field14209 = "Спавн мира";

    private static final String field14210 = "Где живут мировые частицы.";

    private static final String field14211 = "Небо";

    private static final String field14212 = "Небо";

    private static final String field14213 = "Земля";

    private static final String field14214 = "Картинки мира";

    private static final String field14215 = "Какие картинки летают в мире.";

    private static final String field14216 = "Светлячок";

    private static final String field14217 = "Звезда";

    private static final String field14218 = "Сердце";

    private static final String field14219 = "Снежинка";

    private static final String field14220 = "Доллар";

    private static final String field14221 = "Светлячок";

    private static final String field14222 = "Кол-во в мире";

    private static final String field14223 = "Сколько частиц держать в мире.";

    private static final double field14224 = 100.0;

    private static final double field14225 = 10.0;

    private static final double field14226 = 300.0;

    private static final double field14227 = 10.0;

    private static final String field14228 = "Размер в мире";

    private static final String field14229 = "Размер мировых картинок.";

    private static final double field14230 = 0.1;

    private static final double field14231 = 0.03;

    private static final double field14232 = 0.5;

    private static final double field14233 = 0.005;

    private static final String field14234 = "Дистанция от";

    private static final String field14235 = "Ближе этой дистанции мировые частицы не спавнятся.";

    private static final double field14236 = 2.0;

    private static final double field14237 = 100.0;

    private static final String field14238 = "Дистанция до";

    private static final String field14239 = "Дальше этой дистанции мировые частицы не спавнятся.";

    private static final double field14240 = 16.0;

    private static final double field14241 = 5.0;

    private static final double field14242 = 120.0;

    private static final String field14243 = "Высота мира";

    private static final String field14244 = "Насколько высоко над игроком спавнятся небесные частицы.";

    private static final double field14245 = 8.0;

    private static final double field14246 = 1.5;

    private static final double field14247 = 40.0;

    private static final double field14248 = 0.5;

    private static final String field14249 = "Хит партиклы";

    private static final String field14250 = "Хит партиклы";

    private static final String field14251 = "Разлетающиеся картинки при ударе по цели.";

    private static final String field14252 = "Картинки";

    private static final String field14253 = "Какие картинки вылетают из цели.";

    private static final String field14254 = "Светлячок";

    private static final String field14255 = "Звезда";

    private static final String field14256 = "Сердце";

    private static final String field14257 = "Снежинка";

    private static final String field14258 = "Доллар";

    private static final String field14259 = "Светлячок";

    private static final String field14260 = "Кол-во";

    private static final String field14261 = "Сколько картинок спавнить на удар.";

    private static final double field14262 = 12.0;

    private static final double field14263 = 50.0;

    private static final String field14264 = "Размер удара";

    private static final String field14265 = "Размер картинок при ударе.";

    private static final double field14266 = 0.1;

    private static final double field14267 = 0.03;

    private static final double field14268 = 0.5;

    private static final double field14269 = 0.005;

    private static final String field14270 = "Только криты";

    private static final String field14271 = "Спавнить хит частицы только на критах.";

    private static final String field14272 = "Цвет";

    private static final String field14273 = "Свой цвет";

    private static final String field14274 = "Красить частицы своим цветом вместо темы клиента.";

    private static final String field14275 = "Цвет";

    private static final String field14276 = "Кастомный цвет частиц.";

    private static final String TEXT_DELUXE_PARTICLES_MODELS = "deluxe-particles-models";

    private static final double field14277 = 0.001;

    private static final double field14278 = 0.15;

    private static final double field14279 = 0.3;

    private static final String field14280 = "Кубы";

    private static final String field14281 = "Пирамиды";

    private static final String field14282 = "Тотем";

    private static final String field14283 = "Полумесяц";

    private static final String field14284 = "Сердце";

    private static final String field14285 = "Звёзды";

    private static final String field14286 = "Делюкс";

    private static final double field14287 = 0.1;

    private static final String field14288 = "Кубы";

    private static final float field14289 = 6.0F;

    private static final float field14290 = 6.0F;

    private static final float field14291 = 6.0F;

    private static final String field14292 = "Пирамиды";

    private static final float field14293 = 7.0F;

    private static final float field14294 = 7.0F;

    private static final float field14295 = 7.0F;

    private static final String field14296 = "Тотем";

    private static final float field14297 = 5.0F;

    private static final float field14298 = 8.0F;

    private static final float field14299 = 5.0F;

    private static final String field14300 = "Полумесяц";

    private static final float field14301 = 6.0F;

    private static final float field14302 = 6.0F;

    private static final float field14303 = 6.0F;

    private static final String field14304 = "Сердце";

    private static final float field14305 = 6.0F;

    private static final float field14306 = 6.0F;

    private static final float field14307 = 6.0F;

    private static final String field14308 = "Звёзды";

    private static final float field14309 = 6.0F;

    private static final float field14310 = 6.0F;

    private static final float field14311 = 6.0F;

    private static final String field14312 = "Делюкс";

    private static final float field14313 = 6.0F;

    private static final float field14314 = 6.0F;

    private static final float field14315 = 6.0F;

    private static final double field14316 = Math.PI;

    private static final double field14317 = 2.0;

    private static final double field14318 = Math.PI;

    private static final double field14319 = 2.0;

    private static final double field14320 = 2.0;

    private static final double field14321 = 1.6;

    private static final double field14322 = 1.8;

    private static final float field14323 = 0.5F;

    private static final float field14324 = 0.5F;

    private static final float field14325 = 0.5F;

    private static final long field14326 = 50L;

    private static final float field14327 = 0.75F;

    private static final float field14328 = 0.5F;

    private static final double field14329 = -2.0;

    private static final double field14330 = 2.0;

    private static final double field14331 = 0.08;

    private static final double field14332 = 0.05;

    private static final double field14333 = 0.2;

    private static final double field14334 = 0.08;

    private static final double field14335 = -2.0;

    private static final double field14336 = 2.0;

    private static final double field14337 = 0.08;

    private static final long field14338 = 2200L;

    private static final float field14339 = 0.42F;

    private static final double field14340 = 0.1;

    private static final double field14341 = -80.0;

    private static final double field14342 = 80.0;

    private static final String field14343 = "Земля";

    private static final double field14344 = 0.02;

    private static final double field14345 = 0.12;

    private static final double field14346 = -0.02;

    private static final double field14347 = 0.02;

    private static final double field14348 = 0.02;

    private static final double field14349 = 0.05;

    private static final double field14350 = -0.02;

    private static final double field14351 = 0.02;

    private static final long field14352 = 2400L;

    private static final String field14353 = "Светлячок";

    private static final float field14354 = 0.42F;

    private static final double field14355 = 1.5;

    private static final long field14356 = 5000L;

    private static final String field14357 = "Светлячок";

    private static final float field14358 = 0.42F;

    private static final String field14359 = "Мир";

    private static final String field14360 = "Мир";

    private static final double field14361 = 1.0E-8;

    private static final double field14362 = 0.5;

    private static final double field14363 = 0.5;

    private static final double field14364 = 0.45;

    private static final double field14365 = 0.45;

    private static final double field14366 = 1.0E-8;

    private static final double field14367 = 1.0E-4;

    private static final double field14368 = 1.0E-8;

    private static final double field14369 = 0.01;

    private static final double field14370 = 0.035;

    private static final double field14371 = 0.8;

    private static final double field14372 = 0.25;

    private static final double field14373 = 0.4;

    private static final double field14374 = 0.2;

    private static final double field14375 = 0.4;

    private static final String field14376 = "Мир";

    private static final String field14377 = "Кубы";

    private static final String field14378 = "Пирамиды";

    private static final String field14379 = "Тотем";

    private static final String field14380 = "Полумесяц";

    private static final String field14381 = "Сердце";

    private static final String field14382 = "Звёзды";

    private static final float field14383 = (float) Math.PI;

    private static final String field14384 = "Кубы";

    private static final float field14385 = 1.7F;

    private static final String field14386 = "Пирамиды";

    private static final float field14387 = 1.7F;

    private static final String field14388 = "Тотем";

    private static final String field14389 = "Полумесяц";

    private static final float field14390 = 1.8F;

    private static final String field14391 = "Сердце";

    private static final float field14392 = 1.8F;

    private static final String field14393 = "Звёзды";

    private static final float field14394 = 1.8F;

    private static final float field14395 = 1.5F;

    private static final String field14396 = "textures/particles/glowboost.png";

    private static final float field14397 = (float) Math.PI;

    private static final int field14398 = 65536;

    private static final String field14399 = "Звезда";

    private static final String field14400 = "Сердце";

    private static final String field14401 = "Снежинка";

    private static final String field14402 = "Доллар";

    private static final String field14403 = "textures/particles/star.png";

    private static final String field14404 = "textures/particles/heart.png";

    private static final String field14405 = "textures/particles/snowflake.png";

    private static final String field14406 = "textures/particles/dollar.png";

    private static final String field14407 = "textures/particles/firefly.png";

    private static final float field14408 = 0.85F;

    private static final float field14409 = 0.15F;

    private static final float field14410 = 3.0F;

    private static final float field14411 = 6.0F;

    private static final float field14412 = 0.95F;

    private static final float field14413 = 0.25F;

    private static final float field14414 = 0.22F;

    private static final float field14415 = 0.55F;

    private static final float field14416 = 0.9F;

    private static final float field14417 = 0.2F;

    private static final float field14418 = 0.55F;

    private static final float field14419 = 0.85F;

    private static final float field14420 = 0.15F;

    private static final float field14421 = 6.0F;

    private static final float field14422 = 1.9F;

    private static final float field14423 = 0.22F;

    private static final float field14424 = 1.1F;

    private static final float field14425 = 0.55F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_DELUXE_2 = "deluxe";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final String TEXT_DYNAMICTRANSFORMS_2 = "DynamicTransforms";

    private static final String TEXT_PROJECTION_2 = "Projection";

    private static final String field14426 = "Кубы";

    private static final String field14427 = "Пирамиды";

    private static final String field14428 = "Тотем";

    private static final String field14429 = "Полумесяц";

    private static final String field14430 = "Сердце";

    private static final String field14431 = "Звёзды";

    private static final String field14432 = "Делюкс";

    private static final String field14433 = "Кубы";

    private static final String field14434 = "Пирамиды";

    private static final String field14435 = "Тотем";

    private static final float field14436 = 0.78F;

    private static final float field14437 = 0.75F;

    private static final float field14438 = 0.35F;

    private static final String field14439 = "Полумесяц";

    private static final float field14440 = 0.72F;

    private static final float field14441 = 0.7F;

    private static final float field14442 = 0.45F;

    private static final String field14443 = "Сердце";

    private static final float field14444 = 0.7F;

    private static final float field14445 = 0.7F;

    private static final float field14446 = 0.45F;

    private static final String field14447 = "Звёзды";

    private static final float field14448 = 0.9F;

    private static final float field14449 = 0.7F;

    private static final float field14450 = 0.45F;

    private static final String field14451 = "Делюкс";

    private static final float field14452 = 0.9F;

    private static final float field14453 = 0.7F;

    private static final float field14454 = 0.45F;

    private static final float field14455 = 0.6F;

    private static final float field14456 = 0.6F;

    private static final float field14457 = 0.6F;

    private static final float field14458 = 0.5F;

    private static final float field14459 = 0.75F;

    private static final float field14460 = 0.65F;

    private static final float field14461 = 0.55F;

    private static final float field14462 = 0.5F;

    private static final float field14463 = 0.5F;

    private static final float field14464 = 0.5F;

    private static final float field14465 = 0.5F;

    private static final float field14466 = 1.0E-6F;

    private static final float field14467 = 0.05F;

    private static final float field14468 = 0.0256F;

    private static final float field14469 = 0.22F;

    private static final float field14470 = 0.1F;

    private static final float field14471 = 0.008F;

    private static final float field14472 = 0.15F;

    private static final float field14473 = 0.15F;

    private static final float field14474 = 0.75F;

    private static final float field14475 = 0.25F;

    private static final int field14476 = -16777216;

    private static final long field14477 = 3600L;

    private static final float field14478 = 3600.0F;

    private static final float field14479 = 360.0F;

    private static final String field14480 = "/assets/deluxe/models/particles/totem_undying.obj";

    private static final float field14481 = -0.75F;

    private static final String field14482 = "/assets/deluxe/models/particles/fire_nether_star.obj";

    private static final String field14483 = "/assets/deluxe/models/particles/deluxe.obj";

    private static final String field14484 = "v ";

    private static final String field14485 = "\\s+";

    private static final String field14486 = "f ";

    private static final String field14487 = "\\s+";

    private static final String field14488 = "/";

    private static final String field14489 = "/";

    private static final String field14490 = "/";

    private static final float field14491 = 1.0E-8F;

    private static final float field14492 = 0.5F;

    private static final float field14493 = 0.5F;

    private static final float field14494 = 0.5F;

    private static final float field14495 = 1.0E-5F;

    private static final String field14496 = "v ";

    private static final String field14497 = "\\s+";

    private static final String field14498 = "f ";

    private static final String field14499 = "\\s+";

    private static final String field14500 = "/";

    private static final String field14501 = "/";

    private static final String field14502 = "/";

    private static final long field14503 = 4294967295L;

    private static final float field14504 = 0.5F;

    private static final float field14505 = 0.5F;

    private static final float field14506 = 0.5F;

    private static final float field14507 = 1.0E-5F;

    private static final String field14508 = "/assets/deluxe/models/particles/heart.gltf";

    private static final String TEXT_BUFFERS = "buffers";

    private static final String TEXT_URI = "uri";

    private static final String TEXT_BUFFERVIEWS = "bufferViews";

    private static final String TEXT_BYTEOFFSET = "byteOffset";

    private static final String TEXT_BYTEOFFSET_2 = "byteOffset";

    private static final String TEXT_ACCESSORS = "accessors";

    private static final String TEXT_BUFFERVIEW = "bufferView";

    private static final String TEXT_COMPONENTTYPE = "componentType";

    private static final String TEXT_COUNT = "count";

    private static final String TEXT_BYTEOFFSET_3 = "byteOffset";

    private static final String TEXT_BYTEOFFSET_4 = "byteOffset";

    private static final String TEXT_NODES = "nodes";

    private static final String TEXT_SCENES = "scenes";

    private static final String TEXT_SCENE = "scene";

    private static final String TEXT_SCENE_2 = "scene";

    private static final String TEXT_NODES_2 = "nodes";

    private static final String TEXT_MESHES = "meshes";

    private static final String TEXT_PRIMITIVES = "primitives";

    private static final String TEXT_ATTRIBUTES = "attributes";

    private static final String TEXT_POSITION = "POSITION";

    private static final String TEXT_INDICES = "indices";

    private static final String TEXT_MESH = "mesh";

    private static final String TEXT_MESH_2 = "mesh";

    private static final int field14509 = 65535;

    private static final float field14510 = 1.0E-8F;

    private static final float field14511 = 0.5F;

    private static final float field14512 = 0.5F;

    private static final float field14513 = 0.5F;

    private static final float field14514 = 1.0E-5F;

    private static final float field14515 = 1.2F;

    private static final String TEXT_TRANSLATION = "translation";

    private static final String TEXT_TRANSLATION_2 = "translation";

    private static final String TEXT_CHILDREN = "children";

    private static final String TEXT_CHILDREN_2 = "children";

    private static final float field14516 = 10000.0F;

    private static final float field14517 = 10000.0F;

    private static final float field14518 = 10000.0F;

    private static final float field14519 = 10000.0F;

    private static final float field14520 = 10000.0F;

    private static final float field14521 = 10000.0F;

    private static final float field14522 = 0.985F;

    private static final float field14523 = 0.5F;

    private static final float field14524 = 0.42F;

    private static final float field14525 = 0.3F;

    private static final float field14526 = 0.13F;

    private static final float field14527 = 0.022F;

    private static final float field14528 = 0.5F;

    private static final float field14529 = (float) (Math.PI * 2);

    private static final float field14530 = (float) (Math.PI * 2);

    private static final double field14531 = Math.PI;

    private static final double field14532 = Math.PI;

    private static final String TEXT_DELUXE_PARTICLES_WIRES = "deluxe_particles_wires";

    private static final String TEXT_DELUXE_PARTICLES_WIRES_2 = "deluxe_particles_wires";

    private static final String TEXT_DELUXE_PARTICLES = "deluxe_particles";

    private static final double field14533 = 0.1;

    private static final String field14534 = "Мир";

    private static final String field14535 = "Мир";

    private static final String field14536 = "Мир";

    private static final double field14537 = 10.0;

    private static final String field14538 = "Мир";

    private static final String field14539 = "Небо";

    private static final String field14540 = "Мир";

    private static final String field14541 = "Мир";

    private static final String field14542 = "Мир";

    private static final String field14543 = "Мир";

    private static final String field14544 = "Мир";

    private static final String field14545 = "Мир";

    private static final String field14546 = "pipeline/particles_glow";

    private static final String field14547 = "core/position_tex_color";

    private static final String field14548 = "core/position_tex_color";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String field14549 = "pipeline/particles_wires";

    private static final String field14550 = "core/position_color";

    private static final String field14551 = "core/position_color";

    private static final String field14552 = "Светлячок";

    private static final String field14553 = "Звезда";

    private static final String field14554 = "Сердце";

    private static final String field14555 = "Снежинка";

    private static final String field14556 = "Доллар";

    private static int operation4435(String text0) {
        for (int index1 = 0; index1 < field14159.length; index1++) {
            if (field14159[index1].equals(text0)) {
                return index1;
            }
        }
        return -1;
    }

    private int operation4437(BufferBuilder buffer1, double doubleValue2, double doubleValue4, double doubleValue6, double doubleValue8, double doubleValue10, double doubleValue12, int intValue14) {
        float floatValue15 = (float) (doubleValue2 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
        float floatValue16 = (float) (doubleValue4 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y);
        float floatValue17 = (float) (doubleValue6 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
        float floatValue18 = (float) (doubleValue8 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
        float floatValue19 = (float) (doubleValue10 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y);
        float floatValue20 = (float) (doubleValue12 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
        float floatValue21 = floatValue18 - floatValue15;
        float floatValue22 = floatValue19 - floatValue16;
        float floatValue23 = floatValue20 - floatValue17;
        float floatValue24 = (floatValue15 + floatValue18) * field14463;
        float floatValue25 = (floatValue16 + floatValue19) * field14464;
        float floatValue26 = (floatValue17 + floatValue20) * field14465;
        float floatValue27 = floatValue22 * floatValue26 - floatValue23 * floatValue25;
        float floatValue28 = floatValue23 * floatValue24 - floatValue21 * floatValue26;
        float floatValue29 = floatValue21 * floatValue25 - floatValue22 * floatValue24;
        float floatValue30 = MathHelper.sqrt(floatValue27 * floatValue27 + floatValue28 * floatValue28 + floatValue29 * floatValue29);
        if (floatValue30 < field14466) {
            return 0;
        } else {
            int intValue31 = 0;
            if (this.field14111.getValueRestored2128() > field14467) {
                float floatValue32 = field14468 / floatValue30;
                int intValue33 = RecoveredType323.operation2922(intValue14, field14469 + field14470 * this.field14111.getValueRestored2128());
                buffer1.vertex(floatValue15 - floatValue27 * floatValue32, floatValue16 - floatValue28 * floatValue32, floatValue17 - floatValue29 * floatValue32).color(intValue33);
                buffer1.vertex(floatValue15 + floatValue27 * floatValue32, floatValue16 + floatValue28 * floatValue32, floatValue17 + floatValue29 * floatValue32).color(intValue33);
                buffer1.vertex(floatValue18 + floatValue27 * floatValue32, floatValue19 + floatValue28 * floatValue32, floatValue20 + floatValue29 * floatValue32).color(intValue33);
                buffer1.vertex(floatValue18 - floatValue27 * floatValue32, floatValue19 - floatValue28 * floatValue32, floatValue20 - floatValue29 * floatValue32).color(intValue33);
                intValue31++;
            }
            float floatValue34 = field14471 / floatValue30;
            buffer1.vertex(floatValue15 - floatValue27 * floatValue34, floatValue16 - floatValue28 * floatValue34, floatValue17 - floatValue29 * floatValue34).color(intValue14);
            buffer1.vertex(floatValue15 + floatValue27 * floatValue34, floatValue16 + floatValue28 * floatValue34, floatValue17 + floatValue29 * floatValue34).color(intValue14);
            buffer1.vertex(floatValue18 + floatValue27 * floatValue34, floatValue19 + floatValue28 * floatValue34, floatValue20 + floatValue29 * floatValue34).color(intValue14);
            buffer1.vertex(floatValue18 - floatValue27 * floatValue34, floatValue19 - floatValue28 * floatValue34, floatValue20 - floatValue29 * floatValue34).color(intValue14);
            return intValue31 + 1;
        }
    }

    @Override
    protected void onEnable() {
        this.field14126.clear();
        this.field14127.clear();
        this.field14128.clear();
        this.field14129.clear();
        this.field14130.clear();
        this.field14131.clear();
        this.field14132.clear();
        this.field14133.clear();
        this.field14134.clear();
        this.field14135.clear();
        this.field14136 = System.currentTimeMillis();
        if (!this.field14152) {
            this.field14152 = true;
            Thread value1 = new Thread(() -> {
                this.operation4484();
                this.operation4483();
                this.operation4491();
                this.operation4473();
                this.operation4454();
            }, TEXT_DELUXE_PARTICLES_MODELS);
            value1.setDaemon(true);
            value1.start();
        }
    }

    private void operation4442(MatrixStack matrices1, long longValue2) {
        boolean flag4 = this.field14104.operation3994(field14426) && !this.field14126.isEmpty() || this.field14104.operation3994(field14427) && !this.field14127.isEmpty() || this.field14104.operation3994(field14428) && !this.field14128.isEmpty() || this.field14104.operation3994(field14429) && !this.field14129.isEmpty() || this.field14104.operation3994(field14430) && !this.field14130.isEmpty() || this.field14104.operation3994(field14431) && !this.field14131.isEmpty() || this.field14104.operation3994(field14432) && !this.field14132.isEmpty();
        if (flag4) {
            BufferBuilder buffer5 = new BufferBuilder(this.operation4481(), DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            int intValue6 = 0;
            if (this.field14104.operation3994(field14433)) {
                intValue6 += this.operation4492(buffer5, longValue2);
            }
            if (this.field14104.operation3994(field14434)) {
                intValue6 += this.operation4452(buffer5, longValue2);
            }
            if (this.field14104.operation3994(field14435)) {
                intValue6 += this.operation4489(this.field14128, this.operation4484(), field14436, field14437, field14438, true, buffer5, longValue2);
            }
            if (this.field14104.operation3994(field14439)) {
                intValue6 += this.operation4489(this.field14129, this.operation4454(), field14440, field14441, field14442, false, buffer5, longValue2);
            }
            if (this.field14104.operation3994(field14443)) {
                intValue6 += this.operation4489(this.field14130, this.operation4491(), field14444, field14445, field14446, false, buffer5, longValue2);
            }
            if (this.field14104.operation3994(field14447)) {
                intValue6 += this.operation4489(this.field14131, this.operation4483(), field14448, field14449, field14450, false, buffer5, longValue2);
            }
            if (this.field14104.operation3994(field14451)) {
                intValue6 += this.operation4489(this.field14132, this.operation4473(), field14452, field14453, field14454, false, buffer5, longValue2);
            }
            this.operation4501(matrices1, buffer5, intValue6);
        }
    }

    private void operation4444(long longValue1) {
        if (this.field14104.operation3994(field14280) || this.field14104.operation3994(field14281) || this.field14104.operation3994(field14282) || this.field14104.operation3994(field14283) || this.field14104.operation3994(field14284) || this.field14104.operation3994(field14285) || this.field14104.operation3994(field14286)) {
            Vec3d position3_2 = DELUXE_CLIENT.player.getEntityPos();
            double doubleValue4_4 = Math.min(this.field14108.getValueRestored2128(), this.field14109.getValueRestored2128());
            double doubleValue6_3 = Math.max((double) this.field14109.getValueRestored2128(), doubleValue4_4 + field14287);
            int intValue8_3 = Math.max(1, (int) this.field14105.getValueRestored2128());
            if (this.field14104.operation3994(field14288)) {
                this.operation4476(this.field14126, position3_2, doubleValue4_4, doubleValue6_3, longValue1, intValue8_3, field14289, field14290, field14291);
            } else {
                this.field14126.clear();
            }
            if (this.field14104.operation3994(field14292)) {
                this.operation4476(this.field14127, position3_2, doubleValue4_4, doubleValue6_3, longValue1, intValue8_3, field14293, field14294, field14295);
            } else {
                this.field14127.clear();
            }
            if (this.field14104.operation3994(field14296)) {
                this.operation4476(this.field14128, position3_2, doubleValue4_4, doubleValue6_3, longValue1, intValue8_3, field14297, field14298, field14299);
            } else {
                this.field14128.clear();
            }
            if (this.field14104.operation3994(field14300)) {
                this.operation4476(this.field14129, position3_2, doubleValue4_4, doubleValue6_3, longValue1, intValue8_3, field14301, field14302, field14303);
            } else {
                this.field14129.clear();
            }
            if (this.field14104.operation3994(field14304)) {
                this.operation4476(this.field14130, position3_2, doubleValue4_4, doubleValue6_3, longValue1, intValue8_3, field14305, field14306, field14307);
            } else {
                this.field14130.clear();
            }
            if (this.field14104.operation3994(field14308)) {
                this.operation4476(this.field14131, position3_2, doubleValue4_4, doubleValue6_3, longValue1, intValue8_3, field14309, field14310, field14311);
            } else {
                this.field14131.clear();
            }
            if (this.field14104.operation3994(field14312)) {
                this.operation4476(this.field14132, position3_2, doubleValue4_4, doubleValue6_3, longValue1, intValue8_3, field14313, field14314, field14315);
            } else {
                this.field14132.clear();
            }
        }
    }

    @Override
    protected void onDisable() {
        this.field14126.clear();
        this.field14127.clear();
        this.field14128.clear();
        this.field14129.clear();
        this.field14130.clear();
        this.field14131.clear();
        this.field14132.clear();
        this.field14133.clear();
        this.field14134.clear();
        this.field14135.clear();
        for (GpuBuffer buffer2_2 : this.field14137.values()) {
            if (!buffer2_2.isClosed()) {
                buffer2_2.close();
            }
        }
        this.field14137.clear();
        if (this.field14138 != null && !this.field14138.isClosed()) {
            this.field14138.close();
        }
        this.field14138 = null;
        if (this.field14153 != null) {
            this.field14153.close();
            this.field14153 = null;
        }
        this.field14155.clear();
    }

    private static void operation4445(JsonArray value0, int intValue1, float floatValue2, float floatValue3, float floatValue4, float[][] floatValue5, boolean[] flag6) {
        if (intValue1 >= 0 && intValue1 < value0.size() && !flag6[intValue1]) {
            flag6[intValue1] = true;
            JsonObject value7 = value0.get(intValue1).getAsJsonObject();
            float floatValue8_4 = floatValue2;
            float floatValue9_5 = floatValue3;
            float floatValue10_6 = floatValue4;
            if (value7.has(TEXT_TRANSLATION)) {
                JsonArray value11 = value7.getAsJsonArray(TEXT_TRANSLATION_2);
                floatValue8_4 = floatValue2 + value11.get(0).getAsFloat();
                floatValue9_5 = floatValue3 + value11.get(1).getAsFloat();
                floatValue10_6 = floatValue4 + value11.get(2).getAsFloat();
            }
            floatValue5[intValue1][0] = floatValue8_4;
            floatValue5[intValue1][1] = floatValue9_5;
            floatValue5[intValue1][2] = floatValue10_6;
            if (value7.has(TEXT_CHILDREN)) {
                JsonArray value13 = value7.getAsJsonArray(TEXT_CHILDREN_2);
                for (int index12 = 0; index12 < value13.size(); index12++) {
                    operation4445(value0, value13.get(index12).getAsInt(), floatValue8_4, floatValue9_5, floatValue10_6, floatValue5, flag6);
                }
            }
        }
    }

    private float[] operation4448(String text1, float floatValue2_2, boolean flag3) {
        InputStream value4 = Particles.class.getResourceAsStream(text1);
        if (value4 == null) {
            return null;
        } else {
            try {
                float[] floatValue39;
                try (BufferedReader buffer5_2 = new BufferedReader(new InputStreamReader(value4, StandardCharsets.UTF_8))) {
                    ArrayList list6 = new ArrayList();
                    HashMap map7 = new HashMap();
                    float floatValue8_5 = Float.POSITIVE_INFINITY;
                    float floatValue9_6 = Float.POSITIVE_INFINITY;
                    float floatValue10_7 = Float.POSITIVE_INFINITY;
                    float floatValue11_3 = Float.NEGATIVE_INFINITY;
                    float floatValue12_2 = Float.NEGATIVE_INFINITY;
                    float floatValue13 = Float.NEGATIVE_INFINITY;
                    String text14;
                    while ((text14 = buffer5_2.readLine()) != null) {
                        text14 = text14.trim();
                        if (text14.startsWith(field14496)) {
                            String[] text28 = text14.split(field14497);
                            Vector3f position30 = new Vector3f(Float.parseFloat(text28[1]), Float.parseFloat(text28[2]) + floatValue2_2, Float.parseFloat(text28[3]));
                            list6.add(position30);
                            floatValue8_5 = Math.min(floatValue8_5, position30.x);
                            floatValue11_3 = Math.max(floatValue11_3, position30.x);
                            floatValue9_6 = Math.min(floatValue9_6, position30.y);
                            floatValue12_2 = Math.max(floatValue12_2, position30.y);
                            floatValue10_7 = Math.min(floatValue10_7, position30.z);
                            floatValue13 = Math.max(floatValue13, position30.z);
                        } else if (text14.startsWith(field14498)) {
                            String[] text15 = text14.split(field14499);
                            for (int index16 = 1; index16 < text15.length; index16++) {
                                int index17 = Integer.parseInt(text15[index16].split(field14500)[0]) - 1;
                                int index18 = Integer.parseInt(text15[index16 == text15.length - 1 ? 1 : index16 + 1].split(field14501)[0]) - 1;
                                if (index17 != index18) {
                                    String[] text19 = text15[index16].split(field14502);
                                    int index20 = text19.length > 2 && !text19[2].isEmpty() ? Integer.parseInt(text19[2]) - 1 : -1;
                                    long longValue21 = (long) Math.min(index17, index18) << 32 | Math.max(index17, index18) & field14503;
                                    Particles.NestedType571 value23 = (Particles.NestedType571) map7.get(longValue21);
                                    if (value23 == null) {
                                        map7.put(longValue21, new Particles.NestedType571((Vector3f) list6.get(index17), (Vector3f) list6.get(index18), index20));
                                    } else {
                                        value23.field14575++;
                                        if (value23.field14574 != index20) {
                                            value23.field14576 = false;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    float floatValue29_2 = flag3 ? (floatValue8_5 + floatValue11_3) * field14504 : 0.0F;
                    float floatValue31 = flag3 ? (floatValue9_6 + floatValue12_2) * field14505 : 0.0F;
                    float floatValue32_2 = flag3 ? (floatValue10_7 + floatValue13) * field14506 : 0.0F;
                    float floatValue33 = flag3 && Math.max(floatValue11_3 - floatValue8_5, Math.max(floatValue12_2 - floatValue9_6, floatValue13 - floatValue10_7)) > field14507 ? 1.0F / Math.max(floatValue11_3 - floatValue8_5, Math.max(floatValue12_2 - floatValue9_6, floatValue13 - floatValue10_7)) : 1.0F;
                    ArrayList list34 = new ArrayList();
                    for (Particles.NestedType571 value37 : (Iterable<Particles.NestedType571>) (Iterable<?>) (map7.values())) {
                        if (value37.field14575 == 1 || !value37.field14576) {
                            list34.add((value37.field14568 - floatValue29_2) * floatValue33);
                            list34.add((value37.field14569 - floatValue31) * floatValue33);
                            list34.add((value37.field14570 - floatValue32_2) * floatValue33);
                            list34.add((value37.field14571 - floatValue29_2) * floatValue33);
                            list34.add((value37.field14572 - floatValue31) * floatValue33);
                            list34.add((value37.field14573 - floatValue32_2) * floatValue33);
                        }
                    }
                    float[] floatValue36 = new float[list34.size()];
                    for (int index38 = 0; index38 < list34.size(); index38++) {
                        floatValue36[index38] = (Float) list34.get(index38);
                    }
                    floatValue39 = floatValue36;
                }
                return floatValue39;
            } catch (Exception exception26) {
                return null;
            }
        }
    }

    private void operation4449(ArrayList<Particles.NestedType569> list1, RecoveredType197 value2, float floatValue3_2, MatrixStack matrices4, float floatValue5_2, long longValue6) {
        if (!list1.isEmpty()) {
            Quaternionf value8 = new Quaternionf(DELUXE_CLIENT.gameRenderer.getCamera().getRotation()).rotateY(field14397);
            Vector3f position9 = new Vector3f();
            Arrays.fill(this.field14154, 0);
            int intValue10 = 0;
            int intValue11_2 = 0;
            for (int index12_2 = list1.size(); intValue11_2 < index12_2; intValue11_2++) {
                int index13 = ((Particles.NestedType569) list1.get(intValue11_2)).field14606;
                if (index13 >= 0) {
                    this.field14154[index13]++;
                } else {
                    intValue10++;
                }
            }
            for (String text22 : value2.getField11919()) {
                int index23 = operation4435(text22);
                if (index23 >= 0 ? this.field14154[index23] != 0 : intValue10 != 0) {
                    BufferBuilder buffer14 = new BufferBuilder(this.operation4481(), DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                    int index15 = 0;
                    int index16_2 = 0;
                    for (int index17_2 = list1.size(); index16_2 < index17_2; index16_2++) {
                        Particles.NestedType569 value18 = (Particles.NestedType569) list1.get(index16_2);
                        if (index23 >= 0 ? value18.field14606 == index23 : value18.field14605.equals(text22)) {
                            float floatValue19_2 = value18.operation4505(longValue6);
                            if (!(floatValue19_2 <= 0.0F)) {
                                Vec3d position20 = value18.field14599.lerp(value18.field14598, floatValue5_2);
                                if (RecoveredType305.operation2808(position20.x, position20.y, position20.z, 2.0F)) {
                                    this.operation4468(buffer14, value8, position9, position20.x, position20.y, position20.z, floatValue3_2 / 2.0F, RecoveredType323.operation2922(this.operation4499(value18.field14604), floatValue19_2));
                                    index15++;
                                }
                            }
                        }
                    }
                    this.operation4479(this.operation4469(text22), matrices4, buffer14, index15);
                }
            }
        }
    }

    private void operation4451() {
        if (this.field14133.size() + (this.field14104.operation3994(field14359) ? this.field14134.size() : 0) >= 2) {
            ArrayList list1_7 = this.field14155;
            list1_7.clear();
            list1_7.addAll(this.field14133);
            if (this.field14104.operation3994(field14360)) {
                list1_7.addAll(this.field14134);
            }
            int intValue2 = 0;
            for (int index3 = list1_7.size(); intValue2 < index3; intValue2++) {
                Particles.NestedType569 value4_2 = (Particles.NestedType569) list1_7.get(intValue2);
                for (int index5 = intValue2 + 1; index5 < index3; index5++) {
                    Particles.NestedType569 value6 = (Particles.NestedType569) list1_7.get(index5);
                    double doubleValue7 = value4_2.field14607 + value6.field14607;
                    double doubleValue9 = value6.field14598.x - value4_2.field14598.x;
                    if (!(doubleValue9 >= doubleValue7) && !(-doubleValue9 >= doubleValue7)) {
                        double doubleValue11 = value6.field14598.y - value4_2.field14598.y;
                        if (!(doubleValue11 >= doubleValue7) && !(-doubleValue11 >= doubleValue7)) {
                            double doubleValue13 = value6.field14598.z - value4_2.field14598.z;
                            if (!(doubleValue13 >= doubleValue7) && !(-doubleValue13 >= doubleValue7)) {
                                double doubleValue15 = doubleValue9 * doubleValue9 + doubleValue11 * doubleValue11 + doubleValue13 * doubleValue13;
                                if (!(doubleValue15 >= doubleValue7 * doubleValue7) && !(doubleValue15 < field14361)) {
                                    Vec3d position17 = new Vec3d(doubleValue9, doubleValue11, doubleValue13);
                                    double doubleValue18 = Math.sqrt(doubleValue15);
                                    Vec3d position20_2 = position17.multiply(1.0 / doubleValue18);
                                    value4_2.field14598 = value4_2.field14598.subtract(position20_2.multiply((doubleValue7 - doubleValue18) * field14362));
                                    value6.field14598 = value6.field14598.add(position20_2.multiply((doubleValue7 - doubleValue18) * field14363));
                                    double doubleValue21 = value6.field14600.subtract(value4_2.field14600).dotProduct(position20_2);
                                    if (doubleValue21 < 0.0) {
                                        value4_2.field14600 = value4_2.field14600.subtract(position20_2.multiply(-doubleValue21 * field14364));
                                        value6.field14600 = value6.field14600.add(position20_2.multiply(-doubleValue21 * field14365));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            list1_7.clear();
        }
    }

    private int operation4452(BufferBuilder buffer1_2, long longValue2_2) {
        float floatValue4_5 = this.field14107.getValueRestored2128() * field14459;
        int intValue5 = 0;
        for (Particles.NestedType568 value7_2 : this.field14127) {
            float floatValue8_6 = (float) (longValue2_2 - value7_2.field14579) / (float) value7_2.field14580;
            if (!(floatValue8_6 >= 1.0F)) {
                Vec3d position9_2 = value7_2.operation4503(floatValue8_6);
                if (RecoveredType305.operation2808(position9_2.x, position9_2.y, position9_2.z, 2.0F)) {
                    float floatValue10_8 = floatValue4_5 * (field14460 + floatValue8_6 * field14461) * field14462;
                    this.field14139.identity().rotateY(value7_2.field14583 * floatValue8_6).rotateX(value7_2.field14582 * floatValue8_6).rotateZ(value7_2.field14584 * floatValue8_6);
                    this.field14139.transform(this.field14140[0].set(-floatValue10_8, -floatValue10_8, -floatValue10_8));
                    this.field14139.transform(this.field14140[1].set(floatValue10_8, -floatValue10_8, -floatValue10_8));
                    this.field14139.transform(this.field14140[2].set(floatValue10_8, -floatValue10_8, floatValue10_8));
                    this.field14139.transform(this.field14140[3].set(-floatValue10_8, -floatValue10_8, floatValue10_8));
                    this.field14139.transform(this.field14140[4].set(0.0F, floatValue10_8, 0.0F));
                    int index11 = RecoveredType323.operation2922(this.operation4499(value7_2.field14581), this.operation4471(floatValue8_6));
                    for (byte byteValue12 = 0; byteValue12 < field14101.length; byteValue12 += 2) {
                        intValue5 += this.operation4437(buffer1_2, position9_2.x + this.field14140[field14101[byteValue12]].x, position9_2.y + this.field14140[field14101[byteValue12]].y, position9_2.z + this.field14140[field14101[byteValue12]].z, position9_2.x + this.field14140[field14101[byteValue12 + 1]].x, position9_2.y + this.field14140[field14101[byteValue12 + 1]].y, position9_2.z + this.field14140[field14101[byteValue12 + 1]].z, index11);
                    }
                }
            }
        }
        return intValue5;
    }

    private synchronized float[] operation4454() {
        if (this.field14146 != null) {
            return this.field14146;
        } else {
            float floatValue1_7 = field14523;
            float floatValue2_9 = field14524;
            float floatValue3_7 = field14525;
            float floatValue4_6 = field14526;
            float floatValue5_6 = field14527;
            float floatValue6_3 = (floatValue1_7 * floatValue1_7 - floatValue2_9 * floatValue2_9 + floatValue3_7 * floatValue3_7) / (2.0F * floatValue3_7);
            float floatValue7_3 = (float) Math.sqrt(Math.max(0.0F, floatValue1_7 * floatValue1_7 - floatValue6_3 * floatValue6_3));
            float floatValue8_7 = (float) Math.atan2(floatValue7_3, floatValue6_3);
            float floatValue9_7 = (float) Math.atan2(floatValue7_3, floatValue6_3 - floatValue3_7);
            byte byteValue10 = 18;
            byte byteValue11 = 3;
            float floatValue12_3 = (floatValue1_7 - floatValue6_3) * field14528;
            float floatValue13_2 = field14529 - 2.0F * floatValue8_7;
            float floatValue14 = field14530 - 2.0F * floatValue9_7;
            float[] floatValue15_2 = new float[byteValue10 + 1];
            float[] floatValue16_2 = new float[byteValue10 + 1];
            float[] floatValue17_2 = new float[byteValue10 + 1];
            float[] floatValue18_2 = new float[byteValue10 + 1];
            float[] floatValue19_3 = new float[byteValue10 + 1];
            float[] floatValue20_2 = new float[byteValue10 + 1];
            for (int index21 = 0; index21 <= byteValue10; index21++) {
                float floatValue22_2 = floatValue8_7 + floatValue13_2 / byteValue10 * index21;
                floatValue15_2[index21] = (float) Math.cos(floatValue22_2) * floatValue1_7 + floatValue12_3;
                floatValue16_2[index21] = (float) Math.sin(floatValue22_2) * floatValue1_7;
                floatValue17_2[index21] = floatValue5_6 + (floatValue4_6 - floatValue5_6) * (float) Math.sin((floatValue22_2 - floatValue8_7) / floatValue13_2 * field14531);
                float floatValue23_2 = floatValue9_7 + floatValue14 / byteValue10 * index21;
                floatValue18_2[index21] = (float) Math.cos(floatValue23_2) * floatValue2_9 + floatValue3_7 + floatValue12_3;
                floatValue19_3[index21] = (float) Math.sin(floatValue23_2) * floatValue2_9;
                floatValue20_2[index21] = floatValue5_6 + (floatValue4_6 - floatValue5_6) * (float) Math.sin((floatValue23_2 - floatValue9_7) / floatValue14 * field14532);
            }
            ArrayList list24 = new ArrayList(byteValue10 * 28 + 64);
            for (int index25 = 0; index25 < byteValue10; index25++) {
                list24.add(floatValue15_2[index25]);
                list24.add(floatValue16_2[index25]);
                list24.add(floatValue17_2[index25]);
                list24.add(floatValue15_2[index25 + 1]);
                list24.add(floatValue16_2[index25 + 1]);
                list24.add(floatValue17_2[index25 + 1]);
                list24.add(floatValue15_2[index25]);
                list24.add(floatValue16_2[index25]);
                list24.add(-floatValue17_2[index25]);
                list24.add(floatValue15_2[index25 + 1]);
                list24.add(floatValue16_2[index25 + 1]);
                list24.add(-floatValue17_2[index25 + 1]);
            }
            for (int index26 = 0; index26 < byteValue10; index26++) {
                list24.add(floatValue18_2[index26]);
                list24.add(floatValue19_3[index26]);
                list24.add(floatValue20_2[index26]);
                list24.add(floatValue18_2[index26 + 1]);
                list24.add(floatValue19_3[index26 + 1]);
                list24.add(floatValue20_2[index26 + 1]);
                list24.add(floatValue18_2[index26]);
                list24.add(floatValue19_3[index26]);
                list24.add(-floatValue20_2[index26]);
                list24.add(floatValue18_2[index26 + 1]);
                list24.add(floatValue19_3[index26 + 1]);
                list24.add(-floatValue20_2[index26 + 1]);
            }
            for (byte byteValue27 = 0; byteValue27 <= byteValue10; byteValue27 += byteValue11) {
                list24.add(floatValue15_2[byteValue27]);
                list24.add(floatValue16_2[byteValue27]);
                list24.add(floatValue17_2[byteValue27]);
                list24.add(floatValue15_2[byteValue27]);
                list24.add(floatValue16_2[byteValue27]);
                list24.add(-floatValue17_2[byteValue27]);
            }
            for (byte byteValue28 = byteValue11; byteValue28 < byteValue10; byteValue28 += byteValue11) {
                list24.add(floatValue18_2[byteValue28]);
                list24.add(floatValue19_3[byteValue28]);
                list24.add(floatValue20_2[byteValue28]);
                list24.add(floatValue18_2[byteValue28]);
                list24.add(floatValue19_3[byteValue28]);
                list24.add(-floatValue20_2[byteValue28]);
            }
            this.field14146 = new float[list24.size()];
            for (int index29 = 0; index29 < list24.size(); index29++) {
                this.field14146[index29] = (Float) list24.get(index29);
            }
            return this.field14146;
        }
    }

    private void operation4457(long longValue1_2) {
        Particles.NestedType570 value3_2;
        while ((value3_2 = this.field14135.poll()) != null) {
            if (this.field14119.isValueRestored1601() && this.field14120.operation3992() != 0) {
                for (int index4 = 0; index4 < Math.max(1, (int) this.field14121.getValueRestored2128()); index4++) {
                    ThreadLocalRandom value5_3 = ThreadLocalRandom.current();
                    if (this.field14133.size() < 200) {
                        this.field14133.add(new Particles.NestedType569(new Vec3d(value3_2.feetPos().x, value3_2.feetPos().y + value5_3.nextDouble() * value3_2.heightBlocks(), value3_2.feetPos().z), new Vec3d(value5_3.nextDouble(field14329, field14330) * field14331, value5_3.nextDouble(field14332, field14333) * field14334, value5_3.nextDouble(field14335, field14336) * field14337), longValue1_2, field14338, false, value5_3.nextInt(360), this.field14120.operation3984().get(value5_3.nextInt(this.field14120.operation3992())), this.field14122.getValueRestored2128() * field14339));
                    }
                }
            }
        }
    }

    private Particles.NestedType568 operation4458(Vec3d position1, double doubleValue2_2, double doubleValue4_2, long longValue6_2, float floatValue8, float floatValue9, float floatValue10) {
        ThreadLocalRandom value11_2 = ThreadLocalRandom.current();
        double doubleValue12_3 = value11_2.nextDouble() * field14316 * field14317;
        double doubleValue14_2 = doubleValue2_2 + value11_2.nextDouble() * (doubleValue4_2 - doubleValue2_2);
        double doubleValue16_2 = value11_2.nextDouble() * field14318 * field14319;
        double doubleValue18_2 = Math.acos(field14320 * value11_2.nextDouble() - 1.0);
        double doubleValue20 = field14321 + value11_2.nextDouble() * field14322;
        return new Particles.NestedType568(position1.add(Math.cos(doubleValue12_3) * doubleValue14_2, 1.0 + value11_2.nextDouble(-this.field14110.getValueRestored2128(), this.field14110.getValueRestored2128()), Math.sin(doubleValue12_3) * doubleValue14_2), doubleValue12_3, longValue6_2, this.operation4498(this.field14106.getValueRestored2128()), value11_2.nextInt(180), (value11_2.nextFloat() - field14323) * floatValue8, (value11_2.nextFloat() - field14324) * floatValue9, (value11_2.nextFloat() - field14325) * floatValue10, Math.sin(doubleValue18_2) * Math.cos(doubleValue16_2) * doubleValue20, Math.cos(doubleValue18_2) * doubleValue20, Math.sin(doubleValue18_2) * Math.sin(doubleValue16_2) * doubleValue20);
    }

    public static Particles getInstance() {
        if (field14094 == null) {
            field14094 = new Particles();
        }
        return field14094;
    }

    private boolean operation4461(Vec3d position1_2) {
        if (DELUXE_CLIENT.getCameraEntity() == null) {
            return false;
        } else {
            Vec3d position2_4 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos();
            BlockHitResult value3_3 = DELUXE_CLIENT.world.raycast(new RaycastContext(position2_4, position1_2, ShapeType.COLLIDER, FluidHandling.NONE, DELUXE_CLIENT.getCameraEntity()));
            if (value3_3.getType() == Type.BLOCK && value3_3.getPos().squaredDistanceTo(position2_4) < position1_2.squaredDistanceTo(position2_4) - field14277) {
                return false;
            } else {
                return DELUXE_CLIENT.player.getBoundingBox().expand(field14278).raycast(position2_4, position1_2).isPresent() ? false : DELUXE_CLIENT.world.getOtherEntities(DELUXE_CLIENT.getCameraEntity(), DELUXE_CLIENT.getCameraEntity().getBoundingBox().stretch(position1_2.subtract(position2_4)).expand(field14279), value2x -> value2x.getBoundingBox().expand(field14533).raycast(position2_4, position1_2).isPresent()).isEmpty();
            }
        }
    }

    private void operation4466(MatrixStack matrices1_2, float floatValue2_3, long longValue3) {
        boolean flag5 = this.field14111.getValueRestored2128() > 0.0F && this.field14119.isValueRestored1601() && !this.field14133.isEmpty();
        boolean flag6_3 = this.field14111.getValueRestored2128() > 0.0F && this.field14104.operation3994(field14376) && !this.field14134.isEmpty();
        boolean flag7_2 = this.field14111.getValueRestored2128() > 0.0F && (this.field14104.operation3994(field14377) && !this.field14126.isEmpty() || this.field14104.operation3994(field14378) && !this.field14127.isEmpty() || this.field14104.operation3994(field14379) && !this.field14128.isEmpty() || this.field14104.operation3994(field14380) && !this.field14129.isEmpty() || this.field14104.operation3994(field14381) && !this.field14130.isEmpty() || this.field14104.operation3994(field14382) && !this.field14131.isEmpty());
        if (flag6_3 || flag7_2 || flag5) {
            Quaternionf value8_2 = new Quaternionf(DELUXE_CLIENT.gameRenderer.getCamera().getRotation()).rotateY(field14383);
            Vector3f position9_3 = new Vector3f();
            BufferBuilder buffer10 = new BufferBuilder(this.operation4481(), DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            int intValue11_3 = 0;
            if (flag7_2) {
                if (this.field14104.operation3994(field14384)) {
                    intValue11_3 += this.operation4488(this.field14126, this.field14107.getValueRestored2128() * field14385, false, buffer10, value8_2, position9_3, longValue3);
                }
                if (this.field14104.operation3994(field14386)) {
                    intValue11_3 += this.operation4488(this.field14127, this.field14107.getValueRestored2128() * field14387, false, buffer10, value8_2, position9_3, longValue3);
                }
                if (this.field14104.operation3994(field14388)) {
                    intValue11_3 += this.operation4488(this.field14128, this.field14107.getValueRestored2128() * 2.0F, true, buffer10, value8_2, position9_3, longValue3);
                }
                if (this.field14104.operation3994(field14389)) {
                    intValue11_3 += this.operation4488(this.field14129, this.field14107.getValueRestored2128() * field14390, false, buffer10, value8_2, position9_3, longValue3);
                }
                if (this.field14104.operation3994(field14391)) {
                    intValue11_3 += this.operation4488(this.field14130, this.field14107.getValueRestored2128() * field14392, false, buffer10, value8_2, position9_3, longValue3);
                }
                if (this.field14104.operation3994(field14393)) {
                    intValue11_3 += this.operation4488(this.field14131, this.field14107.getValueRestored2128() * field14394, false, buffer10, value8_2, position9_3, longValue3);
                }
            }
            if (flag5) {
                intValue11_3 += this.operation4470(this.field14133, this.field14122.getValueRestored2128() / field14395, floatValue2_3, buffer10, value8_2, position9_3, longValue3);
            }
            if (flag6_3) {
                intValue11_3 += this.operation4470(this.field14134, this.field14115.getValueRestored2128(), floatValue2_3, buffer10, value8_2, position9_3, longValue3);
            }
            this.operation4479(field14396, matrices1_2, buffer10, intValue11_3);
        }
    }

    private static void operation4467(HashMap<String, Particles.NestedType567> map0, float floatValue1, float floatValue2_4, float floatValue3_3, float floatValue4_2, float floatValue5_3, float floatValue6, float floatValue7, float floatValue8_2, float floatValue9_2) {
        int intValue10_2 = Math.round(floatValue1 * field14516);
        int intValue11_4 = Math.round(floatValue2_4 * field14517);
        int intValue12 = Math.round(floatValue3_3 * field14518);
        int intValue13 = Math.round(floatValue4_2 * field14519);
        int intValue14_2 = Math.round(floatValue5_3 * field14520);
        int intValue15 = Math.round(floatValue6 * field14521);
        boolean flag16 = intValue10_2 != intValue13 ? intValue10_2 > intValue13 : (intValue11_4 != intValue14_2 ? intValue11_4 > intValue14_2 : intValue12 > intValue15);
        String text17 = flag16 ? intValue13 + "," + intValue14_2 + "," + intValue15 + "|" + intValue10_2 + "," + intValue11_4 + "," + intValue12 : intValue10_2 + "," + intValue11_4 + "," + intValue12 + "|" + intValue13 + "," + intValue14_2 + "," + intValue15;
        Particles.NestedType567 value18_2 = (Particles.NestedType567) map0.get(text17);
        if (value18_2 == null) {
            map0.put(text17, new Particles.NestedType567(floatValue1, floatValue2_4, floatValue3_3, floatValue4_2, floatValue5_3, floatValue6, floatValue7, floatValue8_2, floatValue9_2));
        } else {
            value18_2.field14566++;
            if (Math.abs(value18_2.field14563 * floatValue7 + value18_2.field14564 * floatValue8_2 + value18_2.field14565 * floatValue9_2) < field14522) {
                value18_2.field14567 = false;
            }
        }
    }

    private void operation4468(BufferBuilder buffer1_3, Quaternionf value2_2, Vector3f position3, double doubleValue4_3, double doubleValue6_2, double doubleValue8_2, float floatValue10_2, int intValue11) {
        Vec3d position12 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos();
        double doubleValue13_2 = doubleValue4_3 - position12.x;
        double doubleValue15_2 = doubleValue6_2 - position12.y;
        double doubleValue17 = doubleValue8_2 - position12.z;
        value2_2.transform(position3.set(-floatValue10_2, -floatValue10_2, 0.0F));
        buffer1_3.vertex((float) (doubleValue13_2 + position3.x), (float) (doubleValue15_2 + position3.y), (float) (doubleValue17 + position3.z)).texture(0.0F, 0.0F).color(intValue11);
        value2_2.transform(position3.set(-floatValue10_2, floatValue10_2, 0.0F));
        buffer1_3.vertex((float) (doubleValue13_2 + position3.x), (float) (doubleValue15_2 + position3.y), (float) (doubleValue17 + position3.z)).texture(0.0F, 1.0F).color(intValue11);
        value2_2.transform(position3.set(floatValue10_2, floatValue10_2, 0.0F));
        buffer1_3.vertex((float) (doubleValue13_2 + position3.x), (float) (doubleValue15_2 + position3.y), (float) (doubleValue17 + position3.z)).texture(1.0F, 1.0F).color(intValue11);
        value2_2.transform(position3.set(floatValue10_2, -floatValue10_2, 0.0F));
        buffer1_3.vertex((float) (doubleValue13_2 + position3.x), (float) (doubleValue15_2 + position3.y), (float) (doubleValue17 + position3.z)).texture(1.0F, 0.0F).color(intValue11);
    }

    private String operation4469(String text1_2) {
        return switch(text1_2) {
            case field14399 ->
                field14403;
            case field14400 ->
                field14404;
            case field14401 ->
                field14405;
            case field14402 ->
                field14406;
            default ->
                field14407;
        };
    }

    private int operation4470(ArrayList<Particles.NestedType569> list1_2, float floatValue2_5, float floatValue3_4, BufferBuilder buffer4, Quaternionf value5, Vector3f position6, long longValue7) {
        byte byteValue9 = 0;
        for (Particles.NestedType569 value11_3 : list1_2) {
            float floatValue12_4 = value11_3.operation4505(longValue7);
            if (!(floatValue12_4 <= 0.0F)) {
                Vec3d position13 = value11_3.field14599.lerp(value11_3.field14598, floatValue3_4);
                if (RecoveredType305.operation2808(position13.x, position13.y, position13.z, 2.0F)) {
                    int index14 = this.operation4499(value11_3.field14604);
                    float floatValue15_3 = field14419 + field14420 * MathHelper.sin(value11_3.field14604 + value11_3.operation4504(longValue7) * field14421);
                    this.operation4468(buffer4, value5, position6, position13.x, position13.y, position13.z, floatValue2_5 * field14422 * floatValue15_3, RecoveredType323.operation2922(index14, floatValue12_4 * field14423 * this.field14111.getValueRestored2128()));
                    this.operation4468(buffer4, value5, position6, position13.x, position13.y, position13.z, floatValue2_5 * field14424 * floatValue15_3, RecoveredType323.operation2922(index14, floatValue12_4 * field14425 * Math.min(1.0F, this.field14111.getValueRestored2128())));
                    byteValue9 += 2;
                }
            }
        }
        return byteValue9;
    }

    private float operation4471(float floatValue1_2) {
        if (floatValue1_2 < field14472) {
            return floatValue1_2 / field14473;
        } else {
            return floatValue1_2 > field14474 ? Math.max(0.0F, (1.0F - floatValue1_2) / field14475) : 1.0F;
        }
    }

    private synchronized float[] operation4473() {
        if (this.field14151) {
            return this.field14147;
        } else {
            this.field14151 = true;
            InputStream value1_2 = Particles.class.getResourceAsStream(field14483);
            if (value1_2 == null) {
                return null;
            } else {
                try (BufferedReader buffer2_3 = new BufferedReader(new InputStreamReader(value1_2, StandardCharsets.UTF_8))) {
                    ArrayList list3 = new ArrayList();
                    HashMap map4 = new HashMap();
                    float floatValue5_7 = Float.POSITIVE_INFINITY;
                    float floatValue6_4 = Float.POSITIVE_INFINITY;
                    float floatValue7_4 = Float.POSITIVE_INFINITY;
                    float floatValue8_8 = Float.NEGATIVE_INFINITY;
                    float floatValue9_8 = Float.NEGATIVE_INFINITY;
                    float floatValue10_9 = Float.NEGATIVE_INFINITY;
                    String text11;
                    while ((text11 = buffer2_3.readLine()) != null) {
                        text11 = text11.trim();
                        if (text11.startsWith(field14484)) {
                            String[] text12 = text11.split(field14485);
                            Vector3f position13_2 = new Vector3f(Float.parseFloat(text12[1]), -Float.parseFloat(text12[2]), Float.parseFloat(text12[3]));
                            list3.add(position13_2);
                            floatValue5_7 = Math.min(floatValue5_7, position13_2.x);
                            floatValue8_8 = Math.max(floatValue8_8, position13_2.x);
                            floatValue6_4 = Math.min(floatValue6_4, position13_2.y);
                            floatValue9_8 = Math.max(floatValue9_8, position13_2.y);
                            floatValue7_4 = Math.min(floatValue7_4, position13_2.z);
                            floatValue10_9 = Math.max(floatValue10_9, position13_2.z);
                        } else if (text11.startsWith(field14486)) {
                            String[] text24 = text11.split(field14487);
                            Vector3f position26 = (Vector3f) list3.get(Integer.parseInt(text24[1].split(field14488)[0]) - 1);
                            Vector3f position14 = (Vector3f) list3.get(Integer.parseInt(text24[2].split(field14489)[0]) - 1);
                            Vector3f position15 = (Vector3f) list3.get(Integer.parseInt(text24[3].split(field14490)[0]) - 1);
                            float floatValue16_3 = (position14.y - position26.y) * (position15.z - position26.z) - (position14.z - position26.z) * (position15.y - position26.y);
                            float floatValue17_3 = (position14.z - position26.z) * (position15.x - position26.x) - (position14.x - position26.x) * (position15.z - position26.z);
                            float floatValue18_3 = (position14.x - position26.x) * (position15.y - position26.y) - (position14.y - position26.y) * (position15.x - position26.x);
                            float floatValue19_4 = (float) Math.sqrt(floatValue16_3 * floatValue16_3 + floatValue17_3 * floatValue17_3 + floatValue18_3 * floatValue18_3);
                            if (!(floatValue19_4 < field14491)) {
                                operation4467(map4, position26.x, position26.y, position26.z, position14.x, position14.y, position14.z, floatValue16_3 / floatValue19_4, floatValue17_3 / floatValue19_4, floatValue18_3 / floatValue19_4);
                                operation4467(map4, position14.x, position14.y, position14.z, position15.x, position15.y, position15.z, floatValue16_3 / floatValue19_4, floatValue17_3 / floatValue19_4, floatValue18_3 / floatValue19_4);
                                operation4467(map4, position15.x, position15.y, position15.z, position26.x, position26.y, position26.z, floatValue16_3 / floatValue19_4, floatValue17_3 / floatValue19_4, floatValue18_3 / floatValue19_4);
                            }
                        }
                    }
                    float floatValue25_2 = (floatValue5_7 + floatValue8_8) * field14492;
                    float floatValue27_2 = (floatValue6_4 + floatValue9_8) * field14493;
                    float floatValue28_2 = (floatValue7_4 + floatValue10_9) * field14494;
                    float floatValue29_3 = Math.max(floatValue8_8 - floatValue5_7, Math.max(floatValue9_8 - floatValue6_4, floatValue10_9 - floatValue7_4)) > field14495 ? 1.0F / Math.max(floatValue8_8 - floatValue5_7, Math.max(floatValue9_8 - floatValue6_4, floatValue10_9 - floatValue7_4)) : 1.0F;
                    ArrayList list30 = new ArrayList(map4.size() * 6);
                    for (Particles.NestedType567 value33 : (Iterable<Particles.NestedType567>) (Iterable<?>) (map4.values())) {
                        if (value33.field14566 == 1 || !value33.field14567) {
                            list30.add((value33.field14557 - floatValue25_2) * floatValue29_3);
                            list30.add((value33.field14558 - floatValue27_2) * floatValue29_3);
                            list30.add((value33.field14559 - floatValue28_2) * floatValue29_3);
                            list30.add((value33.field14560 - floatValue25_2) * floatValue29_3);
                            list30.add((value33.field14561 - floatValue27_2) * floatValue29_3);
                            list30.add((value33.field14562 - floatValue28_2) * floatValue29_3);
                        }
                    }
                    this.field14147 = new float[list30.size()];
                    for (int index32 = 0; index32 < list30.size(); index32++) {
                        this.field14147[index32] = (Float) list30.get(index32);
                    }
                } catch (Exception exception22) {
                    this.field14147 = null;
                }
                return this.field14147;
            }
        }
    }

    private void operation4474(ArrayList<Particles.NestedType569> list1_3) {
        Vec3d position2_5 = DELUXE_CLIENT.player.getEntityPos().subtract(DELUXE_CLIENT.player.lastRenderX, DELUXE_CLIENT.player.lastRenderY, DELUXE_CLIENT.player.lastRenderZ);
        for (Particles.NestedType569 value4_3 : list1_3) {
            double doubleValue5_2 = MathHelper.clamp(value4_3.field14598.x, DELUXE_CLIENT.player.getBoundingBox().minX, DELUXE_CLIENT.player.getBoundingBox().maxX);
            double doubleValue7_2 = MathHelper.clamp(value4_3.field14598.y, DELUXE_CLIENT.player.getBoundingBox().minY, DELUXE_CLIENT.player.getBoundingBox().maxY);
            double doubleValue9_2 = MathHelper.clamp(value4_3.field14598.z, DELUXE_CLIENT.player.getBoundingBox().minZ, DELUXE_CLIENT.player.getBoundingBox().maxZ);
            Vec3d position11 = value4_3.field14598.subtract(doubleValue5_2, doubleValue7_2, doubleValue9_2);
            double doubleValue12_4 = position11.lengthSquared();
            if (!(doubleValue12_4 >= value4_3.field14607 * value4_3.field14607)) {
                double doubleValue14_3 = Math.sqrt(Math.max(doubleValue12_4, field14366));
                Vec3d position16 = doubleValue14_3 < field14367 ? value4_3.field14598.subtract(DELUXE_CLIENT.player.getEntityPos()) : position11.multiply(1.0 / doubleValue14_3);
                position16 = position16.lengthSquared() < field14368 ? new Vec3d(0.0, 1.0, 0.0) : position16.normalize();
                value4_3.field14598 = value4_3.field14598.add(position16.multiply(value4_3.field14607 - doubleValue14_3 + field14369));
                value4_3.field14600 = value4_3.field14600.add(position16.multiply(field14370 + Math.min(position2_5.length() * field14371, field14372))).add(position2_5.x * field14373, Math.max(position2_5.y * field14374, 0.0), position2_5.z * field14375);
            }
        }
    }

    private void operation4476(ArrayList<Particles.NestedType568> list1_4, Vec3d position2, double doubleValue3, double doubleValue5, long longValue7_2, int intValue9, float floatValue10_3, float floatValue11, float floatValue12) {
        while (list1_4.size() > intValue9) {
            list1_4.remove(0);
        }
        while (list1_4.size() < intValue9) {
            list1_4.add(this.operation4458(position2, doubleValue3, doubleValue5, longValue7_2, floatValue10_3, floatValue11, floatValue12));
        }
    }

    private void operation4477(long longValue1_3) {
        ThreadLocalRandom value3_4 = ThreadLocalRandom.current();
        double doubleValue4_5 = Math.min(this.field14116.getValueRestored2128(), this.field14117.getValueRestored2128());
        double doubleValue6_4 = doubleValue4_5 + value3_4.nextDouble() * Math.max(field14340, this.field14117.getValueRestored2128() - doubleValue4_5);
        double doubleValue8_3 = Math.toRadians(DELUXE_CLIENT.player.getYaw() + value3_4.nextDouble(field14341, field14342));
        double doubleValue10_2 = DELUXE_CLIENT.player.getX() - Math.sin(doubleValue8_3) * doubleValue6_4;
        double doubleValue12_5 = DELUXE_CLIENT.player.getZ() + Math.cos(doubleValue8_3) * doubleValue6_4;
        if (this.field14112.operation5067(field14343)) {
            BlockPos value16 = DELUXE_CLIENT.world.getTopPosition(net.minecraft.world.Heightmap.Type.MOTION_BLOCKING, BlockPos.ofFloored(doubleValue10_2, DELUXE_CLIENT.player.getY(), doubleValue12_5));
            Vec3d position15_2 = new Vec3d(doubleValue10_2 + value3_4.nextDouble(), value16.getY() + value3_4.nextDouble(field14344, field14345), doubleValue12_5 + value3_4.nextDouble());
            if (RecoveredType305.operation2806(position15_2, 1.0F, 1.0F) != null) {
                this.field14134.add(new Particles.NestedType569(position15_2, new Vec3d(value3_4.nextDouble(field14346, field14347), value3_4.nextDouble(field14348, field14349), value3_4.nextDouble(field14350, field14351)), longValue1_3, field14352, true, value3_4.nextInt(360), this.field14113.operation3992() == 0 ? field14353 : this.field14113.operation3984().get(value3_4.nextInt(this.field14113.operation3992())), this.field14115.getValueRestored2128() * field14354));
            }
        } else {
            Vec3d position14_2 = new Vec3d(doubleValue10_2, DELUXE_CLIENT.player.getY() + value3_4.nextDouble(1.0, Math.max(field14355, (double) this.field14118.getValueRestored2128())), doubleValue12_5);
            if (RecoveredType305.operation2806(position14_2, 1.0F, 1.0F) != null) {
                this.field14134.add(new Particles.NestedType569(position14_2, Vec3d.ZERO, longValue1_3, field14356, false, value3_4.nextInt(360), this.field14113.operation3992() == 0 ? field14357 : this.field14113.operation3984().get(value3_4.nextInt(this.field14113.operation3992())), this.field14115.getValueRestored2128() * field14358));
            }
        }
    }

    private void operation4479(String text1_3, MatrixStack matrices2, BufferBuilder buffer3, int intValue4) {
        BuiltBuffer buffer5_3 = buffer3.endNullable();
        if (buffer5_3 != null) {
            BuiltBuffer buffer6 = buffer5_3;
            label91: {
                try {
                    if (intValue4 != 0 && DELUXE_CLIENT.getTextureManager().getTexture(Identifier.of(TEXT_DELUXE, text1_3)).getGlTextureView() != null && DELUXE_CLIENT.getFramebuffer() != null && DELUXE_CLIENT.getFramebuffer().getColorAttachmentView() != null) {
                        GpuBuffer buffer7_2 = this.field14137.get(text1_3);
                        if (buffer7_2 != null && !buffer7_2.isClosed() && buffer7_2.size() >= buffer5_3.getBuffer().remaining()) {
                            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer7_2.slice(0L, buffer5_3.getBuffer().remaining()), buffer5_3.getBuffer());
                        } else {
                            if (buffer7_2 != null && !buffer7_2.isClosed()) {
                                buffer7_2.close();
                            }
                            buffer7_2 = RenderSystem.getDevice().createBuffer(() -> "deluxe_particles_" + text1_3, 40, buffer5_3.getBuffer());
                            this.field14137.put(text1_3, buffer7_2);
                        }
                        GpuBufferSlice buffer8 = RenderSystem.getDynamicUniforms().write(matrices2.peek().getPositionMatrix(), field14095, field14096, field14097);
                        RenderPass value9 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_PARTICLES, DELUXE_CLIENT.getFramebuffer().getColorAttachmentView(), OptionalInt.empty(), RecoveredType242.operation4673(), OptionalDouble.empty());
                        try {
                            value9.setPipeline(field14098);
                            value9.bindTexture(TEXT_SAMPLER0, DELUXE_CLIENT.getTextureManager().getTexture(Identifier.of(TEXT_DELUXE_2, text1_3)).getGlTextureView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                            value9.setUniform(TEXT_DYNAMICTRANSFORMS, buffer8);
                            value9.setUniform(TEXT_PROJECTION, RenderSystem.getProjectionMatrixBuffer());
                            value9.setVertexBuffer(0, buffer7_2);
                            value9.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(intValue4 * 6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                            value9.drawIndexed(0, 0, intValue4 * 6, 1);
                        } catch (Throwable exception14) {
                            if (value9 != null) {
                                try {
                                    value9.close();
                                } catch (Throwable exception13) {
                                    exception14.addSuppressed(exception13);
                                }
                            }
                            throw exception14;
                        }
                        if (value9 != null) {
                            value9.close();
                        }
                        break label91;
                    }
                } catch (Throwable exception15) {
                    if (buffer5_3 != null) {
                        try {
                            buffer6.close();
                        } catch (Throwable exception12) {
                            exception15.addSuppressed(exception12);
                        }
                    }
                    throw exception15;
                }
                if (buffer5_3 != null) {
                    buffer5_3.close();
                }
                return;
            }
            if (buffer5_3 != null) {
                buffer5_3.close();
            }
        }
    }

    private void operation4480(long longValue1_4) {
        this.field14126.removeIf(value2_3 -> longValue1_4 - value2_3.field14579 > value2_3.field14580);
        this.field14127.removeIf(value2_4 -> longValue1_4 - value2_4.field14579 > value2_4.field14580);
        this.field14128.removeIf(value2_5 -> longValue1_4 - value2_5.field14579 > value2_5.field14580);
        this.field14129.removeIf(value2_6 -> longValue1_4 - value2_6.field14579 > value2_6.field14580);
        this.field14130.removeIf(value2_7 -> longValue1_4 - value2_7.field14579 > value2_7.field14580);
        this.field14131.removeIf(value2_8 -> longValue1_4 - value2_8.field14579 > value2_8.field14580);
        this.field14132.removeIf(value2_9 -> longValue1_4 - value2_9.field14579 > value2_9.field14580);
    }

    private BufferAllocator operation4481() {
        if (this.field14153 == null) {
            this.field14153 = new BufferAllocator(field14398);
        }
        CloseableBuffer buffer1_5 = this.field14153.getAllocated();
        if (buffer1_5 != null) {
            buffer1_5.close();
        }
        return this.field14153;
    }

    private synchronized float[] operation4483() {
        if (this.field14149) {
            return this.field14144;
        } else {
            this.field14149 = true;
            this.field14144 = this.operation4448(field14482, 0.0F, true);
            return this.field14144;
        }
    }

    private synchronized float[] operation4484() {
        if (this.field14148) {
            return this.field14143;
        } else {
            this.field14148 = true;
            this.field14143 = this.operation4448(field14480, field14481, false);
            return this.field14143;
        }
    }

    private int operation4488(ArrayList<Particles.NestedType568> list1_5, float floatValue2_6, boolean flag3_2, BufferBuilder buffer4_2, Quaternionf value5_2, Vector3f position6_2, long longValue7_3) {
        byte byteValue9_2 = 0;
        for (Particles.NestedType568 value11_4 : list1_5) {
            float floatValue12_5 = (float) (longValue7_3 - value11_4.field14579) / (float) value11_4.field14580;
            if (!(floatValue12_5 >= 1.0F)) {
                Vec3d position13_3 = flag3_2 ? value11_4.operation4502(floatValue12_5) : value11_4.operation4503(floatValue12_5);
                if (RecoveredType305.operation2808(position13_3.x, position13_3.y, position13_3.z, 2.0F)) {
                    int index14_2 = this.operation4499(value11_4.field14581);
                    float floatValue15_4 = field14408 + field14409 * MathHelper.sin((float) value11_4.field14578 * field14410 + floatValue12_5 * field14411);
                    this.operation4468(buffer4_2, value5_2, position6_2, position13_3.x, position13_3.y, position13_3.z, floatValue2_6 * (field14412 + floatValue12_5 * field14413) * floatValue15_4, RecoveredType323.operation2922(index14_2, this.operation4471(floatValue12_5) * field14414 * this.field14111.getValueRestored2128()));
                    this.operation4468(buffer4_2, value5_2, position6_2, position13_3.x, position13_3.y, position13_3.z, floatValue2_6 * field14415 * (field14416 + floatValue12_5 * field14417) * floatValue15_4, RecoveredType323.operation2922(index14_2, this.operation4471(floatValue12_5) * field14418 * Math.min(1.0F, this.field14111.getValueRestored2128())));
                    byteValue9_2 += 2;
                }
            }
        }
        return byteValue9_2;
    }

    private int operation4489(ArrayList<Particles.NestedType568> list1_6, float[] floatValue2_7, float floatValue3_5, float floatValue4_3, float floatValue5_4, boolean flag6_2, BufferBuilder buffer7, long longValue8) {
        if (floatValue2_7 != null && floatValue2_7.length != 0) {
            float floatValue10_10 = this.field14107.getValueRestored2128() * floatValue3_5;
            int intValue11_5 = 0;
            for (Particles.NestedType568 value13_2 : list1_6) {
                float floatValue14_2 = (float) (longValue8 - value13_2.field14579) / (float) value13_2.field14580;
                if (!(floatValue14_2 >= 1.0F)) {
                    Vec3d position15_3 = flag6_2 ? value13_2.operation4502(floatValue14_2) : value13_2.operation4503(floatValue14_2);
                    if (RecoveredType305.operation2808(position15_3.x, position15_3.y, position15_3.z, 2.0F)) {
                        float floatValue16_4 = floatValue10_10 * (floatValue4_3 + floatValue14_2 * floatValue5_4);
                        this.field14139.identity().rotateY(value13_2.field14583 * floatValue14_2).rotateX(value13_2.field14582 * floatValue14_2).rotateZ(value13_2.field14584 * floatValue14_2);
                        int index17_3 = RecoveredType323.operation2922(this.operation4499(value13_2.field14581), this.operation4471(floatValue14_2));
                        for (byte byteValue18 = 0; byteValue18 < floatValue2_7.length; byteValue18 += 6) {
                            this.field14139.transform(this.field14141.set(floatValue2_7[byteValue18] * floatValue16_4, floatValue2_7[byteValue18 + 1] * floatValue16_4, floatValue2_7[byteValue18 + 2] * floatValue16_4));
                            this.field14139.transform(this.field14142.set(floatValue2_7[byteValue18 + 3] * floatValue16_4, floatValue2_7[byteValue18 + 4] * floatValue16_4, floatValue2_7[byteValue18 + 5] * floatValue16_4));
                            intValue11_5 += this.operation4437(buffer7, position15_3.x + this.field14141.x, position15_3.y + this.field14141.y, position15_3.z + this.field14141.z, position15_3.x + this.field14142.x, position15_3.y + this.field14142.y, position15_3.z + this.field14142.z, index17_3);
                        }
                    }
                }
            }
            return intValue11_5;
        } else {
            return 0;
        }
    }

    private Particles() {
        this.field14154 = new int[field14159.length];
        this.field14155 = new ArrayList<>();
        this.field14156 = value1x -> {
            if (value1x.operation1876() && value1x.getField4685() instanceof HandSwingC2SPacket && this.field14119.isValueRestored1601()) {
                if (DELUXE_CLIENT.crosshairTarget instanceof EntityHitResult entity2 && entity2.getEntity() instanceof LivingEntity entity3 && entity2.getEntity() != DELUXE_CLIENT.player) {
                    if (!this.field14123.isValueRestored1601() || this.operation4493()) {
                        this.field14135.add(new Particles.NestedType570(entity3.getEntityPos(), entity3.getHeight()));
                    }
                }
            }
        };
        this.field14157 = value1x_2 -> {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
                long timestamp2 = System.currentTimeMillis();
                this.operation4457(timestamp2);
                this.field14133.removeIf(value2x_2 -> value2x_2.operation4506(timestamp2) || !RecoveredType305.operation2800(value2x_2.field14598, 1.0F, 1.0F));
                if (this.field14104.operation3994(field14535)) {
                    this.field14134.removeIf(value3 -> value3.operation4506(timestamp2) || value3.field14598.distanceTo(DELUXE_CLIENT.player.getEntityPos()) > this.field14117.getValueRestored2128() + field14537 || !RecoveredType305.operation2800(value3.field14598, 1.0F, 1.0F));
                    for (int index4_2 = 0; index4_2 < (int) this.field14114.getValueRestored2128() && this.field14134.size() < (int) this.field14114.getValueRestored2128(); index4_2++) {
                        this.operation4477(timestamp2);
                    }
                } else {
                    this.field14134.clear();
                }
                for (Particles.NestedType569 value5_4 : this.field14133) {
                    value5_4.operation4507();
                }
                for (Particles.NestedType569 value8_3 : this.field14134) {
                    value8_3.operation4507();
                }
                this.operation4451();
                this.operation4474(this.field14133);
                if (this.field14104.operation3994(field14536)) {
                    this.operation4474(this.field14134);
                }
            }
        };
        this.field14158 = value1x_3 -> {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
                long timestamp2_2 = System.currentTimeMillis();
                this.operation4480(timestamp2_2);
                this.operation4444(timestamp2_2);
                this.operation4466(value1x_3.getField16375(), value1x_3.getField16376(), timestamp2_2);
                this.operation4449(this.field14133, this.field14120, this.field14122.getValueRestored2128(), value1x_3.getField16375(), value1x_3.getField16376(), timestamp2_2);
                if (this.field14104.operation3994(field14534)) {
                    this.operation4449(this.field14134, this.field14113, this.field14115.getValueRestored2128(), value1x_3.getField16375(), value1x_3.getField16376(), timestamp2_2);
                }
                this.operation4442(value1x_3.getField16375(), timestamp2_2);
            }
        };
        this.field14104 = this.addSetting(new RecoveredType197(field14160, field14161, new String[] { field14162, field14163, field14164, field14165, field14166, field14167, field14168, field14169 }, field14170));
        this.field14105 = this.addSetting(new RecoveredType2(field14171, field14172, field14173, 1.0, field14174, 1.0));
        this.field14106 = this.addSetting(new RecoveredType2(field14175, field14176, field14177, field14178, field14179, field14180));
        this.field14107 = this.addSetting(new RecoveredType2(field14181, field14182, field14183, field14184, field14185, field14186));
        this.field14108 = this.addSetting(new RecoveredType2(field14187, field14188, field14189, field14190, field14191, field14192));
        this.field14109 = this.addSetting(new RecoveredType2(field14193, field14194, field14195, 1.0, field14196, field14197));
        this.field14110 = this.addSetting(new RecoveredType2(field14198, field14199, field14200, field14201, field14202, field14203));
        this.field14111 = this.addSetting(new RecoveredType2(field14204, field14205, 1.0, 0.0, field14206, field14207));
        this.addSetting(new SeparatorSetting(field14208));
        this.field14112 = this.addSetting(new RecoveredType311(field14209, field14210, field14211, field14212, field14213));
        this.field14113 = this.addSetting(new RecoveredType197(field14214, field14215, new String[] { field14216, field14217, field14218, field14219, field14220 }, field14221));
        this.field14114 = this.addSetting(new RecoveredType2(field14222, field14223, field14224, field14225, field14226, field14227));
        this.field14115 = this.addSetting(new RecoveredType2(field14228, field14229, field14230, field14231, field14232, field14233));
        this.field14116 = this.addSetting(new RecoveredType2(field14234, field14235, field14236, 1.0, field14237, 1.0));
        this.field14117 = this.addSetting(new RecoveredType2(field14238, field14239, field14240, field14241, field14242, 1.0));
        this.field14118 = this.addSetting(new RecoveredType2(field14243, field14244, field14245, field14246, field14247, field14248));
        this.addSetting(new SeparatorSetting(field14249));
        this.field14119 = this.addSetting(new BooleanSetting(field14250, field14251, false));
        this.field14120 = this.addSetting(new RecoveredType197(field14252, field14253, new String[] { field14254, field14255, field14256, field14257, field14258 }, field14259));
        this.field14121 = this.addSetting(new RecoveredType2(field14260, field14261, field14262, 1.0, field14263, 1.0));
        this.field14122 = this.addSetting(new RecoveredType2(field14264, field14265, field14266, field14267, field14268, field14269));
        this.field14123 = this.addSetting(new BooleanSetting(field14270, field14271, false));
        this.addSetting(new SeparatorSetting(field14272));
        this.field14124 = this.addSetting(new BooleanSetting(field14273, field14274, false));
        this.field14125 = this.addSetting(new ColorSetting(field14275, field14276));
        this.field14111.operation3277(() -> this.field14104.operation3992() > 0 || this.field14119.isValueRestored1601());
        this.field14112.operation3277(() -> this.field14104.operation3994(field14545));
        this.field14113.operation3277(() -> this.field14104.operation3994(field14544));
        this.field14114.operation3277(() -> this.field14104.operation3994(field14543));
        this.field14115.operation3277(() -> this.field14104.operation3994(field14542));
        this.field14116.operation3277(() -> this.field14104.operation3994(field14541));
        this.field14117.operation3277(() -> this.field14104.operation3994(field14540));
        this.field14118.operation3277(() -> this.field14104.operation3994(field14538) && this.field14112.operation5067(field14539));
        this.field14120.operation3277(() -> this.field14119.isValueRestored1601());
        this.field14121.operation3277(() -> this.field14119.isValueRestored1601());
        this.field14122.operation3277(() -> this.field14119.isValueRestored1601());
        this.field14123.operation3277(() -> this.field14119.isValueRestored1601());
        this.field14125.operation3277(() -> this.field14124.isValueRestored1601());
        for (int index1_2 = 0; index1_2 < 8; index1_2++) {
            this.field14140[index1_2] = new Vector3f();
        }
    }

    private synchronized float[] operation4491() {
        if (this.field14150) {
            return this.field14145;
        } else {
            this.field14150 = true;
            InputStream value1_3 = Particles.class.getResourceAsStream(field14508);
            if (value1_3 == null) {
                return null;
            } else {
                try {
                    JsonObject value2_10 = JsonParser.parseString(new String(value1_3.readAllBytes(), StandardCharsets.UTF_8)).getAsJsonObject();
                    String text3 = value2_10.getAsJsonArray(TEXT_BUFFERS).get(0).getAsJsonObject().get(TEXT_URI).getAsString();
                    ByteBuffer buffer4_3 = ByteBuffer.wrap(Base64.getDecoder().decode(text3.substring(text3.indexOf(44) + 1))).order(ByteOrder.LITTLE_ENDIAN);
                    JsonArray value5_5 = value2_10.getAsJsonArray(TEXT_BUFFERVIEWS);
                    int[] intValue6_2 = new int[value5_5.size()];
                    for (int index7 = 0; index7 < value5_5.size(); index7++) {
                        intValue6_2[index7] = value5_5.get(index7).getAsJsonObject().has(TEXT_BYTEOFFSET) ? value5_5.get(index7).getAsJsonObject().get(TEXT_BYTEOFFSET_2).getAsInt() : 0;
                    }
                    JsonArray value48 = value2_10.getAsJsonArray(TEXT_ACCESSORS);
                    int[] intValue8_4 = new int[value48.size()];
                    int[] intValue9_2 = new int[value48.size()];
                    int[] intValue10_3 = new int[value48.size()];
                    int[] intValue11_6 = new int[value48.size()];
                    for (int index12_3 = 0; index12_3 < value48.size(); index12_3++) {
                        JsonObject value13_3 = value48.get(index12_3).getAsJsonObject();
                        intValue8_4[index12_3] = value13_3.get(TEXT_BUFFERVIEW).getAsInt();
                        intValue9_2[index12_3] = value13_3.get(TEXT_COMPONENTTYPE).getAsInt();
                        intValue10_3[index12_3] = value13_3.get(TEXT_COUNT).getAsInt();
                        intValue11_6[index12_3] = value13_3.has(TEXT_BYTEOFFSET_3) ? value13_3.get(TEXT_BYTEOFFSET_4).getAsInt() : 0;
                    }
                    JsonArray value49 = value2_10.getAsJsonArray(TEXT_NODES);
                    float[][] floatValue50 = new float[value49.size()][3];
                    boolean[] flag14 = new boolean[value49.size()];
                    JsonArray value15 = value2_10.getAsJsonArray(TEXT_SCENES).get(value2_10.has(TEXT_SCENE) ? value2_10.get(TEXT_SCENE_2).getAsInt() : 0).getAsJsonObject().getAsJsonArray(TEXT_NODES_2);
                    for (int index16_3 = 0; index16_3 < value15.size(); index16_3++) {
                        operation4445(value49, value15.get(index16_3).getAsInt(), 0.0F, 0.0F, 0.0F, floatValue50, flag14);
                    }
                    JsonArray value51 = value2_10.getAsJsonArray(TEXT_MESHES);
                    int[] intValue17 = new int[value51.size()];
                    int[] intValue18 = new int[value51.size()];
                    for (int index19 = 0; index19 < value51.size(); index19++) {
                        JsonObject value20 = value51.get(index19).getAsJsonObject().getAsJsonArray(TEXT_PRIMITIVES).get(0).getAsJsonObject();
                        intValue17[index19] = value20.getAsJsonObject(TEXT_ATTRIBUTES).get(TEXT_POSITION).getAsInt();
                        intValue18[index19] = value20.get(TEXT_INDICES).getAsInt();
                    }
                    HashMap map52 = new HashMap();
                    float floatValue53 = Float.POSITIVE_INFINITY;
                    float floatValue21_2 = Float.POSITIVE_INFINITY;
                    float floatValue22_3 = Float.POSITIVE_INFINITY;
                    float floatValue23_3 = Float.NEGATIVE_INFINITY;
                    float floatValue24_2 = Float.NEGATIVE_INFINITY;
                    float floatValue25_3 = Float.NEGATIVE_INFINITY;
                    for (int index26_2 = 0; index26_2 < value49.size(); index26_2++) {
                        JsonObject value27 = value49.get(index26_2).getAsJsonObject();
                        if (value27.has(TEXT_MESH)) {
                            int index28 = value27.get(TEXT_MESH_2).getAsInt();
                            int index29_2 = intValue6_2[intValue8_4[intValue17[index28]]] + intValue11_6[intValue17[index28]];
                            float[] floatValue30_2 = new float[intValue10_3[intValue17[index28]] * 3];
                            for (int index31 = 0; index31 < intValue10_3[intValue17[index28]]; index31++) {
                                floatValue30_2[index31 * 3] = buffer4_3.getFloat(index29_2 + index31 * 12) + floatValue50[index26_2][0];
                                floatValue30_2[index31 * 3 + 1] = buffer4_3.getFloat(index29_2 + index31 * 12 + 4) + floatValue50[index26_2][1];
                                floatValue30_2[index31 * 3 + 2] = buffer4_3.getFloat(index29_2 + index31 * 12 + 8) + floatValue50[index26_2][2];
                                floatValue53 = Math.min(floatValue53, floatValue30_2[index31 * 3]);
                                floatValue23_3 = Math.max(floatValue23_3, floatValue30_2[index31 * 3]);
                                floatValue21_2 = Math.min(floatValue21_2, floatValue30_2[index31 * 3 + 1]);
                                floatValue24_2 = Math.max(floatValue24_2, floatValue30_2[index31 * 3 + 1]);
                                floatValue22_3 = Math.min(floatValue22_3, floatValue30_2[index31 * 3 + 2]);
                                floatValue25_3 = Math.max(floatValue25_3, floatValue30_2[index31 * 3 + 2]);
                            }
                            int index59 = intValue6_2[intValue8_4[intValue18[index28]]] + intValue11_6[intValue18[index28]];
                            int[] index32_2 = new int[intValue10_3[intValue18[index28]]];
                            for (int index33 = 0; index33 < index32_2.length; index33++) {
                                if (intValue9_2[intValue18[index28]] == 5123) {
                                    index32_2[index33] = buffer4_3.getShort(index59 + index33 * 2) & field14509;
                                } else if (intValue9_2[intValue18[index28]] == 5125) {
                                    index32_2[index33] = buffer4_3.getInt(index59 + index33 * 4);
                                } else {
                                    index32_2[index33] = buffer4_3.get(index59 + index33) & 255;
                                }
                            }
                            for (byte byteValue63 = 0; byteValue63 + 2 < index32_2.length; byteValue63 += 3) {
                                float floatValue34_2 = floatValue30_2[index32_2[byteValue63] * 3];
                                float floatValue35 = floatValue30_2[index32_2[byteValue63] * 3 + 1];
                                float floatValue36_2 = floatValue30_2[index32_2[byteValue63] * 3 + 2];
                                float floatValue37 = floatValue30_2[index32_2[byteValue63 + 1] * 3];
                                float floatValue38 = floatValue30_2[index32_2[byteValue63 + 1] * 3 + 1];
                                float floatValue39_2 = floatValue30_2[index32_2[byteValue63 + 1] * 3 + 2];
                                float floatValue40 = floatValue30_2[index32_2[byteValue63 + 2] * 3];
                                float floatValue41 = floatValue30_2[index32_2[byteValue63 + 2] * 3 + 1];
                                float floatValue42 = floatValue30_2[index32_2[byteValue63 + 2] * 3 + 2];
                                float floatValue43 = (floatValue38 - floatValue35) * (floatValue42 - floatValue36_2) - (floatValue39_2 - floatValue36_2) * (floatValue41 - floatValue35);
                                float floatValue44 = (floatValue39_2 - floatValue36_2) * (floatValue40 - floatValue34_2) - (floatValue37 - floatValue34_2) * (floatValue42 - floatValue36_2);
                                float floatValue45 = (floatValue37 - floatValue34_2) * (floatValue41 - floatValue35) - (floatValue38 - floatValue35) * (floatValue40 - floatValue34_2);
                                float floatValue46 = (float) Math.sqrt(floatValue43 * floatValue43 + floatValue44 * floatValue44 + floatValue45 * floatValue45);
                                if (!(floatValue46 < field14510)) {
                                    operation4467(map52, floatValue34_2, floatValue35, floatValue36_2, floatValue37, floatValue38, floatValue39_2, floatValue43 / floatValue46, floatValue44 / floatValue46, floatValue45 / floatValue46);
                                    operation4467(map52, floatValue37, floatValue38, floatValue39_2, floatValue40, floatValue41, floatValue42, floatValue43 / floatValue46, floatValue44 / floatValue46, floatValue45 / floatValue46);
                                    operation4467(map52, floatValue40, floatValue41, floatValue42, floatValue34_2, floatValue35, floatValue36_2, floatValue43 / floatValue46, floatValue44 / floatValue46, floatValue45 / floatValue46);
                                }
                            }
                        }
                    }
                    float floatValue54 = (floatValue53 + floatValue23_3) * field14511;
                    float floatValue55 = (floatValue21_2 + floatValue24_2) * field14512;
                    float floatValue56 = (floatValue22_3 + floatValue25_3) * field14513;
                    float floatValue57 = Math.max(floatValue23_3 - floatValue53, Math.max(floatValue24_2 - floatValue21_2, floatValue25_3 - floatValue22_3)) > field14514 ? field14515 / Math.max(floatValue23_3 - floatValue53, Math.max(floatValue24_2 - floatValue21_2, floatValue25_3 - floatValue22_3)) : 1.0F;
                    ArrayList list58 = new ArrayList(map52.size() * 6);
                    for (Particles.NestedType567 value62 : (Iterable<Particles.NestedType567>) (Iterable<?>) (map52.values())) {
                        if (value62.field14566 == 1 || !value62.field14567) {
                            list58.add((value62.field14557 - floatValue54) * floatValue57);
                            list58.add((value62.field14558 - floatValue55) * floatValue57);
                            list58.add((value62.field14559 - floatValue56) * floatValue57);
                            list58.add((value62.field14560 - floatValue54) * floatValue57);
                            list58.add((value62.field14561 - floatValue55) * floatValue57);
                            list58.add((value62.field14562 - floatValue56) * floatValue57);
                        }
                    }
                    this.field14145 = new float[list58.size()];
                    for (int index61 = 0; index61 < list58.size(); index61++) {
                        this.field14145[index61] = (Float) list58.get(index61);
                    }
                } catch (Exception exception47) {
                    this.field14145 = null;
                }
                return this.field14145;
            }
        }
    }

    private int operation4492(BufferBuilder buffer1_4, long longValue2_3) {
        float floatValue4_7 = this.field14107.getValueRestored2128() * field14455;
        int intValue5_2 = 0;
        for (Particles.NestedType568 value7_3 : this.field14126) {
            float floatValue8_9 = (float) (longValue2_3 - value7_3.field14579) / (float) value7_3.field14580;
            if (!(floatValue8_9 >= 1.0F)) {
                Vec3d position9_4 = value7_3.operation4503(floatValue8_9);
                if (RecoveredType305.operation2808(position9_4.x, position9_4.y, position9_4.z, 2.0F)) {
                    float floatValue10_11 = floatValue4_7 * (field14456 + floatValue8_9 * field14457) * field14458;
                    this.field14139.identity().rotateY(value7_3.field14583 * floatValue8_9).rotateX(value7_3.field14582 * floatValue8_9).rotateZ(value7_3.field14584 * floatValue8_9);
                    for (int index11_2 = 0; index11_2 < 8; index11_2++) {
                        this.field14139.transform(this.field14140[index11_2].set((index11_2 & 1) == 0 ? -floatValue10_11 : floatValue10_11, (index11_2 & 2) == 0 ? -floatValue10_11 : floatValue10_11, (index11_2 & 4) == 0 ? -floatValue10_11 : floatValue10_11));
                    }
                    int index13_2 = RecoveredType323.operation2922(this.operation4499(value7_3.field14581), this.operation4471(floatValue8_9));
                    for (byte byteValue12_2 = 0; byteValue12_2 < field14100.length; byteValue12_2 += 2) {
                        intValue5_2 += this.operation4437(buffer1_4, position9_4.x + this.field14140[field14100[byteValue12_2]].x, position9_4.y + this.field14140[field14100[byteValue12_2]].y, position9_4.z + this.field14140[field14100[byteValue12_2]].z, position9_4.x + this.field14140[field14100[byteValue12_2 + 1]].x, position9_4.y + this.field14140[field14100[byteValue12_2 + 1]].y, position9_4.z + this.field14140[field14100[byteValue12_2 + 1]].z, index13_2);
                    }
                }
            }
        }
        return intValue5_2;
    }

    private boolean operation4493() {
        return DELUXE_CLIENT.player != null && DELUXE_CLIENT.player.fallDistance > 0.0 && !DELUXE_CLIENT.player.isOnGround() && !DELUXE_CLIENT.player.isClimbing() && !DELUXE_CLIENT.player.isTouchingWater() && !DELUXE_CLIENT.player.hasVehicle() && !DELUXE_CLIENT.player.isSprinting();
    }

    private long operation4498(float floatValue1_3) {
        return Math.max(field14326, (long) Math.round(floatValue1_3 * (field14327 + ThreadLocalRandom.current().nextFloat() * field14328)));
    }

    private int operation4499(int intValue1_2) {
        return this.field14124.isValueRestored1601() ? this.field14125.getArgbRestored5027() : field14476 | RecoveredType133.operation1820((float) (System.currentTimeMillis() % field14477) / field14478 + intValue1_2 / field14479);
    }

    private void operation4501(MatrixStack matrices1_3, BufferBuilder buffer2, int intValue3) {
        BuiltBuffer buffer4_4 = buffer2.endNullable();
        if (buffer4_4 != null) {
            BuiltBuffer buffer5_4 = buffer4_4;
            label88: {
                try {
                    if (intValue3 != 0 && DELUXE_CLIENT.getFramebuffer() != null && DELUXE_CLIENT.getFramebuffer().getColorAttachmentView() != null) {
                        if (this.field14138 != null && !this.field14138.isClosed() && this.field14138.size() >= buffer4_4.getBuffer().remaining()) {
                            RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field14138.slice(0L, buffer4_4.getBuffer().remaining()), buffer4_4.getBuffer());
                        } else {
                            if (this.field14138 != null && !this.field14138.isClosed()) {
                                this.field14138.close();
                            }
                            this.field14138 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_PARTICLES_WIRES_2, 40, buffer4_4.getBuffer());
                        }
                        GpuBufferSlice buffer6_2 = RenderSystem.getDynamicUniforms().write(matrices1_3.peek().getPositionMatrix(), field14095, field14096, field14097);
                        RenderPass value7_4 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_PARTICLES_WIRES, DELUXE_CLIENT.getFramebuffer().getColorAttachmentView(), OptionalInt.empty(), RecoveredType242.operation4673(), OptionalDouble.empty());
                        try {
                            value7_4.setPipeline(field14099);
                            value7_4.setUniform(TEXT_DYNAMICTRANSFORMS_2, buffer6_2);
                            value7_4.setUniform(TEXT_PROJECTION_2, RenderSystem.getProjectionMatrixBuffer());
                            value7_4.setVertexBuffer(0, this.field14138);
                            value7_4.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(intValue3 * 6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                            value7_4.drawIndexed(0, 0, intValue3 * 6, 1);
                        } catch (Throwable exception12_2) {
                            if (value7_4 != null) {
                                try {
                                    value7_4.close();
                                } catch (Throwable exception11) {
                                    exception12_2.addSuppressed(exception11);
                                }
                            }
                            throw exception12_2;
                        }
                        if (value7_4 != null) {
                            value7_4.close();
                        }
                        break label88;
                    }
                } catch (Throwable exception13_2) {
                    if (buffer4_4 != null) {
                        try {
                            buffer5_4.close();
                        } catch (Throwable exception10) {
                            exception13_2.addSuppressed(exception10);
                        }
                    }
                    throw exception13_2;
                }
                if (buffer4_4 != null) {
                    buffer4_4.close();
                }
                return;
            }
            if (buffer4_4 != null) {
                buffer4_4.close();
            }
        }
    }

    private static final class NestedType567 {

        final float field14557;

        final float field14558;

        final float field14559;

        final float field14560;

        final float field14561;

        final float field14562;

        final float field14563;

        final float field14564;

        final float field14565;

        int field14566 = 1;

        boolean field14567 = true;

        NestedType567(float floatValue1_4, float floatValue2_8, float floatValue3_6, float floatValue4_4, float floatValue5_5, float floatValue6_2, float floatValue7_2, float floatValue8_3, float floatValue9_3) {
            this.field14557 = floatValue1_4;
            this.field14558 = floatValue2_8;
            this.field14559 = floatValue3_6;
            this.field14560 = floatValue4_4;
            this.field14561 = floatValue5_5;
            this.field14562 = floatValue6_2;
            this.field14563 = floatValue7_2;
            this.field14564 = floatValue8_3;
            this.field14565 = floatValue9_3;
        }
    }

    private static final class NestedType568 {

        final Vec3d field14577;

        final double field14578;

        final long field14579;

        final long field14580;

        final int field14581;

        final float field14582;

        final float field14583;

        final float field14584;

        final double field14585;

        final double field14586;

        final double field14587;

        private static final float field14588 = 7.0F;

        private static final float field14589 = 4.0F;

        private static final float field14590 = 0.6F;

        private static final float field14591 = 5.0F;

        private static final float field14592 = 3.0F;

        private static final float field14593 = 0.4F;

        private static final float field14594 = 0.6F;

        private static final float field14595 = 9.0F;

        private static final float field14596 = 5.0F;

        private static final float field14597 = 0.6F;

        NestedType568(Vec3d position1_3, double doubleValue2_3, long longValue4, long longValue6_3, int intValue8, float floatValue9_4, float floatValue10_4, float floatValue11_2, double doubleValue12_2, double doubleValue14, double doubleValue16) {
            this.field14577 = position1_3;
            this.field14578 = doubleValue2_3;
            this.field14579 = longValue4;
            this.field14580 = longValue6_3;
            this.field14581 = intValue8;
            this.field14582 = floatValue9_4;
            this.field14583 = floatValue10_4;
            this.field14584 = floatValue11_2;
            this.field14585 = doubleValue12_2;
            this.field14586 = doubleValue14;
            this.field14587 = doubleValue16;
        }

        Vec3d operation4502(float floatValue1_5) {
            return new Vec3d(this.field14577.x + MathHelper.sin((float) this.field14578 * field14588 + floatValue1_5 * field14589) * field14590, this.field14577.y + MathHelper.sin((float) this.field14578 * field14591 + floatValue1_5 * field14592) * field14593 + floatValue1_5 * field14594, this.field14577.z + MathHelper.cos((float) this.field14578 * field14595 + floatValue1_5 * field14596) * field14597);
        }

        Vec3d operation4503(float floatValue1_6) {
            return new Vec3d(this.field14577.x + this.field14585 * floatValue1_6, this.field14577.y + this.field14586 * floatValue1_6, this.field14577.z + this.field14587 * floatValue1_6);
        }
    }

    private static final class NestedType569 {

        Vec3d field14598;

        Vec3d field14599;

        Vec3d field14600;

        final long field14601;

        final long field14602;

        final boolean field14603;

        final int field14604;

        final String field14605;

        final int field14606;

        final float field14607;

        private static final double field14608 = -0.0045;

        private static final double field14609 = -0.8;

        private static final double field14610 = 0.82;

        private static final double field14611 = 0.012;

        private static final double field14612 = 0.028;

        private static final double field14613 = 0.82;

        private static final double field14614 = 0.42;

        private static final double field14615 = 0.999;

        private static final double field14616 = -0.7;

        private static final double field14617 = 0.999;

        private static final double field14618 = -0.8;

        private static final double field14619 = 0.996;

        private static final double field14620 = 0.5;

        private static final double field14621 = 0.005;

        private static final double field14622 = -0.5;

        private static final double field14623 = 0.5;

        private static final double field14624 = 0.5;

        private static final double field14625 = 0.005;

        private static final double field14626 = -0.5;

        private static final double field14627 = 0.5;

        private static final double field14628 = 0.5;

        private static final double field14629 = 0.005;

        private static final double field14630 = -0.5;

        private static final double field14631 = 0.5;

        private static final double field14632 = 0.999999;

        private static final double field14633 = 5.0E-5;

        private static final double field14634 = 0.999999;

        private static final long field14635 = 250L;

        private static final float field14636 = 250.0F;

        private static final long field14637 = 250L;

        private static final float field14638 = 250.0F;

        float operation4504(long longValue1_5) {
            return MathHelper.clamp((float) (longValue1_5 - this.field14601) / (float) this.field14602, 0.0F, 1.0F);
        }

        float operation4505(long longValue1_6) {
            long longValue3_3 = longValue1_6 - this.field14601;
            if (longValue3_3 >= this.field14602) {
                return 0.0F;
            } else if (longValue3_3 < field14635) {
                return (float) longValue3_3 / field14636;
            } else {
                return longValue3_3 >= this.field14602 - field14637 ? (float) (this.field14602 - longValue3_3) / field14638 : 1.0F;
            }
        }

        NestedType569(Vec3d position1_4, Vec3d position2_2, long longValue3_2, long longValue5, boolean flag7, int intValue8_2, String text9, float floatValue10_5) {
            this.field14598 = position1_4;
            this.field14599 = position1_4;
            this.field14600 = position2_2;
            this.field14601 = longValue3_2;
            this.field14602 = longValue5;
            this.field14603 = flag7;
            this.field14604 = intValue8_2;
            this.field14605 = text9;
            this.field14606 = Particles.operation4435(text9);
            this.field14607 = floatValue10_5;
        }

        boolean operation4506(long longValue1_7) {
            return longValue1_7 - this.field14601 >= this.field14602;
        }

        void operation4507() {
            this.field14599 = this.field14598;
            if (this.field14603) {
                this.field14600 = this.field14600.add(0.0, field14608, 0.0);
            }
            double doubleValue1 = this.field14598.x + this.field14600.x;
            double doubleValue3_2 = this.field14598.y + this.field14600.y;
            double doubleValue5_3 = this.field14598.z + this.field14600.z;
            if (!MinecraftAccess.DELUXE_CLIENT.world.getBlockState(BlockPos.ofFloored(this.field14598.x, this.field14598.y, doubleValue5_3)).getCollisionShape(MinecraftAccess.DELUXE_CLIENT.world, BlockPos.ofFloored(this.field14598.x, this.field14598.y, doubleValue5_3)).isEmpty()) {
                this.field14600 = new Vec3d(this.field14600.x, this.field14600.y, this.field14600.z * field14609);
            }
            if (!MinecraftAccess.DELUXE_CLIENT.world.getBlockState(BlockPos.ofFloored(this.field14598.x, doubleValue3_2, this.field14598.z)).getCollisionShape(MinecraftAccess.DELUXE_CLIENT.world, BlockPos.ofFloored(this.field14598.x, doubleValue3_2, this.field14598.z)).isEmpty()) {
                if (this.field14603 && this.field14600.y < 0.0) {
                    this.field14600 = this.field14600.lerp(new Vec3d(this.field14600.x * field14610, ThreadLocalRandom.current().nextDouble(field14611, field14612), this.field14600.z * field14613), field14614);
                } else {
                    this.field14600 = new Vec3d(this.field14600.x * field14615, this.field14600.y * field14616, this.field14600.z * field14617);
                }
            }
            if (!MinecraftAccess.DELUXE_CLIENT.world.getBlockState(BlockPos.ofFloored(doubleValue1, this.field14598.y, this.field14598.z)).getCollisionShape(MinecraftAccess.DELUXE_CLIENT.world, BlockPos.ofFloored(doubleValue1, this.field14598.y, this.field14598.z)).isEmpty()) {
                this.field14600 = new Vec3d(this.field14600.x * field14618, this.field14600.y, this.field14600.z);
            }
            if (this.field14603) {
                this.field14600 = this.field14600.multiply(field14619);
            } else {
                this.field14600 = new Vec3d(MathHelper.clamp(this.field14600.x + (ThreadLocalRandom.current().nextDouble() - field14620) * field14621, field14622, field14623), MathHelper.clamp(this.field14600.y + (ThreadLocalRandom.current().nextDouble() - field14624) * field14625, field14626, field14627), MathHelper.clamp(this.field14600.z + (ThreadLocalRandom.current().nextDouble() - field14628) * field14629, field14630, field14631));
            }
            this.field14598 = this.field14598.add(this.field14600);
            if (!this.field14603) {
                this.field14600 = new Vec3d(this.field14600.x / field14632, this.field14600.y - field14633, this.field14600.z / field14634);
            }
        }
    }

    private record NestedType570(Vec3d feetPos, float heightBlocks) {
    }

    private static final class NestedType571 {

        final float field14568;

        final float field14569;

        final float field14570;

        final float field14571;

        final float field14572;

        final float field14573;

        final int field14574;

        int field14575 = 1;

        boolean field14576 = true;

        NestedType571(Vector3f position1_5, Vector3f position2_3, int intValue3_2) {
            this.field14568 = position1_5.x;
            this.field14569 = position1_5.y;
            this.field14570 = position1_5.z;
            this.field14571 = position2_3.x;
            this.field14572 = position2_3.y;
            this.field14573 = position2_3.z;
            this.field14574 = intValue3_2;
        }
    }
}
