package client.modules.render;

import client.DeluxeClient;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.BooleanSetting;
import client.settings.RecoveredType2;
import client.settings.RecoveredType311;
import client.settings.ColorSetting;
import client.settings.SeparatorSetting;
import client.utils.RecoveredType293;
import client.utils.RecoveredType305;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Random;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryStack;

@ModuleInfo(name = "CustomWorld", description = "Насыщенность, освещение, время, погода и шейдерное небо.", category = Category.RENDER)
public final class CustomWorld extends Module {

    private static CustomWorld field8091;

    private static final RenderPipeline field8092 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(CustomWorld.field8386)).withVertexShader(DeluxeClient.operation994(CustomWorld.field8387)).withFragmentShader(DeluxeClient.operation994(CustomWorld.field8388)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).withUniform(CustomWorld.TEXT_SKYPARAMS_2, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field8093 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(CustomWorld.field8389)).withVertexShader(DeluxeClient.operation994(CustomWorld.field8390)).withFragmentShader(DeluxeClient.operation994(CustomWorld.field8391)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).withUniform(CustomWorld.TEXT_SKYPARAMS_3, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field8094 = operation2858(CustomWorld.TEXT_SKY_GALAXY);

    private static final RenderPipeline field8095 = operation2858(CustomWorld.TEXT_SKY_OVERCAST);

    private static final RenderPipeline field8096 = operation2858(CustomWorld.TEXT_SKY_PURPLE);

    private static final RenderPipeline field8097 = operation2858(CustomWorld.TEXT_SKY_RAYS);

    private static final RenderPipeline field8098 = operation2858(CustomWorld.TEXT_SKY_NORD);

    private static final RenderPipeline field8099 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(CustomWorld.field8392)).withVertexShader(DeluxeClient.operation994(CustomWorld.field8393)).withFragmentShader(DeluxeClient.operation994(CustomWorld.field8394)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withUniform(CustomWorld.TEXT_SKYPOSTPARAMS_7, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field8100 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(CustomWorld.field8395)).withVertexShader(DeluxeClient.operation994(CustomWorld.field8396)).withFragmentShader(DeluxeClient.operation994(CustomWorld.field8397)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(CustomWorld.TEXT_SAMPLER0_3).withUniform(CustomWorld.TEXT_SKYPOSTPARAMS_8, UniformType.UNIFORM_BUFFER).build();

    public RecoveredType2 field8101;

    public RecoveredType2 field8102;

    public RecoveredType2 field8103;

    public BooleanSetting field8104;

    public RecoveredType2 field8105;

    public RecoveredType311 field8106;

    public BooleanSetting field8107;

    public ColorSetting field8108;

    public RecoveredType311 field8109;

    public BooleanSetting field8110;

    public BooleanSetting field8111;

    public BooleanSetting field8112;

    public RecoveredType2 field8113;

    public RecoveredType2 field8114;

    public RecoveredType2 field8115;

    public RecoveredType2 field8116;

    public BooleanSetting field8117;

    public RecoveredType2 field8118;

    public BooleanSetting field8119;

    public ColorSetting field8120;

    public RecoveredType2 field8121;

    public RecoveredType2 field8122;

    public BooleanSetting field8123;

    public BooleanSetting field8124;

    public RecoveredType2 field8125;

    public RecoveredType2 field8126;

    public RecoveredType2 field8127;

    public RecoveredType2 field8128;

    public BooleanSetting field8129;

    public RecoveredType2 field8130;

    public RecoveredType2 field8131;

    public BooleanSetting field8132;

    public BooleanSetting field8133;

    public ColorSetting field8134;

    public BooleanSetting field8135;

    public RecoveredType311 field8136;

    public RecoveredType2 field8137;

    public ColorSetting field8138;

    public RecoveredType2 field8139;

    private static final int field8140 = 80;

    private static final RenderPipeline field8141 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(CustomWorld.field8398)).withVertexShader(Identifier.ofVanilla(CustomWorld.field8399)).withFragmentShader(Identifier.ofVanilla(CustomWorld.field8400)).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(CustomWorld.TEXT_SAMPLER0_4).build();

    private static final RenderLayer field8142 = RenderLayer.of(CustomWorld.TEXT_CUSTOM_WORLD_FOG, RenderSetup.builder(field8141).texture(CustomWorld.TEXT_SAMPLER0_5, DeluxeClient.operation994(CustomWorld.field8401)).expectedBufferSize(320 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize()).build());

    private final Immediate field8143 = VertexConsumerProvider.immediate(new BufferAllocator(320 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize()));

    private final float[] field8144 = new float[400];

    private final Quaternionf field8145 = new Quaternionf();

    private final Vector3f field8146 = new Vector3f();

    private float field8147;

    private static final RenderPipeline field8148 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(CustomWorld.field8402)).withVertexShader(DeluxeClient.operation994(CustomWorld.field8403)).withFragmentShader(DeluxeClient.operation994(CustomWorld.field8404)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(CustomWorld.TEXT_SAMPLER1_3).withUniform(CustomWorld.TEXT_SKYPOSTPARAMS_9, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field8149 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(CustomWorld.field8405)).withVertexShader(DeluxeClient.operation994(CustomWorld.field8406)).withFragmentShader(DeluxeClient.operation994(CustomWorld.field8407)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(CustomWorld.TEXT_SAMPLER0_6).withSampler(CustomWorld.TEXT_SAMPLER1_4).withUniform(CustomWorld.TEXT_SKYPOSTPARAMS_10, UniformType.UNIFORM_BUFFER).build();

    private final Matrix4f field8150;

    private SimpleFramebuffer field8151;

    private GpuBuffer field8152;

    private GpuBuffer field8153;

    public static final float[] field8154 = new float[] { CustomWorld.field8408, CustomWorld.field8409, CustomWorld.field8410 };

    private GpuBuffer field8155;

    private GpuBuffer field8156;

    private GpuBuffer field8157;

    private SimpleFramebuffer field8158;

    private static final String field8159 = "core/sky_post";

    private static final String TEXT_SKYPOSTPARAMS = "SkyPostParams";

    private static final String field8160 = "Дымка";

    private static final int field8161 = 16777215;

    private static final float field8162 = (float) Math.PI;

    private static final float field8163 = 0.03F;

    private static final float field8164 = 0.12F;

    private static final float field8165 = 255.0F;

    private static final float field8166 = 0.5F;

    private static final float field8167 = 1.42F;

    private static final float field8168 = -1.0F;

    private static final float field8169 = -1.0F;

    private static final float field8170 = -1.0F;

    private static final float field8171 = -1.0F;

    private static final long field8172 = 128L;

    private static final float field8173 = 255.0F;

    private static final float field8174 = 255.0F;

    private static final float field8175 = 255.0F;

    private static final float field8176 = 255.0F;

    private static final float field8177 = 0.3F;

    private static final long field8178 = 1000000L;

    private static final float field8179 = 1000.0F;

    private static final long field8180 = 128L;

    private static final String TEXT_DELUXE_HAZE_LAYER = "deluxe_haze_layer";

    private static final String TEXT_SAMPLER1 = "Sampler1";

    private static final String TEXT_SKYPOSTPARAMS_2 = "SkyPostParams";

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_SAMPLER1_2 = "Sampler1";

    private static final String TEXT_SKYPOSTPARAMS_3 = "SkyPostParams";

    private static final long field8181 = 42L;

    private static final float field8182 = 0.2F;

    private static final float field8183 = 0.95F;

    private static final float field8184 = (float) (Math.PI * 2);

    private static final float field8185 = 0.4F;

    private static final float field8186 = 0.4F;

    private static final float field8187 = 0.3F;

    private static final float field8188 = 0.5F;

    private static final float field8189 = 255.0F;

    private static final float field8190 = 255.0F;

    private static final float field8191 = 255.0F;

    private static final int field8192 = -16777216;

    private static final float field8193 = -1.0F;

    private static final String field8194 = "Насыщенность";

    private static final String field8195 = "Насыщенность цветов мира.";

    private static final double field8196 = 2.0;

    private static final double field8197 = 0.05;

    private static final String field8198 = "Освещение";

    private static final String field8199 = "Яркость освещения мира.";

    private static final double field8200 = 2.0;

    private static final double field8201 = 0.05;

    private static final String field8202 = "Туман";

    private static final String field8203 = "Туман";

    private static final String field8204 = "Свой туман вокруг игрока.";

    private static final String field8205 = "Тип тумана";

    private static final String field8206 = "Облака — объёмные клубы вокруг, Дымка — плотная пелена, съедающая даль.";

    private static final String field8207 = "Облака";

    private static final String field8208 = "Облака";

    private static final String field8209 = "Дымка";

    private static final String field8210 = "Дальность тумана";

    private static final String field8211 = "Дальность отрисовки тумана в блоках.";

    private static final double field8212 = 80.0;

    private static final double field8213 = 10.0;

    private static final double field8214 = 255.0;

    private static final double field8215 = 5.0;

    private static final String field8216 = "Цвет тумана";

    private static final String field8217 = "Цвет тумана.";

    private static final String field8218 = "Объём тумана";

    private static final String field8219 = "Плотность тумана.";

    private static final double field8220 = 0.3;

    private static final double field8221 = 0.05;

    private static final double field8222 = 0.05;

    private static final String field8223 = "Время и погода";

    private static final String field8224 = "Время суток";

    private static final String field8225 = "Время суток в тиках: 0 рассвет, 6000 полдень, 12000 закат, 18000 полночь. Сдвинь — время зафиксируется само.";

    private static final double field8226 = 6000.0;

    private static final double field8227 = 24000.0;

    private static final double field8228 = 100.0;

    private static final String field8229 = "Фиксировать время";

    private static final String field8230 = "Зафиксировать время суток слайдером.";

    private static final String field8231 = "Погода";

    private static final String field8232 = "Зафиксировать погоду.";

    private static final String field8233 = "Выкл";

    private static final String field8234 = "Выкл";

    private static final String field8235 = "Ясно";

    private static final String field8236 = "Дождь";

    private static final String field8237 = "Гроза";

    private static final String field8238 = "Снег";

    private static final String field8239 = "Свой цвет осадков";

    private static final String field8240 = "Красить дождь и снег своим цветом.";

    private static final String field8241 = "Цвет осадков";

    private static final String field8242 = "Цвет дождя и снега.";

    private static final String field8243 = "Небо и осадки";

    private static final String field8244 = "Шейдерное небо";

    private static final String field8245 = "Заменить небо шейдером.";

    private static final String field8246 = "Выкл";

    private static final String field8247 = "Выкл";

    private static final String field8248 = "Плазма";

    private static final String field8249 = "Космос";

    private static final String field8250 = "Галактика";

    private static final String field8251 = "Пасмурно";

    private static final String field8252 = "Фиолетовый";

    private static final String field8253 = "Аврора";

    private static final String field8254 = "Сияние";

    private static final String field8255 = "Норд";

    private static final String field8256 = "Сила неба";

    private static final String field8257 = "Насколько плотно шейдер неба закрашивает мир.";

    private static final double field8258 = 0.65;

    private static final double field8259 = 0.05;

    private static final double field8260 = 0.05;

    private static final String field8261 = "Шейдерный дождь";

    private static final String field8262 = "Заменить дождь шейдером.";

    private static final String field8263 = "Дождь";

    private static final String field8264 = "Дождь в мире";

    private static final String field8265 = "Капли на камере и брызги по земле.";

    private static final String field8266 = "Только в дождь";

    private static final String field8267 = "Показывать только когда идёт дождь и над головой открытое небо.";

    private static final String field8268 = "Струи дождя";

    private static final String field8269 = "Сила падающих струй дождя в воздухе.";

    private static final double field8270 = 0.7;

    private static final double field8271 = 0.05;

    private static final String field8272 = "Плотность дождя";

    private static final String field8273 = "Сколько струй в воздухе.";

    private static final double field8274 = 0.1;

    private static final double field8275 = 2.0;

    private static final double field8276 = 0.05;

    private static final String field8277 = "Скорость дождя";

    private static final String field8278 = "Скорость падения и наклон струй.";

    private static final double field8279 = 0.3;

    private static final double field8280 = 2.0;

    private static final double field8281 = 0.05;

    private static final String field8282 = "Длина струй";

    private static final String field8283 = "Во сколько раз струя вытягивается вдоль падения.";

    private static final double field8284 = 10.0;

    private static final double field8285 = 24.0;

    private static final double field8286 = 0.5;

    private static final String field8287 = "Скрыть ванильный дождь";

    private static final String field8288 = "Убрать ванильные полосы дождя, оставив только шейдерные.";

    private static final String field8289 = "Капли на экране";

    private static final String field8290 = "Сила капель на камере.";

    private static final double field8291 = 0.6;

    private static final double field8292 = 0.05;

    private static final String field8293 = "Брызги на земле";

    private static final String field8294 = "Сила брызг по горизонтальным поверхностям.";

    private static final double field8295 = 0.6;

    private static final double field8296 = 0.05;

    private static final String field8297 = "Учитывать крышу";

    private static final String field8298 = "Не брызгать под крышей и в помещениях.";

    private static final String field8299 = "Свой цвет дождя";

    private static final String field8300 = "Использовать свой цвет вместо цвета горизонта.";

    private static final String field8301 = "Цвет дождя";

    private static final String field8302 = "Цвет капель и брызг.";

    private static final String field8303 = "Мокрый мир";

    private static final String field8304 = "Мокрые поверхности";

    private static final String field8305 = "Мокрые блики и экранные отражения на поверхностях.";

    private static final String field8306 = "Только под дождём";

    private static final String field8307 = "Сила эффекта следует за уровнем дождя.";

    private static final String field8308 = "Влажность";

    private static final String field8309 = "Насколько поверхности выглядят мокрыми.";

    private static final double field8310 = 0.6;

    private static final double field8311 = 0.05;

    private static final String field8312 = "Отражения";

    private static final String field8313 = "Сила экранных отражений.";

    private static final double field8314 = 0.7;

    private static final double field8315 = 0.05;

    private static final String field8316 = "Блик";

    private static final String field8317 = "Сила солнечного блика на мокрой поверхности.";

    private static final double field8318 = 0.5;

    private static final double field8319 = 2.0;

    private static final double field8320 = 0.05;

    private static final String field8321 = "Рябь";

    private static final String field8322 = "Рябь по лужам.";

    private static final double field8323 = 0.35;

    private static final double field8324 = 0.05;

    private static final String field8325 = "Только пол";

    private static final String field8326 = "Мочить только горизонтальные поверхности.";

    private static final String field8327 = "Отражать небо";

    private static final String field8328 = "Насколько промахнувшийся луч берёт цвет неба с экрана.";

    private static final double field8329 = 0.8;

    private static final double field8330 = 0.05;

    private static final String field8331 = "Свой цвет отражений";

    private static final String field8332 = "Использовать свой цвет вместо цвета горизонта.";

    private static final String field8333 = "Цвет отражений";

    private static final String field8334 = "Цвет отражений там, где луч не попал в геометрию.";

    private static final String field8335 = "Толщина попадания";

    private static final String field8336 = "Допуск толщины геометрии при попадании луча.";

    private static final double field8337 = 0.6;

    private static final double field8338 = 0.1;

    private static final double field8339 = 3.0;

    private static final double field8340 = 0.1;

    private static final String field8341 = "Дальность отражений";

    private static final String field8342 = "Максимальная длина луча отражения в блоках.";

    private static final double field8343 = 24.0;

    private static final double field8344 = 4.0;

    private static final double field8345 = 96.0;

    private static final String field8346 = "Галактика";

    private static final String field8347 = "Пасмурно";

    private static final String field8348 = "Фиолетовый";

    private static final String field8349 = "Аврора";

    private static final String field8350 = "Сияние";

    private static final String field8351 = "Норд";

    private static final String field8352 = "Выкл";

    private static final float field8353 = -1.0F;

    private static final float field8354 = -1.0F;

    private static final float field8355 = -1.0F;

    private static final float field8356 = -1.0F;

    private static final String field8357 = "Аврора";

    private static final String field8358 = "Плазма";

    private static final String field8359 = "Космос";

    private static final long field8360 = 128L;

    private static final float field8361 = 255.0F;

    private static final float field8362 = 255.0F;

    private static final float field8363 = 255.0F;

    private static final String field8364 = "Фиолетовый";

    private static final float field8365 = 0.5F;

    private static final float field8366 = 255.0F;

    private static final float field8367 = 255.0F;

    private static final float field8368 = 255.0F;

    private static final float field8369 = 0.46F;

    private static final long field8370 = 100000L;

    private static final float field8371 = 1000.0F;

    private static final long field8372 = 128L;

    private static final String field8373 = "Аврора";

    private static final String TEXT_DELUXE_SKY_AURORA_LAYER = "deluxe_sky_aurora_layer";

    private static final String TEXT_SKYPOSTPARAMS_4 = "SkyPostParams";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_SKYPOSTPARAMS_5 = "SkyPostParams";

    private static final String field8374 = "Галактика";

    private static final String field8375 = "Пасмурно";

    private static final String field8376 = "Сияние";

    private static final String field8377 = "Норд";

    private static final String TEXT_SKYPOSTPARAMS_6 = "SkyPostParams";

    private static final long field8378 = 96L;

    private static final float field8379 = 255.0F;

    private static final float field8380 = 255.0F;

    private static final float field8381 = 255.0F;

    private static final long field8382 = 1000000L;

    private static final float field8383 = 1000.0F;

    private static final long field8384 = 96L;

    private static final String field8385 = "Космос";

    private static final String TEXT_SKYPARAMS = "SkyParams";

    private static final String TEXT_DELUXE_SKY = "deluxe_sky";

    private static final String TEXT_DELUXE_SKY_PARAMS = "deluxe_sky_params";

    private static final String TEXT_DELUXE_SKY_POST = "deluxe_sky_post";

    private static final String TEXT_DELUXE_SKY_AURORA = "deluxe_sky_aurora";

    private static final String TEXT_DELUXE_SKY_AURORA_LAYER_2 = "deluxe_sky_aurora_layer";

    private static final String TEXT_DELUXE_SKY_POST_PARAMS = "deluxe_sky_post_params";

    private static final String TEXT_DELUXE_SKY_QUAD = "deluxe_sky_quad";

    private static final String TEXT_DELUXE_HAZE_BLIT = "deluxe_haze_blit";

    private static final String TEXT_DELUXE_HAZE = "deluxe_haze";

    private static final String TEXT_DELUXE_HAZE_PARAMS = "deluxe_haze_params";

    private static final String TEXT_DELUXE_HAZE_QUAD = "deluxe_haze_quad";

    private static final String field8386 = "pipeline/sky_plasma";

    private static final String field8387 = "core/sky";

    private static final String field8388 = "core/plasma";

    private static final String TEXT_SKYPARAMS_2 = "SkyParams";

    private static final String field8389 = "pipeline/sky_space";

    private static final String field8390 = "core/sky";

    private static final String field8391 = "core/space";

    private static final String TEXT_SKYPARAMS_3 = "SkyParams";

    private static final String TEXT_SKY_GALAXY = "sky_galaxy";

    private static final String TEXT_SKY_OVERCAST = "sky_overcast";

    private static final String TEXT_SKY_PURPLE = "sky_purple";

    private static final String TEXT_SKY_RAYS = "sky_rays";

    private static final String TEXT_SKY_NORD = "sky_nord";

    private static final String field8392 = "pipeline/sky_aurora_layer";

    private static final String field8393 = "core/sky_post";

    private static final String field8394 = "core/sky_aurora_layer";

    private static final String TEXT_SKYPOSTPARAMS_7 = "SkyPostParams";

    private static final String field8395 = "pipeline/sky_aurora";

    private static final String field8396 = "core/sky_post";

    private static final String field8397 = "core/sky_aurora";

    private static final String TEXT_SAMPLER0_3 = "Sampler0";

    private static final String TEXT_SKYPOSTPARAMS_8 = "SkyPostParams";

    private static final String field8398 = "pipeline/custom_world_fog";

    private static final String field8399 = "core/position_tex_color";

    private static final String field8400 = "core/position_tex_color";

    private static final String TEXT_SAMPLER0_4 = "Sampler0";

    private static final String TEXT_CUSTOM_WORLD_FOG = "custom_world_fog";

    private static final String TEXT_SAMPLER0_5 = "Sampler0";

    private static final String field8401 = "textures/glow.png";

    private static final String field8402 = "pipeline/haze";

    private static final String field8403 = "core/sky_post";

    private static final String field8404 = "core/haze";

    private static final String TEXT_SAMPLER1_3 = "Sampler1";

    private static final String TEXT_SKYPOSTPARAMS_9 = "SkyPostParams";

    private static final String field8405 = "pipeline/haze_blit";

    private static final String field8406 = "core/sky_post";

    private static final String field8407 = "core/haze_blit";

    private static final String TEXT_SAMPLER0_6 = "Sampler0";

    private static final String TEXT_SAMPLER1_4 = "Sampler1";

    private static final String TEXT_SKYPOSTPARAMS_10 = "SkyPostParams";

    private static final float field8408 = 0.45F;

    private static final float field8409 = 0.6F;

    private static final float field8410 = 0.9F;

    private void operation2848(float floatValue1) {
        Random value2_5 = new Random(field8181);
        float floatValue3 = floatValue1 * field8182;
        float floatValue4_2 = floatValue1 * field8183;
        for (int index5 = 0; index5 < 80; index5++) {
            float floatValue6_2 = floatValue3 + value2_5.nextFloat() * (floatValue4_2 - floatValue3);
            float floatValue7_2 = value2_5.nextFloat() * field8184;
            int index8 = index5 * 5;
            this.field8144[index8] = MathHelper.sin(floatValue7_2) * floatValue6_2;
            this.field8144[index8 + 1] = (value2_5.nextFloat() - field8185) * floatValue1 * field8186;
            this.field8144[index8 + 2] = MathHelper.cos(floatValue7_2) * floatValue6_2;
            this.field8144[index8 + 3] = floatValue1 * (field8187 + value2_5.nextFloat() * field8188);
            this.field8144[index8 + 4] = (floatValue6_2 - floatValue3) / (floatValue4_2 - floatValue3);
        }
        this.field8147 = floatValue1;
    }

    public static int operation2851() {
        int intValue0 = Math.round(Math.min(Math.max(field8154[0], 0.0F), 1.0F) * field8189);
        int intValue1 = Math.round(Math.min(Math.max(field8154[1], 0.0F), 1.0F) * field8190);
        int intValue2 = Math.round(Math.min(Math.max(field8154[2], 0.0F), 1.0F) * field8191);
        return field8192 | intValue0 << 16 | intValue1 << 8 | intValue2;
    }

    public void operation2856(Matrix4f value1, Matrix4f value2) {
        if (!this.operation2892()) {
            this.operation2867();
        } else {
            Framebuffer value3 = DELUXE_CLIENT.getFramebuffer();
            if (value3 != null && value3.getColorAttachmentView() != null && value3.getDepthAttachmentView() != null && value3.textureWidth > 0 && value3.textureHeight > 0) {
                if (this.field8155 == null || this.field8155.isClosed()) {
                    BufferAllocator buffer4 = new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize());
                    try {
                        BufferBuilder buffer5 = new BufferBuilder(buffer4, DrawMode.QUADS, VertexFormats.POSITION);
                        buffer5.vertex(field8353, field8354, 0.0F);
                        buffer5.vertex(field8355, 1.0F, 0.0F);
                        buffer5.vertex(1.0F, 1.0F, 0.0F);
                        buffer5.vertex(1.0F, field8356, 0.0F);
                        BuiltBuffer buffer6 = buffer5.end();
                        try {
                            this.field8155 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_SKY_QUAD, 32, buffer6.getBuffer());
                        } catch (Throwable exception23) {
                            if (buffer6 != null) {
                                try {
                                    buffer6.close();
                                } catch (Throwable exception16) {
                                    exception23.addSuppressed(exception16);
                                }
                            }
                            throw exception23;
                        }
                        if (buffer6 != null) {
                            buffer6.close();
                        }
                    } catch (Throwable exception24) {
                        try {
                            buffer4.close();
                        } catch (Throwable exception15) {
                            exception24.addSuppressed(exception15);
                        }
                        throw exception24;
                    }
                    buffer4.close();
                }
                if (this.field8158 != null && !this.field8109.operation5067(field8357)) {
                    this.field8158.delete();
                    this.field8158 = null;
                }
                if (!this.field8109.operation5067(field8358) && !this.field8109.operation5067(field8359)) {
                    if (this.field8157 == null || this.field8157.isClosed()) {
                        this.field8157 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_SKY_POST_PARAMS, 136, field8360);
                    }
                    MemoryStack value27 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer31 = value27.calloc(128);
                        new Matrix4f(value2).mul(value1).invert().get(0, buffer31);
                        buffer31.putFloat(64, (RecoveredType293.field16524 >> 16 & 0xFF) / field8361);
                        buffer31.putFloat(68, (RecoveredType293.field16524 >> 8 & 0xFF) / field8362);
                        buffer31.putFloat(72, (RecoveredType293.field16524 & 0xFF) / field8363);
                        buffer31.putFloat(76, this.field8109.operation5067(field8364) ? 1.0F : field8365);
                        buffer31.putFloat(80, (RecoveredType293.field16526 >> 16 & 0xFF) / field8366);
                        buffer31.putFloat(84, (RecoveredType293.field16526 >> 8 & 0xFF) / field8367);
                        buffer31.putFloat(88, (RecoveredType293.field16526 & 0xFF) / field8368);
                        buffer31.putFloat(92, field8369);
                        buffer31.putFloat(96, (float) (System.currentTimeMillis() % field8370) / field8371);
                        buffer31.putFloat(100, this.field8103.getValueRestored2128());
                        buffer31.putFloat(104, (float) value3.textureWidth / value3.textureHeight);
                        buffer31.putFloat(108, value3.textureHeight);
                        buffer31.putFloat(112, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
                        buffer31.putFloat(116, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y);
                        buffer31.putFloat(120, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field8157.slice(0L, field8372), buffer31);
                    } catch (Throwable exception22) {
                        if (value27 != null) {
                            try {
                                value27.close();
                            } catch (Throwable exception14) {
                                exception22.addSuppressed(exception14);
                            }
                        }
                        throw exception22;
                    }
                    if (value27 != null) {
                        value27.close();
                    }
                    if (this.field8109.operation5067(field8373)) {
                        int intValue29 = Math.max(1, value3.textureWidth / 2);
                        int intValue32 = Math.max(1, value3.textureHeight / 2);
                        if (this.field8158 == null) {
                            this.field8158 = new SimpleFramebuffer(TEXT_DELUXE_SKY_AURORA_LAYER, intValue29, intValue32, false);
                        }
                        if (this.field8158.textureWidth != intValue29 || this.field8158.textureHeight != intValue32) {
                            this.field8158.resize(intValue29, intValue32);
                        }
                        RenderPass value33 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_SKY_AURORA_LAYER_2, this.field8158.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                        try {
                            value33.setPipeline(field8099);
                            value33.setUniform(TEXT_SKYPOSTPARAMS_4, this.field8157);
                            value33.setVertexBuffer(0, this.field8155);
                            value33.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                            value33.drawIndexed(0, 0, 6, 1);
                        } catch (Throwable exception21) {
                            if (value33 != null) {
                                try {
                                    value33.close();
                                } catch (Throwable exception13) {
                                    exception21.addSuppressed(exception13);
                                }
                            }
                            throw exception21;
                        }
                        if (value33 != null) {
                            value33.close();
                        }
                        value33 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_SKY_AURORA, value3.getColorAttachmentView(), OptionalInt.empty(), value3.getDepthAttachmentView(), OptionalDouble.empty());
                        try {
                            value33.setPipeline(field8100);
                            value33.bindTexture(TEXT_SAMPLER0_2, this.field8158.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                            value33.setUniform(TEXT_SKYPOSTPARAMS_5, this.field8157);
                            value33.setVertexBuffer(0, this.field8155);
                            value33.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                            value33.drawIndexed(0, 0, 6, 1);
                        } catch (Throwable exception20) {
                            if (value33 != null) {
                                try {
                                    value33.close();
                                } catch (Throwable exception12) {
                                    exception20.addSuppressed(exception12);
                                }
                            }
                            throw exception20;
                        }
                        if (value33 != null) {
                            value33.close();
                        }
                    } else {
                        RenderPass value28 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_SKY_POST, value3.getColorAttachmentView(), OptionalInt.empty(), value3.getDepthAttachmentView(), OptionalDouble.empty());
                        try {
                            value28.setPipeline(this.field8109.operation5067(field8374) ? field8094 : (this.field8109.operation5067(field8375) ? field8095 : (this.field8109.operation5067(field8376) ? field8097 : (this.field8109.operation5067(field8377) ? field8098 : field8096))));
                            value28.setUniform(TEXT_SKYPOSTPARAMS_6, this.field8157);
                            value28.setVertexBuffer(0, this.field8155);
                            value28.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                            value28.drawIndexed(0, 0, 6, 1);
                        } catch (Throwable exception19) {
                            if (value28 != null) {
                                try {
                                    value28.close();
                                } catch (Throwable exception11) {
                                    exception19.addSuppressed(exception11);
                                }
                            }
                            throw exception19;
                        }
                        if (value28 != null) {
                            value28.close();
                        }
                    }
                } else {
                    if (this.field8156 == null || this.field8156.isClosed()) {
                        this.field8156 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_SKY_PARAMS, 136, field8378);
                    }
                    MemoryStack value25 = MemoryStack.stackPush();
                    try {
                        ByteBuffer buffer30 = value25.calloc(96);
                        new Matrix4f(value2).mul(value1).invert().get(0, buffer30);
                        buffer30.putFloat(64, (RecoveredType293.field16524 >> 16 & 0xFF) / field8379);
                        buffer30.putFloat(68, (RecoveredType293.field16524 >> 8 & 0xFF) / field8380);
                        buffer30.putFloat(72, (RecoveredType293.field16524 & 0xFF) / field8381);
                        buffer30.putFloat(76, 1.0F);
                        buffer30.putFloat(80, (float) (System.currentTimeMillis() % field8382) / field8383);
                        buffer30.putFloat(84, 1.0F);
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field8156.slice(0L, field8384), buffer30);
                    } catch (Throwable exception18) {
                        if (value25 != null) {
                            try {
                                value25.close();
                            } catch (Throwable exception10) {
                                exception18.addSuppressed(exception10);
                            }
                        }
                        throw exception18;
                    }
                    if (value25 != null) {
                        value25.close();
                    }
                    RenderPass value26 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_SKY, value3.getColorAttachmentView(), OptionalInt.empty(), value3.getDepthAttachmentView(), OptionalDouble.empty());
                    try {
                        value26.setPipeline(this.field8109.operation5067(field8385) ? field8093 : field8092);
                        value26.setUniform(TEXT_SKYPARAMS, this.field8156);
                        value26.setVertexBuffer(0, this.field8155);
                        value26.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                        value26.drawIndexed(0, 0, 6, 1);
                    } catch (Throwable exception17) {
                        if (value26 != null) {
                            try {
                                value26.close();
                            } catch (Throwable exception9) {
                                exception17.addSuppressed(exception9);
                            }
                        }
                        throw exception17;
                    }
                    if (value26 != null) {
                        value26.close();
                    }
                }
            }
        }
    }

    private static RenderPipeline operation2858(String text0) {
        return RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994("pipeline/" + text0)).withVertexShader(DeluxeClient.operation994(field8159)).withFragmentShader(DeluxeClient.operation994("core/" + text0)).withVertexFormat(VertexFormats.POSITION, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).withUniform(TEXT_SKYPOSTPARAMS, UniformType.UNIFORM_BUFFER).build();
    }

    private void operation2863() {
        if (this.field8152 != null && !this.field8152.isClosed()) {
            this.field8152.close();
        }
        this.field8152 = null;
        if (this.field8153 != null && !this.field8153.isClosed()) {
            this.field8153.close();
        }
        this.field8153 = null;
        if (this.field8151 != null) {
            this.field8151.delete();
            this.field8151 = null;
        }
    }

    public boolean operation2864() {
        return this.operation2873() && this.field8136.operation5067(field8160);
    }

    public void operation2867() {
        if (this.field8155 != null && !this.field8155.isClosed()) {
            this.field8155.close();
        }
        this.field8155 = null;
        if (this.field8156 != null && !this.field8156.isClosed()) {
            this.field8156.close();
        }
        this.field8156 = null;
        if (this.field8157 != null && !this.field8157.isClosed()) {
            this.field8157.close();
        }
        this.field8157 = null;
        if (this.field8158 != null) {
            this.field8158.delete();
            this.field8158 = null;
        }
    }

    public static CustomWorld getInstance() {
        if (field8091 == null) {
            field8091 = new CustomWorld();
        }
        return field8091;
    }

    public boolean operation2873() {
        return this.isEnabled() && this.field8135.isValueRestored1601();
    }

    private boolean operation2876() {
        return this.field8109.operation5067(field8346) || this.field8109.operation5067(field8347) || this.field8109.operation5067(field8348) || this.field8109.operation5067(field8349) || this.field8109.operation5067(field8350) || this.field8109.operation5067(field8351);
    }

    private void operation2888(Matrix4f value1_2, Matrix4f value2_2) {
        Framebuffer value3_2 = DELUXE_CLIENT.getFramebuffer();
        if (value3_2 != null && value3_2.getColorAttachmentView() != null && value3_2.getDepthAttachmentView() != null && value3_2.textureWidth > 0 && value3_2.textureHeight > 0) {
            if (this.field8152 == null || this.field8152.isClosed()) {
                BufferAllocator buffer4_2 = new BufferAllocator(4 * VertexFormats.POSITION.getVertexSize());
                try {
                    BufferBuilder buffer5_2 = new BufferBuilder(buffer4_2, DrawMode.QUADS, VertexFormats.POSITION);
                    buffer5_2.vertex(field8168, field8169, 0.0F);
                    buffer5_2.vertex(field8170, 1.0F, 0.0F);
                    buffer5_2.vertex(1.0F, 1.0F, 0.0F);
                    buffer5_2.vertex(1.0F, field8171, 0.0F);
                    BuiltBuffer buffer6_2 = buffer5_2.end();
                    try {
                        this.field8152 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_HAZE_QUAD, 32, buffer6_2.getBuffer());
                    } catch (Throwable exception18_2) {
                        if (buffer6_2 != null) {
                            try {
                                buffer6_2.close();
                            } catch (Throwable exception14_2) {
                                exception18_2.addSuppressed(exception14_2);
                            }
                        }
                        throw exception18_2;
                    }
                    if (buffer6_2 != null) {
                        buffer6_2.close();
                    }
                } catch (Throwable exception19_2) {
                    try {
                        buffer4_2.close();
                    } catch (Throwable exception13_2) {
                        exception19_2.addSuppressed(exception13_2);
                    }
                    throw exception19_2;
                }
                buffer4_2.close();
            }
            if (this.field8153 == null || this.field8153.isClosed()) {
                this.field8153 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_HAZE_PARAMS, 136, field8172);
            }
            int intValue20 = this.field8138.getArgbRestored5027();
            MemoryStack value21 = MemoryStack.stackPush();
            try {
                ByteBuffer buffer23 = value21.calloc(128);
                this.field8150.set(value2_2).mul(value1_2).invert().get(0, buffer23);
                buffer23.putFloat(64, (intValue20 >> 16 & 0xFF) / field8173);
                buffer23.putFloat(68, (intValue20 >> 8 & 0xFF) / field8174);
                buffer23.putFloat(72, (intValue20 & 0xFF) / field8175);
                buffer23.putFloat(76, (intValue20 >>> 24 & 0xFF) / field8176);
                buffer23.putFloat(80, this.field8137.getValueRestored2128());
                buffer23.putFloat(84, this.field8137.getValueRestored2128() * field8177);
                buffer23.putFloat(88, this.field8139.getValueRestored2128());
                buffer23.putFloat(92, (float) (System.currentTimeMillis() % field8178) / field8179);
                buffer23.putFloat(112, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
                buffer23.putFloat(116, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y);
                buffer23.putFloat(120, (float) DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field8153.slice(0L, field8180), buffer23);
            } catch (Throwable exception17_2) {
                if (value21 != null) {
                    try {
                        value21.close();
                    } catch (Throwable exception12_2) {
                        exception17_2.addSuppressed(exception12_2);
                    }
                }
                throw exception17_2;
            }
            if (value21 != null) {
                value21.close();
            }
            int intValue22 = Math.max(1, value3_2.textureWidth / 2);
            int intValue24 = Math.max(1, value3_2.textureHeight / 2);
            if (this.field8151 == null) {
                this.field8151 = new SimpleFramebuffer(TEXT_DELUXE_HAZE_LAYER, intValue22, intValue24, false);
            }
            if (this.field8151.textureWidth != intValue22 || this.field8151.textureHeight != intValue24) {
                this.field8151.resize(intValue22, intValue24);
            }
            RenderPass value7 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_HAZE, this.field8151.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
            try {
                value7.setPipeline(field8148);
                value7.bindTexture(TEXT_SAMPLER1, value3_2.getDepthAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                value7.setUniform(TEXT_SKYPOSTPARAMS_2, this.field8153);
                value7.setVertexBuffer(0, this.field8152);
                value7.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                value7.drawIndexed(0, 0, 6, 1);
            } catch (Throwable exception16_2) {
                if (value7 != null) {
                    try {
                        value7.close();
                    } catch (Throwable exception11_2) {
                        exception16_2.addSuppressed(exception11_2);
                    }
                }
                throw exception16_2;
            }
            if (value7 != null) {
                value7.close();
            }
            value7 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_HAZE_BLIT, value3_2.getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
            try {
                value7.setPipeline(field8149);
                value7.bindTexture(TEXT_SAMPLER0, this.field8151.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                value7.bindTexture(TEXT_SAMPLER1_2, value3_2.getDepthAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                value7.setUniform(TEXT_SKYPOSTPARAMS_3, this.field8153);
                value7.setVertexBuffer(0, this.field8152);
                value7.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                value7.drawIndexed(0, 0, 6, 1);
            } catch (Throwable exception15_2) {
                if (value7 != null) {
                    try {
                        value7.close();
                    } catch (Throwable exception10_2) {
                        exception15_2.addSuppressed(exception10_2);
                    }
                }
                throw exception15_2;
            }
            if (value7 != null) {
                value7.close();
            }
        }
    }

    private void operation2891(VertexConsumer value1_3, Matrix4f value2_3, int intValue3, float floatValue4, float floatValue5, float floatValue6, float floatValue7, int intValue8) {
        this.field8145.transform(this.field8146.set(floatValue4, floatValue5, 0.0F));
        value1_3.vertex(value2_3, this.field8144[intValue3] + this.field8146.x, this.field8144[intValue3 + 1] + this.field8146.y, this.field8144[intValue3 + 2] + this.field8146.z).texture(floatValue6, floatValue7).color(intValue8);
    }

    public boolean operation2892() {
        return this.isEnabled() && !this.field8109.operation5067(field8352);
    }

    private CustomWorld() {
        this.field8147 = field8193;
        this.field8150 = new Matrix4f();
        this.field8101 = this.addSetting(new RecoveredType2(field8194, field8195, 1.0, 0.0, field8196, field8197));
        this.field8102 = this.addSetting(new RecoveredType2(field8198, field8199, 1.0, 0.0, field8200, field8201));
        this.addSetting(new SeparatorSetting(field8202));
        this.field8135 = this.addSetting(new BooleanSetting(field8203, field8204, false));
        this.field8136 = this.addSetting(new RecoveredType311(field8205, field8206, field8207, field8208, field8209));
        this.field8136.operation3277(() -> this.field8135.isValueRestored1601());
        this.field8137 = this.addSetting(new RecoveredType2(field8210, field8211, field8212, field8213, field8214, field8215));
        this.field8138 = this.addSetting(new ColorSetting(field8216, field8217, new Color(214, 216, 222)));
        this.field8139 = this.addSetting(new RecoveredType2(field8218, field8219, field8220, field8221, 1.0, field8222));
        this.field8137.operation3277(() -> this.field8135.isValueRestored1601());
        this.field8138.operation3277(() -> this.field8135.isValueRestored1601());
        this.field8139.operation3277(() -> this.field8135.isValueRestored1601());
        this.addSetting(new SeparatorSetting(field8223));
        this.field8105 = this.addSetting(new RecoveredType2(field8224, field8225, field8226, 0.0, field8227, field8228));
        this.field8104 = this.addSetting(new BooleanSetting(field8229, field8230, false));
        this.field8106 = this.addSetting(new RecoveredType311(field8231, field8232, field8233, field8234, field8235, field8236, field8237, field8238));
        this.field8107 = this.addSetting(new BooleanSetting(field8239, field8240, false));
        this.field8108 = this.addSetting(new ColorSetting(field8241, field8242));
        this.addSetting(new SeparatorSetting(field8243));
        this.field8109 = this.addSetting(new RecoveredType311(field8244, field8245, field8246, field8247, field8248, field8249, field8250, field8251, field8252, field8253, field8254, field8255));
        this.field8103 = this.addSetting(new RecoveredType2(field8256, field8257, field8258, field8259, 1.0, field8260));
        this.field8110 = new BooleanSetting(field8261, field8262, false);
        this.addSetting(new SeparatorSetting(field8263));
        this.field8123 = this.addSetting(new BooleanSetting(field8264, field8265, false));
        this.field8124 = this.addSetting(new BooleanSetting(field8266, field8267, true));
        this.field8125 = this.addSetting(new RecoveredType2(field8268, field8269, field8270, 0.0, 1.0, field8271));
        this.field8126 = this.addSetting(new RecoveredType2(field8272, field8273, 1.0, field8274, field8275, field8276));
        this.field8127 = this.addSetting(new RecoveredType2(field8277, field8278, 1.0, field8279, field8280, field8281));
        this.field8128 = this.addSetting(new RecoveredType2(field8282, field8283, field8284, 1.0, field8285, field8286));
        this.field8129 = this.addSetting(new BooleanSetting(field8287, field8288, true));
        this.field8130 = this.addSetting(new RecoveredType2(field8289, field8290, field8291, 0.0, 1.0, field8292));
        this.field8131 = this.addSetting(new RecoveredType2(field8293, field8294, field8295, 0.0, 1.0, field8296));
        this.field8132 = this.addSetting(new BooleanSetting(field8297, field8298, true));
        this.field8133 = this.addSetting(new BooleanSetting(field8299, field8300, false));
        this.field8134 = this.addSetting(new ColorSetting(field8301, field8302, new Color(179, 199, 217)));
        this.addSetting(new SeparatorSetting(field8303));
        this.field8111 = this.addSetting(new BooleanSetting(field8304, field8305, false));
        this.field8112 = this.addSetting(new BooleanSetting(field8306, field8307, false));
        this.field8113 = this.addSetting(new RecoveredType2(field8308, field8309, field8310, 0.0, 1.0, field8311));
        this.field8114 = this.addSetting(new RecoveredType2(field8312, field8313, field8314, 0.0, 1.0, field8315));
        this.field8115 = this.addSetting(new RecoveredType2(field8316, field8317, field8318, 0.0, field8319, field8320));
        this.field8116 = this.addSetting(new RecoveredType2(field8321, field8322, field8323, 0.0, 1.0, field8324));
        this.field8117 = this.addSetting(new BooleanSetting(field8325, field8326, true));
        this.field8118 = this.addSetting(new RecoveredType2(field8327, field8328, field8329, 0.0, 1.0, field8330));
        this.field8119 = this.addSetting(new BooleanSetting(field8331, field8332, false));
        this.field8120 = this.addSetting(new ColorSetting(field8333, field8334));
        this.field8121 = this.addSetting(new RecoveredType2(field8335, field8336, field8337, field8338, field8339, field8340));
        this.field8122 = this.addSetting(new RecoveredType2(field8341, field8342, field8343, field8344, field8345, 1.0));
        this.field8103.operation3277(() -> this.operation2876());
        this.field8105.operation3279(() -> this.field8104.operation1602(true));
        this.field8108.operation3277(() -> this.field8107.isValueRestored1601());
        this.field8112.operation3277(() -> this.field8111.isValueRestored1601());
        this.field8113.operation3277(() -> this.field8111.isValueRestored1601());
        this.field8114.operation3277(() -> this.field8111.isValueRestored1601());
        this.field8115.operation3277(() -> this.field8111.isValueRestored1601());
        this.field8116.operation3277(() -> this.field8111.isValueRestored1601());
        this.field8117.operation3277(() -> this.field8111.isValueRestored1601());
        this.field8118.operation3277(() -> this.field8111.isValueRestored1601());
        this.field8119.operation3277(() -> this.field8111.isValueRestored1601());
        this.field8120.operation3277(() -> this.field8111.isValueRestored1601() && this.field8119.isValueRestored1601());
        this.field8121.operation3277(() -> this.field8111.isValueRestored1601());
        this.field8122.operation3277(() -> this.field8111.isValueRestored1601());
        this.field8124.operation3277(() -> this.field8123.isValueRestored1601());
        this.field8125.operation3277(() -> this.field8123.isValueRestored1601());
        this.field8126.operation3277(() -> this.field8123.isValueRestored1601() && this.field8125.getValueRestored2128() > 0.0F);
        this.field8127.operation3277(() -> this.field8123.isValueRestored1601() && this.field8125.getValueRestored2128() > 0.0F);
        this.field8128.operation3277(() -> this.field8123.isValueRestored1601() && this.field8125.getValueRestored2128() > 0.0F);
        this.field8129.operation3277(() -> this.field8123.isValueRestored1601());
        this.field8130.operation3277(() -> this.field8123.isValueRestored1601());
        this.field8131.operation3277(() -> this.field8123.isValueRestored1601());
        this.field8132.operation3277(() -> this.field8123.isValueRestored1601());
        this.field8133.operation3277(() -> this.field8123.isValueRestored1601());
        this.field8134.operation3277(() -> this.field8123.isValueRestored1601() && this.field8133.isValueRestored1601());
    }

    public void operation2894(Matrix4f value1_4, Matrix4f value2_4) {
        if (this.operation2873() && DELUXE_CLIENT.world != null) {
            if (this.operation2864()) {
                this.operation2888(value1_4, value2_4);
            } else {
                this.operation2863();
                float floatValue3_2 = this.field8137.getValueRestored2128();
                if (this.field8147 != floatValue3_2) {
                    this.operation2848(floatValue3_2);
                }
                int intValue4 = this.field8138.getArgbRestored5027() & field8161;
                float floatValue5_2 = this.field8139.getValueRestored2128();
                this.field8145.set(DELUXE_CLIENT.gameRenderer.getCamera().getRotation()).rotateY(field8162);
                Vec3d position6 = DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos();
                VertexConsumer value7_2 = this.field8143.getBuffer(field8142);
                for (int index8_2 = 0; index8_2 < 80; index8_2++) {
                    int index9 = index8_2 * 5;
                    float floatValue10 = this.field8144[index9 + 4];
                    int index11 = MathHelper.clamp((int) (floatValue5_2 * (field8163 + floatValue10 * floatValue10 * field8164) * field8165), 0, 255);
                    if (index11 > 1) {
                        float floatValue12 = this.field8144[index9 + 3] * field8166;
                        if (RecoveredType305.operation2808(position6.x + this.field8144[index9], position6.y + this.field8144[index9 + 1], position6.z + this.field8144[index9 + 2], floatValue12 * field8167)) {
                            int index13 = index11 << 24 | intValue4;
                            this.operation2891(value7_2, value1_4, index9, -floatValue12, -floatValue12, 0.0F, 0.0F, index13);
                            this.operation2891(value7_2, value1_4, index9, -floatValue12, floatValue12, 0.0F, 1.0F, index13);
                            this.operation2891(value7_2, value1_4, index9, floatValue12, floatValue12, 1.0F, 1.0F, index13);
                            this.operation2891(value7_2, value1_4, index9, floatValue12, -floatValue12, 1.0F, 0.0F, index13);
                        }
                    }
                }
                this.field8143.draw();
            }
        } else {
            this.operation2863();
        }
    }
}
