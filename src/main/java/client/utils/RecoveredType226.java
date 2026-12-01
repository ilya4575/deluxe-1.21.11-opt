package client.utils;

import client.DeluxeClient;
import client.events.RecoveredType277;
import client.modules.combat.AimAssist;
import client.modules.combat.AttackAura;
import client.modules.combat.TriggerBot;
import client.modules.render.Tags;
import client.settings.RecoveredType311;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.BufferAllocator.CloseableBuffer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

public final class RecoveredType226 implements MinecraftAccess {

    private static RecoveredType226 field14643;

    private static final RenderPipeline field14644 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(RecoveredType226.field15224)).withVertexShader(Identifier.ofVanilla(RecoveredType226.field15225)).withFragmentShader(Identifier.ofVanilla(RecoveredType226.field15226)).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType226.TEXT_SAMPLER0_3).build();

    private static final RenderPipeline field14645 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(RecoveredType226.field15227)).withVertexShader(Identifier.ofVanilla(RecoveredType226.field15228)).withFragmentShader(Identifier.ofVanilla(RecoveredType226.field15229)).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType226.TEXT_SAMPLER0_4).build();

    private static final RenderPipeline field14646 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(RecoveredType226.field15230)).withVertexShader(Identifier.ofVanilla(RecoveredType226.field15231)).withFragmentShader(Identifier.ofVanilla(RecoveredType226.field15232)).withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();

    private static final RenderPipeline field14647 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(RecoveredType226.field15233)).withVertexShader(Identifier.ofVanilla(RecoveredType226.field15234)).withFragmentShader(Identifier.ofVanilla(RecoveredType226.field15235)).withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).build();

    private static final RenderPipeline field14648 = RenderPipeline.builder(new Snippet[0]).withLocation(DeluxeClient.operation994(RecoveredType226.field15236)).withVertexShader(DeluxeClient.operation994(RecoveredType226.field15237)).withFragmentShader(DeluxeClient.operation994(RecoveredType226.field15238)).withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS).withBlend(BlendFunction.LIGHTNING).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).withSampler(RecoveredType226.TEXT_SAMPLER0_5).withUniform(RecoveredType226.TEXT_SCANPARAMS_2, UniformType.UNIFORM_BUFFER).build();

    private static final RenderPipeline field14649 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(RecoveredType226.field15239)).withVertexShader(Identifier.ofVanilla(RecoveredType226.field15240)).withFragmentShader(Identifier.ofVanilla(RecoveredType226.field15241)).withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false).withCull(false).build();

    private static final RenderPipeline field14650 = RenderPipeline.builder(new Snippet[] { RenderPipelines.TRANSFORMS_AND_PROJECTION_SNIPPET }).withLocation(DeluxeClient.operation994(RecoveredType226.field15242)).withVertexShader(Identifier.ofVanilla(RecoveredType226.field15243)).withFragmentShader(Identifier.ofVanilla(RecoveredType226.field15244)).withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS).withBlend(BlendFunction.TRANSLUCENT).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withDepthWrite(false).withCull(false).build();

    private static final Vector4f field14651 = new Vector4f(1.0F, 1.0F, 1.0F, 1.0F);

    private static final Vector3f field14652 = new Vector3f();

    private static final Matrix4f field14653 = new Matrix4f();

    private static final Vector3f[] field14654 = new Vector3f[] { new Vector3f(0.0F, RecoveredType226.field15245, 0.0F), new Vector3f(0.0F, RecoveredType226.field15246, 0.0F), new Vector3f(1.0F, 0.0F, 0.0F), new Vector3f(RecoveredType226.field15247, 0.0F, 0.0F), new Vector3f(0.0F, 0.0F, 1.0F), new Vector3f(0.0F, 0.0F, RecoveredType226.field15248) };

    private static final int[][] field14655 = new int[][] { { 0, 2, 4 }, { 0, 4, 3 }, { 0, 3, 5 }, { 0, 5, 2 }, { 1, 4, 2 }, { 1, 3, 4 }, { 1, 5, 3 }, { 1, 2, 5 } };

    private static final float[] field14656 = new float[] { 1.0F, RecoveredType226.field15249, RecoveredType226.field15250, RecoveredType226.field15251, RecoveredType226.field15252, RecoveredType226.field15253, RecoveredType226.field15254, RecoveredType226.field15255 };

    public RecoveredType311 field14657;

    public RecoveredType311 field14658;

    public RecoveredType311 field14659;

    private final RecoveredType220 field14660;

    private LivingEntity field14661;

    private float field14662;

    private long field14663;

    private float field14664;

    private float field14665;

    private long field14666;

    private float field14667;

    private LivingEntity field14668;

    private long field14669;

    private long field14670;

    private float[] field14671;

    private float[] field14672;

    private float[] field14673;

    private int field14674;

    private ArrayList<float[]> field14675;

    private BufferBuilder field14676;

    private BufferBuilder field14677;

    private Quaternionf field14678;

    private Vector3f field14679;

    private float field14680;

    private float field14681;

    private float field14682;

    private int field14683;

    private int field14684;

    private final HashMap<Integer, float[]> field14685;

    private float field14686;

    private float field14687;

    private long field14688;

    private float field14689;

    private long field14690;

    private final float[] field14691;

    private final RecoveredType53 field14692;

    private final RecoveredType53 field14693;

    private final RecoveredType53 field14694;

    private final double[] field14695;

    private int field14696;

    private float field14697;

    private final HashMap<Integer, Vec3d> field14698;

    private final RecoveredType220 field14699;

    private float field14700;

    private long field14701;

    private final float[] field14702;

    private long field14703;

    private GpuBuffer field14704;

    private final GpuBuffer[] field14705;

    private int field14706;

    private final BufferAllocator[] field14707;

    private final HashMap<String, Identifier> field14708;

    private GpuBuffer field14709;

    private boolean field14710;

    private float field14711;

    private float field14712;

    private float field14713;

    private final Matrix4f field14714;

    private GpuBufferSlice field14715;

    private ProjectionType field14716;

    private final HashMap<String, float[][]> field14717;

    private final Matrix4f field14718;

    private final Vector3f field14719;

    private final Vector3f field14720;

    private final Vector3f field14721;

    private final Vector3f field14722;

    private Vec3d field14723;

    private float field14724;

    private float field14725;

    private long field14726;

    private long field14727;

    private int field14728;

    private double field14729;

    private long field14730;

    private final EventListener<RecoveredType277> field14731;

    private static final long field14732 = 350L;

    private static final long field14733 = 400L;

    private static final String field14734 = "Визуализация таргета";

    private static final String field14735 = "Какой эффект рисовать на цели ауры.";

    private static final String field14736 = "Призраки";

    private static final String field14737 = "Призраки";

    private static final String field14738 = "Молнии";

    private static final String field14739 = "Круг";

    private static final String field14740 = "Ромб";

    private static final String field14741 = "Цепи";

    private static final String field14742 = "Череп";

    private static final String field14743 = "Меч";

    private static final String field14744 = "Стиль призраков";

    private static final String field14745 = "Какими рисовать призраков на цели.";

    private static final String field14746 = "Первый";

    private static final String field14747 = "Первый";

    private static final String field14748 = "Второй";

    private static final String field14749 = "Стиль круга";

    private static final String field14750 = "Каким рисовать круг на цели.";

    private static final String field14751 = "Первый";

    private static final String field14752 = "Первый";

    private static final String field14753 = "Второй";

    private static final float field14754 = (float) (Math.PI * 2);

    private static final String field14755 = "Первый";

    private static final String field14756 = "Второй";

    private static final double field14757 = 700.0;

    private static final int field14758 = -49088;

    private static final long field14759 = 100L;

    private static final float field14760 = 1000.0F;

    private static final float field14761 = 10.0F;

    private static final float field14762 = 0.1F;

    private static final float field14763 = 0.75F;

    private static final float field14764 = 0.16F;

    private static final float field14765 = 0.005F;

    private static final float field14766 = 0.09F;

    private static final float field14767 = 1.3F;

    private static final float field14768 = 3.0F;

    private static final float field14769 = 0.08F;

    private static final float field14770 = 0.42F;

    private static final float field14771 = 0.3F;

    private static final float field14772 = 0.85F;

    private static final float field14773 = 0.15F;

    private static final float field14774 = 0.003921569F;

    private static final double field14775 = 700.0;

    private static final double field14776 = 44.0;

    private static final int field14777 = -49088;

    private static final float field14778 = 0.13F;

    private static final float field14779 = (float) Math.PI;

    private static final float field14780 = 0.6F;

    private static final float field14781 = 0.5F;

    private static final float field14782 = -1.0F;

    private static final float field14783 = 0.85F;

    private static final float field14784 = 0.05F;

    private static final float field14785 = 0.67F;

    private static final float field14786 = 0.12F;

    private static final float field14787 = 0.16F;

    private static final float field14788 = 1.7F;

    private static final float field14789 = 2.1F;

    private static final float field14790 = 3.0F;

    private static final float field14791 = 0.9F;

    private static final float field14792 = (float) (Math.PI * 2);

    private static final String field14793 = "textures/particles/glow.png";

    private static final float field14794 = 3.0F;

    private static final float field14795 = 0.48F;

    private static final float field14796 = 0.24F;

    private static final float field14797 = 0.46F;

    private static final float field14798 = 0.5F;

    private static final float field14799 = 0.1F;

    private static final float field14800 = 1.02F;

    private static final float field14801 = 0.5F;

    private static final float field14802 = 0.1F;

    private static final float field14803 = 1.46F;

    private static final float field14804 = 0.68F;

    private static final float field14805 = 0.68F;

    private static final float field14806 = 0.84F;

    private static final float field14807 = 0.5F;

    private static final float field14808 = 0.1F;

    private static final float field14809 = 1.46F;

    private static final float field14810 = 0.5F;

    private static final float field14811 = 0.1F;

    private static final float field14812 = 1.16F;

    private static final float field14813 = 0.5F;

    private static final float field14814 = 0.1F;

    private static final float field14815 = 1.46F;

    private static final float field14816 = 0.86F;

    private static final float field14817 = 0.14F;

    private static final long field14818 = 100L;

    private static final float field14819 = 1000.0F;

    private static final float field14820 = 10.0F;

    private static final float field14821 = 0.1F;

    private static final String field14822 = "Четвёртый";

    private static final String field14823 = "Третий";

    private static final long field14824 = 3600L;

    private static final float field14825 = 3600.0F;

    private static final float field14826 = (float) (Math.PI * 2);

    private static final float field14827 = 0.5F;

    private static final float field14828 = 0.5F;

    private static final float field14829 = 0.035F;

    private static final float field14830 = 0.035F;

    private static final float field14831 = 0.55F;

    private static final float field14832 = 0.55F;

    private static final float field14833 = 0.02F;

    private static final float field14834 = 0.02F;

    private static final float field14835 = 0.72F;

    private static final float field14836 = 0.019F;

    private static final float field14837 = 0.18F;

    private static final float field14838 = 0.52F;

    private static final float field14839 = 0.075F;

    private static final float field14840 = 0.025F;

    private static final float field14841 = 0.035F;

    private static final float field14842 = 72.0F;

    private static final float field14843 = 0.075F;

    private static final float field14844 = 0.035F;

    private static final float field14845 = 0.025F;

    private static final float field14846 = 72.0F;

    private static final float field14847 = 0.045F;

    private static final float field14848 = 0.045F;

    private static final float field14849 = 245.0F;

    private static final float field14850 = 245.0F;

    private static final float field14851 = 6.0F;

    private static final float field14852 = 6.0F;

    private static final float field14853 = 0.012F;

    private static final float field14854 = 0.012F;

    private static final float field14855 = 6.0F;

    private static final float field14856 = 34.0F;

    private static final float field14857 = 6.0F;

    private static final float field14858 = 34.0F;

    private static final String field14859 = "Второй";

    private static final long field14860 = 1750L;

    private static final float field14861 = 875.0F;

    private static final float field14862 = -1.0F;

    private static final float field14863 = 875.0F;

    private static final float field14864 = 875.0F;

    private static final float field14865 = 0.5F;

    private static final float field14866 = -2.0F;

    private static final double field14867 = 2.0;

    private static final float field14868 = 0.15F;

    private static final float field14869 = 0.8F;

    private static final float field14870 = 0.006F;

    private static final float field14871 = 0.8F;

    private static final float field14872 = 0.55F;

    private static final float field14873 = 2.4F;

    private static final float field14874 = 0.5F;

    private static final float field14875 = 0.5F;

    private static final float field14876 = 1.6F;

    private static final float field14877 = 0.1F;

    private static final float field14878 = 0.9F;

    private static final float field14879 = 0.006F;

    private static final float field14880 = 0.28F;

    private static final float field14881 = 0.03F;

    private static final float field14882 = 0.12F;

    private static final float field14883 = 0.45F;

    private static final float field14884 = 0.12F;

    private static final float field14885 = 3.0F;

    private static final float field14886 = 0.45F;

    private static final float field14887 = 0.12F;

    private static final float field14888 = 3.0F;

    private static final float field14889 = 0.2F;

    private static final String field14890 = "textures/particles/glow.png";

    private static final String field14891 = "Круг";

    private static final String field14892 = "Четвёртый";

    private static final double field14893 = 0.001F;

    private static final long field14894 = 250L;

    private static final long field14895 = 1800L;

    private static final float field14896 = 1800.0F;

    private static final int field14897 = -49088;

    private static final float field14898 = 0.08F;

    private static final float field14899 = 0.88F;

    private static final float field14900 = 0.3F;

    private static final float field14901 = 0.9F;

    private static final float field14902 = 0.3F;

    private static final float field14903 = 0.25F;

    private static final long field14904 = 2200L;

    private static final float field14905 = 2200.0F;

    private static final float field14906 = (float) (Math.PI * 2);

    private static final float field14907 = 0.5F;

    private static final float field14908 = 0.5F;

    private static final float field14909 = -1.0F;

    private static final float field14910 = 0.12F;

    private static final long field14911 = 112L;

    private static final long field14912 = 100000L;

    private static final float field14913 = 1000.0F;

    private static final float field14914 = 0.06F;

    private static final float field14915 = 0.1F;

    private static final long field14916 = 112L;

    private static final float field14917 = -1.0F;

    private static final float field14918 = -1.0F;

    private static final float field14919 = -1.0F;

    private static final float field14920 = -1.0F;

    private static final String TEXT_SAMPLER0 = "Sampler0";

    private static final String TEXT_SCANPARAMS = "ScanParams";

    private static final float field14921 = 1.0E-4F;

    private static final float field14922 = 0.9F;

    private static final float field14923 = 0.9F;

    private static final float field14924 = 1.0E-5F;

    private static final float field14925 = 0.3F;

    private static final float field14926 = 0.5F;

    private static final float field14927 = 0.5F;

    private static final float field14928 = 0.5F;

    private static final float field14929 = 0.45F;

    private static final float field14930 = 0.4F;

    private static final float field14931 = 0.4F;

    private static final float field14932 = 0.4F;

    private static final float field14933 = 1.0E-5F;

    private static final float field14934 = 0.75F;

    private static final float field14935 = 0.55F;

    private static final float field14936 = 1.0E-6F;

    private static final float field14937 = 1.0E-6F;

    private static final float field14938 = 1.0E-6F;

    private static final float field14939 = 0.35F;

    private static final float field14940 = 0.35F;

    private static final float field14941 = 0.65F;

    private static final float field14942 = 0.75F;

    private static final float field14943 = 3.0F;

    private static final float field14944 = 0.35F;

    private static final float field14945 = 0.65F;

    private static final float field14946 = 0.75F;

    private static final float field14947 = 3.0F;

    private static final float field14948 = 0.5F;

    private static final float field14949 = 0.5F;

    private static final float field14950 = 0.5F;

    private static final float field14951 = 0.5F;

    private static final int field14952 = 668265261;

    private static final int field14953 = 374761393;

    private static final int field14954 = -1640531535;

    private static final int field14955 = -2048144789;

    private static final float field14956 = 8388608.0F;

    private static final float field14957 = 3.0F;

    private static final float field14958 = 0.22F;

    private static final float field14959 = 0.3F;

    private static final long field14960 = 3000L;

    private static final float field14961 = 3000.0F;

    private static final float field14962 = 360.0F;

    private static final float field14963 = 0.5F;

    private static final float field14964 = 0.5F;

    private static final float field14965 = 270.0F;

    private static final float field14966 = 180.0F;

    private static final float field14967 = 90.0F;

    private static final String field14968 = "textures/particles/target.png";

    private static final float field14969 = 75.0F;

    private static final float field14970 = 1000.0F;

    private static final float field14971 = 720.0F;

    private static final float field14972 = 0.95F;

    private static final float field14973 = 20.0F;

    private static final float field14974 = 20.0F;

    private static final float field14975 = 1.5F;

    private static final float field14976 = 22.5F;

    private static final float field14977 = 0.5F;

    private static final float field14978 = 0.003921569F;

    private static final float field14979 = 1.2F;

    private static final float field14980 = 0.5F;

    private static final float field14981 = 100.0F;

    private static final float field14982 = 100.0F;

    private static final float field14983 = 720.0F;

    private static final float field14984 = 3.0F;

    private static final float field14985 = 0.5F;

    private static final float field14986 = 0.5F;

    private static final float field14987 = 0.5F;

    private static final float field14988 = 0.5F;

    private static final float field14989 = 360.0F;

    private static final float field14990 = 3.0F;

    private static final float field14991 = 360.0F;

    private static final float field14992 = 3.0F;

    private static final float field14993 = 360.0F;

    private static final float field14994 = 3.0F;

    private static final float field14995 = 360.0F;

    private static final float field14996 = 3.0F;

    private static final float field14997 = 0.87F;

    private static final float field14998 = 0.87F;

    private static final float field14999 = 0.87F;

    private static final float field15000 = 0.05F;

    private static final float field15001 = 0.87F;

    private static final float field15002 = 0.87F;

    private static final float field15003 = 0.87F;

    private static final float field15004 = 0.05F;

    private static final float field15005 = 0.87F;

    private static final float field15006 = 0.87F;

    private static final float field15007 = 0.87F;

    private static final float field15008 = 0.05F;

    private static final float field15009 = 0.87F;

    private static final float field15010 = 0.87F;

    private static final float field15011 = 0.87F;

    private static final float field15012 = 0.05F;

    private static final String field15013 = "textures/particles/glow.png";

    private static final String field15014 = "textures/particles/chain.png";

    private static final long field15015 = 100L;

    private static final float field15016 = 1000.0F;

    private static final float field15017 = 8.0F;

    private static final float field15018 = 13.0F;

    private static final float field15019 = 0.25F;

    private static final float field15020 = 0.42F;

    private static final float field15021 = 0.55F;

    private static final int field15022 = -49088;

    private static final float field15023 = 1.6F;

    private static final float field15024 = 0.22F;

    private static final String field15025 = "textures/particles/glow.png";

    private static final String field15026 = "textures/img.png";

    private static final String field15027 = "textures/img_1.png";

    private static final String field15028 = "textures/img_2.png";

    private static final float field15029 = 0.003921569F;

    private static final String TEXT_DELUXE = "deluxe";

    private static final String field15030 = "textures/particles/bloom.png";

    private static final float field15031 = 3.5F;

    private static final float field15032 = 1000.0F;

    private static final float field15033 = 0.68F;

    private static final float field15034 = 1.05F;

    private static final float field15035 = 0.24F;

    private static final float field15036 = 0.12F;

    private static final float field15037 = 0.45F;

    private static final float field15038 = -0.02F;

    private static final float field15039 = 0.12F;

    private static final float field15040 = 0.02F;

    private static final float field15041 = 0.05F;

    private static final double field15042 = 0.5;

    private static final float field15043 = 0.5F;

    private static final float field15044 = -1.0F;

    private static final float field15045 = -1.0F;

    private static final float field15046 = 5.0F;

    private static final String field15047 = "textures/particles/bloom.png";

    private static final String TEXT_SAMPLER0_2 = "Sampler0";

    private static final String TEXT_DYNAMICTRANSFORMS = "DynamicTransforms";

    private static final String TEXT_PROJECTION = "Projection";

    private static final float field15048 = 0.2F;

    private static final float field15049 = 0.7F;

    private static final float field15050 = 0.2F;

    private static final float field15051 = 0.6F;

    private static final double field15052 = 1000.0;

    private static final double field15053 = 3.0;

    private static final double field15054 = Math.PI * 2;

    private static final double field15055 = 60.0;

    private static final double field15056 = 15.0;

    private static final double field15057 = Math.PI / 2;

    private static final String field15058 = "textures/particles/glow.png";

    private static final double field15059 = 0.5;

    private static final double field15060 = 0.5;

    private static final double field15061 = 0.4;

    private static final double field15062 = 0.3333333333333333;

    private static final float field15063 = 1.2F;

    private static final float field15064 = 1.2F;

    private static final float field15065 = 216.0F;

    private static final long field15066 = 100L;

    private static final float field15067 = 1000.0F;

    private static final float field15068 = 720.0F;

    private static final float field15069 = 720.0F;

    private static final float field15070 = 720.0F;

    private static final float field15071 = 0.005F;

    private static final float field15072 = 0.005F;

    private static final double field15073 = 6.0;

    private static final float field15074 = 0.5F;

    private static final float field15075 = 90.0F;

    private static final float field15076 = 0.1F;

    private static final float field15077 = 0.35F;

    private static final float field15078 = 0.5F;

    private static final float field15079 = 0.5F;

    private static final float field15080 = 90.0F;

    private static final float field15081 = 1.8F;

    private static final float field15082 = 61.0F;

    private static final float field15083 = 60.0F;

    private static final float field15084 = 0.2F;

    private static final float field15085 = 0.135F;

    private static final float field15086 = 1.9F;

    private static final float field15087 = 3.0F;

    private static final float field15088 = 0.45F;

    private static final float field15089 = 0.18F;

    private static final String field15090 = "textures/particles/glow_soft.png";

    private static final long field15091 = 818182L;

    private static final double field15092 = 227.27272727272725;

    private static final double field15093 = 360.0;

    private static final double field15094 = 360.0;

    private static final float field15095 = 0.5F;

    private static final float field15096 = 0.5F;

    private static final float field15097 = 1.0E-12F;

    private static final float field15098 = 1.0E-12F;

    private static final double field15099 = 2.0;

    private static final float field15100 = 0.5F;

    private static final long field15101 = 50L;

    private static final double field15102 = 1000.0;

    private static final double field15103 = 4.4;

    private static final long field15104 = 420L;

    private static final float field15105 = 1.12F;

    private static final long field15106 = 260L;

    private static final float field15107 = 260.0F;

    private static final float field15108 = 0.1F;

    private static final float field15109 = 0.8F;

    private static final float field15110 = 0.86F;

    private static final float field15111 = 0.14F;

    private static final double field15112 = 0.45;

    private static final double field15113 = 0.5;

    private static final double field15114 = 0.5;

    private static final int field15115 = -42663;

    private static final int field15116 = -42663;

    private static final float field15117 = 0.01F;

    private static final int field15118 = -42663;

    private static final float field15119 = 0.01F;

    private static final int field15120 = -42663;

    private static final float field15121 = 0.2F;

    private static final int field15122 = -42663;

    private static final float field15123 = 0.2F;

    private static final int field15124 = -42663;

    private static final String field15125 = "/assets/deluxe/models/targetesp/sword.obj";

    private static final long field15126 = 100000L;

    private static final float field15127 = 1000.0F;

    private static final long field15128 = 380L;

    private static final float field15129 = 1.12F;

    private static final long field15130 = 300L;

    private static final float field15131 = 300.0F;

    private static final float field15132 = -1.0F;

    private static final double field15133 = 0.5;

    private static final float field15134 = 0.45F;

    private static final float field15135 = 0.55F;

    private static final double field15136 = 1.4;

    private static final double field15137 = 0.06;

    private static final double field15138 = 0.5;

    private static final double field15139 = 0.2;

    private static final double field15140 = 0.5;

    private static final double field15141 = 0.85;

    private static final double field15142 = 0.0021;

    private static final double field15143 = Math.PI * 2;

    private static final double field15144 = 0.5;

    private static final double field15145 = 1.9;

    private static final double field15146 = Math.PI * 2;

    private static final double field15147 = Math.PI * 2;

    private static final double field15148 = Math.PI * 2;

    private static final double field15149 = Math.PI * 2.0 / 7.0;

    private static final double field15150 = Math.PI * 2;

    private static final double field15151 = 7.0;

    private static final float field15152 = 3.0F;

    private static final float field15153 = 0.7F;

    private static final double field15154 = 0.025;

    private static final float field15155 = (float) Math.PI;

    private static final double field15156 = 0.5;

    private static final double field15157 = 0.5;

    private static final float field15158 = 0.035F;

    private static final float field15159 = 0.085F;

    private static final double field15160 = 0.5;

    private static final double field15161 = 0.5;

    private static final float field15162 = 0.035F;

    private static final float field15163 = 0.085F;

    private static final float field15164 = 0.5F;

    private static final float field15165 = 0.12F;

    private static final float field15166 = 4.0F;

    private static final float field15167 = 0.025F;

    private static final float field15168 = (float) Math.PI;

    private static final float field15169 = 0.5F;

    private static final float field15170 = 0.5F;

    private static final float field15171 = 0.5F;

    private static final float field15172 = 0.5F;

    private static final float field15173 = 0.5F;

    private static final float field15174 = 0.5F;

    private static final float field15175 = 0.5F;

    private static final float field15176 = 4.2F;

    private static final float field15177 = 0.9F;

    private static final float field15178 = 0.48F;

    private static final float field15179 = 0.5F;

    private static final float field15180 = 0.17664F;

    private static final float field15181 = 0.17664F;

    private static final float field15182 = 0.5F;

    private static final int field15183 = -65476;

    private static final int field15184 = -65476;

    private static final float field15185 = 5.0F;

    private static final float field15186 = 0.65F;

    private static final float field15187 = 0.032F;

    private static final double field15188 = -90.0;

    private static final float field15189 = 4.0F;

    private static final float field15190 = 2.5F;

    private static final float field15191 = 0.5F;

    private static final String field15192 = "v ";

    private static final String field15193 = "\\s+";

    private static final String field15194 = "\\s+";

    private static final String field15195 = "\\s+";

    private static final String field15196 = "f ";

    private static final String field15197 = "\\s+";

    private static final String field15198 = "\\s+";

    private static final String field15199 = "\\s+";

    private static final float field15200 = 1.0E-5F;

    private static final float field15201 = 100000.0F;

    private static final float field15202 = 100000.0F;

    private static final float field15203 = 100000.0F;

    private static final float field15204 = 100000.0F;

    private static final float field15205 = 100000.0F;

    private static final float field15206 = 100000.0F;

    private static final float field15207 = 0.995F;

    private static final String TEXT_DELUXE_TARGET_QUADS = "deluxe_target_quads";

    private static final String TEXT_DELUXE_TARGET_QUADS_VERTICES = "deluxe_target_quads_vertices";

    private static final String TEXT_DELUXE_2 = "deluxe";

    private static final String TEXT_DELUXE_TARGET_SCAN = "deluxe_target_scan";

    private static final String TEXT_DELUXE_TARGET_GHOSTS_VERTICES = "deluxe_target_ghosts_vertices";

    private static final String TEXT_DELUXE_TARGET_SCAN_PARAMS = "deluxe_target_scan_params";

    private static final float field15208 = 0.003921569F;

    private static final float field15209 = 10.0F;

    private static final String field15210 = "Призраки";

    private static final String field15211 = "Первый";

    private static final String field15212 = "Второй";

    private static final String field15213 = "Молнии";

    private static final String field15214 = "Круг";

    private static final String field15215 = "Первый";

    private static final String field15216 = "Круг";

    private static final String field15217 = "Первый";

    private static final String field15218 = "Ромб";

    private static final String field15219 = "Цепи";

    private static final String field15220 = "Череп";

    private static final String field15221 = "Меч";

    private static final String field15222 = "Круг";

    private static final String field15223 = "Призраки";

    private static final String field15224 = "pipeline/target_ghosts";

    private static final String field15225 = "core/position_tex_color";

    private static final String field15226 = "core/position_tex_color";

    private static final String TEXT_SAMPLER0_3 = "Sampler0";

    private static final String field15227 = "pipeline/target_ghosts_depth";

    private static final String field15228 = "core/position_tex_color";

    private static final String field15229 = "core/position_tex_color";

    private static final String TEXT_SAMPLER0_4 = "Sampler0";

    private static final String field15230 = "pipeline/target_crystals";

    private static final String field15231 = "core/position_color";

    private static final String field15232 = "core/position_color";

    private static final String field15233 = "pipeline/target_crystals_depth";

    private static final String field15234 = "core/position_color";

    private static final String field15235 = "core/position_color";

    private static final String field15236 = "pipeline/target_scan";

    private static final String field15237 = "core/scan";

    private static final String field15238 = "core/scan";

    private static final String TEXT_SAMPLER0_5 = "Sampler0";

    private static final String TEXT_SCANPARAMS_2 = "ScanParams";

    private static final String field15239 = "pipeline/target_mesh";

    private static final String field15240 = "core/position_color";

    private static final String field15241 = "core/position_color";

    private static final String field15242 = "pipeline/target_mesh_depth";

    private static final String field15243 = "core/position_color";

    private static final String field15244 = "core/position_color";

    private static final float field15245 = 1.5F;

    private static final float field15246 = -1.5F;

    private static final float field15247 = -1.0F;

    private static final float field15248 = -1.0F;

    private static final float field15249 = 0.8F;

    private static final float field15250 = 0.6F;

    private static final float field15251 = 0.9F;

    private static final float field15252 = 0.7F;

    private static final float field15253 = 0.5F;

    private static final float field15254 = 0.4F;

    private static final float field15255 = 0.6F;

    private void operation4508(MatrixStack matrices1, LivingEntity entity2, float floatValue3, float floatValue4, float floatValue5) {
        Quaternionf value6 = DELUXE_CLIENT.gameRenderer.getCamera().getRotation();
        double doubleValue7 = MathHelper.lerp(floatValue3, entity2.lastRenderX, entity2.getX()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x;
        double doubleValue9 = MathHelper.lerp(floatValue3, entity2.lastRenderY, entity2.getY()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y;
        double doubleValue11 = MathHelper.lerp(floatValue3, entity2.lastRenderZ, entity2.getZ()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z;
        byte byteValue13 = 4;
        byte byteValue14 = 15;
        float floatValue15 = entity2.getWidth();
        float floatValue16 = entity2.getHeight() / 2.0F + field15048;
        float floatValue17 = field15049;
        float floatValue18 = field15050;
        float floatValue19 = field15051;
        double doubleValue20 = System.currentTimeMillis() / field15052;
        double doubleValue22 = doubleValue20 * field15053 % field15054;
        double doubleValue24 = Math.toRadians(field15055) / (byteValue14 - 1);
        int intValue26 = 0;
        BufferAllocator buffer27 = this.operation4548(1, byteValue13 * byteValue14 * 4 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize());
        BufferBuilder buffer28 = new BufferBuilder(buffer27, DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        Vector3f position29 = new Vector3f();
        for (int index30 = 0; index30 < byteValue13; index30++) {
            double doubleValue31 = doubleValue20 + index30 * field15056;
            double doubleValue33 = index30 * field15057;
            for (int index35 = 0; index35 < byteValue14; index35++) {
                double doubleValue36 = index35 * doubleValue24;
                double doubleValue38 = doubleValue36 + doubleValue22 + doubleValue33;
                this.operation4518(buffer28, value6, position29, doubleValue7 + floatValue15 * Math.cos(doubleValue38), doubleValue9 + floatValue16 + Math.sin(doubleValue31 + doubleValue36 + index30) * floatValue17, doubleValue11 + floatValue15 * Math.sin(doubleValue38), MathHelper.lerp((float) index35 / (byteValue14 - 1), floatValue18, floatValue19) / 2.0F, 0.0F, RecoveredType323.operation2922(this.operation4532(index35 * 14, floatValue5), floatValue4));
                intValue26++;
            }
        }
        BuiltBuffer buffer42 = buffer28.end();
        try {
            this.operation4547(matrices1, field15058, buffer42, intValue26, false, false, false);
        } catch (Throwable exception41) {
            if (buffer42 != null) {
                try {
                    buffer42.close();
                } catch (Throwable exception40) {
                    exception41.addSuppressed(exception40);
                }
            }
            throw exception41;
        }
        if (buffer42 != null) {
            buffer42.close();
        }
    }

    private void operation4509(MatrixStack matrices1_2, LivingEntity entity2_2, float floatValue3_2, float floatValue4_2, float floatValue5_2) {
        long timestamp6 = System.currentTimeMillis();
        this.field14729 = this.field14729 + Math.min(timestamp6 - this.field14730, field15101) / field15102 * field15103;
        this.field14730 = timestamp6;
        float floatValue8_2 = this.operation4536(field15104, field15105);
        float floatValue9_3 = timestamp6 - this.field14727 < field15106 ? 1.0F - Math.abs((float) (timestamp6 - this.field14727) / field15107 * 2.0F - 1.0F) : 0.0F;
        float floatValue10_3 = (float) (MathHelper.lerp(floatValue8_2, this.field14723.x, MathHelper.lerp(floatValue3_2, entity2_2.lastRenderX, entity2_2.getX())) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
        float floatValue11_4 = (float) (MathHelper.lerp(floatValue8_2, this.field14723.y, MathHelper.lerp(floatValue3_2, entity2_2.lastRenderY, entity2_2.getY())) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y);
        float floatValue12 = (float) (MathHelper.lerp(floatValue8_2, this.field14723.z, MathHelper.lerp(floatValue3_2, entity2_2.lastRenderZ, entity2_2.getZ())) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
        float floatValue13 = MathHelper.lerp(floatValue8_2, this.field14724, entity2_2.getHeight());
        float floatValue14 = Math.max(MathHelper.lerp(floatValue8_2, this.field14725, entity2_2.getWidth()), field15108) * field15109 * (field15110 + field15111 * floatValue4_2);
        float floatValue15_2 = (float) (Math.abs(1.0 + Math.sin(this.field14729 - field15112)) * field15113 * floatValue13);
        float floatValue16_2 = (float) (Math.abs(1.0 + Math.sin(this.field14729)) * field15114 * floatValue13);
        boolean flag17 = RecoveredType170.operation3979(DELUXE_CLIENT.player, entity2_2);
        int intValue18 = 0;
        BufferBuilder buffer19 = new BufferBuilder(this.operation4548(0, 1440 * VertexFormats.POSITION_COLOR.getVertexSize()), DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        for (int index20 = 0; index20 < 360; index20++) {
            buffer19.vertex(floatValue10_3 + MathHelper.cos((float) Math.toRadians(index20)) * floatValue14, floatValue11_4 + floatValue16_2, floatValue12 + MathHelper.sin((float) Math.toRadians(index20)) * floatValue14).color(RecoveredType323.operation2922(RecoveredType323.operation2924(this.operation4524(index20), field15115, floatValue9_3), floatValue4_2));
            buffer19.vertex(floatValue10_3 + MathHelper.cos((float) Math.toRadians(index20)) * floatValue14, floatValue11_4 + floatValue15_2, floatValue12 + MathHelper.sin((float) Math.toRadians(index20)) * floatValue14).color(RecoveredType323.operation2922(RecoveredType323.operation2924(this.operation4524(index20), field15116, floatValue9_3), floatValue4_2 * field15117));
            buffer19.vertex(floatValue10_3 + MathHelper.cos((float) Math.toRadians(index20 + 1)) * floatValue14, floatValue11_4 + floatValue15_2, floatValue12 + MathHelper.sin((float) Math.toRadians(index20 + 1)) * floatValue14).color(RecoveredType323.operation2922(RecoveredType323.operation2924(this.operation4524(index20 + 1), field15118, floatValue9_3), floatValue4_2 * field15119));
            buffer19.vertex(floatValue10_3 + MathHelper.cos((float) Math.toRadians(index20 + 1)) * floatValue14, floatValue11_4 + floatValue16_2, floatValue12 + MathHelper.sin((float) Math.toRadians(index20 + 1)) * floatValue14).color(RecoveredType323.operation2922(RecoveredType323.operation2924(this.operation4524(index20 + 1), field15120, floatValue9_3), floatValue4_2));
            intValue18++;
        }
        BuiltBuffer buffer26 = buffer19.end();
        try {
            this.operation4547(matrices1_2, null, buffer26, intValue18, flag17, false, true);
        } catch (Throwable exception24) {
            if (buffer26 != null) {
                try {
                    buffer26.close();
                } catch (Throwable exception23) {
                    exception24.addSuppressed(exception23);
                }
            }
            throw exception24;
        }
        if (buffer26 != null) {
            buffer26.close();
        }
        VertexConsumer value25 = DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().getBuffer(RenderLayers.lines());
        for (int index27 = 0; index27 < 360; index27++) {
            value25.vertex(matrices1_2.peek(), floatValue10_3 + MathHelper.cos((float) Math.toRadians(index27)) * floatValue14, floatValue11_4 + floatValue16_2, floatValue12 + MathHelper.sin((float) Math.toRadians(index27)) * floatValue14).color(RecoveredType323.operation2922(RecoveredType323.operation2924(RecoveredType323.operation2924(this.operation4524(index27), -1, field15121), field15122, floatValue9_3), floatValue4_2)).normal(matrices1_2.peek(), -MathHelper.sin((float) Math.toRadians(index27)), 0.0F, MathHelper.cos((float) Math.toRadians(index27))).lineWidth(1.0F);
            value25.vertex(matrices1_2.peek(), floatValue10_3 + MathHelper.cos((float) Math.toRadians(index27 + 1)) * floatValue14, floatValue11_4 + floatValue16_2, floatValue12 + MathHelper.sin((float) Math.toRadians(index27 + 1)) * floatValue14).color(RecoveredType323.operation2922(RecoveredType323.operation2924(RecoveredType323.operation2924(this.operation4524(index27 + 1), -1, field15123), field15124, floatValue9_3), floatValue4_2)).normal(matrices1_2.peek(), -MathHelper.sin((float) Math.toRadians(index27)), 0.0F, MathHelper.cos((float) Math.toRadians(index27))).lineWidth(1.0F);
        }
        DELUXE_CLIENT.getBufferBuilders().getEntityVertexConsumers().draw();
    }

    private float operation4510(int intValue1, int intValue2, int intValue3, float floatValue4_3) {
        return MathHelper.lerp(floatValue4_3 * floatValue4_3 * (field14957 - 2.0F * floatValue4_3), this.operation4529(intValue1, intValue2, intValue3), this.operation4529(intValue1, intValue2, intValue3 + 1));
    }

    private int operation4511(BufferBuilder buffer1, float[] floatValue2, Matrix4f value3, int intValue4) {
        for (byte byteValue5 = 0; byteValue5 < floatValue2.length; byteValue5 += 3) {
            value3.transformPosition(floatValue2[byteValue5], floatValue2[byteValue5 + 1], floatValue2[byteValue5 + 2], this.field14719);
            buffer1.vertex(this.field14719.x, this.field14719.y, this.field14719.z).color(intValue4);
            if (byteValue5 % 9 == 6) {
                buffer1.vertex(this.field14719.x, this.field14719.y, this.field14719.z).color(intValue4);
            }
        }
        return floatValue2.length / 9;
    }

    private RecoveredType226() {
        this.field14660 = new RecoveredType220(field14732);
        this.field14663 = System.currentTimeMillis();
        this.field14666 = System.currentTimeMillis();
        this.field14671 = new float[192];
        this.field14672 = new float[192];
        this.field14673 = new float[64];
        this.field14675 = new ArrayList<>();
        this.field14679 = new Vector3f();
        this.field14685 = new HashMap<>();
        this.field14690 = System.currentTimeMillis();
        this.field14691 = new float[120];
        this.field14692 = new RecoveredType53();
        this.field14693 = new RecoveredType53();
        this.field14694 = new RecoveredType53();
        this.field14695 = new double[720];
        this.field14698 = new HashMap<>();
        this.field14699 = new RecoveredType220(field14733);
        this.field14702 = new float[3];
        this.field14703 = System.currentTimeMillis();
        this.field14705 = new GpuBuffer[8];
        this.field14707 = new BufferAllocator[2];
        this.field14708 = new HashMap<>();
        this.field14714 = new Matrix4f();
        this.field14717 = new HashMap<>();
        this.field14718 = new Matrix4f();
        this.field14719 = new Vector3f();
        this.field14720 = new Vector3f();
        this.field14721 = new Vector3f();
        this.field14722 = new Vector3f();
        this.field14723 = Vec3d.ZERO;
        this.field14730 = System.currentTimeMillis();
        this.field14731 = value1x -> {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null) {
                this.field14706 = 0;
                LivingEntity entity2_12 = AttackAura.getInstance().isEnabled() && AttackAura.getInstance().getField8685() != null ? AttackAura.getInstance().getField8685() : (AimAssist.getInstance().isEnabled() && AimAssist.getInstance().getField6099() != null ? AimAssist.getInstance().getField6099() : (TriggerBot.getInstance().isEnabled() ? TriggerBot.getInstance().getField7419() : null));
                if (entity2_12 != null && entity2_12 != this.field14661) {
                    if (this.field14661 != null && !this.field14661.isRemoved()) {
                        this.field14723 = this.field14661.getEntityPos();
                        this.field14724 = this.field14661.getHeight();
                        this.field14725 = this.field14661.getWidth();
                        this.field14726 = System.currentTimeMillis();
                    }
                    this.field14728 = entity2_12.hurtTime;
                    this.field14661 = entity2_12;
                    this.field14660.operation4386(0.0);
                    this.field14687 = 0.0F;
                    this.field14688 = System.currentTimeMillis();
                    this.field14689 = 0.0F;
                    this.field14697 = 0.0F;
                    this.field14690 = System.currentTimeMillis();
                    this.field14692.operation1166(0.0);
                    this.field14693.operation1166(0.0);
                    this.field14694.operation1166(0.0);
                    this.field14699.operation4386(0.0);
                    this.field14701 = System.currentTimeMillis();
                }
                this.field14660.operation4384(entity2_12 != null ? 1.0 : 0.0);
                if (this.field14661 != null) {
                    if (this.field14661.isRemoved()) {
                        this.field14660.operation4384(0.0);
                    }
                    float floatValue3_20 = (float) this.field14660.operation4387();
                    if (floatValue3_20 < field15208) {
                        if (entity2_12 == null) {
                            this.field14661 = null;
                        }
                        this.field14662 = 0.0F;
                    } else {
                        float floatValue4_16 = this.field14661.hurtTime / field15209;
                        if (this.field14661.hurtTime > this.field14728) {
                            this.field14727 = System.currentTimeMillis();
                        }
                        this.field14728 = this.field14661.hurtTime;
                        if (this.field14657.operation5067(field15210)) {
                            if (Tags.getInstance().operation505()) {
                                this.field14710 = true;
                                this.field14711 = floatValue3_20;
                                this.field14712 = floatValue4_16;
                                this.field14713 = value1x.getField16376();
                                this.field14714.set(value1x.getField16375().peek().getPositionMatrix());
                                this.field14715 = RenderSystem.getProjectionMatrixBuffer();
                                this.field14716 = RenderSystem.getProjectionType();
                            } else if (this.field14658.operation5067(field15211)) {
                                this.operation4508(value1x.getField16375(), this.field14661, value1x.getField16376(), floatValue3_20, floatValue4_16);
                            } else if (this.field14658.operation5067(field15212)) {
                                this.operation4540(value1x.getField16375(), this.field14661, value1x.getField16376(), floatValue3_20, floatValue4_16);
                            } else {
                                this.operation4530(value1x.getField16375(), this.field14661, value1x.getField16376(), floatValue3_20, floatValue4_16);
                            }
                        }
                        if (this.field14657.operation5067(field15213)) {
                            this.operation4512(value1x.getField16375(), this.field14661, value1x.getField16376(), floatValue3_20, floatValue4_16);
                        }
                        if (this.field14657.operation5067(field15214) && this.field14659.operation5067(field15215)) {
                            this.operation4509(value1x.getField16375(), this.field14661, value1x.getField16376(), floatValue3_20, floatValue4_16);
                        }
                        if (this.field14657.operation5067(field15216) && !this.field14659.operation5067(field15217)) {
                            this.operation4515(value1x.getField16375(), this.field14661, value1x.getField16376(), floatValue3_20, floatValue4_16);
                        }
                        if (this.field14657.operation5067(field15218)) {
                            this.operation4549(value1x.getField16375(), this.field14661, value1x.getField16376(), floatValue3_20, floatValue4_16);
                        }
                        if (this.field14657.operation5067(field15219)) {
                            this.operation4531(value1x.getField16375(), this.field14661, value1x.getField16376(), floatValue3_20, floatValue4_16);
                        }
                        if (this.field14657.operation5067(field15220)) {
                            this.operation4535(value1x.getField16375(), this.field14661, value1x.getField16376(), floatValue3_20, floatValue4_16);
                        }
                        if (this.field14657.operation5067(field15221)) {
                            this.operation4538(value1x.getField16375(), this.field14661, value1x.getField16376(), floatValue3_20, floatValue4_16);
                        }
                    }
                }
            }
        };
        this.field14657 = new RecoveredType311(field14734, field14735, field14736, field14737, field14738, field14739, field14740, field14741, field14742, field14743);
        this.field14658 = new RecoveredType311(field14744, field14745, field14746, field14747, field14748);
        this.field14658.operation3277(() -> this.field14657.operation5067(field15223));
        this.field14659 = new RecoveredType311(field14749, field14750, field14751, field14752, field14753);
        this.field14659.operation3277(() -> this.field14657.operation5067(field15222));
        for (int index1 = 0; index1 < this.field14691.length; index1++) {
            this.field14691[index1] = ThreadLocalRandom.current().nextFloat() * field14754;
        }
    }

    private void operation4512(MatrixStack matrices1_3, LivingEntity entity2_3, float floatValue3_3, float floatValue4_4, float floatValue5_3) {
        long timestamp6_2 = System.currentTimeMillis();
        this.field14662 = this.field14662 + (float) Math.min(timestamp6_2 - this.field14663, field14759) / field14760;
        this.field14663 = timestamp6_2;
        this.field14664 = entity2_3.hurtTime > 0 ? entity2_3.hurtTime / field14761 : Math.max(0.0F, this.field14664 - field14762);
        int intValue8_3 = (int) this.field14662;
        float floatValue9_4 = this.field14662 - intValue8_3;
        float floatValue10_4 = entity2_3.getHeight();
        float floatValue11_5 = entity2_3.getWidth() * field14763 + field14764;
        float floatValue12_2 = (float) (MathHelper.lerp(floatValue3_3, entity2_3.lastRenderX, entity2_3.getX()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
        float floatValue13_2 = (float) (MathHelper.lerp(floatValue3_3, entity2_3.lastRenderY, entity2_3.getY()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y);
        float floatValue14_2 = (float) (MathHelper.lerp(floatValue3_3, entity2_3.lastRenderZ, entity2_3.getZ()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
        boolean flag15 = RecoveredType170.operation3979(DELUXE_CLIENT.player, entity2_3);
        this.field14680 = floatValue10_4 * field14765;
        this.field14682 = floatValue10_4 * field14766;
        this.field14678 = DELUXE_CLIENT.gameRenderer.getCamera().getRotation();
        int intValue16 = 0;
        int intValue17 = 0;
        BufferAllocator buffer18 = this.operation4548(0, 2048 * VertexFormats.POSITION_COLOR.getVertexSize());
        BufferAllocator buffer19_2 = this.operation4548(1, 2048 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize());
        this.field14676 = new BufferBuilder(buffer18, DrawMode.QUADS, VertexFormats.POSITION_COLOR);
        this.field14677 = new BufferBuilder(buffer19_2, DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        for (int index20_2 = 0; index20_2 < 3; index20_2++) {
            float floatValue21 = this.field14662 * field14767 + index20_2 / field14768;
            int index22 = (int) Math.floor(floatValue21);
            float floatValue23 = floatValue21 - index22;
            float floatValue24 = MathHelper.clamp(floatValue23 / field14769, 0.0F, 1.0F) * (1.0F - MathHelper.clamp((floatValue23 - field14770) / field14771, 0.0F, 1.0F)) * MathHelper.clamp(field14772 + field14773 * this.operation4510(index20_2, 900, intValue8_3, floatValue9_4), 0.0F, 1.0F) * floatValue4_4;
            if (!(floatValue24 < field14774)) {
                this.field14683 = RecoveredType323.operation2922(RecoveredType323.operation2930(RecoveredType323.operation2924(RecoveredType323.operation2924(-1, -1, (float) (Math.sin(System.currentTimeMillis() / field14775 + Math.toRadians(field14776)) + 1.0) / 2.0F), field14777, floatValue5_3), 255), floatValue24);
                this.field14684 = RecoveredType323.operation2922(this.field14683, field14778);
                float floatValue25 = this.operation4529(index20_2, 11, index22) * field14779;
                float floatValue26 = field14780 + field14781 * Math.abs(this.operation4529(index20_2, 12, index22));
                float floatValue27 = this.operation4529(index20_2, 13, index22) >= 0.0F ? 1.0F : field14782;
                float floatValue28 = floatValue10_4 * (field14783 + field14784 * this.operation4529(index20_2, 14, index22));
                float floatValue29 = floatValue10_4 * field14785;
                float floatValue30 = floatValue11_5 * (1.0F + field14786 * this.operation4529(index20_2, 15, index22));
                float floatValue31 = floatValue10_4 * field14787 * MathHelper.sin(this.field14662 * field14788 + index20_2 * field14789);
                float floatValue32 = 0.0F;
                float floatValue33 = 0.0F;
                float floatValue34 = 0.0F;
                for (int index35_2 = 0; index35_2 <= 3; index35_2++) {
                    float floatValue36 = index35_2 / field14790;
                    float floatValue37 = floatValue25 + this.field14662 * field14791 + floatValue27 * floatValue26 * field14792 * floatValue36;
                    float floatValue38 = floatValue12_2 + MathHelper.cos(floatValue37) * floatValue30;
                    float floatValue39 = floatValue13_2 + floatValue28 - floatValue29 * floatValue36 + floatValue31;
                    float floatValue40 = floatValue14_2 + MathHelper.sin(floatValue37) * floatValue30;
                    if (index35_2 > 0) {
                        intValue17 += this.operation4523(floatValue32, floatValue33, floatValue34, floatValue38, floatValue39, floatValue40, (index20_2 * 131 + index35_2) * 17 + index22 * 101 | 1, intValue8_3, floatValue9_4, index35_2 == 3);
                    }
                    floatValue32 = floatValue38;
                    floatValue33 = floatValue39;
                    floatValue34 = floatValue40;
                }
            }
        }
        intValue16 = intValue17;
        if (intValue17 > 0) {
            BuiltBuffer buffer46 = this.field14677.end();
            try {
                this.operation4547(matrices1_3, field14793, buffer46, intValue16, flag15, false, false);
            } catch (Throwable exception44) {
                if (buffer46 != null) {
                    try {
                        buffer46.close();
                    } catch (Throwable exception42) {
                        exception44.addSuppressed(exception42);
                    }
                }
                throw exception44;
            }
            if (buffer46 != null) {
                buffer46.close();
            }
        }
        if (intValue17 > 0) {
            BuiltBuffer buffer47 = this.field14676.end();
            try {
                this.operation4547(matrices1_3, null, buffer47, intValue17, flag15, false, false);
            } catch (Throwable exception43) {
                if (buffer47 != null) {
                    try {
                        buffer47.close();
                    } catch (Throwable exception41_2) {
                        exception43.addSuppressed(exception41_2);
                    }
                }
                throw exception43;
            }
            if (buffer47 != null) {
                buffer47.close();
            }
        }
    }

    private void operation4515(MatrixStack matrices1_4, LivingEntity entity2_4, float floatValue3_4, float floatValue4_5, float floatValue5_4) {
        long timestamp6_3 = System.currentTimeMillis();
        this.field14665 = this.field14665 + (float) Math.min(timestamp6_3 - this.field14666, field14818) / field14819;
        this.field14666 = timestamp6_3;
        this.field14667 = entity2_4.hurtTime > 0 ? entity2_4.hurtTime / field14820 : Math.max(0.0F, this.field14667 - field14821);
        if (!this.field14659.operation5067(field14822)) {
            if (this.field14659.operation5067(field14823)) {
                float floatValue45 = entity2_4.getHeight();
                float floatValue47 = (float) (System.currentTimeMillis() % field14824) / field14825 * field14826;
                float floatValue49 = field14827 + field14828 * MathHelper.cos(floatValue47);
                float floatValue51 = MathHelper.sin(floatValue47);
                float floatValue53 = this.operation4525(0.0F, 1.0F, this.operation4525(0.0F, 1.0F, MathHelper.clamp(floatValue4_5, 0.0F, 1.0F)));
                float floatValue55 = MathHelper.lerp(floatValue49, field14829, floatValue45 - field14830);
                float floatValue57 = MathHelper.clamp(floatValue55 + floatValue51 * Math.min(field14831, floatValue45 * field14832) * this.operation4525(0.0F, 1.0F, MathHelper.clamp(floatValue4_5, 0.0F, 1.0F)), field14833, floatValue45 - field14834);
                float floatValue59 = (float) (MathHelper.lerp(floatValue3_4, entity2_4.lastRenderX, entity2_4.getX()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
                float floatValue61 = (float) (MathHelper.lerp(floatValue3_4, entity2_4.lastRenderZ, entity2_4.getZ()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                float floatValue63 = (float) (MathHelper.lerp(floatValue3_4, entity2_4.lastRenderY, entity2_4.getY()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y);
                int intValue65 = this.operation4532(0.0F, this.field14667);
                int intValue67 = RecoveredType323.operation2924(intValue65, -1, field14835 * (1.0F - this.field14667));
                float floatValue69 = floatValue53 * (float) Math.sqrt(Math.abs(floatValue51));
                float floatValue71 = floatValue45 * field14836;
                boolean flag74 = RecoveredType170.operation3979(DELUXE_CLIENT.player, entity2_4);
                float[] floatValue77 = new float[] { 0.0F, field14837, field14838, 1.0F };
                int[] intValue79 = new int[] { 125, 72, 24, 0 };
                int intValue81 = 0;
                BufferAllocator buffer87 = this.operation4548(0, 16384 * VertexFormats.POSITION_COLOR.getVertexSize());
                BufferBuilder buffer89 = new BufferBuilder(buffer87, DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                for (int index91 = 0; index91 < floatValue77.length - 1; index91++) {
                    intValue81 += this.operation4527(buffer89, floatValue59, floatValue63, floatValue61, entity2_4, floatValue45, floatValue53, MathHelper.lerp(floatValue77[index91], floatValue55, floatValue57), MathHelper.lerp(floatValue77[index91 + 1], floatValue55, floatValue57), 0.0F, 0.0F, RecoveredType323.operation2930(intValue65, (int) (intValue79[index91] * floatValue69)), RecoveredType323.operation2930(intValue65, (int) (intValue79[index91 + 1] * floatValue69)));
                }
                intValue81 += this.operation4527(buffer89, floatValue59, floatValue63, floatValue61, entity2_4, floatValue45, floatValue53, Math.max(0.0F, floatValue55 - field14839), floatValue55, field14840, field14841, RecoveredType323.operation2930(intValue65, 0), RecoveredType323.operation2930(intValue65, (int) (field14842 * floatValue53)));
                intValue81 += this.operation4527(buffer89, floatValue59, floatValue63, floatValue61, entity2_4, floatValue45, floatValue53, floatValue55, Math.min(floatValue45, floatValue55 + field14843), field14844, field14845, RecoveredType323.operation2930(intValue65, (int) (field14846 * floatValue53)), RecoveredType323.operation2930(intValue65, 0));
                intValue81 += this.operation4527(buffer89, floatValue59, floatValue63, floatValue61, entity2_4, floatValue45, floatValue53, floatValue55 - floatValue71, floatValue55 + floatValue71, field14847, field14848, RecoveredType323.operation2930(intValue67, (int) (field14849 * floatValue53)), RecoveredType323.operation2930(intValue67, (int) (field14850 * floatValue53)));
                for (int index92 = 1; index92 <= 5; index92++) {
                    intValue81 += this.operation4527(buffer89, floatValue59, floatValue63, floatValue61, entity2_4, floatValue45, floatValue53, MathHelper.lerp(index92 / field14851, floatValue55, floatValue57) - floatValue71, MathHelper.lerp(index92 / field14852, floatValue55, floatValue57) + floatValue71, field14853, field14854, RecoveredType323.operation2930(intValue65, (int) ((1.0F - index92 / field14855) * field14856 * floatValue69)), RecoveredType323.operation2930(intValue65, (int) ((1.0F - index92 / field14857) * field14858 * floatValue69)));
                }
                if (intValue81 > 0) {
                    BuiltBuffer buffer93 = buffer89.end();
                    try {
                        this.operation4547(matrices1_4, null, buffer93, intValue81, flag74, false, false);
                    } catch (Throwable exception43_2) {
                        if (buffer93 != null) {
                            try {
                                buffer93.close();
                            } catch (Throwable exception39) {
                                exception43_2.addSuppressed(exception39);
                            }
                        }
                        throw exception43_2;
                    }
                    if (buffer93 != null) {
                        buffer93.close();
                    }
                }
            } else if (this.field14659.operation5067(field14859)) {
                float floatValue44 = (float) (System.currentTimeMillis() % field14860);
                float floatValue46 = floatValue44 > field14861 ? field14862 : 1.0F;
                float floatValue48 = floatValue46 < 0.0F ? floatValue44 / field14863 - 1.0F : 1.0F - floatValue44 / field14864;
                float floatValue50 = floatValue48 < field14865 ? 2.0F * floatValue48 * floatValue48 : 1.0F - (float) Math.pow(field14866 * floatValue48 + 2.0F, field14867) / 2.0F;
                float floatValue52 = entity2_4.getHeight() + field14868;
                float floatValue54 = entity2_4.getWidth() * field14869;
                float floatValue56 = entity2_4.getHeight() * field14870;
                float floatValue58 = (float) (MathHelper.lerp(floatValue3_4, entity2_4.lastRenderX, entity2_4.getX()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
                float floatValue60 = (float) (MathHelper.lerp(floatValue3_4, entity2_4.lastRenderZ, entity2_4.getZ()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                float floatValue62 = (float) (MathHelper.lerp(floatValue3_4, entity2_4.lastRenderY, entity2_4.getY()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y) + floatValue52 * floatValue50;
                float floatValue64 = floatValue52 * field14871 * Math.min(floatValue50, 1.0F - floatValue50) * floatValue46;
                int intValue66 = RecoveredType323.operation2922(this.operation4532(0.0F, this.field14667), floatValue4_5);
                int intValue68 = RecoveredType323.operation2922(intValue66, field14872);
                int intValue70 = RecoveredType323.operation2930(intValue66, 0);
                boolean flag73 = RecoveredType170.operation3979(DELUXE_CLIENT.player, entity2_4);
                int intValue75 = 0;
                BufferAllocator buffer78 = this.operation4548(0, 8192 * VertexFormats.POSITION_COLOR.getVertexSize());
                BufferBuilder buffer80 = new BufferBuilder(buffer78, DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                for (byte byteValue85 = 0; byteValue85 < 360; byteValue85 += 3) {
                    float floatValue88 = MathHelper.cos((float) Math.toRadians(byteValue85));
                    float floatValue90 = MathHelper.sin((float) Math.toRadians(byteValue85));
                    float floatValue97 = MathHelper.cos((float) Math.toRadians(byteValue85 + 3));
                    float floatValue98 = MathHelper.sin((float) Math.toRadians(byteValue85 + 3));
                    buffer80.vertex(floatValue58 + floatValue88 * (floatValue54 - floatValue56), floatValue62, floatValue60 + floatValue90 * (floatValue54 - floatValue56)).color(intValue66);
                    buffer80.vertex(floatValue58 + floatValue97 * (floatValue54 - floatValue56), floatValue62, floatValue60 + floatValue98 * (floatValue54 - floatValue56)).color(intValue66);
                    buffer80.vertex(floatValue58 + floatValue97 * (floatValue54 + floatValue56), floatValue62, floatValue60 + floatValue98 * (floatValue54 + floatValue56)).color(intValue66);
                    buffer80.vertex(floatValue58 + floatValue88 * (floatValue54 + floatValue56), floatValue62, floatValue60 + floatValue90 * (floatValue54 + floatValue56)).color(intValue66);
                    intValue75++;
                    buffer80.vertex(floatValue58 + floatValue88 * floatValue54, floatValue62, floatValue60 + floatValue90 * floatValue54).color(intValue68);
                    buffer80.vertex(floatValue58 + floatValue97 * floatValue54, floatValue62, floatValue60 + floatValue98 * floatValue54).color(intValue68);
                    buffer80.vertex(floatValue58 + floatValue97 * floatValue54, floatValue62 + floatValue64, floatValue60 + floatValue98 * floatValue54).color(intValue70);
                    buffer80.vertex(floatValue58 + floatValue88 * floatValue54, floatValue62 + floatValue64, floatValue60 + floatValue90 * floatValue54).color(intValue70);
                    intValue75++;
                }
                if (intValue75 > 0) {
                    BuiltBuffer buffer86 = buffer80.end();
                    try {
                        this.operation4547(matrices1_4, null, buffer86, intValue75, flag73, false, false);
                    } catch (Throwable exception42_2) {
                        if (buffer86 != null) {
                            try {
                                buffer86.close();
                            } catch (Throwable exception38) {
                                exception42_2.addSuppressed(exception38);
                            }
                        }
                        throw exception42_2;
                    }
                    if (buffer86 != null) {
                        buffer86.close();
                    }
                }
            } else {
                float floatValue8_3 = this.field14665 * field14873;
                float floatValue9_5 = field14874 + field14875 * MathHelper.sin(floatValue8_3);
                float floatValue10_5 = -MathHelper.cos(floatValue8_3);
                float floatValue11_6 = this.field14665 * field14876;
                float floatValue12_3 = (float) (MathHelper.lerp(floatValue3_4, entity2_4.lastRenderX, entity2_4.getX()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
                float floatValue13_3 = (float) (MathHelper.lerp(floatValue3_4, entity2_4.lastRenderZ, entity2_4.getZ()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
                float floatValue14_3 = (float) (MathHelper.lerp(floatValue3_4, entity2_4.lastRenderY, entity2_4.getY()) + (entity2_4.getHeight() + field14877) * floatValue9_5 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y);
                float floatValue15_3 = entity2_4.getWidth() * field14878 + 1.0F * (1.0F - floatValue4_5);
                float floatValue16_3 = entity2_4.getHeight() * field14879;
                int intValue17_2 = RecoveredType323.operation2922(this.operation4532(0.0F, this.field14667), floatValue4_5);
                int intValue18_2 = RecoveredType323.operation2922(intValue17_2, field14880);
                int intValue19 = RecoveredType323.operation2922(intValue17_2, field14881);
                int intValue20 = RecoveredType323.operation2922(intValue17_2, field14882);
                boolean flag21 = RecoveredType170.operation3979(DELUXE_CLIENT.player, entity2_4);
                int intValue22 = 0;
                int intValue23 = 0;
                BufferAllocator buffer24 = this.operation4548(0, 8192 * VertexFormats.POSITION_COLOR.getVertexSize());
                BufferAllocator buffer25 = this.operation4548(1, 48 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize());
                BufferBuilder buffer26_2 = new BufferBuilder(buffer24, DrawMode.QUADS, VertexFormats.POSITION_COLOR);
                BufferBuilder buffer27_2 = new BufferBuilder(buffer25, DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                Vector3f position28 = new Vector3f();
                for (byte byteValue29 = 0; byteValue29 < 360; byteValue29 += 3) {
                    float floatValue30_2 = MathHelper.cos((float) Math.toRadians(byteValue29));
                    float floatValue31_2 = MathHelper.sin((float) Math.toRadians(byteValue29));
                    float floatValue32_2 = MathHelper.cos((float) Math.toRadians(byteValue29 + 3));
                    float floatValue33_2 = MathHelper.sin((float) Math.toRadians(byteValue29 + 3));
                    buffer26_2.vertex(floatValue12_3 + floatValue30_2 * (floatValue15_3 - floatValue16_3), floatValue14_3, floatValue13_3 + floatValue31_2 * (floatValue15_3 - floatValue16_3)).color(intValue17_2);
                    buffer26_2.vertex(floatValue12_3 + floatValue32_2 * (floatValue15_3 - floatValue16_3), floatValue14_3, floatValue13_3 + floatValue33_2 * (floatValue15_3 - floatValue16_3)).color(intValue17_2);
                    buffer26_2.vertex(floatValue12_3 + floatValue32_2 * (floatValue15_3 + floatValue16_3), floatValue14_3, floatValue13_3 + floatValue33_2 * (floatValue15_3 + floatValue16_3)).color(intValue17_2);
                    buffer26_2.vertex(floatValue12_3 + floatValue30_2 * (floatValue15_3 + floatValue16_3), floatValue14_3, floatValue13_3 + floatValue31_2 * (floatValue15_3 + floatValue16_3)).color(intValue17_2);
                    intValue22++;
                    float floatValue34_2 = (field14883 + field14884 * MathHelper.sin((float) Math.toRadians(byteValue29) * field14885 - floatValue11_6)) * floatValue10_5;
                    float floatValue35 = (field14886 + field14887 * MathHelper.sin((float) Math.toRadians(byteValue29 + 3) * field14888 - floatValue11_6)) * floatValue10_5;
                    buffer26_2.vertex(floatValue12_3 + floatValue30_2 * floatValue15_3, floatValue14_3, floatValue13_3 + floatValue31_2 * floatValue15_3).color(intValue18_2);
                    buffer26_2.vertex(floatValue12_3 + floatValue32_2 * floatValue15_3, floatValue14_3, floatValue13_3 + floatValue33_2 * floatValue15_3).color(intValue18_2);
                    buffer26_2.vertex(floatValue12_3 + floatValue32_2 * floatValue15_3, floatValue14_3 + floatValue35, floatValue13_3 + floatValue33_2 * floatValue15_3).color(intValue19);
                    buffer26_2.vertex(floatValue12_3 + floatValue30_2 * floatValue15_3, floatValue14_3 + floatValue34_2, floatValue13_3 + floatValue31_2 * floatValue15_3).color(intValue19);
                    intValue22++;
                }
                for (byte byteValue94 = 0; byteValue94 < 360; byteValue94 += 7) {
                    this.operation4518(buffer27_2, DELUXE_CLIENT.gameRenderer.getCamera().getRotation(), position28, floatValue12_3 + MathHelper.cos((float) Math.toRadians(byteValue94)) * floatValue15_3, floatValue14_3, floatValue13_3 + MathHelper.sin((float) Math.toRadians(byteValue94)) * floatValue15_3, floatValue15_3 * field14889, 0.0F, intValue20);
                    intValue23++;
                }
                if (intValue23 > 0) {
                    BuiltBuffer buffer95 = buffer27_2.end();
                    try {
                        this.operation4547(matrices1_4, field14890, buffer95, intValue23, flag21, false, false);
                    } catch (Throwable exception41_3) {
                        if (buffer95 != null) {
                            try {
                                buffer95.close();
                            } catch (Throwable exception37) {
                                exception41_3.addSuppressed(exception37);
                            }
                        }
                        throw exception41_3;
                    }
                    if (buffer95 != null) {
                        buffer95.close();
                    }
                }
                if (intValue22 > 0) {
                    BuiltBuffer buffer96 = buffer26_2.end();
                    try {
                        this.operation4547(matrices1_4, null, buffer96, intValue22, flag21, false, false);
                    } catch (Throwable exception40_2) {
                        if (buffer96 != null) {
                            try {
                                buffer96.close();
                            } catch (Throwable exception36) {
                                exception40_2.addSuppressed(exception36);
                            }
                        }
                        throw exception40_2;
                    }
                    if (buffer96 != null) {
                        buffer96.close();
                    }
                }
            }
        }
    }

    public static RecoveredType226 getInstance() {
        if (field14643 == null) {
            field14643 = new RecoveredType226();
        }
        return field14643;
    }

    private void operation4517(VertexConsumer value1, Entry entry2, float[] floatValue3_5, Matrix4f value4, int intValue5, float floatValue6) {
        for (byte byteValue7 = 0; byteValue7 < floatValue3_5.length; byteValue7 += 6) {
            value4.transformPosition(floatValue3_5[byteValue7], floatValue3_5[byteValue7 + 1], floatValue3_5[byteValue7 + 2], this.field14720);
            value4.transformPosition(floatValue3_5[byteValue7 + 3], floatValue3_5[byteValue7 + 4], floatValue3_5[byteValue7 + 5], this.field14721);
            if (!(this.field14722.set(this.field14721).sub(this.field14720).lengthSquared() < field15097)) {
                this.field14722.normalize();
                value1.vertex(entry2, this.field14720.x, this.field14720.y, this.field14720.z).color(intValue5).normal(entry2, this.field14722.x, this.field14722.y, this.field14722.z).lineWidth(floatValue6);
                value1.vertex(entry2, this.field14721.x, this.field14721.y, this.field14721.z).color(intValue5).normal(entry2, this.field14722.x, this.field14722.y, this.field14722.z).lineWidth(floatValue6);
            }
        }
    }

    private void operation4518(BufferBuilder buffer1_2, Quaternionf value2, Vector3f position3, double doubleValue4, double doubleValue6, double doubleValue8, float floatValue10, float floatValue11, int intValue12) {
        value2.transform(position3.set(-floatValue10, -floatValue10, -floatValue11));
        buffer1_2.vertex((float) (doubleValue4 + position3.x), (float) (doubleValue6 + position3.y), (float) (doubleValue8 + position3.z)).texture(0.0F, 0.0F).color(intValue12);
        value2.transform(position3.set(-floatValue10, floatValue10, -floatValue11));
        buffer1_2.vertex((float) (doubleValue4 + position3.x), (float) (doubleValue6 + position3.y), (float) (doubleValue8 + position3.z)).texture(0.0F, 1.0F).color(intValue12);
        value2.transform(position3.set(floatValue10, floatValue10, -floatValue11));
        buffer1_2.vertex((float) (doubleValue4 + position3.x), (float) (doubleValue6 + position3.y), (float) (doubleValue8 + position3.z)).texture(1.0F, 1.0F).color(intValue12);
        value2.transform(position3.set(floatValue10, -floatValue10, -floatValue11));
        buffer1_2.vertex((float) (doubleValue4 + position3.x), (float) (doubleValue6 + position3.y), (float) (doubleValue8 + position3.z)).texture(1.0F, 0.0F).color(intValue12);
    }

    private int operation4520(BufferBuilder buffer1_3, float[] floatValue2_2, Matrix4f value3_2, int intValue4_2, float floatValue5_5) {
        int intValue6 = 0;
        for (byte byteValue7_2 = 0; byteValue7_2 < floatValue2_2.length; byteValue7_2 += 6) {
            value3_2.transformPosition(floatValue2_2[byteValue7_2], floatValue2_2[byteValue7_2 + 1], floatValue2_2[byteValue7_2 + 2], this.field14720);
            value3_2.transformPosition(floatValue2_2[byteValue7_2 + 3], floatValue2_2[byteValue7_2 + 4], floatValue2_2[byteValue7_2 + 5], this.field14721);
            if (!(this.field14722.set(this.field14721).sub(this.field14720).cross(this.field14720.x + this.field14721.x, this.field14720.y + this.field14721.y, this.field14720.z + this.field14721.z).lengthSquared() < field15098)) {
                this.field14722.normalize(floatValue5_5 / DELUXE_CLIENT.getWindow().getFramebufferHeight() * (float) Math.tan(Math.toRadians(((Integer) DELUXE_CLIENT.options.getFov().getValue()).intValue()) / field15099) * (float) Math.sqrt((this.field14720.x + this.field14721.x) * (this.field14720.x + this.field14721.x) + (this.field14720.y + this.field14721.y) * (this.field14720.y + this.field14721.y) + (this.field14720.z + this.field14721.z) * (this.field14720.z + this.field14721.z)) * field15100);
                buffer1_3.vertex(this.field14720.x - this.field14722.x, this.field14720.y - this.field14722.y, this.field14720.z - this.field14722.z).color(intValue4_2);
                buffer1_3.vertex(this.field14721.x - this.field14722.x, this.field14721.y - this.field14722.y, this.field14721.z - this.field14722.z).color(intValue4_2);
                buffer1_3.vertex(this.field14721.x + this.field14722.x, this.field14721.y + this.field14722.y, this.field14721.z + this.field14722.z).color(intValue4_2);
                buffer1_3.vertex(this.field14720.x + this.field14722.x, this.field14720.y + this.field14722.y, this.field14720.z + this.field14722.z).color(intValue4_2);
                intValue6++;
            }
        }
        return intValue6;
    }

    private int operation4523(float floatValue1, float floatValue2_3, float floatValue3_6, float floatValue4_6, float floatValue5_6, float floatValue6_2, int intValue7, int intValue8, float floatValue9, boolean flag10) {
        this.field14675.clear();
        this.field14674 = 0;
        this.operation4528(floatValue1, floatValue2_3, floatValue3_6);
        this.operation4550(floatValue1, floatValue2_3, floatValue3_6, floatValue4_6, floatValue5_6, floatValue6_2, 4, intValue7, 0, intValue8, floatValue9);
        int intValue11 = this.operation4539(1.0F, flag10);
        for (int index12 = 0; index12 < this.field14675.size(); index12++) {
            float[] floatValue13_4 = this.field14675.get(index12);
            this.field14674 = 0;
            this.operation4528(floatValue13_4[0], floatValue13_4[1], floatValue13_4[2]);
            this.operation4550(floatValue13_4[0], floatValue13_4[1], floatValue13_4[2], floatValue13_4[3], floatValue13_4[4], floatValue13_4[5], (int) floatValue13_4[6], (int) floatValue13_4[7], (int) floatValue13_4[8], intValue8, floatValue9);
            intValue11 += this.operation4539(floatValue13_4[9], true);
        }
        this.field14675.clear();
        return intValue11;
    }

    private int operation4524(int intValue1_2) {
        float floatValue2_10 = (float) ((intValue1_2 + System.currentTimeMillis() % field15091 / field15092) % field15093 / field15094);
        return floatValue2_10 < field15095 ? RecoveredType323.operation2924(RecoveredType293.field16524, RecoveredType293.field16525, floatValue2_10 * 2.0F) : RecoveredType323.operation2924(RecoveredType293.field16525, RecoveredType293.field16524, (floatValue2_10 - field15096) * 2.0F);
    }

    private float operation4525(float floatValue1_2, float floatValue2_4, float floatValue3_7) {
        return MathHelper.clamp((floatValue3_7 - floatValue1_2) / (floatValue2_4 - floatValue1_2), 0.0F, 1.0F) * MathHelper.clamp((floatValue3_7 - floatValue1_2) / (floatValue2_4 - floatValue1_2), 0.0F, 1.0F) * (field14794 - 2.0F * MathHelper.clamp((floatValue3_7 - floatValue1_2) / (floatValue2_4 - floatValue1_2), 0.0F, 1.0F));
    }

    private int operation4527(BufferBuilder buffer1_4, float floatValue2_5, float floatValue3_8, float floatValue4_7, LivingEntity entity5, float floatValue6_3, float floatValue7, float floatValue8, float floatValue9_2, float floatValue10_2, float floatValue11_2, int intValue12_2, int intValue13) {
        int intValue14 = 0;
        for (byte byteValue15 = 0; byteValue15 < 360; byteValue15 += 2) {
            float floatValue16_4 = MathHelper.cos((float) Math.toRadians(byteValue15));
            float floatValue17_2 = MathHelper.sin((float) Math.toRadians(byteValue15));
            float floatValue18_2 = MathHelper.cos((float) Math.toRadians(byteValue15 + 2));
            float floatValue19_2 = MathHelper.sin((float) Math.toRadians(byteValue15 + 2));
            buffer1_4.vertex(floatValue2_5 + floatValue16_4 * (this.operation4545(entity5, floatValue8 / floatValue6_3, floatValue7) + floatValue10_2), floatValue3_8 + floatValue8, floatValue4_7 + floatValue17_2 * (this.operation4545(entity5, floatValue8 / floatValue6_3, floatValue7) + floatValue10_2)).color(intValue12_2);
            buffer1_4.vertex(floatValue2_5 + floatValue18_2 * (this.operation4545(entity5, floatValue8 / floatValue6_3, floatValue7) + floatValue10_2), floatValue3_8 + floatValue8, floatValue4_7 + floatValue19_2 * (this.operation4545(entity5, floatValue8 / floatValue6_3, floatValue7) + floatValue10_2)).color(intValue12_2);
            buffer1_4.vertex(floatValue2_5 + floatValue18_2 * (this.operation4545(entity5, floatValue9_2 / floatValue6_3, floatValue7) + floatValue11_2), floatValue3_8 + floatValue9_2, floatValue4_7 + floatValue19_2 * (this.operation4545(entity5, floatValue9_2 / floatValue6_3, floatValue7) + floatValue11_2)).color(intValue13);
            buffer1_4.vertex(floatValue2_5 + floatValue16_4 * (this.operation4545(entity5, floatValue9_2 / floatValue6_3, floatValue7) + floatValue11_2), floatValue3_8 + floatValue9_2, floatValue4_7 + floatValue17_2 * (this.operation4545(entity5, floatValue9_2 / floatValue6_3, floatValue7) + floatValue11_2)).color(intValue13);
            intValue14++;
        }
        return intValue14;
    }

    private void operation4528(float floatValue1_3, float floatValue2_6, float floatValue3_9) {
        if (this.field14674 * 3 + 3 > this.field14671.length) {
            this.field14671 = Arrays.copyOf(this.field14671, this.field14671.length * 2);
            this.field14672 = Arrays.copyOf(this.field14672, this.field14672.length * 2);
            this.field14673 = Arrays.copyOf(this.field14673, this.field14673.length * 2);
        }
        this.field14671[this.field14674 * 3] = floatValue1_3;
        this.field14671[this.field14674 * 3 + 1] = floatValue2_6;
        this.field14671[this.field14674 * 3 + 2] = floatValue3_9;
        this.field14674++;
    }

    private float operation4529(int intValue1_3, int intValue2_2, int intValue3_2) {
        int intValue4_4 = intValue1_3 * field14952 + intValue2_2 * field14953 + intValue3_2 * field14954;
        intValue4_4 ^= intValue4_4 >>> 15;
        intValue4_4 *= field14955;
        intValue4_4 ^= intValue4_4 >>> 13;
        return (intValue4_4 >>> 8) / field14956 - 1.0F;
    }

    private void operation4530(MatrixStack matrices1_5, LivingEntity entity2_5, float floatValue3_10, float floatValue4_8, float floatValue5_7) {
        if (DELUXE_CLIENT.getTextureManager().getTexture(Identifier.of(TEXT_DELUXE, field15030)).getGlTextureView() != null && DELUXE_CLIENT.getFramebuffer() != null && DELUXE_CLIENT.getFramebuffer().getColorAttachmentView() != null) {
            Quaternionf value6_2 = DELUXE_CLIENT.gameRenderer.getCamera().getRotation();
            double doubleValue7_2 = MathHelper.lerp(floatValue3_10, entity2_5.lastRenderX, entity2_5.getX()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x;
            double doubleValue9_2 = MathHelper.lerp(floatValue3_10, entity2_5.lastRenderY, entity2_5.getY()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y;
            double doubleValue11_2 = MathHelper.lerp(floatValue3_10, entity2_5.lastRenderZ, entity2_5.getZ()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z;
            this.field14687 = this.field14687 + field15031 * (float) (System.currentTimeMillis() - this.field14688) / field15032;
            this.field14688 = System.currentTimeMillis();
            byte byteValue13_2 = 4;
            byte byteValue14_2 = 15;
            float floatValue15_4 = field15033;
            float floatValue16_5 = field15034;
            float floatValue17_3 = field15035;
            float floatValue18_3 = field15036;
            float floatValue19_3 = field15037;
            float floatValue20 = field15038;
            float floatValue21_2 = field15039;
            float floatValue22 = field15040;
            float floatValue23_2 = field15041;
            float floatValue24_2 = (float) (field15042 * Math.asin(floatValue23_2 / field15043));
            int intValue25 = 0;
            BufferAllocator buffer26_3 = this.operation4548(1, byteValue13_2 * byteValue14_2 * 4 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize());
            BufferBuilder buffer27_3 = new BufferBuilder(buffer26_3, DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
            Vector3f position28_2 = new Vector3f();
            for (int index29 = 0; index29 < byteValue13_2; index29++) {
                float floatValue30_3 = index29 < 2 ? 1.0F : field15044;
                float floatValue31_3 = index29 % 2 == 0 ? field15045 : 1.0F;
                float floatValue32_3 = index29 % 2 == 0 ? floatValue20 : -floatValue20;
                float floatValue33_3 = index29 % 2 == 0 ? floatValue19_3 : -floatValue19_3;
                for (int index34 = 0; index34 < byteValue14_2; index34++) {
                    int index35_3 = index29 % 2 == 0 ? index34 : byteValue14_2 - 1 - index34;
                    float floatValue36_2 = this.field14687 + index35_3 * floatValue24_2;
                    float floatValue37_2 = field15046 * MathHelper.lerp((float) index35_3 / byteValue14_2, floatValue22, floatValue23_2);
                    this.operation4518(buffer27_3, value6_2, position28_2, doubleValue7_2 + floatValue30_3 * (floatValue15_4 * MathHelper.sin(floatValue36_2 + floatValue21_2) + floatValue32_3), doubleValue9_2 + floatValue16_5 + floatValue17_3 * MathHelper.sin(this.field14687 + index35_3 * floatValue18_3) + floatValue33_3, doubleValue11_2 + floatValue30_3 * floatValue31_3 * floatValue15_4 * MathHelper.cos(floatValue36_2 - floatValue21_2), floatValue37_2, 0.0F, RecoveredType323.operation2922(this.operation4532(index29 * 90, floatValue5_7), floatValue4_8));
                    intValue25++;
                }
            }
            BuiltBuffer buffer40 = buffer27_3.end();
            try {
                this.operation4547(matrices1_5, field15047, buffer40, intValue25, RecoveredType170.operation3979(DELUXE_CLIENT.player, entity2_5), false, false);
            } catch (Throwable exception39_2) {
                if (buffer40 != null) {
                    try {
                        buffer40.close();
                    } catch (Throwable exception38_2) {
                        exception39_2.addSuppressed(exception38_2);
                    }
                }
                throw exception39_2;
            }
            if (buffer40 != null) {
                buffer40.close();
            }
        }
    }

    private void operation4531(MatrixStack matrices1_6, LivingEntity entity2_6, float floatValue3_11, float floatValue4_9, float floatValue5_8) {
        this.field14700 = (this.field14700 + field14969 * (float) (System.currentTimeMillis() - this.field14701) / field14970) % field14971;
        this.field14701 = System.currentTimeMillis();
        this.field14699.operation4384(floatValue4_9 >= field14972 ? 1.0 : 0.0);
        float floatValue6_5 = field14973 * Math.min(1.0F + MathHelper.sin((float) Math.toRadians(this.field14700)), 1.0F);
        float floatValue7_2 = field14974 * MathHelper.sin((float) Math.toRadians(this.field14700));
        float floatValue8_4 = entity2_6.getWidth() * field14975;
        float floatValue9_6 = 1.0F;
        float floatValue10_6 = field14976;
        double doubleValue11_3 = MathHelper.lerp(floatValue3_11, entity2_6.lastRenderX, entity2_6.getX()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x;
        double doubleValue13 = MathHelper.lerp(floatValue3_11, entity2_6.lastRenderY, entity2_6.getY()) + entity2_6.getHeight() * field14977 - floatValue9_6 / 2.0F - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y;
        double doubleValue15 = MathHelper.lerp(floatValue3_11, entity2_6.lastRenderZ, entity2_6.getZ()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z;
        int intValue17_3 = 0;
        Vector3f position18 = new Vector3f();
        BufferAllocator buffer19_3 = this.operation4548(0, 256 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize());
        BufferAllocator buffer20 = this.operation4548(1, 256 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize());
        BufferBuilder buffer21 = new BufferBuilder(buffer19_3, DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        BufferBuilder buffer22 = new BufferBuilder(buffer20, DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        for (int index23 = 0; index23 < 2; index23++) {
            float floatValue24_3 = index23 == 0 ? floatValue4_9 : (float) this.field14699.operation4387();
            if (!(floatValue24_3 < field14978)) {
                float floatValue25_2 = floatValue8_4 * (field14979 - field14980 * floatValue24_3);
                float floatValue26_2 = (index23 == 0 ? floatValue6_5 : -floatValue6_5) / field14981;
                float floatValue27_2 = (index23 == 0 ? -floatValue7_2 : floatValue7_2) / field14982;
                Quaternionf value28 = new Quaternionf().rotateZ((float) Math.toRadians(index23 == 0 ? floatValue6_5 : -floatValue6_5)).rotateX((float) Math.toRadians(index23 == 0 ? floatValue7_2 : -floatValue7_2));
                for (float floatValue29_2 = floatValue10_6; floatValue29_2 <= field14983; floatValue29_2 += floatValue10_6) {
                    int index30_2 = RecoveredType323.operation2922(this.operation4532(floatValue29_2 * field14984, floatValue5_8), floatValue24_3);
                    float floatValue31_4 = floatValue26_2 + MathHelper.sin((float) Math.toRadians(floatValue29_2 - floatValue10_6 + this.field14700 * field14985)) * floatValue25_2;
                    float floatValue32_4 = floatValue27_2 + MathHelper.cos((float) Math.toRadians(floatValue29_2 - floatValue10_6 + this.field14700 * field14986)) * floatValue25_2;
                    float floatValue33_4 = floatValue26_2 + MathHelper.sin((float) Math.toRadians(floatValue29_2 + this.field14700 * field14987)) * floatValue25_2;
                    float floatValue34_3 = floatValue27_2 + MathHelper.cos((float) Math.toRadians(floatValue29_2 + this.field14700 * field14988)) * floatValue25_2;
                    value28.transform(position18.set(floatValue31_4, 0.0F, floatValue32_4));
                    buffer21.vertex((float) (doubleValue11_3 + position18.x), (float) (doubleValue13 + position18.y), (float) (doubleValue15 + position18.z)).texture((floatValue29_2 - floatValue10_6) / field14989 * field14990, 0.0F).color(index30_2);
                    value28.transform(position18.set(floatValue33_4, 0.0F, floatValue34_3));
                    buffer21.vertex((float) (doubleValue11_3 + position18.x), (float) (doubleValue13 + position18.y), (float) (doubleValue15 + position18.z)).texture(floatValue29_2 / field14991 * field14992, 0.0F).color(index30_2);
                    value28.transform(position18.set(floatValue33_4, floatValue9_6, floatValue34_3));
                    buffer21.vertex((float) (doubleValue11_3 + position18.x), (float) (doubleValue13 + position18.y), (float) (doubleValue15 + position18.z)).texture(floatValue29_2 / field14993 * field14994, 1.0F).color(index30_2);
                    value28.transform(position18.set(floatValue31_4, floatValue9_6, floatValue32_4));
                    buffer21.vertex((float) (doubleValue11_3 + position18.x), (float) (doubleValue13 + position18.y), (float) (doubleValue15 + position18.z)).texture((floatValue29_2 - floatValue10_6) / field14995 * field14996, 1.0F).color(index30_2);
                    value28.transform(position18.set(MathHelper.lerp(field14997, (floatValue31_4 + floatValue33_4) / 2.0F, floatValue31_4), MathHelper.lerp(field14998, floatValue9_6 / 2.0F, 0.0F), MathHelper.lerp(field14999, (floatValue32_4 + floatValue34_3) / 2.0F, floatValue32_4)));
                    buffer22.vertex((float) (doubleValue11_3 + position18.x), (float) (doubleValue13 + position18.y), (float) (doubleValue15 + position18.z)).texture(0.0F, 0.0F).color(RecoveredType323.operation2922(index30_2, field15000));
                    value28.transform(position18.set(MathHelper.lerp(field15001, (floatValue31_4 + floatValue33_4) / 2.0F, floatValue33_4), MathHelper.lerp(field15002, floatValue9_6 / 2.0F, 0.0F), MathHelper.lerp(field15003, (floatValue32_4 + floatValue34_3) / 2.0F, floatValue34_3)));
                    buffer22.vertex((float) (doubleValue11_3 + position18.x), (float) (doubleValue13 + position18.y), (float) (doubleValue15 + position18.z)).texture(1.0F, 0.0F).color(RecoveredType323.operation2922(index30_2, field15004));
                    value28.transform(position18.set(MathHelper.lerp(field15005, (floatValue31_4 + floatValue33_4) / 2.0F, floatValue33_4), MathHelper.lerp(field15006, floatValue9_6 / 2.0F, floatValue9_6), MathHelper.lerp(field15007, (floatValue32_4 + floatValue34_3) / 2.0F, floatValue34_3)));
                    buffer22.vertex((float) (doubleValue11_3 + position18.x), (float) (doubleValue13 + position18.y), (float) (doubleValue15 + position18.z)).texture(1.0F, 1.0F).color(RecoveredType323.operation2922(index30_2, field15008));
                    value28.transform(position18.set(MathHelper.lerp(field15009, (floatValue31_4 + floatValue33_4) / 2.0F, floatValue31_4), MathHelper.lerp(field15010, floatValue9_6 / 2.0F, floatValue9_6), MathHelper.lerp(field15011, (floatValue32_4 + floatValue34_3) / 2.0F, floatValue32_4)));
                    buffer22.vertex((float) (doubleValue11_3 + position18.x), (float) (doubleValue13 + position18.y), (float) (doubleValue15 + position18.z)).texture(0.0F, 1.0F).color(RecoveredType323.operation2922(index30_2, field15012));
                    intValue17_3++;
                }
            }
        }
        BuiltBuffer buffer39 = buffer22.end();
        try {
            this.operation4547(matrices1_6, field15013, buffer39, intValue17_3, RecoveredType170.operation3979(DELUXE_CLIENT.player, entity2_6), false, false);
        } catch (Throwable exception38_3) {
            if (buffer39 != null) {
                try {
                    buffer39.close();
                } catch (Throwable exception36_2) {
                    exception38_3.addSuppressed(exception36_2);
                }
            }
            throw exception38_3;
        }
        if (buffer39 != null) {
            buffer39.close();
        }
        buffer39 = buffer21.end();
        try {
            this.operation4547(matrices1_6, field15014, buffer39, intValue17_3, RecoveredType170.operation3979(DELUXE_CLIENT.player, entity2_6), true, false);
        } catch (Throwable exception37_2) {
            if (buffer39 != null) {
                try {
                    buffer39.close();
                } catch (Throwable exception35) {
                    exception37_2.addSuppressed(exception35);
                }
            }
            throw exception37_2;
        }
        if (buffer39 != null) {
            buffer39.close();
        }
    }

    private int operation4532(float floatValue1_4, float floatValue2_7) {
        return RecoveredType323.operation2924(RecoveredType323.operation2924(RecoveredType293.field16524, RecoveredType293.field16525, (float) (Math.sin(System.currentTimeMillis() / field14757 + Math.toRadians(floatValue1_4)) + 1.0) / 2.0F), field14758, floatValue2_7);
    }

    private float[][] operation4533(String text1) {
        return this.field14717.computeIfAbsent(text1, value0 -> {
            ArrayList list1x = new ArrayList();
            ArrayList list2 = new ArrayList();
            try (BufferedReader buffer3_2 = new BufferedReader(new InputStreamReader(RecoveredType226.class.getResourceAsStream(value0), StandardCharsets.UTF_8))) {
                for (String text4 = buffer3_2.readLine(); text4 != null; text4 = buffer3_2.readLine()) {
                    if (text4.startsWith(field15192)) {
                        list1x.add(new float[] { Float.parseFloat(text4.split(field15193)[1]), Float.parseFloat(text4.split(field15194)[2]), Float.parseFloat(text4.split(field15195)[3]) });
                    } else if (text4.startsWith(field15196)) {
                        list2.add(new int[] { Integer.parseInt(text4.split(field15197)[1]) - 1, Integer.parseInt(text4.split(field15198)[2]) - 1, Integer.parseInt(text4.split(field15199)[3]) - 1 });
                    }
                }
            } catch (Exception exception21) {
                return new float[][] { new float[0], new float[0] };
            }
            float[] floatValue22_2 = new float[list2.size() * 9];
            HashMap map23 = new HashMap();
            for (int index5 = 0; index5 < list2.size(); index5++) {
                float[] floatValue6_6 = (float[]) list1x.get(((int[]) list2.get(index5))[0]);
                float[] floatValue7_3 = (float[]) list1x.get(((int[]) list2.get(index5))[1]);
                float[] floatValue8_5 = (float[]) list1x.get(((int[]) list2.get(index5))[2]);
                System.arraycopy(floatValue6_6, 0, floatValue22_2, index5 * 9, 3);
                System.arraycopy(floatValue7_3, 0, floatValue22_2, index5 * 9 + 3, 3);
                System.arraycopy(floatValue8_5, 0, floatValue22_2, index5 * 9 + 6, 3);
                float floatValue9_7 = (floatValue7_3[1] - floatValue6_6[1]) * (floatValue8_5[2] - floatValue6_6[2]) - (floatValue7_3[2] - floatValue6_6[2]) * (floatValue8_5[1] - floatValue6_6[1]);
                float floatValue10_7 = (floatValue7_3[2] - floatValue6_6[2]) * (floatValue8_5[0] - floatValue6_6[0]) - (floatValue7_3[0] - floatValue6_6[0]) * (floatValue8_5[2] - floatValue6_6[2]);
                float floatValue11_7 = (floatValue7_3[0] - floatValue6_6[0]) * (floatValue8_5[1] - floatValue6_6[1]) - (floatValue7_3[1] - floatValue6_6[1]) * (floatValue8_5[0] - floatValue6_6[0]);
                float floatValue12_4 = MathHelper.sqrt(floatValue9_7 * floatValue9_7 + floatValue10_7 * floatValue10_7 + floatValue11_7 * floatValue11_7);
                if (floatValue12_4 <= field15200) {
                    floatValue9_7 = 0.0F;
                    floatValue10_7 = 1.0F;
                    floatValue11_7 = 0.0F;
                    floatValue12_4 = 1.0F;
                }
                for (int index13 = 0; index13 < 3; index13++) {
                    float[] floatValue14_4 = (float[]) list1x.get(((int[]) list2.get(index5))[index13]);
                    float[] floatValue15_5 = (float[]) list1x.get(((int[]) list2.get(index5))[(index13 + 1) % 3]);
                    String text16 = Math.round(floatValue14_4[0] * field15201) + "," + Math.round(floatValue14_4[1] * field15202) + "," + Math.round(floatValue14_4[2] * field15203);
                    String text17 = Math.round(floatValue15_5[0] * field15204) + "," + Math.round(floatValue15_5[1] * field15205) + "," + Math.round(floatValue15_5[2] * field15206);
                    float[] floatValue18_4 = (float[]) map23.get(text16.compareTo(text17) <= 0 ? text16 + "|" + text17 : text17 + "|" + text16);
                    if (floatValue18_4 == null) {
                        map23.put(text16.compareTo(text17) <= 0 ? text16 + "|" + text17 : text17 + "|" + text16, new float[] { floatValue14_4[0], floatValue14_4[1], floatValue14_4[2], floatValue15_5[0], floatValue15_5[1], floatValue15_5[2], floatValue9_7 / floatValue12_4, floatValue10_7 / floatValue12_4, floatValue11_7 / floatValue12_4, 1.0F, 0.0F });
                    } else {
                        floatValue18_4[9]++;
                        if (floatValue18_4[6] * floatValue9_7 / floatValue12_4 + floatValue18_4[7] * floatValue10_7 / floatValue12_4 + floatValue18_4[8] * floatValue11_7 / floatValue12_4 < field15207) {
                            floatValue18_4[10] = 1.0F;
                        }
                    }
                }
            }
            int intValue24 = 0;
            for (float[] floatValue27_3 : (Iterable<float[]>) (Iterable<?>) (map23.values())) {
                if (floatValue27_3[9] == 1.0F || floatValue27_3[10] == 1.0F) {
                    intValue24++;
                }
            }
            float[] floatValue26_3 = new float[intValue24 * 6];
            byte byteValue28 = 0;
            for (float[] floatValue30_4 : (Iterable<float[]>) (Iterable<?>) (map23.values())) {
                if (floatValue30_4[9] == 1.0F || floatValue30_4[10] == 1.0F) {
                    System.arraycopy(floatValue30_4, 0, floatValue26_3, byteValue28, 6);
                    byteValue28 += 6;
                }
            }
            return new float[][] { floatValue22_2, floatValue26_3 };
        });
    }

    public RecoveredType226.NestedType575 operation4534(PlayerEntity player1) {
        if (AttackAura.getInstance().isEnabled() && this.field14657.operation5067(field14891) && this.field14659.operation5067(field14892) && this.field14661 == player1 && !(this.field14660.operation4387() <= field14893)) {
            if (this.field14668 != player1 || System.currentTimeMillis() - this.field14670 > field14894) {
                this.field14668 = player1;
                this.field14669 = System.currentTimeMillis();
            }
            this.field14670 = System.currentTimeMillis();
            float floatValue2_11 = (float) ((System.currentTimeMillis() - this.field14669) % field14895) / field14896;
            return new RecoveredType226.NestedType575(this.operation4532(0.0F, this.field14667), field14897, floatValue2_11, this.operation4525(0.0F, 1.0F, MathHelper.clamp((float) this.field14660.operation4387(), 0.0F, 1.0F)) * this.operation4525(0.0F, field14898, floatValue2_11) * (1.0F - this.operation4525(field14899, 1.0F, floatValue2_11)), MathHelper.clamp(this.field14667, 0.0F, 1.0F), 1.0F);
        } else {
            return null;
        }
    }

    private void operation4535(MatrixStack matrices1_7, LivingEntity entity2_7, float floatValue3_12, float floatValue4_10, float floatValue5_9) {
        long timestamp6_4 = System.currentTimeMillis();
        float floatValue8_6 = (float) Math.min(timestamp6_4 - this.field14703, field15015) / field15016;
        this.field14703 = timestamp6_4;
        float floatValue9_8 = entity2_7 instanceof PlayerEntity ? RecoveredType12.operation673(entity2_7) : entity2_7.getHealth();
        int intValue10_2 = floatValue9_8 < field15017 ? 2 : (floatValue9_8 < field15018 ? 1 : 0);
        for (int index11 = 0; index11 < this.field14702.length; index11++) {
            this.field14702[index11] = MathHelper.clamp(this.field14702[index11] + (index11 == intValue10_2 ? floatValue8_6 : -floatValue8_6) / field15019, 0.0F, 1.0F);
        }
        float floatValue33_5 = field15020;
        double doubleValue12 = MathHelper.lerp(floatValue3_12, entity2_7.lastRenderX, entity2_7.getX()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x;
        double doubleValue14 = MathHelper.lerp(floatValue3_12, entity2_7.lastRenderY, entity2_7.getY()) + entity2_7.getHeight() * field15021 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y;
        double doubleValue16 = MathHelper.lerp(floatValue3_12, entity2_7.lastRenderZ, entity2_7.getZ()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z;
        Quaternionf value18 = DELUXE_CLIENT.gameRenderer.getCamera().getRotation();
        int intValue19_2 = RecoveredType323.operation2922(RecoveredType323.operation2924(RecoveredType7.field403, field15022, floatValue5_9), floatValue4_10);
        Vector3f position20 = new Vector3f();
        BufferBuilder buffer21_2 = new BufferBuilder(this.operation4548(1, 4 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize()), DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        this.operation4518(buffer21_2, value18, position20, doubleValue12, doubleValue14, doubleValue16, floatValue33_5 * field15023, 0.0F, RecoveredType323.operation2922(intValue19_2, field15024));
        BuiltBuffer buffer22_2 = buffer21_2.end();
        try {
            this.operation4547(matrices1_7, field15025, buffer22_2, 1, false, false, false);
        } catch (Throwable exception32) {
            if (buffer22_2 != null) {
                try {
                    buffer22_2.close();
                } catch (Throwable exception30) {
                    exception32.addSuppressed(exception30);
                }
            }
            throw exception32;
        }
        if (buffer22_2 != null) {
            buffer22_2.close();
        }
        String[] text34 = new String[] { field15026, field15027, field15028 };
        for (int index23_2 = 0; index23_2 < text34.length; index23_2++) {
            if (!(this.field14702[index23_2] < field15029)) {
                int index24 = RecoveredType323.operation2922(intValue19_2, this.field14702[index23_2]);
                BufferBuilder buffer25_2 = new BufferBuilder(this.operation4548(1, 4 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize()), DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                value18.transform(position20.set(-floatValue33_5, -floatValue33_5, 0.0F));
                buffer25_2.vertex((float) (doubleValue12 + position20.x), (float) (doubleValue14 + position20.y), (float) (doubleValue16 + position20.z)).texture(0.0F, 1.0F).color(index24);
                value18.transform(position20.set(-floatValue33_5, floatValue33_5, 0.0F));
                buffer25_2.vertex((float) (doubleValue12 + position20.x), (float) (doubleValue14 + position20.y), (float) (doubleValue16 + position20.z)).texture(0.0F, 0.0F).color(index24);
                value18.transform(position20.set(floatValue33_5, floatValue33_5, 0.0F));
                buffer25_2.vertex((float) (doubleValue12 + position20.x), (float) (doubleValue14 + position20.y), (float) (doubleValue16 + position20.z)).texture(1.0F, 0.0F).color(index24);
                value18.transform(position20.set(floatValue33_5, -floatValue33_5, 0.0F));
                buffer25_2.vertex((float) (doubleValue12 + position20.x), (float) (doubleValue14 + position20.y), (float) (doubleValue16 + position20.z)).texture(1.0F, 1.0F).color(index24);
                BuiltBuffer buffer26_4 = buffer25_2.end();
                try {
                    this.operation4547(matrices1_7, text34[index23_2], buffer26_4, 1, false, false, false);
                } catch (Throwable exception31) {
                    if (buffer26_4 != null) {
                        try {
                            buffer26_4.close();
                        } catch (Throwable exception29) {
                            exception31.addSuppressed(exception29);
                        }
                    }
                    throw exception31;
                }
                if (buffer26_4 != null) {
                    buffer26_4.close();
                }
            }
        }
    }

    private float operation4536(long longValue1, float floatValue3_13) {
        return 1.0F - (float) Math.pow(1.0F - MathHelper.clamp((float) (System.currentTimeMillis() - this.field14726) / (float) longValue1, 0.0F, 1.0F), floatValue3_13);
    }

    private void operation4538(MatrixStack matrices1_8, LivingEntity entity2_8, float floatValue3_14, float floatValue4_11, float floatValue5_10) {
        float[][] floatValue6_7 = this.operation4533(field15125);
        if (floatValue6_7[0].length != 0) {
            long timestamp7 = System.currentTimeMillis();
            float floatValue9_9 = (float) (timestamp7 % field15126) / field15127;
            float floatValue10_8 = this.operation4536(field15128, field15129);
            float floatValue11_8 = timestamp7 - this.field14727 < field15130 ? (float) (timestamp7 - this.field14727) / field15131 : field15132;
            float floatValue12_5 = this.field14660.getField13580() > field15133 ? floatValue4_11 : field15134 + field15135 * floatValue4_11;
            double doubleValue13_2 = MathHelper.lerp(floatValue10_8, this.field14723.x, MathHelper.lerp(floatValue3_14, entity2_8.lastRenderX, entity2_8.getX())) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x;
            double doubleValue15_2 = MathHelper.lerp(floatValue10_8, this.field14723.y, MathHelper.lerp(floatValue3_14, entity2_8.lastRenderY, entity2_8.getY())) + MathHelper.lerp(floatValue10_8, this.field14724, entity2_8.getHeight()) / field15136 - field15137 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y;
            double doubleValue17 = MathHelper.lerp(floatValue10_8, this.field14723.z, MathHelper.lerp(floatValue3_14, entity2_8.lastRenderZ, entity2_8.getZ())) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z;
            double doubleValue19 = MathHelper.lerp(floatValue10_8, this.field14725, entity2_8.getWidth()) * field15138 + field15139 + (this.field14660.getField13580() > field15140 ? 0.0 : (1.0F - floatValue4_11) * (1.0F - floatValue4_11) * field15141);
            double doubleValue21 = timestamp7 * field15142 % field15143 + (this.field14660.getField13580() > field15144 ? 0.0 : (1.0F - floatValue4_11) * (1.0F - floatValue4_11) * field15145);
            int intValue23_2 = (int) Math.round(((Math.atan2(-doubleValue17, -doubleValue13_2) - doubleValue21) % field15146 + field15147) % field15148 / field15149) % 7;
            int intValue24_2 = 0;
            BufferBuilder buffer25_3 = new BufferBuilder(this.operation4548(0, 7 * floatValue6_7[0].length / 9 * 4 * VertexFormats.POSITION_COLOR.getVertexSize()), DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            BufferBuilder buffer26_5 = new BufferBuilder(this.operation4548(1, 7 * floatValue6_7[1].length / 6 * 4 * VertexFormats.POSITION_COLOR.getVertexSize()), DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            int intValue27 = 0;
            for (int index28 = 0; index28 < 7; index28++) {
                double doubleValue29 = doubleValue21 + field15150 * index28 / field15151;
                double doubleValue31_2 = doubleValue19 + MathHelper.sin(floatValue9_9 * field15152 + index28 * field15153) * field15154;
                float floatValue33_6 = (1.0F - MathHelper.cos(field15155 * MathHelper.clamp((floatValue4_11 - (this.field14660.getField13580() > field15156 ? index28 : 6 - index28) * (this.field14660.getField13580() > field15157 ? field15158 : field15159)) / (1.0F - (this.field14660.getField13580() > field15160 ? index28 : 6 - index28) * (this.field14660.getField13580() > field15161 ? field15162 : field15163)), 0.0F, 1.0F))) * field15164;
                float floatValue34_4 = field15165 * floatValue12_5 * (1.0F + MathHelper.sin(floatValue9_9 * field15166) * field15167);
                float floatValue35_2 = floatValue11_8 < 0.0F ? 0.0F : (1.0F - MathHelper.cos(field15168 * (floatValue11_8 < field15169 ? floatValue11_8 / field15170 : (floatValue11_8 - field15171) / field15172))) * field15173;
                int index36 = RecoveredType323.operation2924(RecoveredType293.field16524, RecoveredType293.field16525, (field15174 + field15175 * MathHelper.sin(floatValue9_9 * field15176 + index28 * field15177)) * field15178);
                if (floatValue11_8 >= 0.0F && index28 == intValue23_2) {
                    floatValue34_4 = floatValue11_8 < field15179 ? MathHelper.lerp(floatValue35_2, floatValue34_4, field15180) : MathHelper.lerp(floatValue35_2, field15181, floatValue34_4);
                    index36 = floatValue11_8 < field15182 ? RecoveredType323.operation2924(RecoveredType293.field16524, field15183, floatValue35_2) : RecoveredType323.operation2924(field15184, RecoveredType293.field16524, floatValue35_2);
                }
                this.field14718.translation((float) (doubleValue13_2 + Math.cos(doubleValue29) * doubleValue31_2), (float) (doubleValue15_2 + MathHelper.sin(floatValue9_9 * field15185 + index28 * field15186) * field15187), (float) (doubleValue17 + Math.sin(doubleValue29) * doubleValue31_2)).rotateY((float) (-Math.atan2(Math.cos(doubleValue29), -Math.sin(doubleValue29)))).rotateX((float) Math.toRadians(field15188)).rotateZ((float) Math.toRadians(MathHelper.sin(floatValue9_9 * field15189 + index28) * field15190)).scale(floatValue34_4, -floatValue34_4, floatValue34_4);
                intValue24_2 += this.operation4511(buffer25_3, floatValue6_7[0], this.field14718, RecoveredType323.operation2922(index36, floatValue4_11 * floatValue33_6 * field15191));
                intValue27 += this.operation4520(buffer26_5, floatValue6_7[1], this.field14718, RecoveredType323.operation2922(-1, floatValue4_11 * floatValue33_6), 2.0F);
            }
            BuiltBuffer buffer41 = buffer25_3.end();
            try {
                this.operation4547(matrices1_8, null, buffer41, intValue24_2, false, false, true);
            } catch (Throwable exception40_3) {
                if (buffer41 != null) {
                    try {
                        buffer41.close();
                    } catch (Throwable exception38_4) {
                        exception40_3.addSuppressed(exception38_4);
                    }
                }
                throw exception40_3;
            }
            if (buffer41 != null) {
                buffer41.close();
            }
            if (intValue27 > 0) {
                buffer41 = buffer26_5.end();
                try {
                    this.operation4547(matrices1_8, null, buffer41, intValue27, false, false, true);
                } catch (Throwable exception39_3) {
                    if (buffer41 != null) {
                        try {
                            buffer41.close();
                        } catch (Throwable exception37_3) {
                            exception39_3.addSuppressed(exception37_3);
                        }
                    }
                    throw exception39_3;
                }
                if (buffer41 != null) {
                    buffer41.close();
                }
            }
        }
    }

    private int operation4539(float floatValue1_5, boolean flag2) {
        if (this.field14674 < 2) {
            return 0;
        } else {
            for (int index3 = 0; index3 < this.field14674; index3++) {
                float floatValue4_17 = this.field14671[index3 * 3];
                float floatValue5_15 = this.field14671[index3 * 3 + 1];
                float floatValue6_8 = this.field14671[index3 * 3 + 2];
                float floatValue7_4 = 0.0F;
                float floatValue8_7 = 0.0F;
                float floatValue9_10 = 0.0F;
                float floatValue10_9 = 0.0F;
                float floatValue11_9 = 0.0F;
                float floatValue12_6 = 0.0F;
                boolean flag13 = index3 > 0;
                boolean flag14 = index3 < this.field14674 - 1;
                if (flag13) {
                    float floatValue15_6 = floatValue4_17 - this.field14671[index3 * 3 - 3];
                    float floatValue16_6 = floatValue5_15 - this.field14671[index3 * 3 - 2];
                    float floatValue17_4 = floatValue6_8 - this.field14671[index3 * 3 - 1];
                    floatValue7_4 = floatValue16_6 * floatValue6_8 - floatValue17_4 * floatValue5_15;
                    floatValue8_7 = floatValue17_4 * floatValue4_17 - floatValue15_6 * floatValue6_8;
                    floatValue9_10 = floatValue15_6 * floatValue5_15 - floatValue16_6 * floatValue4_17;
                    float floatValue18_5 = MathHelper.sqrt(floatValue7_4 * floatValue7_4 + floatValue8_7 * floatValue8_7 + floatValue9_10 * floatValue9_10);
                    if (floatValue18_5 < field14936) {
                        flag13 = false;
                    } else {
                        floatValue7_4 /= floatValue18_5;
                        floatValue8_7 /= floatValue18_5;
                        floatValue9_10 /= floatValue18_5;
                    }
                }
                if (flag14) {
                    float floatValue33_7 = this.field14671[index3 * 3 + 3] - floatValue4_17;
                    float floatValue36_3 = this.field14671[index3 * 3 + 4] - floatValue5_15;
                    float floatValue39_2 = this.field14671[index3 * 3 + 5] - floatValue6_8;
                    floatValue10_9 = floatValue36_3 * floatValue6_8 - floatValue39_2 * floatValue5_15;
                    floatValue11_9 = floatValue39_2 * floatValue4_17 - floatValue33_7 * floatValue6_8;
                    floatValue12_6 = floatValue33_7 * floatValue5_15 - floatValue36_3 * floatValue4_17;
                    float floatValue42 = MathHelper.sqrt(floatValue10_9 * floatValue10_9 + floatValue11_9 * floatValue11_9 + floatValue12_6 * floatValue12_6);
                    if (floatValue42 < field14937) {
                        flag14 = false;
                    } else {
                        floatValue10_9 /= floatValue42;
                        floatValue11_9 /= floatValue42;
                        floatValue12_6 /= floatValue42;
                    }
                }
                float floatValue43 = 1.0F;
                float floatValue34_5;
                float floatValue37_3;
                float floatValue40_2;
                if (flag13 && flag14) {
                    if (floatValue7_4 * floatValue10_9 + floatValue8_7 * floatValue11_9 + floatValue9_10 * floatValue12_6 < 0.0F) {
                        floatValue10_9 = -floatValue10_9;
                        floatValue11_9 = -floatValue11_9;
                        floatValue12_6 = -floatValue12_6;
                    }
                    floatValue34_5 = floatValue7_4 + floatValue10_9;
                    floatValue37_3 = floatValue8_7 + floatValue11_9;
                    floatValue40_2 = floatValue9_10 + floatValue12_6;
                    float floatValue19_4 = MathHelper.sqrt(floatValue34_5 * floatValue34_5 + floatValue37_3 * floatValue37_3 + floatValue40_2 * floatValue40_2);
                    if (floatValue19_4 < field14938) {
                        floatValue34_5 = floatValue7_4;
                        floatValue37_3 = floatValue8_7;
                        floatValue40_2 = floatValue9_10;
                    } else {
                        floatValue34_5 /= floatValue19_4;
                        floatValue37_3 /= floatValue19_4;
                        floatValue40_2 /= floatValue19_4;
                        floatValue43 = 1.0F / Math.max(floatValue34_5 * floatValue7_4 + floatValue37_3 * floatValue8_7 + floatValue40_2 * floatValue9_10, field14939);
                    }
                } else if (flag13) {
                    floatValue34_5 = floatValue7_4;
                    floatValue37_3 = floatValue8_7;
                    floatValue40_2 = floatValue9_10;
                } else if (flag14) {
                    floatValue34_5 = floatValue10_9;
                    floatValue37_3 = floatValue11_9;
                    floatValue40_2 = floatValue12_6;
                } else {
                    floatValue34_5 = 0.0F;
                    floatValue37_3 = 0.0F;
                    floatValue40_2 = 0.0F;
                }
                this.field14672[index3 * 3] = floatValue34_5;
                this.field14672[index3 * 3 + 1] = floatValue37_3;
                this.field14672[index3 * 3 + 2] = floatValue40_2;
                this.field14673[index3] = floatValue43;
            }
            float floatValue20_2 = this.field14680 * floatValue1_5;
            float floatValue21_3 = this.field14682 * floatValue1_5;
            for (int index22_2 = 0; index22_2 < this.field14674 - 1; index22_2++) {
                float floatValue23_3 = 1.0F;
                float floatValue24_4 = 1.0F;
                if (flag2) {
                    float floatValue25_3 = MathHelper.clamp(((float) index22_2 / (this.field14674 - 1) - field14940) / field14941, 0.0F, 1.0F);
                    floatValue23_3 = 1.0F - field14942 * floatValue25_3 * floatValue25_3 * (field14943 - 2.0F * floatValue25_3);
                    floatValue25_3 = MathHelper.clamp(((float) (index22_2 + 1) / (this.field14674 - 1) - field14944) / field14945, 0.0F, 1.0F);
                    floatValue24_4 = 1.0F - field14946 * floatValue25_3 * floatValue25_3 * (field14947 - 2.0F * floatValue25_3);
                }
                float floatValue27_4 = this.field14672[index22_2 * 3] * floatValue20_2 * this.field14673[index22_2] * floatValue23_3;
                float floatValue28_2 = this.field14672[index22_2 * 3 + 1] * floatValue20_2 * this.field14673[index22_2] * floatValue23_3;
                float floatValue29_3 = this.field14672[index22_2 * 3 + 2] * floatValue20_2 * this.field14673[index22_2] * floatValue23_3;
                float floatValue30_5 = this.field14672[index22_2 * 3 + 3] * floatValue20_2 * this.field14673[index22_2 + 1] * floatValue24_4;
                float floatValue31_5 = this.field14672[index22_2 * 3 + 4] * floatValue20_2 * this.field14673[index22_2 + 1] * floatValue24_4;
                float floatValue32_5 = this.field14672[index22_2 * 3 + 5] * floatValue20_2 * this.field14673[index22_2 + 1] * floatValue24_4;
                this.field14676.vertex(this.field14671[index22_2 * 3] - floatValue27_4, this.field14671[index22_2 * 3 + 1] - floatValue28_2, this.field14671[index22_2 * 3 + 2] - floatValue29_3).color(this.field14683);
                this.field14676.vertex(this.field14671[index22_2 * 3 + 3] - floatValue30_5, this.field14671[index22_2 * 3 + 4] - floatValue31_5, this.field14671[index22_2 * 3 + 5] - floatValue32_5).color(this.field14683);
                this.field14676.vertex(this.field14671[index22_2 * 3 + 3] + floatValue30_5, this.field14671[index22_2 * 3 + 4] + floatValue31_5, this.field14671[index22_2 * 3 + 5] + floatValue32_5).color(this.field14683);
                this.field14676.vertex(this.field14671[index22_2 * 3] + floatValue27_4, this.field14671[index22_2 * 3 + 1] + floatValue28_2, this.field14671[index22_2 * 3 + 2] + floatValue29_3).color(this.field14683);
                this.operation4518(this.field14677, this.field14678, this.field14679, (this.field14671[index22_2 * 3] + this.field14671[index22_2 * 3 + 3]) * field14948, (this.field14671[index22_2 * 3 + 1] + this.field14671[index22_2 * 3 + 4]) * field14949, (this.field14671[index22_2 * 3 + 2] + this.field14671[index22_2 * 3 + 5]) * field14950, floatValue21_3 * (floatValue23_3 + floatValue24_4) * field14951, 0.0F, this.field14684);
            }
            return this.field14674 - 1;
        }
    }

    private void operation4540(MatrixStack matrices1_9, LivingEntity entity2_9, float floatValue3_15, float floatValue4_12, float floatValue5_11) {
        boolean flag6_2 = this.field14660.getField13580() > field15059;
        this.field14692.operation1173(flag6_2 ? 1.0 : 0.0, field15060, RecoveredType189.field12322);
        this.field14693.operation1173(flag6_2 ? 1.0 : 0.0, field15061, RecoveredType189.field12325);
        this.field14694.operation1173(flag6_2 ? 1.0 : 0.0, field15062, RecoveredType189.field12314);
        this.field14692.operation1171();
        this.field14693.operation1171();
        this.field14694.operation1171();
        float floatValue7_5 = MathHelper.clamp(this.field14692.operation1174(), 0.0F, field15063);
        float floatValue8_8 = MathHelper.clamp(this.field14693.operation1174(), 0.0F, field15064);
        float floatValue9_11 = MathHelper.clamp(this.field14694.operation1174(), 0.0F, 1.0F);
        if (flag6_2) {
            this.field14689 = this.field14689 + field15065 * (float) Math.min(System.currentTimeMillis() - this.field14690, field15066) / field15067;
        }
        this.field14690 = System.currentTimeMillis();
        if (this.field14689 >= field15068) {
            this.field14689 = this.field14689 - field15069;
            this.field14697 = this.field14697 - field15070;
        }
        if (!(floatValue9_11 <= field15071) || !(floatValue8_8 <= field15072)) {
            Quaternionf value10 = DELUXE_CLIENT.gameRenderer.getCamera().getRotation();
            double doubleValue11_4 = MathHelper.lerp(floatValue3_15, entity2_9.lastRenderX, entity2_9.getX());
            double doubleValue13_3 = MathHelper.lerp(floatValue3_15, entity2_9.lastRenderY, entity2_9.getY()) + entity2_9.getHeight() / 2.0F;
            double doubleValue15_3 = MathHelper.lerp(floatValue3_15, entity2_9.lastRenderZ, entity2_9.getZ());
            if (this.field14696 > 0 && Math.abs(this.field14695[(this.field14696 - 1) * 3] - doubleValue11_4) + Math.abs(this.field14695[(this.field14696 - 1) * 3 + 1] - doubleValue13_3) + Math.abs(this.field14695[(this.field14696 - 1) * 3 + 2] - doubleValue15_3) > field15073) {
                this.field14696 = 0;
            }
            while (flag6_2 && this.field14697 <= this.field14689) {
                if (this.field14696 == 60) {
                    for (int index17 = 0; index17 < 4; index17++) {
                        System.arraycopy(this.field14695, index17 * 180 + 3, this.field14695, index17 * 180, 177);
                    }
                } else {
                    this.field14696++;
                }
                for (int index35_4 = 0; index35_4 < 4; index35_4++) {
                    this.field14695[index35_4 * 180 + (this.field14696 - 1) * 3] = doubleValue11_4 + field15074 * MathHelper.cos((float) Math.toRadians(this.field14697 + index35_4 * field15075));
                    this.field14695[index35_4 * 180 + (this.field14696 - 1) * 3 + 1] = doubleValue13_3 + entity2_9.getHeight() * (field15076 + field15077 * MathHelper.sin((float) Math.toRadians(this.field14697 * field15078)));
                    this.field14695[index35_4 * 180 + (this.field14696 - 1) * 3 + 2] = doubleValue15_3 + field15079 * MathHelper.sin((float) Math.toRadians(this.field14697 + index35_4 * field15080));
                }
                this.field14697 = this.field14697 + field15081;
            }
            if (this.field14696 != 0) {
                int intValue36 = 0;
                BufferAllocator buffer18_2 = this.operation4548(1, 2880 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize());
                BufferBuilder buffer19_4 = new BufferBuilder(buffer18_2, DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                Vector3f position20_2 = new Vector3f();
                for (int index21 = 0; index21 < 4; index21++) {
                    for (int index22_3 = 0; index22_3 < this.field14696; index22_3++) {
                        float floatValue23_4 = (index22_3 + field15082 - this.field14696) / field15083;
                        float floatValue24_5 = floatValue8_8 * MathHelper.lerp(floatValue23_4, field15084, 1.0F);
                        double doubleValue25 = this.field14695[index21 * 180 + index22_3 * 3] - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x;
                        double doubleValue27 = this.field14695[index21 * 180 + index22_3 * 3 + 1] - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y;
                        double doubleValue29_2 = this.field14695[index21 * 180 + index22_3 * 3 + 2] - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z;
                        int index31 = RecoveredType323.operation2922(this.operation4532(index21 * 90, floatValue5_11), floatValue9_11 * floatValue23_4);
                        for (int index32 = 0; index32 < 3; index32++) {
                            this.operation4518(buffer19_4, value10, position20_2, doubleValue25, doubleValue27, doubleValue29_2, field15085 * (index32 == 0 ? 1.0F : (index32 == 1 ? field15086 : field15087)) * floatValue24_5 / 2.0F, 0.0F, RecoveredType323.operation2922(index31, index32 == 0 ? 1.0F : (index32 == 1 ? field15088 : field15089)));
                            intValue36++;
                        }
                    }
                }
                BuiltBuffer buffer37 = buffer19_4.end();
                try {
                    this.operation4547(matrices1_9, field15090, buffer37, intValue36, false, false, false);
                } catch (Throwable exception34) {
                    if (buffer37 != null) {
                        try {
                            buffer37.close();
                        } catch (Throwable exception33) {
                            exception34.addSuppressed(exception33);
                        }
                    }
                    throw exception34;
                }
                if (buffer37 != null) {
                    buffer37.close();
                }
            }
        }
    }

    public void operation4541() {
        if (this.field14710) {
            this.field14710 = false;
            if (this.field14661 != null) {
                RenderSystem.backupProjectionMatrix();
                RenderSystem.setProjectionMatrix(this.field14715, this.field14716);
                MatrixStack matrices1_13 = new MatrixStack();
                matrices1_13.multiplyPositionMatrix(this.field14714);
                if (this.field14658.operation5067(field14755)) {
                    this.operation4508(matrices1_13, this.field14661, this.field14713, this.field14711, this.field14712);
                } else if (this.field14658.operation5067(field14756)) {
                    this.operation4540(matrices1_13, this.field14661, this.field14713, this.field14711, this.field14712);
                } else {
                    this.operation4530(matrices1_13, this.field14661, this.field14713, this.field14711, this.field14712);
                }
                RenderSystem.restoreProjectionMatrix();
            }
        }
    }

    public void operation4544() {
        this.field14661 = null;
        this.field14687 = 0.0F;
        this.field14689 = 0.0F;
        this.field14697 = 0.0F;
        this.field14696 = 0;
        this.field14690 = System.currentTimeMillis();
        this.field14692.operation1166(0.0);
        this.field14693.operation1166(0.0);
        this.field14694.operation1166(0.0);
        this.field14700 = 0.0F;
        this.field14699.operation4386(0.0);
        this.field14662 = 0.0F;
        this.field14663 = System.currentTimeMillis();
        this.field14664 = 0.0F;
        this.field14665 = 0.0F;
        this.field14666 = System.currentTimeMillis();
        this.field14667 = 0.0F;
        this.field14668 = null;
        this.field14669 = 0L;
        this.field14670 = 0L;
        this.field14686 = 0.0F;
        Arrays.fill(this.field14702, 0.0F);
        this.field14703 = System.currentTimeMillis();
        this.field14727 = 0L;
        this.field14728 = 0;
        this.field14726 = 0L;
        this.field14729 = 0.0;
        this.field14730 = System.currentTimeMillis();
        if (this.field14704 != null && !this.field14704.isClosed()) {
            this.field14704.close();
        }
        this.field14704 = null;
        for (int index1_2 = 0; index1_2 < this.field14705.length; index1_2++) {
            if (this.field14705[index1_2] != null && !this.field14705[index1_2].isClosed()) {
                this.field14705[index1_2].close();
            }
            this.field14705[index1_2] = null;
        }
        this.field14706 = 0;
        for (int index2 = 0; index2 < this.field14707.length; index2++) {
            if (this.field14707[index2] != null) {
                this.field14707[index2].close();
            }
            this.field14707[index2] = null;
        }
    }

    private float operation4545(LivingEntity entity1, float floatValue2_8, float floatValue3_16) {
        return (MathHelper.clamp(floatValue2_8, 0.0F, 1.0F) < field14795 ? MathHelper.lerp(this.operation4525(field14796, field14797, MathHelper.clamp(floatValue2_8, 0.0F, 1.0F)), (entity1.getWidth() * field14798 + field14799) * field14800, (entity1.getWidth() * field14801 + field14802) * field14803) : (MathHelper.clamp(floatValue2_8, 0.0F, 1.0F) > field14804 ? MathHelper.lerp(this.operation4525(field14805, field14806, MathHelper.clamp(floatValue2_8, 0.0F, 1.0F)), (entity1.getWidth() * field14807 + field14808) * field14809, (entity1.getWidth() * field14810 + field14811) * field14812) : (entity1.getWidth() * field14813 + field14814) * field14815)) * (field14816 + field14817 * this.operation4525(0.0F, 1.0F, floatValue3_16));
    }

    private void operation4547(MatrixStack matrices1_10, String text2, BuiltBuffer buffer3, int intValue4_3, boolean flag5, boolean flag6, boolean flag7) {
        if (DELUXE_CLIENT.getFramebuffer() != null && DELUXE_CLIENT.getFramebuffer().getColorAttachmentView() != null) {
            Identifier value8 = text2 == null ? null : this.field14708.computeIfAbsent(text2, value0_2 -> Identifier.of(TEXT_DELUXE_2, value0_2));
            if (value8 == null || DELUXE_CLIENT.getTextureManager().getTexture(value8).getGlTextureView() != null) {
                int intValue9_2 = this.field14706++ % this.field14705.length;
                GpuBuffer buffer10 = this.field14705[intValue9_2];
                if (buffer10 != null && !buffer10.isClosed() && buffer10.size() >= buffer3.getBuffer().remaining()) {
                    RenderSystem.getDevice().createCommandEncoder().writeToBuffer(buffer10.slice(0L, buffer3.getBuffer().remaining()), buffer3.getBuffer());
                } else {
                    if (buffer10 != null && !buffer10.isClosed()) {
                        buffer10.close();
                    }
                    buffer10 = this.field14705[intValue9_2] = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_TARGET_QUADS_VERTICES, 40, buffer3.getBuffer());
                }
                GpuBufferSlice buffer11 = RenderSystem.getDynamicUniforms().write(matrices1_10.peek().getPositionMatrix(), field14651, field14652, field14653);
                RenderPass value12 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_TARGET_QUADS, DELUXE_CLIENT.getFramebuffer().getColorAttachmentView(), OptionalInt.empty(), flag5 ? RecoveredType242.operation4673() : null, OptionalDouble.empty());
                try {
                    value12.setPipeline(flag7 ? (flag5 ? field14650 : field14649) : (text2 == null ? (flag5 ? field14647 : field14646) : (flag5 ? field14645 : field14644)));
                    if (value8 != null) {
                        value12.bindTexture(TEXT_SAMPLER0_2, DELUXE_CLIENT.getTextureManager().getTexture(value8).getGlTextureView(), flag6 ? RenderSystem.getSamplerCache().getRepeated(FilterMode.LINEAR) : RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
                    }
                    value12.setUniform(TEXT_DYNAMICTRANSFORMS, buffer11);
                    value12.setUniform(TEXT_PROJECTION, RenderSystem.getProjectionMatrixBuffer());
                    value12.setVertexBuffer(0, buffer10);
                    value12.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(intValue4_3 * 6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                    value12.drawIndexed(0, 0, intValue4_3 * 6, 1);
                } catch (Throwable exception16) {
                    if (value12 != null) {
                        try {
                            value12.close();
                        } catch (Throwable exception15) {
                            exception16.addSuppressed(exception15);
                        }
                    }
                    throw exception16;
                }
                if (value12 != null) {
                    value12.close();
                }
            }
        }
    }

    private BufferAllocator operation4548(int intValue1_4, int intValue2_3) {
        BufferAllocator buffer3_3 = this.field14707[intValue1_4];
        if (buffer3_3 == null) {
            buffer3_3 = this.field14707[intValue1_4] = new BufferAllocator(intValue2_3);
        }
        CloseableBuffer buffer4 = buffer3_3.getAllocated();
        if (buffer4 != null) {
            buffer4.close();
        }
        return buffer3_3;
    }

    private void operation4549(MatrixStack matrices1_11, LivingEntity entity2_10, float floatValue3_17, float floatValue4_13, float floatValue5_12) {
        this.field14686 = MathHelper.lerp(field14958, this.field14686, entity2_10.hurtTime > 0 ? 0.0F : 1.0F);
        float floatValue6_9 = (2.0F - floatValue4_13 + field14959 * this.field14686) / 2.0F;
        Quaternionf value7 = new Quaternionf(DELUXE_CLIENT.gameRenderer.getCamera().getRotation()).rotateZ((float) Math.toRadians((float) (System.currentTimeMillis() % field14960) / field14961 * field14962));
        matrices1_11.push();
        matrices1_11.translate(entity2_10.getLerpedPos(floatValue3_17).x - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x, entity2_10.getLerpedPos(floatValue3_17).y + entity2_10.getHeight() * field14963 - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y, entity2_10.getLerpedPos(floatValue3_17).z - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
        BufferAllocator buffer8 = this.operation4548(1, 8 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize());
        BufferBuilder buffer9 = new BufferBuilder(buffer8, DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        Vector3f position10 = new Vector3f();
        for (float floatValue14_5 : new float[] { 1.0F, field14964 }) {
            value7.transform(position10.set(-floatValue6_9, -floatValue6_9, 0.0F));
            buffer9.vertex(position10.x, position10.y, position10.z).texture(0.0F, 0.0F).color(RecoveredType323.operation2922(this.operation4532(field14965, floatValue5_12), floatValue4_13 * floatValue14_5));
            value7.transform(position10.set(-floatValue6_9, floatValue6_9, 0.0F));
            buffer9.vertex(position10.x, position10.y, position10.z).texture(0.0F, 1.0F).color(RecoveredType323.operation2922(this.operation4532(0.0F, floatValue5_12), floatValue4_13 * floatValue14_5));
            value7.transform(position10.set(floatValue6_9, floatValue6_9, 0.0F));
            buffer9.vertex(position10.x, position10.y, position10.z).texture(1.0F, 1.0F).color(RecoveredType323.operation2922(this.operation4532(field14966, floatValue5_12), floatValue4_13 * floatValue14_5));
            value7.transform(position10.set(floatValue6_9, -floatValue6_9, 0.0F));
            buffer9.vertex(position10.x, position10.y, position10.z).texture(1.0F, 0.0F).color(RecoveredType323.operation2922(this.operation4532(field14967, floatValue5_12), floatValue4_13 * floatValue14_5));
        }
        BuiltBuffer buffer17 = buffer9.end();
        try {
            this.operation4547(matrices1_11, field14968, buffer17, 2, false, false, false);
        } catch (Throwable exception16_2) {
            if (buffer17 != null) {
                try {
                    buffer17.close();
                } catch (Throwable exception15_2) {
                    exception16_2.addSuppressed(exception15_2);
                }
            }
            throw exception16_2;
        }
        if (buffer17 != null) {
            buffer17.close();
        }
        matrices1_11.pop();
    }

    private void operation4550(float floatValue1_6, float floatValue2_9, float floatValue3_18, float floatValue4_14, float floatValue5_13, float floatValue6_4, int intValue7_2, int intValue8_2, int intValue9, int intValue10, float floatValue11_3) {
        float floatValue12_7 = floatValue4_14 - floatValue1_6;
        float floatValue13_5 = floatValue5_13 - floatValue2_9;
        float floatValue14_6 = floatValue6_4 - floatValue3_18;
        float floatValue15_7 = MathHelper.sqrt(floatValue12_7 * floatValue12_7 + floatValue13_5 * floatValue13_5 + floatValue14_6 * floatValue14_6);
        if (intValue7_2 > 0 && !(floatValue15_7 < field14921)) {
            float floatValue16_7 = floatValue12_7 / floatValue15_7;
            float floatValue17_5 = floatValue13_5 / floatValue15_7;
            float floatValue18_6 = floatValue14_6 / floatValue15_7;
            float floatValue19_5 = Math.abs(floatValue17_5) < field14922 ? 0.0F : 1.0F;
            float floatValue20_3 = Math.abs(floatValue17_5) < field14923 ? 1.0F : 0.0F;
            float floatValue21_4 = -floatValue18_6 * floatValue20_3;
            float floatValue22_3 = floatValue18_6 * floatValue19_5;
            float floatValue23_5 = floatValue16_7 * floatValue20_3 - floatValue17_5 * floatValue19_5;
            float floatValue24_6 = MathHelper.sqrt(floatValue21_4 * floatValue21_4 + floatValue22_3 * floatValue22_3 + floatValue23_5 * floatValue23_5);
            if (floatValue24_6 < field14924) {
                floatValue24_6 = 1.0F;
            }
            floatValue21_4 /= floatValue24_6;
            floatValue22_3 /= floatValue24_6;
            floatValue23_5 /= floatValue24_6;
            float floatValue25_4 = floatValue17_5 * floatValue23_5 - floatValue18_6 * floatValue22_3;
            float floatValue26_4 = floatValue18_6 * floatValue21_4 - floatValue16_7 * floatValue23_5;
            float floatValue27_5 = floatValue16_7 * floatValue22_3 - floatValue17_5 * floatValue21_4;
            float floatValue28_3 = this.operation4510(intValue8_2, 0, intValue10, floatValue11_3);
            float floatValue29_4 = this.operation4510(intValue8_2, 1, intValue10, floatValue11_3);
            float floatValue30_6 = floatValue15_7 * field14925;
            float floatValue31_6 = (floatValue1_6 + floatValue4_14) * field14926 + (floatValue21_4 * floatValue28_3 + floatValue25_4 * floatValue29_4) * floatValue30_6;
            float floatValue32_6 = (floatValue2_9 + floatValue5_13) * field14927 + (floatValue22_3 * floatValue28_3 + floatValue26_4 * floatValue29_4) * floatValue30_6;
            float floatValue33_8 = (floatValue3_18 + floatValue6_4) * field14928 + (floatValue23_5 * floatValue28_3 + floatValue27_5 * floatValue29_4) * floatValue30_6;
            this.operation4550(floatValue1_6, floatValue2_9, floatValue3_18, floatValue31_6, floatValue32_6, floatValue33_8, intValue7_2 - 1, intValue8_2 * 2 + 7, intValue9, intValue10, floatValue11_3);
            this.operation4550(floatValue31_6, floatValue32_6, floatValue33_8, floatValue4_14, floatValue5_13, floatValue6_4, intValue7_2 - 1, intValue8_2 * 2 + 9, intValue9, intValue10, floatValue11_3);
            if (intValue9 < 2 && intValue7_2 >= 2 && this.operation4510(intValue8_2, 2, intValue10, floatValue11_3) > field14929) {
                float floatValue34_6 = this.operation4510(intValue8_2, 3, intValue10, floatValue11_3);
                float floatValue35_3 = this.operation4510(intValue8_2, 4, intValue10, floatValue11_3);
                float floatValue36_4 = floatValue16_7 * field14930 + floatValue21_4 * floatValue34_6 + floatValue25_4 * floatValue35_3;
                float floatValue37_4 = floatValue17_5 * field14931 + floatValue22_3 * floatValue34_6 + floatValue26_4 * floatValue35_3;
                float floatValue38_2 = floatValue18_6 * field14932 + floatValue23_5 * floatValue34_6 + floatValue27_5 * floatValue35_3;
                float floatValue39_3 = MathHelper.sqrt(floatValue36_4 * floatValue36_4 + floatValue37_4 * floatValue37_4 + floatValue38_2 * floatValue38_2);
                if (floatValue39_3 < field14933) {
                    floatValue39_3 = 1.0F;
                }
                float floatValue40_3 = floatValue15_7 * field14934;
                this.field14675.add(new float[] { floatValue31_6, floatValue32_6, floatValue33_8, floatValue31_6 + floatValue36_4 / floatValue39_3 * floatValue40_3, floatValue32_6 + floatValue37_4 / floatValue39_3 * floatValue40_3, floatValue33_8 + floatValue38_2 / floatValue39_3 * floatValue40_3, Math.min(intValue7_2 - 1, 3), intValue8_2 * 3 + 13, intValue9 + 1, field14935 });
            }
        } else {
            this.operation4528(floatValue4_14, floatValue5_13, floatValue6_4);
        }
    }

    private void operation4551(MatrixStack matrices1_12, LivingEntity entity2_11, float floatValue3_19, float floatValue4_15, float floatValue5_14) {
        if (DELUXE_CLIENT.getFramebuffer() != null && DELUXE_CLIENT.getFramebuffer().getColorAttachmentView() != null && RecoveredType242.operation4673() != null) {
            float floatValue6_10 = (float) (MathHelper.lerp(floatValue3_19, entity2_11.lastRenderX, entity2_11.getX()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().x);
            float floatValue7_6 = (float) (MathHelper.lerp(floatValue3_19, entity2_11.lastRenderY, entity2_11.getY()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().y);
            float floatValue8_9 = (float) (MathHelper.lerp(floatValue3_19, entity2_11.lastRenderZ, entity2_11.getZ()) - DELUXE_CLIENT.gameRenderer.getCamera().getCameraPos().z);
            float floatValue9_12 = entity2_11.getHeight() + field14900;
            float floatValue10_10 = entity2_11.getWidth() * field14901 + field14902;
            float floatValue11_10 = entity2_11.getHeight() - field14903;
            float floatValue12_8 = (float) (System.currentTimeMillis() % field14904) / field14905 * field14906;
            float floatValue13_6 = field14907 + field14908 * MathHelper.sin(floatValue12_8);
            float floatValue14_7 = MathHelper.cos(floatValue12_8) >= 0.0F ? 1.0F : field14909;
            float floatValue15_8 = Math.abs(MathHelper.cos(floatValue12_8));
            float floatValue16_8 = floatValue7_6 + field14910 + floatValue11_10 * floatValue13_6;
            int intValue17_4 = this.operation4532(0.0F, floatValue5_14);
            if (this.field14709 == null || this.field14709.isClosed()) {
                this.field14709 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_TARGET_SCAN_PARAMS, 136, field14911);
            }
            MemoryStack value18_2 = MemoryStack.stackPush();
            try {
                ByteBuffer buffer19_5 = value18_2.calloc(112);
                new Matrix4f(RecoveredType305.getField7903()).mul(matrices1_12.peek().getPositionMatrix()).invert().get(0, buffer19_5);
                buffer19_5.putFloat(64, floatValue6_10);
                buffer19_5.putFloat(68, floatValue7_6);
                buffer19_5.putFloat(72, floatValue8_9);
                buffer19_5.putFloat(76, floatValue10_10);
                buffer19_5.putFloat(80, floatValue16_8);
                buffer19_5.putFloat(84, floatValue14_7);
                buffer19_5.putFloat(88, floatValue15_8);
                buffer19_5.putFloat(92, (float) (System.currentTimeMillis() % field14912) / field14913);
                buffer19_5.putFloat(96, floatValue7_6 + field14914);
                buffer19_5.putFloat(100, floatValue7_6 - field14915 + floatValue9_12);
                buffer19_5.putFloat(104, floatValue4_15);
                RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field14709.slice(0L, field14916), buffer19_5);
            } catch (Throwable exception29_2) {
                if (value18_2 != null) {
                    try {
                        value18_2.close();
                    } catch (Throwable exception27) {
                        exception29_2.addSuppressed(exception27);
                    }
                }
                throw exception29_2;
            }
            if (value18_2 != null) {
                value18_2.close();
            }
            BufferAllocator buffer32 = new BufferAllocator(4 * VertexFormats.POSITION_TEXTURE_COLOR.getVertexSize());
            try {
                BufferBuilder buffer33 = new BufferBuilder(buffer32, DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                buffer33.vertex(field14917, field14918, 0.0F).texture(0.0F, 0.0F).color(intValue17_4);
                buffer33.vertex(field14919, 1.0F, 0.0F).texture(0.0F, 1.0F).color(intValue17_4);
                buffer33.vertex(1.0F, 1.0F, 0.0F).texture(1.0F, 1.0F).color(intValue17_4);
                buffer33.vertex(1.0F, field14920, 0.0F).texture(1.0F, 0.0F).color(intValue17_4);
                BuiltBuffer buffer20_2 = buffer33.end();
                try {
                    if (this.field14704 != null && !this.field14704.isClosed() && this.field14704.size() >= buffer20_2.getBuffer().remaining()) {
                        RenderSystem.getDevice().createCommandEncoder().writeToBuffer(this.field14704.slice(0L, buffer20_2.getBuffer().remaining()), buffer20_2.getBuffer());
                    } else {
                        if (this.field14704 != null && !this.field14704.isClosed()) {
                            this.field14704.close();
                        }
                        this.field14704 = RenderSystem.getDevice().createBuffer(() -> TEXT_DELUXE_TARGET_GHOSTS_VERTICES, 40, buffer20_2.getBuffer());
                    }
                    RenderPass value21 = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> TEXT_DELUXE_TARGET_SCAN, DELUXE_CLIENT.getFramebuffer().getColorAttachmentView(), OptionalInt.empty(), null, OptionalDouble.empty());
                    try {
                        value21.setPipeline(field14648);
                        value21.bindTexture(TEXT_SAMPLER0, RecoveredType242.operation4673(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST));
                        value21.setUniform(TEXT_SCANPARAMS, this.field14709);
                        value21.setVertexBuffer(0, this.field14704);
                        value21.setIndexBuffer(RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexBuffer(6), RenderSystem.getSequentialBuffer(DrawMode.QUADS).getIndexType());
                        value21.drawIndexed(0, 0, 6, 1);
                    } catch (Throwable exception28) {
                        if (value21 != null) {
                            try {
                                value21.close();
                            } catch (Throwable exception26) {
                                exception28.addSuppressed(exception26);
                            }
                        }
                        throw exception28;
                    }
                    if (value21 != null) {
                        value21.close();
                    }
                } catch (Throwable exception30_2) {
                    if (buffer20_2 != null) {
                        try {
                            buffer20_2.close();
                        } catch (Throwable exception25) {
                            exception30_2.addSuppressed(exception25);
                        }
                    }
                    throw exception30_2;
                }
                if (buffer20_2 != null) {
                    buffer20_2.close();
                }
            } catch (Throwable exception31_2) {
                try {
                    buffer32.close();
                } catch (Throwable exception24_2) {
                    exception31_2.addSuppressed(exception24_2);
                }
                throw exception31_2;
            }
            buffer32.close();
        }
    }

    public record NestedType575(int primaryColor, int secondaryColor, float phase, float alpha, float hit, float glow) {
    }
}
