package client.utils;

import com.google.common.collect.ImmutableMultimap;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import com.mojang.authlib.properties.PropertyMap;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Optional;
import java.util.UUID;
import java.util.function.BiPredicate;
import java.util.stream.Collectors;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.attribute.EntityAttributeModifier.Operation;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class RecoveredType237 implements MinecraftAccess {

    private static final ArrayList<RecoveredType17> field15515 = new ArrayList<>();

    private static boolean field15516;

    private static final int field15517 = 256;

    private static final long field15518 = 2000L;

    private static final ItemStack[] field15519 = new ItemStack[256];

    private static final RecoveredType17[] field15520 = new RecoveredType17[256];

    private static final long[] field15521 = new long[256];

    private static final HashMap<Item, ArrayList<RecoveredType17>> field15522 = new HashMap<>();

    private static int field15523 = -1;

    public static final BiPredicate<ItemStack, RecoveredType17> field15524 = (value0, value1) -> {
        if (value0.getItem() != Items.PLAYER_HEAD || value1.item() != Items.PLAYER_HEAD) {
            return false;
        } else if (value1.attributes().isEmpty()) {
            return false;
        } else {
            return !RecoveredType17.CHECKER.test(value0, value1) ? false : operation4590(value0, value1.displayStack());
        }
    };

    private static final String field15525 = "Броня";

    private static final String field15526 = "Шлем Крушителя";

    private static final String field15527 = "Броня";

    private static final String field15528 = "Нагрудник Крушителя";

    private static final String field15529 = "Броня";

    private static final String field15530 = "Поножи Крушителя";

    private static final String field15531 = "Броня";

    private static final String field15532 = "Ботинки Крушителя";

    private static final String field15533 = "Оружие";

    private static final String field15534 = "Меч Крушителя";

    private static final String field15535 = "Детекция III";

    private static final String field15536 = "Окисление II";

    private static final String field15537 = "Вампиризм II";

    private static final String field15538 = "Опытный III";

    private static final String field15539 = "Яд III";

    private static final String field15540 = "Оружие";

    private static final String field15541 = "Булава Крушителя";

    private static final String field15542 = "Опытный III";

    private static final String field15543 = "Вампиризм II";

    private static final String field15544 = "Окисление II";

    private static final String field15545 = "Яд III";

    private static final String field15546 = "Детекция III";

    private static final String field15547 = "Оружие";

    private static final String field15548 = "Кирка Крушителя";

    private static final String field15549 = "Паутина";

    private static final String field15550 = "Магнит";

    private static final String field15551 = "Пингер";

    private static final String field15552 = "Опытный III";

    private static final String field15553 = "Авто-Плавка";

    private static final String field15554 = "Бульдозер II";

    private static final String field15555 = "Оружие";

    private static final String field15556 = "Трезубец Крушителя";

    private static final String field15557 = "Детекция III";

    private static final String field15558 = "Яд III";

    private static final String field15559 = "Возвращение";

    private static final String field15560 = "Вампиризм II";

    private static final String field15561 = "Опытный III";

    private static final String field15562 = "Окисление II";

    private static final String field15563 = "Ступор III";

    private static final String field15564 = "Притяжение II";

    private static final String field15565 = "Подрывник";

    private static final String field15566 = "Скаут III";

    private static final String field15567 = "Оружие";

    private static final String field15568 = "Арбалет Крушителя";

    private static final String field15569 = "Оружие";

    private static final String field15570 = "Заострённый меч";

    private static final String field15571 = "Сферы";

    private static final String field15572 = "Отмычка к сферам";

    private static final String field15573 = "spookystash:stash_id";

    private static final String TEXT_SPHERES = "spheres";

    private static final String field15574 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0Mzg2MTE4NywKICAicHJvZmlsZUlkIiA6ICJlZGUyYzdhMGFjNjM0MTNiYjA5ZDNmMGJlZTllYzhlYyIsCiAgInByb2ZpbGVOYW1lIiA6ICJTcGhlcmVBdGhlbmEiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvOTNmOWVlZGEzYmEyM2ZlMTQyM2M0MDM2ZTdkZDBhNzQ0NjFkZmY5NmJhZGM1YjJmMmI5ZmFhN2NjMTZmMzgyZiIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9";

    private static final int field15575 = 694031243;

    private static final int field15576 = 1593913619;

    private static final int field15577 = -1794784623;

    private static final int field15578 = 596248838;

    private static final String field15579 = "Сфера Афины";

    private static final double field15580 = 0.15;

    private static final double field15581 = 0.15;

    private static final double field15582 = 3.0;

    private static final double field15583 = -2.0;

    private static final String field15584 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODY0MTkwMCwKICAicHJvZmlsZUlkIiA6ICIxNzRjZmRiNGEzY2I0M2I1YmZjZGU0MjRjM2JiMmM2ZSIsCiAgInByb2ZpbGVOYW1lIiA6ICJtYXJhZWwxOCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS9lN2E3YWU3Y2RjZjYxNmU4YjdhNDIyMWE2MjFiMjQzNTc1M2M2MGVkNmEyNThlYTA2MGRhZTMwMDJmZmU5ZTI4IiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0=";

    private static final int field15585 = -1582985800;

    private static final int field15586 = 1375286202;

    private static final int field15587 = -1125478243;

    private static final int field15588 = 595287099;

    private static final String field15589 = "Сфера Хаоса";

    private static final double field15590 = 2.5;

    private static final double field15591 = 0.07;

    private static final double field15592 = 0.13;

    private static final double field15593 = 1.5;

    private static final double field15594 = -4.0;

    private static final double field15595 = 0.09;

    private static final String field15596 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODYwODUyOCwKICAicHJvZmlsZUlkIiA6ICJkMTQ4NjFiM2UwZmM0Njk5OTFlMTcyNTllMzdiZjZhZCIsCiAgInByb2ZpbGVOYW1lIiA6ICJyYXhpdG9jbCIsCiAgInNpZ25hdHVyZVJlcXVpcmVkIiA6IHRydWUsCiAgInRleHR1cmVzIiA6IHsKICAgICJTS0lOIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS83NzFhOWE0OThiNGZhNWVjNDkzNjJmOWJjODhlZGE0ZjUyYjA0ZGU0OWQ3NWFhM2NhMzMyYTFmZWExYWEwZTU3IiwKICAgICAgIm1ldGFkYXRhIiA6IHsKICAgICAgICAibW9kZWwiIDogInNsaW0iCiAgICAgIH0KICAgIH0KICB9Cn0=";

    private static final int field15597 = -2101547208;

    private static final int field15598 = 2058105556;

    private static final int field15599 = -1495491604;

    private static final int field15600 = 1400184240;

    private static final String field15601 = "Сфера Сатира";

    private static final double field15602 = 2.0;

    private static final double field15603 = 0.15;

    private static final double field15604 = -0.1;

    private static final String field15605 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0MzgzNDkzMCwKICAicHJvZmlsZUlkIiA6ICI1MzUzNWIxN2M0ZDY0NWQ0YWUwY2U2ZjM4Zjk0NTFjYSIsCiAgInByb2ZpbGVOYW1lIiA6ICJVYml2aXMiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTQxMWFjMTczODFiOWZjZTliYWIzYzcyYWZkYjdmMTk4NTcwZGFmNDczMmJkODExZDMxYzIyN2Q4MGZhMzliMSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9";

    private static final int field15606 = -1896649230;

    private static final int field15607 = -398640094;

    private static final int field15608 = -1320063783;

    private static final int field15609 = 945063190;

    private static final String field15610 = "Сфера Бестии";

    private static final double field15611 = 0.1;

    private static final double field15612 = 0.1;

    private static final double field15613 = 4.0;

    private static final String field15614 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0Mzc3NDI1NSwKICAicHJvZmlsZUlkIiA6ICJhYWMxYjA2OWNkMjE0NWE2ODNlNzQxNzE4MDcxMGU4MiIsCiAgInByb2ZpbGVOYW1lIiA6ICJqdXNhbXUiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYzE2YWRjNmJhZmNiNTdmZDcwN2RlZTdkZDZhNzM2ZmUxMjY3MTFkNTNhMWZkNmNlNzg5ZGE0MWIzYmUxM2YyYSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9";

    private static final int field15615 = 2124864246;

    private static final int field15616 = 465122563;

    private static final int field15617 = -1511078600;

    private static final int field15618 = -555424585;

    private static final String field15619 = "Сфера Ареса";

    private static final double field15620 = -2.0;

    private static final double field15621 = -2.0;

    private static final double field15622 = 6.0;

    private static final String field15623 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODUzMjE4MywKICAicHJvZmlsZUlkIiA6ICI1OGZmZWI5NTMxNGQ0ODcwYTQwYjVjYjQyZDRlYTU5OCIsCiAgInByb2ZpbGVOYW1lIiA6ICJTa2luREJuZXQiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvM2UzYzExOGQ2OTZkOTEwZTU0ZGUwMmNhNGQ4MDc1NDNmOWIxOGMwMDhjOTgzOGQyZmY2OTM3NzYyMmZiMWQzMiIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9";

    private static final int field15624 = -1308798306;

    private static final int field15625 = 1128020291;

    private static final int field15626 = -1307054059;

    private static final int field15627 = -1317369961;

    private static final String field15628 = "Сфера Гидры";

    private static final double field15629 = 2.0;

    private static final double field15630 = 4.0;

    private static final double field15631 = 0.5;

    private static final double field15632 = 0.5;

    private static final String field15633 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDI3ODU4MjQ5MSwKICAicHJvZmlsZUlkIiA6ICJhZWNkODIxZTQyYzE0ZDJlOThmNTA1OTg1MWI5OWMzNyIsCiAgInByb2ZpbGVOYW1lIiA6ICJSb2RyaVgyMDc1IiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlL2M2ODAzZTZkNTY2N2EyZDYxMDYyOGJjM2IzMmY4NjNjZGE0OTVjNDY1NjE2ZGU2NTVjYjMyOTkzM2I2MWFmNzciLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ==";

    private static final int field15634 = 1858435695;

    private static final int field15635 = -517000716;

    private static final int field15636 = -1346102858;

    private static final int field15637 = 1389869685;

    private static final String field15638 = "Сфера Икара";

    private static final double field15639 = 2.0;

    private static final double field15640 = 2.0;

    private static final String field15641 = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvODFlOTY5ODQ1OGI3ODQxYzk2YWU0ZjI0ZWM4NGFlMDE3MjQxMDA2NDFjNTY0ZTJhN2IxODVmNDA2ZThlZDIzIn19fQ==";

    private static final int field15642 = 654012711;

    private static final int field15643 = 1596536861;

    private static final int field15644 = -2049048826;

    private static final int field15645 = -850597571;

    private static final String field15646 = "Сфера Титана";

    private static final double field15647 = 2.5;

    private static final double field15648 = 2.5;

    private static final double field15649 = -0.15;

    private static final String field15650 = "ewogICJ0aW1lc3RhbXAiIDogMTc1MDM0Mzg2MTE4NywKICAicHJvZmlsZUlkIiA6ICJlZGUyYzdhMGFjNjM0MTNiYjA5ZDNmMGJlZTllYzhlYyIsCiAgInByb2ZpbGVOYW1lIiA6ICJ0aGVEZXZKYWRlIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzZlNGUyZjEwNDdmM2VjNmU5ZTQ1OTE4NDczOWUzM2I3YzFmYzYzYWQ4MjAyYmRhYjlmMDI0NTA4YWRkMjNlNWIiLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfQogIH0KfQ==";

    private static final int field15651 = -122635583;

    private static final int field15652 = 2062758360;

    private static final int field15653 = -2035264015;

    private static final int field15654 = 874042263;

    private static final String field15655 = "Сфера Эрида";

    private static final double field15656 = 2.0;

    private static final String field15657 = "Талисман Крушителя";

    private static final double field15658 = 4.0;

    private static final double field15659 = 3.0;

    private static final double field15660 = 2.0;

    private static final double field15661 = 2.0;

    private static final String field15662 = "Талисман Карателя";

    private static final double field15663 = -4.0;

    private static final double field15664 = 0.1;

    private static final double field15665 = 7.0;

    private static final String field15666 = "Талисман Раздора";

    private static final double field15667 = 2.0;

    private static final double field15668 = 0.1;

    private static final double field15669 = 0.1;

    private static final double field15670 = 4.0;

    private static final double field15671 = -3.0;

    private static final String field15672 = "Талисман Тирана";

    private static final double field15673 = -4.0;

    private static final double field15674 = 2.0;

    private static final double field15675 = 2.0;

    private static final String field15676 = "Талисман Ярости";

    private static final double field15677 = -4.0;

    private static final double field15678 = 5.0;

    private static final String field15679 = "Талисман Вихря";

    private static final double field15680 = 2.0;

    private static final double field15681 = 0.15;

    private static final double field15682 = 0.15;

    private static final String field15683 = "Талисман Мрака";

    private static final double field15684 = 1.5;

    private static final double field15685 = 1.5;

    private static final String field15686 = "Талисман Демона";

    private static final double field15687 = 0.1;

    private static final double field15688 = 2.5;

    private static final String field15689 = "Хлопушка";

    private static final String field15690 = "Святая вода";

    private static final String field15691 = "Зелье гнева";

    private static final String field15692 = "Зелье палладина";

    private static final String field15693 = "Зелье ассасина";

    private static final String field15694 = "Зелье радиации";

    private static final String field15695 = "Снотворное";

    private static final String field15696 = "Сила + Скорость";

    private static final String field15697 = "Исцел";

    private static final String field15698 = "Прочее";

    private static final String field15699 = "Чарка";

    private static final String field15700 = "Прочее";

    private static final String field15701 = "Золотое яблоко";

    private static final String field15702 = "Прочее";

    private static final String field15703 = "Золотая морковь";

    private static final String field15704 = "Прочее";

    private static final String field15705 = "Дезориентация";

    private static final String field15706 = "Прочее";

    private static final String field15707 = "Божья Аура";

    private static final String TEXT_EFFECT_ITEM_GOD = "effect-item-god";

    private static final String field15708 = "Прочее";

    private static final String field15709 = "Драконий скин";

    private static final String TEXT_TRAP_SKIN_ITEM_DRAGON = "trap-skin-item-dragon";

    private static final String field15710 = "Прочее";

    private static final String field15711 = "Неизбежный скин";

    private static final String TEXT_TRAP_SKIN_ITEM_INEVITABLE = "trap-skin-item-inevitable";

    private static final String field15712 = "Прочее";

    private static final String field15713 = "Серебро";

    private static final String field15714 = "spookystash:currency";

    private static final String TEXT_SILVER = "silver";

    private static final String field15715 = "Прочее";

    private static final String field15716 = "Алмаз";

    private static final String field15717 = "Прочее";

    private static final String field15718 = "Книга починка";

    private static final String field15719 = "Прочее";

    private static final String field15720 = "Элитры Крушителя";

    private static final String field15721 = "Прочее";

    private static final String field15722 = "Божье касание";

    private static final String TEXT_SPAWNER_ITEM_SPAWNER_BREAK = "spawner-item-spawner-break";

    private static final String field15723 = "Прочее";

    private static final String field15724 = "Мощный удар";

    private static final String TEXT_BEDROCK_ITEM_BEDROCK_BREAK = "bedrock-item-bedrock-break";

    private static final String field15725 = "Прочее";

    private static final String field15726 = "Молот Тора";

    private static final String TEXT_RADIUS_ITEM_MEGA_BULDOZER = "radius-item-mega-buldozer";

    private static final String field15727 = "Прочее";

    private static final String field15728 = "Трапка";

    private static final String TEXT_SCHEMATIC_ITEM_TRAP = "schematic-item-trap";

    private static final String field15729 = "Прочее";

    private static final String field15730 = "Спавнер";

    private static final String field15731 = "Прочее";

    private static final String field15732 = "Маяк";

    private static final String field15733 = "Прочее";

    private static final String field15734 = "Череп визер-скелета";

    private static final String field15735 = "Прочее";

    private static final String field15736 = "Голова дракона";

    private static final String field15737 = "Прочее";

    private static final String field15738 = "Таер блэк";

    private static final String TEXT_TNT_ITEM_BLACK = "tnt-item-black";

    private static final String field15739 = "Прочее";

    private static final String field15740 = "Таер вайт";

    private static final String TEXT_TNT_ITEM_WHITE = "tnt-item-white";

    private static final String field15741 = "Прочее";

    private static final String field15742 = "Незеритовый слиток";

    private static final String field15743 = "Прочее";

    private static final String field15744 = "Изумрудная руда";

    private static final String field15745 = "Прочее";

    private static final String field15746 = "Снежок заморозка";

    private static final String TEXT_EFFECT_ITEM_SNOWBALL = "effect-item-snowball";

    private static final String field15747 = "Прочее";

    private static final String field15748 = "Огненный смерч";

    private static final String TEXT_EFFECT_ITEM_SMERCH = "effect-item-smerch";

    private static final String field15749 = "Прочее";

    private static final String field15750 = "Явная пыль";

    private static final String TEXT_EFFECT_ITEM_DUST = "effect-item-dust";

    private static final String field15751 = "Прочее";

    private static final String field15752 = "Пласт";

    private static final String TEXT_SCHEMATIC_ITEM_PLAST = "schematic-item-plast";

    private static final String field15753 = "Прочее";

    private static final String field15754 = "Кровавая стрела";

    private static final String field15755 = "Прочее";

    private static final String field15756 = "Мучительная стрела";

    private static final String field15757 = "Прочее";

    private static final String field15758 = "Чанкер 1x1";

    private static final String TEXT_EXECUTABLE_BLOCK_CHUNKER_1 = "executable-block-chunker-1";

    private static final String field15759 = "Прочее";

    private static final String field15760 = "Дамагер";

    private static final String TEXT_EXECUTABLE_BLOCK_DAMAGER = "executable-block-damager";

    private static final String field15761 = "Прочее";

    private static final String field15762 = "Модификатор варпов";

    private static final String TEXT_MODIFIER_ITEM_SETWARP_DAY = "modifier-item-setwarp-day";

    private static final String field15763 = "Прочее";

    private static final String field15764 = "Модификатор полёта";

    private static final String field15765 = "spookyitems:spooky-item";

    private static final String TEXT_MODIFIER_ITEM_FLY_DAY = "modifier-item-fly-day";

    private static final String field15766 = "Прочее";

    private static final String field15767 = "Модификатор эндер-сундука";

    private static final String TEXT_MODIFIER_ITEM_EC_DAY = "modifier-item-ec-day";

    private static final String field15768 = "Прочее";

    private static final String field15769 = "Модификатор починки";

    private static final String TEXT_MODIFIER_ITEM_FIX_DAY = "modifier-item-fix-day";

    private static final String field15770 = "Сферы";

    private static final String field15771 = "Талисманы";

    private static final String TEXT_DELUXE = "deluxe";

    private static final String field15772 = "Крушител";

    private static final String TEXT_KRYSHITELA = "kryshitela";

    private static final String field15773 = "Карател";

    private static final String TEXT_KARATELA = "karatela";

    private static final String field15774 = "Раздор";

    private static final String TEXT_RAZDORA = "razdora";

    private static final String field15775 = "Тиран";

    private static final String TEXT_TIRANA = "tirana";

    private static final String field15776 = "Ярост";

    private static final String TEXT_YAROSTI = "yarosti";

    private static final String field15777 = "Вихр";

    private static final String TEXT_VIHRA = "vihra";

    private static final String field15778 = "Мрак";

    private static final String TEXT_MRAKA = "mraka";

    private static final String TEXT_DEMONA = "demona";

    private static final String field15779 = "Зелья";

    private static final String field15780 = "Зелья";

    private static final String field15781 = "spookyitems:spooky-item";

    private static final long field15782 = 4294967295L;

    private static final long field15783 = 4294967295L;

    private static final String TEXT_TEXTURES = "textures";

    private static final String TEXT_TEXTURES_2 = "textures";

    private static final String field15784 = "Броня";

    private static final String field15785 = "Оружие";

    private static final String field15786 = "Сферы";

    private static final String field15787 = "Талисманы";

    private static final String field15788 = "Зелья";

    private static final String field15789 = "Прочее";

    private static final long field15790 = 2000L;

    private static final float field15791 = 8.5F;

    private static final float field15792 = 17.5F;

    private static final float field15793 = 4.0F;

    private static final float field15794 = 115.0F;

    private static final String TEXT_TEXTURES_3 = "textures";

    private static final String TEXT_TEXTURES_4 = "textures";

    public static float operation4583(int intValue0) {
        if (intValue0 <= 0) {
            return 0.0F;
        } else {
            int intValue1_3 = (intValue0 + 1) / 2;
            return intValue1_3 * field15794;
        }
    }

    private static RecoveredType17.NestedType453 operation4584(String text0, RecoveredType41... value1_2) {
        return new RecoveredType17.NestedType453().withField722(field15771).withField721(text0).withField724(Items.TOTEM_OF_UNDYING).withField723(operation4599(text0)).operation702(value1_2);
    }

    private static RecoveredType17 operation4585(ItemStack itemStack0) {
        if (operation4592(itemStack0.getItem())) {
            return operation4614(itemStack0);
        } else {
            if (field15523 != field15515.size()) {
                field15522.clear();
                for (RecoveredType17 value2 : field15515) {
                    field15522.computeIfAbsent(value2.item(), value0x -> new ArrayList<>()).add(value2);
                }
                field15523 = field15515.size();
            }
            ArrayList list4 = field15522.get(itemStack0.getItem());
            if (list4 == null) {
                return null;
            } else {
                if (itemStack0.getItem() == Items.PLAYER_HEAD) {
                    for (RecoveredType17 value3 : (Iterable<RecoveredType17>) (Iterable<?>) (list4)) {
                        if (operation4593(value3) && field15524.test(itemStack0, value3)) {
                            return value3;
                        }
                    }
                }
                for (RecoveredType17 value7 : (Iterable<RecoveredType17>) (Iterable<?>) (list4)) {
                    if (!operation4593(value7) && RecoveredType17.CHECKER.test(itemStack0, value7)) {
                        return value7;
                    }
                }
                return null;
            }
        }
    }

    private static RecoveredType17 operation4587(RecoveredType17 value0_2) {
        field15515.add(value0_2);
        return value0_2;
    }

    public static RecoveredType17 operation4588(ItemStack itemStack0_2) {
        int intValue1_4 = System.identityHashCode(itemStack0_2) & 0xFF;
        long timestamp2 = System.currentTimeMillis();
        if (field15519[intValue1_4] == itemStack0_2 && timestamp2 - field15521[intValue1_4] < field15790) {
            return field15520[intValue1_4];
        } else {
            RecoveredType17 value4 = operation4585(itemStack0_2);
            field15520[intValue1_4] = value4;
            field15521[intValue1_4] = timestamp2;
            field15519[intValue1_4] = itemStack0_2;
            return value4;
        }
    }

    private static ItemStack operation4589(Item value0_3) {
        ItemStack itemStack1_2 = value0_3.getDefaultStack();
        if (DELUXE_CLIENT.world == null) {
            return itemStack1_2;
        } else {
            itemStack1_2.addEnchantment(DELUXE_CLIENT.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.UNBREAKING), 1);
            return itemStack1_2;
        }
    }

    public static boolean operation4590(ItemStack itemStack0_3, ItemStack itemStack1) {
        ProfileComponent value2_2 = (ProfileComponent) itemStack0_3.get(DataComponentTypes.PROFILE);
        ProfileComponent value3_2 = (ProfileComponent) itemStack1.get(DataComponentTypes.PROFILE);
        if (value2_2 != null && value3_2 != null) {
            String text4 = operation4603(value2_2);
            String text5 = operation4603(value3_2);
            return text4 != null && text4.equals(text5);
        } else {
            return false;
        }
    }

    private static RecoveredType17.NestedType453 operation4591(Item value0_4, String text1) {
        return new RecoveredType17.NestedType453().withField722(text1).withField724(value0_4).withField723(operation4589(value0_4)).operation707(RecoveredType62.operation1312(Enchantments.PROTECTION, 5), RecoveredType62.operation1312(Enchantments.BLAST_PROTECTION, 5), RecoveredType62.operation1312(Enchantments.FIRE_PROTECTION, 5), RecoveredType62.operation1312(Enchantments.PROJECTILE_PROTECTION, 5), RecoveredType62.operation1312(Enchantments.MENDING, 1), RecoveredType62.operation1312(Enchantments.UNBREAKING, 5));
    }

    public static boolean operation4592(Item value0_5) {
        return value0_5 instanceof BlockItem value1_9 && value1_9.getBlock() instanceof ShulkerBoxBlock;
    }

    private static boolean operation4593(RecoveredType17 value0_6) {
        return value0_6 != null && value0_6.item() == Items.PLAYER_HEAD && !value0_6.attributes().isEmpty() && value0_6.displayStack().get(DataComponentTypes.PROFILE) != null;
    }

    public static float operation4594() {
        float floatValue0 = 0.0F;
        for (RecoveredType237.NestedType579 value2_3 : operation4597()) {
            floatValue0 += field15791 + value2_3.items().size() * field15792 + field15793;
        }
        return floatValue0;
    }

    private static ItemStack operation4595(RecoveredType18... value0_7) {
        ItemStack itemStack1_3 = Items.POTION.getDefaultStack();
        ArrayList list2 = new ArrayList();
        for (RecoveredType18 value6 : value0_7) {
            list2.add(value6.effectInstance());
        }
        itemStack1_3.set(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Optional.empty(), Optional.empty(), list2, Optional.empty()));
        return itemStack1_3;
    }

    public static ArrayList<RecoveredType237.NestedType579> operation4597() {
        ArrayList list0_2 = new ArrayList();
        operation4605(list0_2, field15784);
        operation4605(list0_2, field15785);
        operation4605(list0_2, field15786);
        operation4605(list0_2, field15787);
        operation4605(list0_2, field15788);
        operation4605(list0_2, field15789);
        return list0_2;
    }

    private static ItemStack operation4599(String text0_2) {
        ItemStack itemStack1_4 = Items.TOTEM_OF_UNDYING.getDefaultStack();
        itemStack1_4.set(DataComponentTypes.ITEM_MODEL, Identifier.of(TEXT_DELUXE, "talisman/" + (text0_2.contains(field15772) ? TEXT_KRYSHITELA : (text0_2.contains(field15773) ? TEXT_KARATELA : (text0_2.contains(field15774) ? TEXT_RAZDORA : (text0_2.contains(field15775) ? TEXT_TIRANA : (text0_2.contains(field15776) ? TEXT_YAROSTI : (text0_2.contains(field15777) ? TEXT_VIHRA : (text0_2.contains(field15778) ? TEXT_MRAKA : TEXT_DEMONA)))))))));
        return itemStack1_4;
    }

    private static RecoveredType17.NestedType453 operation4600(String text0_3, RecoveredType18... value1_3) {
        return new RecoveredType17.NestedType453().withField722(field15780).withField721(text0_3).withField724(Items.POTION).withField723(operation4595(value1_3)).operation709(value1_3);
    }

    private static void operation4601() {
        Arrays.fill(field15519, null);
        field15522.clear();
        field15523 = -1;
    }

    public static void operation4602() {
        if (!field15516) {
            field15515.clear();
            operation4601();
            operation4587(operation4591(Items.NETHERITE_HELMET, field15525).withField721(field15526).operation707(RecoveredType62.operation1312(Enchantments.RESPIRATION, 3), RecoveredType62.operation1312(Enchantments.AQUA_AFFINITY, 1)).operation708());
            operation4587(operation4591(Items.NETHERITE_CHESTPLATE, field15527).withField721(field15528).operation708());
            operation4587(operation4591(Items.NETHERITE_LEGGINGS, field15529).withField721(field15530).operation708());
            operation4587(operation4591(Items.NETHERITE_BOOTS, field15531).withField721(field15532).operation707(RecoveredType62.operation1312(Enchantments.FEATHER_FALLING, 4), RecoveredType62.operation1312(Enchantments.SOUL_SPEED, 3), RecoveredType62.operation1312(Enchantments.DEPTH_STRIDER, 3)).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15533).withField721(field15534).withField724(Items.NETHERITE_SWORD).withField723(operation4589(Items.NETHERITE_SWORD)).operation707(RecoveredType62.operation1312(Enchantments.SHARPNESS, 7), RecoveredType62.operation1312(Enchantments.SMITE, 7), RecoveredType62.operation1312(Enchantments.BANE_OF_ARTHROPODS, 7), RecoveredType62.operation1312(Enchantments.SWEEPING_EDGE, 3), RecoveredType62.operation1312(Enchantments.FIRE_ASPECT, 2), RecoveredType62.operation1312(Enchantments.LOOTING, 5), RecoveredType62.operation1312(Enchantments.UNBREAKING, 5), RecoveredType62.operation1312(Enchantments.MENDING, 1)).operation704(field15535, field15536, field15537, field15538, field15539).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15540).withField721(field15541).withField724(Items.MACE).withField723(operation4589(Items.MACE)).operation707(RecoveredType62.operation1312(Enchantments.SHARPNESS, 7), RecoveredType62.operation1312(Enchantments.SMITE, 7), RecoveredType62.operation1312(Enchantments.BANE_OF_ARTHROPODS, 7), RecoveredType62.operation1312(Enchantments.DENSITY, 5), RecoveredType62.operation1312(Enchantments.BREACH, 3), RecoveredType62.operation1312(Enchantments.SWEEPING_EDGE, 3), RecoveredType62.operation1312(Enchantments.FIRE_ASPECT, 2), RecoveredType62.operation1312(Enchantments.LOOTING, 5), RecoveredType62.operation1312(Enchantments.UNBREAKING, 5), RecoveredType62.operation1312(Enchantments.MENDING, 1)).operation704(field15542, field15543, field15544, field15545, field15546).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15547).withField721(field15548).withField724(Items.NETHERITE_PICKAXE).withField723(operation4589(Items.NETHERITE_PICKAXE)).operation707(RecoveredType62.operation1312(Enchantments.FORTUNE, 5), RecoveredType62.operation1312(Enchantments.EFFICIENCY, 10), RecoveredType62.operation1312(Enchantments.UNBREAKING, 5), RecoveredType62.operation1312(Enchantments.MENDING, 1)).operation704(field15549, field15550, field15551, field15552, field15553, field15554).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15555).withField721(field15556).withField724(Items.TRIDENT).withField723(operation4589(Items.TRIDENT)).operation707(RecoveredType62.operation1312(Enchantments.SHARPNESS, 7), RecoveredType62.operation1312(Enchantments.IMPALING, 5), RecoveredType62.operation1312(Enchantments.LOYALTY, 3), RecoveredType62.operation1312(Enchantments.CHANNELING, 1), RecoveredType62.operation1312(Enchantments.FIRE_ASPECT, 2), RecoveredType62.operation1312(Enchantments.UNBREAKING, 5), RecoveredType62.operation1312(Enchantments.MENDING, 1)).operation704(field15557, field15558, field15559, field15560, field15561, field15562, field15563, field15564, field15565, field15566).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15567).withField721(field15568).withField724(Items.CROSSBOW).withField723(operation4589(Items.CROSSBOW)).operation707(RecoveredType62.operation1312(Enchantments.MULTISHOT, 1), RecoveredType62.operation1312(Enchantments.PIERCING, 5), RecoveredType62.operation1312(Enchantments.QUICK_CHARGE, 3), RecoveredType62.operation1312(Enchantments.UNBREAKING, 3), RecoveredType62.operation1312(Enchantments.MENDING, 1)).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15569).withField721(field15570).withField724(Items.NETHERITE_SWORD).withField723(operation4589(Items.NETHERITE_SWORD)).operation707(RecoveredType62.operation1312(Enchantments.SHARPNESS, 8)).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15571).withField721(field15572).withField724(Items.TRIPWIRE_HOOK).withField723(operation4589(Items.TRIPWIRE_HOOK)).operation703(Pair.of(field15573, TEXT_SPHERES)).operation708());
            operation4587(operation4609(field15574, field15575, field15576, field15577, field15578).withField721(field15579).operation702(RecoveredType41.operation1042(EntityAttributes.ATTACK_SPEED, field15580, Operation.ADD_MULTIPLIED_BASE), RecoveredType41.operation1042(EntityAttributes.MOVEMENT_SPEED, field15581, Operation.ADD_MULTIPLIED_BASE), RecoveredType41.operation1042(EntityAttributes.ATTACK_DAMAGE, field15582, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15583, Operation.ADD_VALUE)).operation708());
            operation4587(operation4609(field15584, field15585, field15586, field15587, field15588).withField721(field15589).operation702(RecoveredType41.operation1042(EntityAttributes.ATTACK_DAMAGE, field15590, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.MOVEMENT_SPEED, field15591, Operation.ADD_MULTIPLIED_BASE), RecoveredType41.operation1042(EntityAttributes.ATTACK_SPEED, field15592, Operation.ADD_MULTIPLIED_BASE), RecoveredType41.operation1042(EntityAttributes.ARMOR, field15593, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15594, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.GRAVITY, field15595, Operation.ADD_MULTIPLIED_BASE)).operation708());
            operation4587(operation4609(field15596, field15597, field15598, field15599, field15600).withField721(field15601).operation702(RecoveredType41.operation1042(EntityAttributes.ATTACK_DAMAGE, field15602, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.ATTACK_SPEED, field15603, Operation.ADD_MULTIPLIED_BASE), RecoveredType41.operation1042(EntityAttributes.JUMP_STRENGTH, field15604, Operation.ADD_MULTIPLIED_BASE)).operation708());
            operation4587(operation4609(field15605, field15606, field15607, field15608, field15609).withField721(field15610).operation702(RecoveredType41.operation1042(EntityAttributes.ARMOR, 1.0, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.MOVEMENT_SPEED, field15611, Operation.ADD_MULTIPLIED_BASE), RecoveredType41.operation1042(EntityAttributes.ATTACK_SPEED, field15612, Operation.ADD_MULTIPLIED_BASE), RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15613, Operation.ADD_VALUE)).operation708());
            operation4587(operation4609(field15614, field15615, field15616, field15617, field15618).withField721(field15619).operation702(RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15620, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.ARMOR, field15621, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.ATTACK_DAMAGE, field15622, Operation.ADD_VALUE)).operation708());
            operation4587(operation4609(field15623, field15624, field15625, field15626, field15627).withField721(field15628).operation702(RecoveredType41.operation1042(EntityAttributes.ARMOR, field15629, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15630, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.SUBMERGED_MINING_SPEED, field15631, Operation.ADD_MULTIPLIED_BASE), RecoveredType41.operation1042(EntityAttributes.OXYGEN_BONUS, field15632, Operation.ADD_MULTIPLIED_BASE)).operation708());
            operation4587(operation4609(field15633, field15634, field15635, field15636, field15637).withField721(field15638).operation702(RecoveredType41.operation1042(EntityAttributes.ATTACK_DAMAGE, field15639, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15640, Operation.ADD_VALUE)).operation708());
            operation4587(operation4609(field15641, field15642, field15643, field15644, field15645).withField721(field15646).operation702(RecoveredType41.operation1042(EntityAttributes.ARMOR, field15647, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.ARMOR_TOUGHNESS, field15648, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.MOVEMENT_SPEED, field15649, Operation.ADD_MULTIPLIED_BASE)).operation708());
            operation4587(operation4609(field15650, field15651, field15652, field15653, field15654).withField721(field15655).operation702(RecoveredType41.operation1042(EntityAttributes.LUCK, 1.0, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15656, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.BLOCK_INTERACTION_RANGE, 1.0, Operation.ADD_VALUE)).operation708());
            operation4587(operation4584(field15657, RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15658, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.ATTACK_DAMAGE, field15659, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.ARMOR, field15660, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.ARMOR_TOUGHNESS, field15661, Operation.ADD_VALUE)).operation708());
            operation4587(operation4584(field15662, RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15663, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.MOVEMENT_SPEED, field15664, Operation.ADD_MULTIPLIED_BASE), RecoveredType41.operation1042(EntityAttributes.ATTACK_DAMAGE, field15665, Operation.ADD_VALUE)).operation708());
            operation4587(operation4584(field15666, RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15667, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.MOVEMENT_SPEED, field15668, Operation.ADD_MULTIPLIED_BASE), RecoveredType41.operation1042(EntityAttributes.ATTACK_SPEED, field15669, Operation.ADD_MULTIPLIED_BASE), RecoveredType41.operation1042(EntityAttributes.ATTACK_DAMAGE, field15670, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.ARMOR, field15671, Operation.ADD_VALUE)).operation708());
            operation4587(operation4584(field15672, RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15673, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.ATTACK_DAMAGE, field15674, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.ARMOR, field15675, Operation.ADD_VALUE)).operation708());
            operation4587(operation4584(field15676, RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15677, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.ATTACK_DAMAGE, field15678, Operation.ADD_VALUE)).operation708());
            operation4587(operation4584(field15679, RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15680, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.ATTACK_SPEED, field15681, Operation.ADD_MULTIPLIED_BASE), RecoveredType41.operation1042(EntityAttributes.MOVEMENT_SPEED, field15682, Operation.ADD_MULTIPLIED_BASE)).operation708());
            operation4587(operation4584(field15683, RecoveredType41.operation1042(EntityAttributes.MAX_HEALTH, field15684, Operation.ADD_VALUE), RecoveredType41.operation1042(EntityAttributes.ARMOR, field15685, Operation.ADD_VALUE)).operation708());
            operation4587(operation4584(field15686, RecoveredType41.operation1042(EntityAttributes.ATTACK_SPEED, field15687, Operation.ADD_MULTIPLIED_BASE), RecoveredType41.operation1042(EntityAttributes.ATTACK_DAMAGE, field15688, Operation.ADD_VALUE)).operation708());
            operation4587(operation4616(field15689, RecoveredType18.operation712(StatusEffects.SLOWNESS, 10, 8), RecoveredType18.operation712(StatusEffects.SPEED, 20, 4), RecoveredType18.operation712(StatusEffects.BLINDNESS, 5, 8), RecoveredType18.operation712(StatusEffects.GLOWING, 180, 0)).operation708());
            operation4587(operation4616(field15690, RecoveredType18.operation712(StatusEffects.REGENERATION, 45, 0), RecoveredType18.operation712(StatusEffects.INVISIBILITY, 600, 1), RecoveredType18.instant(StatusEffects.INSTANT_HEALTH, 1)).operation708());
            operation4587(operation4616(field15691, RecoveredType18.operation712(StatusEffects.STRENGTH, 30, 4), RecoveredType18.operation712(StatusEffects.SLOWNESS, 30, 3)).operation708());
            operation4587(operation4616(field15692, RecoveredType18.operation712(StatusEffects.RESISTANCE, 600, 0), RecoveredType18.operation712(StatusEffects.FIRE_RESISTANCE, 600, 0), RecoveredType18.operation712(StatusEffects.HEALTH_BOOST, 60, 2), RecoveredType18.operation712(StatusEffects.INVISIBILITY, 900, 0)).operation708());
            operation4587(operation4616(field15693, RecoveredType18.operation712(StatusEffects.STRENGTH, 60, 3), RecoveredType18.operation712(StatusEffects.SPEED, 300, 2), RecoveredType18.operation712(StatusEffects.HASTE, 60, 0), RecoveredType18.instant(StatusEffects.INSTANT_DAMAGE, 1)).operation708());
            operation4587(operation4616(field15694, RecoveredType18.operation712(StatusEffects.POISON, 20, 0), RecoveredType18.operation712(StatusEffects.WITHER, 20, 0), RecoveredType18.operation712(StatusEffects.SLOWNESS, 20, 2), RecoveredType18.operation712(StatusEffects.HUNGER, 20, 4), RecoveredType18.operation712(StatusEffects.GLOWING, 20, 0)).operation708());
            operation4587(operation4616(field15695, RecoveredType18.operation712(StatusEffects.WEAKNESS, 90, 0), RecoveredType18.operation712(StatusEffects.MINING_FATIGUE, 10, 0), RecoveredType18.operation712(StatusEffects.WITHER, 90, 2), RecoveredType18.operation712(StatusEffects.BLINDNESS, 10, 0)).operation708());
            operation4587(operation4600(field15696, RecoveredType18.operation712(StatusEffects.STRENGTH, 180, 2), RecoveredType18.operation712(StatusEffects.SPEED, 180, 2)).operation708());
            operation4587(operation4600(field15697, RecoveredType18.instant(StatusEffects.INSTANT_HEALTH, 1), RecoveredType18.operation712(StatusEffects.REGENERATION, 45, 0)).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15698).withField721(field15699).withField724(Items.ENCHANTED_GOLDEN_APPLE).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15700).withField721(field15701).withField724(Items.GOLDEN_APPLE).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15702).withField721(field15703).withField724(Items.GOLDEN_CARROT).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15704).withField721(field15705).withField724(Items.ENDER_EYE).operation708());
            operation4587(operation4610(field15706, Items.PHANTOM_MEMBRANE, field15707, TEXT_EFFECT_ITEM_GOD).operation708());
            operation4587(operation4610(field15708, Items.PAPER, field15709, TEXT_TRAP_SKIN_ITEM_DRAGON).withField723(operation4589(Items.PAPER)).operation708());
            operation4587(operation4610(field15710, Items.PAPER, field15711, TEXT_TRAP_SKIN_ITEM_INEVITABLE).withField723(operation4589(Items.PAPER)).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15712).withField721(field15713).withField724(Items.IRON_NUGGET).operation703(Pair.of(field15714, TEXT_SILVER)).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15715).withField721(field15716).withField724(Items.DIAMOND).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15717).withField721(field15718).withField724(Items.ENCHANTED_BOOK).operation707(RecoveredType62.operation1312(Enchantments.MENDING, 1)).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15719).withField721(field15720).withField724(Items.ELYTRA).operation707(RecoveredType62.operation1312(Enchantments.UNBREAKING, 5), RecoveredType62.operation1312(Enchantments.MENDING, 1)).operation708());
            operation4587(operation4610(field15721, Items.GOLDEN_PICKAXE, field15722, TEXT_SPAWNER_ITEM_SPAWNER_BREAK).withField723(operation4589(Items.GOLDEN_PICKAXE)).operation708());
            operation4587(operation4610(field15723, Items.GOLDEN_PICKAXE, field15724, TEXT_BEDROCK_ITEM_BEDROCK_BREAK).withField723(operation4589(Items.GOLDEN_PICKAXE)).operation708());
            operation4587(operation4610(field15725, Items.NETHERITE_PICKAXE, field15726, TEXT_RADIUS_ITEM_MEGA_BULDOZER).withField723(operation4589(Items.NETHERITE_PICKAXE)).operation708());
            operation4587(operation4610(field15727, Items.NETHERITE_SCRAP, field15728, TEXT_SCHEMATIC_ITEM_TRAP).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15729).withField721(field15730).withField724(Items.SPAWNER).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15731).withField721(field15732).withField724(Items.BEACON).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15733).withField721(field15734).withField724(Items.WITHER_SKELETON_SKULL).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15735).withField721(field15736).withField724(Items.DRAGON_HEAD).operation708());
            operation4587(operation4610(field15737, Items.TNT, field15738, TEXT_TNT_ITEM_BLACK).operation708());
            operation4587(operation4610(field15739, Items.TNT, field15740, TEXT_TNT_ITEM_WHITE).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15741).withField721(field15742).withField724(Items.NETHERITE_INGOT).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15743).withField721(field15744).withField724(Items.EMERALD_ORE).operation708());
            operation4587(operation4610(field15745, Items.SNOWBALL, field15746, TEXT_EFFECT_ITEM_SNOWBALL).operation708());
            operation4587(operation4610(field15747, Items.FIRE_CHARGE, field15748, TEXT_EFFECT_ITEM_SMERCH).operation708());
            operation4587(operation4610(field15749, Items.SUGAR, field15750, TEXT_EFFECT_ITEM_DUST).operation708());
            operation4587(operation4610(field15751, Items.DRIED_KELP, field15752, TEXT_SCHEMATIC_ITEM_PLAST).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15753).withField721(field15754).withField724(Items.TIPPED_ARROW).operation709(RecoveredType18.operation712(StatusEffects.WEAKNESS, 3, 2), RecoveredType18.operation712(StatusEffects.BLINDNESS, 2, 0), RecoveredType18.operation712(StatusEffects.MINING_FATIGUE, 2, 0), RecoveredType18.operation712(StatusEffects.NAUSEA, 5, 0)).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15755).withField721(field15756).withField724(Items.TIPPED_ARROW).operation709(RecoveredType18.operation712(StatusEffects.SLOWNESS, 5, 2), RecoveredType18.operation712(StatusEffects.WITHER, 5, 2), RecoveredType18.operation712(StatusEffects.POISON, 5, 2)).operation708());
            operation4587(operation4610(field15757, Items.STRUCTURE_BLOCK, field15758, TEXT_EXECUTABLE_BLOCK_CHUNKER_1).operation708());
            operation4587(operation4610(field15759, Items.JIGSAW, field15760, TEXT_EXECUTABLE_BLOCK_DAMAGER).operation708());
            operation4587(operation4610(field15761, Items.POPPED_CHORUS_FRUIT, field15762, TEXT_MODIFIER_ITEM_SETWARP_DAY).operation708());
            operation4587(new RecoveredType17.NestedType453().withField722(field15763).withField724(Items.FEATHER).withField721(field15764).operation703(Pair.of(field15765, TEXT_MODIFIER_ITEM_FLY_DAY)).operation708());
            operation4587(operation4610(field15766, Items.ENDER_EYE, field15767, TEXT_MODIFIER_ITEM_EC_DAY).operation708());
            operation4587(operation4610(field15768, Items.BUBBLE_CORAL, field15769, TEXT_MODIFIER_ITEM_FIX_DAY).operation708());
            field15516 = DELUXE_CLIENT.world != null;
        }
    }

    private static String operation4603(ProfileComponent value0_8) {
        for (Property value2_4 : value0_8.getGameProfile().properties().get(TEXT_TEXTURES_3)) {
            if (TEXT_TEXTURES_4.equals(value2_4.name())) {
                return value2_4.value();
            }
        }
        return null;
    }

    public static boolean operation4604(RecoveredType17 value0_9) {
        return operation4593(value0_9);
    }

    private static void operation4605(ArrayList<RecoveredType237.NestedType579> list0, String text1_2) {
        ArrayList list2_2 = field15515.stream().filter(value1x -> value1x.category().equals(text1_2)).collect(Collectors.toCollection(ArrayList::new));
        if (!list2_2.isEmpty()) {
            list0.add(new RecoveredType237.NestedType579(text1_2, list2_2));
        }
    }

    private static ItemStack operation4607(RecoveredType18... value0_10) {
        ItemStack itemStack1_5 = Items.SPLASH_POTION.getDefaultStack();
        ArrayList list2_3 = new ArrayList();
        for (RecoveredType18 value6_2 : value0_10) {
            list2_3.add(value6_2.effectInstance());
        }
        itemStack1_5.set(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(Optional.empty(), Optional.empty(), list2_3, Optional.empty()));
        return itemStack1_5;
    }

    private RecoveredType237() {
    }

    public static boolean operation4608(ItemStack itemStack0_4, RecoveredType17 value1_4) {
        return operation4604(value1_4) ? field15524.test(itemStack0_4, value1_4) : RecoveredType17.CHECKER.test(itemStack0_4, value1_4);
    }

    private static RecoveredType17.NestedType453 operation4609(String text0_4, int intValue1, int intValue2, int intValue3, int intValue4) {
        return new RecoveredType17.NestedType453().withField722(field15770).withField723(operation4613(text0_4, intValue1, intValue2, intValue3, intValue4)).withField724(Items.PLAYER_HEAD);
    }

    private static RecoveredType17.NestedType453 operation4610(String text0_5, Item value1_5, String text2, String text3) {
        return new RecoveredType17.NestedType453().withField722(text0_5).withField724(value1_5).withField721(text2).operation703(Pair.of(field15781, text3));
    }

    public static ArrayList<RecoveredType17> getField15515() {
        return field15515;
    }

    private static ItemStack operation4613(String text0_6, int intValue1_2, int intValue2_2, int intValue3_2, int intValue4_2) {
        ItemStack itemStack5 = new ItemStack(Items.PLAYER_HEAD);
        itemStack5.set(DataComponentTypes.PROFILE, ProfileComponent.ofStatic(new GameProfile(new UUID((long) intValue1_2 << 32 | intValue2_2 & field15782, (long) intValue3_2 << 32 | intValue4_2 & field15783), "", new PropertyMap(ImmutableMultimap.of(TEXT_TEXTURES, new Property(TEXT_TEXTURES_2, text0_6))))));
        return itemStack5;
    }

    private static RecoveredType17 operation4614(ItemStack itemStack0_5) {
        if (itemStack0_5.getItem() == Items.PLAYER_HEAD) {
            for (RecoveredType17 value2_5 : field15515) {
                if (operation4593(value2_5) && field15524.test(itemStack0_5, value2_5)) {
                    return value2_5;
                }
            }
        }
        return field15515.stream().filter(value1_6 -> {
            if (operation4592(value1_6.item()) && operation4592(itemStack0_5.getItem())) {
                return true;
            } else {
                return operation4593(value1_6) ? false : RecoveredType17.CHECKER.test(itemStack0_5, value1_6);
            }
        }).findFirst().orElse(null);
    }

    public static RecoveredType17 operation4615(String text0_7) {
        return field15515.stream().filter(value1_7 -> value1_7.name().equals(text0_7)).findFirst().orElse(null);
    }

    private static RecoveredType17.NestedType453 operation4616(String text0_8, RecoveredType18... value1_8) {
        return new RecoveredType17.NestedType453().withField722(field15779).withField721(text0_8).withField724(Items.SPLASH_POTION).withField723(operation4607(value1_8)).operation709(value1_8);
    }

    public record NestedType579(String title, ArrayList<RecoveredType17> items) {
    }
}
