package client.modules.render;

import client.events.RecoveredType87;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.NumberSetting;
import client.settings.RecoveredType311;
import client.utils.EventListener;

@ModuleInfo(name = "AspectRatio", description = "Меняет соотношение сторон картинки мира с плавной анимацией перехода.", category = Category.RENDER)
public final class AspectRatio extends Module {

    private static AspectRatio field200;

    public RecoveredType311 field201;

    public NumberSetting field202;

    private float field203;

    private long field204;

    private final EventListener<RecoveredType87> field205 = value1 -> {
        if (DELUXE_CLIENT.getWindow() != null) {
            float floatValue2 = (float) DELUXE_CLIENT.getWindow().getFramebufferWidth() / Math.max(1, DELUXE_CLIENT.getWindow().getFramebufferHeight());
            String text4 = this.field201.operation5073();
            float floatValue3 = switch(text4) {
                case field224 ->
                    field231;
                case field225 ->
                    field232;
                case field226 ->
                    field233;
                case field227 ->
                    field234;
                case field228 ->
                    1.0F;
                case field229 ->
                    field235;
                case field230 ->
                    this.field202.getValueRestored2131();
                default ->
                    field236;
            };
            long timestamp6 = System.currentTimeMillis();
            if (this.field203 == 0.0F) {
                this.field203 = floatValue2;
            }
            this.field203 = this.field203 + (floatValue3 - this.field203) * (1.0F - (float) Math.exp(-Math.min(field237, timestamp6 - this.field204) / field238));
            this.field204 = timestamp6;
            value1.setField3839(this.field203);
            value1.setField11298(true);
        }
    };

    private static final String field206 = "Соотношение";

    private static final String field207 = "Готовые пресеты соотношения сторон.";

    private static final String field208 = "4:3";

    private static final String field209 = "21:9";

    private static final String field210 = "16:9";

    private static final String field211 = "16:10";

    private static final String field212 = "4:3";

    private static final String field213 = "5:4";

    private static final String field214 = "1:1";

    private static final String field215 = "9:16";

    private static final String field216 = "Кастом";

    private static final String field217 = "Своё соотношение";

    private static final String field218 = "Ширина к высоте для пресета Кастом.";

    private static final float field219 = 0.4F;

    private static final float field220 = 3.2F;

    private static final float field221 = 0.01F;

    private static final float field222 = 1.78F;

    private static final String field223 = ":1";

    private static final String field224 = "21:9";

    private static final String field225 = "16:9";

    private static final String field226 = "16:10";

    private static final String field227 = "5:4";

    private static final String field228 = "1:1";

    private static final String field229 = "9:16";

    private static final String field230 = "Кастом";

    private static final float field231 = 2.3333333F;

    private static final float field232 = 1.7777778F;

    private static final float field233 = 1.6F;

    private static final float field234 = 1.25F;

    private static final float field235 = 0.5625F;

    private static final float field236 = 1.3333334F;

    private static final long field237 = 100L;

    private static final double field238 = 160.0;

    public int operation541(int intValue1) {
        return this.isEnabled() && !(this.field203 <= 0.0F) && DELUXE_CLIENT.getWindow() != null ? Math.max(1, Math.round(DELUXE_CLIENT.getWindow().getFramebufferHeight() * this.field203)) : intValue1;
    }

    @Override
    protected void onEnable() {
        this.field203 = 0.0F;
        this.field204 = System.currentTimeMillis();
    }

    private AspectRatio() {
        this.field201 = this.addSetting(new RecoveredType311(field206, field207, field208, field209, field210, field211, field212, field213, field214, field215, field216));
        this.field202 = this.addSetting(new NumberSetting(field217, field218).operation2122(field219, field220).operation2121(field221).operation2114(field222).operation2118(field223));
    }

    public static AspectRatio getInstance() {
        if (field200 == null) {
            field200 = new AspectRatio();
        }
        return field200;
    }
}
