package client.utils;

import client.modules.misc.AutoCollector;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class RecoveredType219 {

    static final String field5310 = "assets/deluxe/textures/gui/presets/row_edit.png";

    static final String field5311 = "assets/deluxe/textures/gui/presets/row_play.png";

    static final String field5312 = "assets/deluxe/textures/gui/presets/row_toggle.png";

    static final String field5313 = "assets/deluxe/textures/gui/presets/input_save.png";

    private static RecoveredType219 field5314;

    private RecoveredType220 field5315;

    private boolean field5316;

    private String field5317;

    private float field5318;

    private float field5319;

    private RecoveredType220 field5320;

    private int field5321;

    private static final ItemStack[] field5322 = new ItemStack[] { new ItemStack(Items.NETHERITE_BOOTS), new ItemStack(Items.NETHERITE_LEGGINGS), new ItemStack(Items.NETHERITE_CHESTPLATE), new ItemStack(Items.NETHERITE_HELMET), new ItemStack(Items.SHIELD) };

    private RecoveredType220 field5323;

    private int field5324;

    private float field5325;

    private float field5326;

    private float field5327;

    private RecoveredType220 field5328;

    private int field5329;

    private float field5330;

    private float field5331;

    private static final long field5332 = 300L;

    private static final long field5333 = 220L;

    private static final long field5334 = 260L;

    private static final long field5335 = 220L;

    private static final float field5336 = 14.0F;

    private static final float field5337 = 14.0F;

    private static final float field5338 = 100.0F;

    private static final float field5339 = 46.0F;

    private static final float field5340 = 27.07F;

    private static final float field5341 = 11.73F;

    private static final float field5342 = 14.0F;

    private static final float field5343 = 10.67F;

    private static final float field5344 = 10.67F;

    private static final float field5345 = 10.67F;

    private static final float field5346 = 10.67F;

    private static final float field5347 = 109.0F;

    private static final float field5348 = 14.0F;

    private static final float field5349 = 11.73F;

    private static final float field5350 = 38.2F;

    private static final float field5351 = 11.73F;

    private static final float field5352 = 11.73F;

    private static final float field5353 = 0.005F;

    private static final float field5354 = 0.6F;

    private static final float field5355 = 0.6F;

    private static final float field5356 = 12.0F;

    private static final float field5357 = 2.8F;

    private static final float field5358 = 2.8F;

    private static final float field5359 = 5.67F;

    private static final float field5360 = 263.0F;

    private static final float field5361 = 133.33F;

    private static final double field5362 = 0.004;

    private static final float field5363 = 6.0F;

    private static final double field5364 = 0.996;

    private static final float field5365 = 166.0F;

    private static final float field5366 = 133.33F;

    private static final float field5367 = 5.7F;

    private static final float field5368 = 172.0F;

    private static final float field5369 = 91.0F;

    private static final float field5370 = 133.33F;

    private static final float field5371 = 5.7F;

    private static final float field5372 = 166.0F;

    private static final float field5373 = 133.33F;

    private static final float field5374 = 172.0F;

    private static final float field5375 = 91.0F;

    private static final float field5376 = 133.33F;

    private static final float field5377 = 166.0F;

    private static final String field5378 = "Создание пресета";

    private static final String TEXT_AUTO_COLLECTOR = "Auto Collector";

    private static final String field5379 = "Автоматически собирает вам инвентарь покупая необходимые предметы на аукционе";

    private static final float field5380 = 136.0F;

    private static final float field5381 = 151.33F;

    private static final float field5382 = 172.0F;

    private static final float field5383 = 91.0F;

    private static final String field5384 = "Настройки пресетов";

    private static final String field5385 = "Ваши пресеты";

    private static final String field5386 = "Созданные вами ранее пресеты системы Auto Collector";

    private static final float field5387 = 80.0F;

    private static final float field5388 = 75.0F;

    private static final float field5389 = 6.67F;

    private static final float field5390 = 11.73F;

    private static final float field5391 = 46.67F;

    private static final float field5392 = 11.73F;

    private static final float field5393 = 10.67F;

    private static final float field5394 = 10.67F;

    private static final float field5395 = 10.67F;

    private static final float field5396 = 10.67F;

    private static final float field5397 = 2.33F;

    private static final float field5398 = 0.05F;

    private static final float field5399 = 0.06F;

    private static final float field5400 = 0.05F;

    private static final float field5401 = 10.67F;

    private static final float field5402 = 10.67F;

    private static final float field5403 = 2.33F;

    private static final float field5404 = 0.35F;

    private static final float field5405 = 0.3F;

    private static final float field5406 = 0.06F;

    private static final float field5407 = 0.1F;

    private static final float field5408 = 2.5F;

    private static final float field5409 = 2.33F;

    private static final float field5410 = 5.67F;

    private static final float field5411 = 0.35F;

    private static final float field5412 = 10.67F;

    private static final float field5413 = 3.33F;

    private static final float field5414 = 10.67F;

    private static final float field5415 = 4.33F;

    private static final float field5416 = 3.33F;

    private static final float field5417 = 0.4F;

    private static final float field5418 = 10.67F;

    private static final float field5419 = 10.67F;

    private static final float field5420 = 5.33F;

    private static final float field5421 = 10.67F;

    private static final float field5422 = 10.67F;

    private static final String field5423 = "cl:tip";

    private static final float field5424 = 0.004F;

    private static final float field5425 = 3.8F;

    private static final float field5426 = 6.0F;

    private static final float field5427 = 4.0F;

    private static final float field5428 = 162.0F;

    private static final float field5429 = 9.0F;

    private static final float field5430 = 45.0F;

    private static final float field5431 = 12.0F;

    private static final float field5432 = 9.0F;

    private static final float field5433 = 2.5F;

    private static final float field5434 = 7.5F;

    private static final float field5435 = 7.5F;

    private static final float field5436 = 0.05F;

    private static final float field5437 = 7.5F;

    private static final float field5438 = 0.35F;

    private static final float field5439 = 3.0F;

    private static final float field5440 = 1.8F;

    private static final float field5441 = 3.8F;

    private static final String field5442 = "cl:save";

    private static final float field5443 = 6.67F;

    private static final float field5444 = 116.33F;

    private static final float field5445 = 100.0F;

    private static final float field5446 = 11.0F;

    private static final float field5447 = 6.67F;

    private static final float field5448 = 116.33F;

    private static final float field5449 = 100.0F;

    private static final float field5450 = 11.0F;

    private static final float field5451 = 0.02F;

    private static final float field5452 = 0.03F;

    private static final float field5453 = 6.67F;

    private static final float field5454 = 116.33F;

    private static final float field5455 = 100.0F;

    private static final float field5456 = 11.0F;

    private static final float field5457 = 0.35F;

    private static final float field5458 = 0.06F;

    private static final float field5459 = 0.14F;

    private static final String field5460 = "Сохранить пресет";

    private static final float field5461 = 6.67F;

    private static final float field5462 = 100.0F;

    private static final String field5463 = "Сохранить пресет";

    private static final float field5464 = 4.2F;

    private static final float field5465 = 119.33F;

    private static final float field5466 = 4.2F;

    private static final float field5467 = 0.45F;

    private static final float field5468 = 6.67F;

    private static final float field5469 = 116.33F;

    private static final float field5470 = 100.0F;

    private static final float field5471 = 11.0F;

    private static final String field5472 = "cl:layout";

    private static final float field5473 = 111.0F;

    private static final float field5474 = 116.33F;

    private static final float field5475 = 47.0F;

    private static final float field5476 = 11.0F;

    private static final float field5477 = 111.0F;

    private static final float field5478 = 116.33F;

    private static final float field5479 = 47.0F;

    private static final float field5480 = 11.0F;

    private static final float field5481 = 0.05F;

    private static final float field5482 = 0.06F;

    private static final float field5483 = 111.0F;

    private static final float field5484 = 116.33F;

    private static final float field5485 = 47.0F;

    private static final float field5486 = 11.0F;

    private static final float field5487 = 0.35F;

    private static final float field5488 = 0.06F;

    private static final float field5489 = 0.14F;

    private static final String field5490 = "Раскладка";

    private static final float field5491 = 111.0F;

    private static final float field5492 = 47.0F;

    private static final String field5493 = "Раскладка";

    private static final float field5494 = 4.2F;

    private static final float field5495 = 119.33F;

    private static final float field5496 = 4.2F;

    private static final float field5497 = 0.45F;

    private static final float field5498 = 111.0F;

    private static final float field5499 = 116.33F;

    private static final float field5500 = 47.0F;

    private static final float field5501 = 11.0F;

    private static final float field5502 = 172.0F;

    private static final String field5503 = "Имя пресета";

    private static final float field5504 = 8.0F;

    private static final float field5505 = 46.67F;

    private static final float field5506 = 4.2F;

    private static final String field5507 = "Уникальное имя данного пресета";

    private static final float field5508 = 8.0F;

    private static final float field5509 = 52.33F;

    private static final float field5510 = 4.2F;

    private static final float field5511 = 0.35F;

    private static final float field5512 = 8.0F;

    private static final float field5513 = 60.0F;

    private static final float field5514 = 65.0F;

    private static final float field5515 = 9.0F;

    private static final String field5516 = "cl:name";

    private static final String field5517 = "cl:add";

    private static final float field5518 = 74.0F;

    private static final float field5519 = 60.0F;

    private static final float field5520 = 9.0F;

    private static final float field5521 = 9.0F;

    private static final float field5522 = 74.0F;

    private static final float field5523 = 60.0F;

    private static final float field5524 = 9.0F;

    private static final float field5525 = 9.0F;

    private static final float field5526 = 0.05F;

    private static final float field5527 = 0.06F;

    private static final float field5528 = 74.0F;

    private static final float field5529 = 60.0F;

    private static final float field5530 = 9.0F;

    private static final float field5531 = 9.0F;

    private static final float field5532 = 0.35F;

    private static final float field5533 = 0.06F;

    private static final float field5534 = 0.14F;

    private static final String field5535 = "e";

    private static final float field5536 = 78.5F;

    private static final float field5537 = 64.5F;

    private static final float field5538 = 4.5F;

    private static final float field5539 = 74.0F;

    private static final float field5540 = 60.0F;

    private static final float field5541 = 9.0F;

    private static final float field5542 = 9.0F;

    private static final float field5543 = 75.67F;

    private static final float field5544 = 133.33F;

    private static final float field5545 = 77.67F;

    private static final float field5546 = 91.0F;

    private static final float field5547 = 10.5F;

    private static final String field5548 = "Пресетов пока нет";

    private static final float field5549 = 91.0F;

    private static final String field5550 = "Пресетов пока нет";

    private static final float field5551 = 4.0F;

    private static final float field5552 = 8.0F;

    private static final float field5553 = 4.0F;

    private static final float field5554 = 0.2F;

    private static final float field5555 = 87.0F;

    private static final float field5556 = 87.0F;

    private static final float field5557 = 87.0F;

    private static final float field5558 = 10.5F;

    private static final float field5559 = 10.0F;

    private static final float field5560 = 6.0F;

    private static final float field5561 = 56.0F;

    private static final float field5562 = 9.0F;

    private static final float field5563 = 8.0F;

    private static final float field5564 = 48.0F;

    private static final float field5565 = 9.0F;

    private static final float field5566 = 8.0F;

    private static final float field5567 = 4.0F;

    private static final float field5568 = 0.2F;

    private static final float field5569 = 0.6F;

    private static final float field5570 = 64.67F;

    private static final float field5571 = 74.67F;

    private static final float field5572 = 8.67F;

    private static final float field5573 = 8.67F;

    private static final float field5574 = 0.05F;

    private static final float field5575 = 8.67F;

    private static final float field5576 = 8.67F;

    private static final float field5577 = 0.35F;

    private static final float field5578 = 0.06F;

    private static final float field5579 = 0.13F;

    private static final float field5580 = 8.67F;

    private static final float field5581 = 8.67F;

    private static final String field5582 = "P";

    private static final float field5583 = 4.33F;

    private static final float field5584 = 4.33F;

    private static final float field5585 = 4.5F;

    private static final float field5586 = 8.67F;

    private static final float field5587 = 8.67F;

    private static final float field5588 = 6.0F;

    private static final float field5589 = 56.0F;

    private static final float field5590 = 9.0F;

    private static final float field5591 = 8.67F;

    private static final float field5592 = 8.67F;

    private static final float field5593 = 87.0F;

    private static final float field5594 = 17.0F;

    private static final float field5595 = 0.67F;

    private static final float field5596 = 17.0F;

    private static final float field5597 = 3.0F;

    private static final float field5598 = 0.35F;

    private static final double field5599 = 0.004;

    private static final float field5600 = 91.0F;

    private static final float field5601 = 133.33F;

    private static final float field5602 = 5.7F;

    private static final float field5603 = 97.0F;

    private static final float field5604 = 166.0F;

    private static final float field5605 = 133.33F;

    private static final float field5606 = 5.7F;

    private static final float field5607 = 91.0F;

    private static final float field5608 = 133.33F;

    private static final float field5609 = 97.0F;

    private static final float field5610 = 166.0F;

    private static final float field5611 = 133.33F;

    private static final float field5612 = 91.0F;

    private static final String field5613 = "Предметы пресета";

    private static final String field5614 = "Что раскладываем";

    private static final String field5615 = "Перетащите предмет в слот справа, ПКМ по слоту убирает его";

    private static final float field5616 = 80.0F;

    private static final float field5617 = 75.0F;

    private static final float field5618 = 97.0F;

    private static final float field5619 = 166.0F;

    private static final String field5620 = "Раскладка инвентаря";

    private static final String field5621 = "Инвентарь";

    private static final String field5622 = "После закупки предметы лягут в эти слоты: хотбар, инвентарь, броня и вторая рука";

    private static final float field5623 = 136.0F;

    private static final float field5624 = 151.33F;

    private static final float field5625 = 46.67F;

    private static final float field5626 = 91.0F;

    private static final float field5627 = 80.66F;

    private static final float field5628 = 10.5F;

    private static final float field5629 = 80.66F;

    private static final String field5630 = "Нет активных предметов";

    private static final float field5631 = 91.0F;

    private static final String field5632 = "Нет активных предметов";

    private static final float field5633 = 4.0F;

    private static final float field5634 = 54.67F;

    private static final float field5635 = 4.0F;

    private static final float field5636 = 0.2F;

    private static final float field5637 = 46.67F;

    private static final float field5638 = 87.0F;

    private static final float field5639 = 80.66F;

    private static final float field5640 = 46.67F;

    private static final float field5641 = 87.0F;

    private static final float field5642 = 80.66F;

    private static final float field5643 = 46.67F;

    private static final float field5644 = 87.0F;

    private static final float field5645 = 80.66F;

    private static final float field5646 = 46.67F;

    private static final float field5647 = 10.5F;

    private static final float field5648 = 10.0F;

    private static final float field5649 = 44.0F;

    private static final float field5650 = 129.0F;

    private static final float field5651 = 6.0F;

    private static final float field5652 = 79.0F;

    private static final float field5653 = 9.5F;

    private static final float field5654 = 6.0F;

    private static final float field5655 = 79.0F;

    private static final float field5656 = 9.5F;

    private static final float field5657 = 0.03F;

    private static final float field5658 = 0.05F;

    private static final float field5659 = 0.04F;

    private static final float field5660 = 6.0F;

    private static final float field5661 = 79.0F;

    private static final float field5662 = 9.5F;

    private static final float field5663 = 0.35F;

    private static final float field5664 = 0.25F;

    private static final float field5665 = 0.06F;

    private static final float field5666 = 0.12F;

    private static final float field5667 = 8.0F;

    private static final float field5668 = 1.9F;

    private static final float field5669 = 5.67F;

    private static final float field5670 = 0.4F;

    private static final float field5671 = 15.5F;

    private static final float field5672 = 56.0F;

    private static final float field5673 = 9.5F;

    private static final float field5674 = 15.5F;

    private static final float field5675 = 2.8F;

    private static final float field5676 = 3.8F;

    private static final float field5677 = 0.35F;

    private static final float field5678 = 0.55F;

    private static final float field5679 = 0.45F;

    private static final float field5680 = 84.0F;

    private static final float field5681 = 3.5F;

    private static final float field5682 = 3.0F;

    private static final float field5683 = 3.5F;

    private static final float field5684 = 0.3F;

    private static final float field5685 = 0.8F;

    private static final float field5686 = 84.0F;

    private static final float field5687 = 3.5F;

    private static final float field5688 = 3.0F;

    private static final float field5689 = 3.5F;

    private static final float field5690 = 0.3F;

    private static final float field5691 = 0.8F;

    private static final float field5692 = 6.0F;

    private static final float field5693 = 79.0F;

    private static final float field5694 = 9.5F;

    private static final float field5695 = 87.0F;

    private static final float field5696 = 46.67F;

    private static final float field5697 = 80.66F;

    private static final float field5698 = 17.0F;

    private static final float field5699 = 0.67F;

    private static final float field5700 = 17.0F;

    private static final float field5701 = 3.0F;

    private static final float field5702 = 0.35F;

    private static final float field5703 = 117.67F;

    private static final float field5704 = 46.67F;

    private static final float field5705 = 10.67F;

    private static final float field5706 = 10.67F;

    private static final float field5707 = 10.67F;

    private static final float field5708 = 10.67F;

    private static final float field5709 = 2.33F;

    private static final float field5710 = 0.05F;

    private static final float field5711 = 0.06F;

    private static final float field5712 = 0.1F;

    private static final float field5713 = 0.05F;

    private static final float field5714 = 10.67F;

    private static final float field5715 = 10.67F;

    private static final float field5716 = 2.33F;

    private static final float field5717 = 0.35F;

    private static final float field5718 = 0.3F;

    private static final float field5719 = 0.06F;

    private static final float field5720 = 0.45F;

    private static final float field5721 = 0.1F;

    private static final float field5722 = 2.5F;

    private static final float field5723 = 2.33F;

    private static final float field5724 = 5.67F;

    private static final float field5725 = 0.12F;

    private static final float field5726 = 2.5F;

    private static final float field5727 = 2.33F;

    private static final float field5728 = 5.67F;

    private static final float field5729 = 9.67F;

    private static final float field5730 = 3.33F;

    private static final float field5731 = 6.34F;

    private static final float field5732 = 3.33F;

    private static final float field5733 = 1.6F;

    private static final float field5734 = 1.6F;

    private static final float field5735 = 2.2F;

    private static final float field5736 = 2.2F;

    private static final float field5737 = 1.1F;

    private static final float field5738 = 10.67F;

    private static final float field5739 = 10.67F;

    private static final String field5740 = "ЛКМ тянет предмет в слот, ПКМ по слоту убирает его";

    private static final float field5741 = 103.67F;

    private static final float field5742 = 101.0F;

    private static final float field5743 = 3.8F;

    private static final float field5744 = 0.3F;

    private static final String field5745 = "ЛКМ по мешку в слоте открывает его ячейки";

    private static final float field5746 = 103.67F;

    private static final float field5747 = 106.5F;

    private static final float field5748 = 3.8F;

    private static final float field5749 = 0.3F;

    private static final String field5750 = "cl:back";

    private static final float field5751 = 103.67F;

    private static final float field5752 = 116.33F;

    private static final float field5753 = 47.0F;

    private static final float field5754 = 11.0F;

    private static final float field5755 = 103.67F;

    private static final float field5756 = 116.33F;

    private static final float field5757 = 47.0F;

    private static final float field5758 = 11.0F;

    private static final float field5759 = 0.02F;

    private static final float field5760 = 0.03F;

    private static final float field5761 = 103.67F;

    private static final float field5762 = 116.33F;

    private static final float field5763 = 47.0F;

    private static final float field5764 = 11.0F;

    private static final float field5765 = 0.35F;

    private static final float field5766 = 0.06F;

    private static final float field5767 = 0.14F;

    private static final String field5768 = "Назад";

    private static final float field5769 = 103.67F;

    private static final float field5770 = 47.0F;

    private static final String field5771 = "Назад";

    private static final float field5772 = 4.2F;

    private static final float field5773 = 119.33F;

    private static final float field5774 = 4.2F;

    private static final float field5775 = 0.45F;

    private static final float field5776 = 103.67F;

    private static final float field5777 = 116.33F;

    private static final float field5778 = 47.0F;

    private static final float field5779 = 11.0F;

    private static final String field5780 = "cl:arrange";

    private static final float field5781 = 155.0F;

    private static final float field5782 = 116.33F;

    private static final float field5783 = 100.0F;

    private static final float field5784 = 11.0F;

    private static final float field5785 = 155.0F;

    private static final float field5786 = 116.33F;

    private static final float field5787 = 100.0F;

    private static final float field5788 = 11.0F;

    private static final float field5789 = 0.05F;

    private static final float field5790 = 0.06F;

    private static final float field5791 = 155.0F;

    private static final float field5792 = 116.33F;

    private static final float field5793 = 100.0F;

    private static final float field5794 = 11.0F;

    private static final float field5795 = 0.35F;

    private static final float field5796 = 0.06F;

    private static final float field5797 = 0.14F;

    private static final String field5798 = "Разложить сейчас";

    private static final float field5799 = 155.0F;

    private static final float field5800 = 100.0F;

    private static final String field5801 = "Разложить сейчас";

    private static final float field5802 = 4.2F;

    private static final float field5803 = 119.33F;

    private static final float field5804 = 4.2F;

    private static final float field5805 = 0.45F;

    private static final float field5806 = 155.0F;

    private static final float field5807 = 116.33F;

    private static final float field5808 = 100.0F;

    private static final float field5809 = 11.0F;

    private static final double field5810 = 0.004;

    private static final float field5811 = 97.0F;

    private static final float field5812 = 166.0F;

    private static final float field5813 = 100.0F;

    private static final float field5814 = 133.33F;

    private static final float field5815 = 46.0F;

    private static final float field5816 = 5.0F;

    private static final float field5817 = 97.0F;

    private static final float field5818 = 166.0F;

    private static final float field5819 = 133.33F;

    private static final float field5820 = 100.0F;

    private static final float field5821 = 46.0F;

    private static final float field5822 = 3.0F;

    private static final float field5823 = 100.0F;

    private static final float field5824 = 46.0F;

    private static final float field5825 = 3.0F;

    private static final float field5826 = 0.05F;

    private static final float field5827 = 100.0F;

    private static final float field5828 = 46.0F;

    private static final float field5829 = 5.0F;

    private static final float field5830 = 4.6F;

    private static final float field5831 = 5.67F;

    private static final String field5832 = "Содержимое мешка";

    private static final float field5833 = 12.0F;

    private static final float field5834 = 4.5F;

    private static final float field5835 = 4.2F;

    private static final float field5836 = 27.07F;

    private static final float field5837 = 11.73F;

    private static final float field5838 = 14.0F;

    private static final float field5839 = 10.67F;

    private static final float field5840 = 10.67F;

    private static final float field5841 = 10.67F;

    private static final float field5842 = 10.67F;

    private static final float field5843 = 2.33F;

    private static final float field5844 = 0.05F;

    private static final float field5845 = 0.06F;

    private static final float field5846 = 0.1F;

    private static final float field5847 = 0.05F;

    private static final float field5848 = 10.67F;

    private static final float field5849 = 10.67F;

    private static final float field5850 = 2.33F;

    private static final float field5851 = 0.35F;

    private static final float field5852 = 0.3F;

    private static final float field5853 = 0.06F;

    private static final float field5854 = 0.45F;

    private static final float field5855 = 0.1F;

    private static final float field5856 = 2.5F;

    private static final float field5857 = 2.33F;

    private static final float field5858 = 5.67F;

    private static final float field5859 = 9.67F;

    private static final float field5860 = 3.33F;

    private static final float field5861 = 6.34F;

    private static final float field5862 = 3.33F;

    private static final float field5863 = 10.67F;

    private static final float field5864 = 10.67F;

    private static final String field5865 = "Тяните предметы в ячейки, ПКМ убирает";

    private static final float field5866 = 100.0F;

    private static final String field5867 = "Тяните предметы в ячейки, ПКМ убирает";

    private static final float field5868 = 3.4F;

    private static final float field5869 = 27.0F;

    private static final float field5870 = 3.4F;

    private static final float field5871 = 0.3F;

    private static final String field5872 = "cl:bdone";

    private static final float field5873 = 5.0F;

    private static final float field5874 = 34.0F;

    private static final float field5875 = 90.0F;

    private static final float field5876 = 8.5F;

    private static final float field5877 = 5.0F;

    private static final float field5878 = 34.0F;

    private static final float field5879 = 90.0F;

    private static final float field5880 = 8.5F;

    private static final float field5881 = 0.02F;

    private static final float field5882 = 0.03F;

    private static final float field5883 = 5.0F;

    private static final float field5884 = 34.0F;

    private static final float field5885 = 90.0F;

    private static final float field5886 = 8.5F;

    private static final float field5887 = 0.35F;

    private static final float field5888 = 0.06F;

    private static final float field5889 = 0.14F;

    private static final String field5890 = "Готово";

    private static final float field5891 = 50.5F;

    private static final float field5892 = 36.2F;

    private static final float field5893 = 4.0F;

    private static final float field5894 = 0.45F;

    private static final float field5895 = 5.0F;

    private static final float field5896 = 34.0F;

    private static final float field5897 = 90.0F;

    private static final float field5898 = 8.5F;

    private static final String field5899 = "Крушител";

    private static final float field5900 = 86.0F;

    private static final float field5901 = 27.0F;

    private static final float field5902 = 36.0F;

    private static final float field5903 = 18.0F;

    private static final float field5904 = 9.0F;

    private static final float field5905 = 9.0F;

    private static final float field5906 = 9.0F;

    private static final float field5907 = 166.0F;

    private static final float field5908 = 133.33F;

    private static final float field5909 = 5.0F;

    private static final float field5910 = 99999.0F;

    private static final float field5911 = 99999.0F;

    private static final float field5912 = 3.0F;

    private static final float field5913 = 3.0F;

    private static final float field5914 = 0.05F;

    private static final float field5915 = 5.0F;

    private static final float field5916 = 4.6F;

    private static final float field5917 = 5.67F;

    private static final float field5918 = 12.0F;

    private static final float field5919 = 3.5F;

    private static final float field5920 = 17.0F;

    private static final float field5921 = 6.0F;

    private static final float field5922 = 12.0F;

    private static final float field5923 = 4.5F;

    private static final float field5924 = 4.2F;

    private static final String field5925 = "Кол-во";

    private static final float field5926 = 5.0F;

    private static final float field5927 = 14.5F;

    private static final float field5928 = 3.8F;

    private static final float field5929 = 0.6F;

    private static final float field5930 = 5.0F;

    private static final float field5931 = 34.0F;

    private static final float field5932 = 12.5F;

    private static final float field5933 = 34.0F;

    private static final float field5934 = 8.0F;

    private static final String field5935 = "cl:popcnt";

    private static final float field5936 = 13.0F;

    private static final float field5937 = 24.0F;

    private static final String field5938 = "Защита 5";

    private static final String field5939 = "Починка";

    private static final String field5940 = "Починка 2";

    private static final String field5941 = ": Любая";

    private static final String field5942 = "cl:popdone";

    private static final float field5943 = 5.0F;

    private static final float field5944 = 12.0F;

    private static final float field5945 = 10.0F;

    private static final float field5946 = 8.5F;

    private static final float field5947 = 5.0F;

    private static final float field5948 = 12.0F;

    private static final float field5949 = 10.0F;

    private static final float field5950 = 8.5F;

    private static final float field5951 = 0.02F;

    private static final float field5952 = 0.03F;

    private static final float field5953 = 5.0F;

    private static final float field5954 = 12.0F;

    private static final float field5955 = 10.0F;

    private static final float field5956 = 8.5F;

    private static final float field5957 = 0.35F;

    private static final float field5958 = 0.06F;

    private static final float field5959 = 0.14F;

    private static final String field5960 = "Готово";

    private static final String field5961 = "Готово";

    private static final float field5962 = 4.0F;

    private static final float field5963 = 9.7F;

    private static final float field5964 = 4.0F;

    private static final float field5965 = 0.45F;

    private static final float field5966 = 5.0F;

    private static final float field5967 = 12.0F;

    private static final float field5968 = 10.0F;

    private static final float field5969 = 8.5F;

    private static final float field5970 = 5.0F;

    private static final float field5971 = 6.0F;

    private static final float field5972 = 6.0F;

    private static final float field5973 = 1.5F;

    private static final float field5974 = 0.55F;

    private static final float field5975 = 0.07F;

    private static final float field5976 = 5.0F;

    private static final float field5977 = 6.0F;

    private static final float field5978 = 6.0F;

    private static final float field5979 = 1.5F;

    private static final float field5980 = 0.35F;

    private static final float field5981 = 0.6F;

    private static final float field5982 = 0.15F;

    private static final float field5983 = 14.0F;

    private static final float field5984 = 1.2F;

    private static final float field5985 = 3.8F;

    private static final float field5986 = 0.45F;

    private static final float field5987 = 5.0F;

    private static final float field5988 = 10.0F;

    private static final float field5989 = 7.0F;

    private static final float field5990 = 9.0F;

    private void operation2137(RecoveredType22 value1, RecoveredType280 value2, float floatValue3, float floatValue4, boolean flag5) {
        RecoveredType280.NestedType599 value6 = value2.field7479.get(this.field5321);
        boolean flag7_2 = value6.field7568 == Items.NETHERITE_HELMET || value6.field7568 == Items.NETHERITE_CHESTPLATE || value6.field7568 == Items.NETHERITE_LEGGINGS || value6.field7568 == Items.NETHERITE_BOOTS;
        boolean flag8 = flag7_2 || value6.field7568 == Items.NETHERITE_SWORD || value6.field7568 == Items.MACE || value6.field7568 == Items.CROSSBOW || value6.field7568 == Items.NETHERITE_PICKAXE;
        boolean flag9 = flag7_2 && !value6.field7569.contains(field5899);
        float floatValue10 = field5900 * value1.field1149;
        float floatValue11 = ((flag8 ? field5901 : field5902) + (flag7_2 ? field5903 : 0.0F) + (flag9 ? field5904 : 0.0F) + (value6.field7568 == Items.NETHERITE_BOOTS ? field5905 : 0.0F) + (value6.field7568 == Items.NETHERITE_SWORD ? field5906 : 0.0F)) * value1.field1149;
        float floatValue12 = floatValue3 + (field5907 * value1.field1149 - floatValue10) / 2.0F;
        float floatValue13 = floatValue4 + (field5908 * value1.field1149 - floatValue11) / 2.0F + (1.0F - (float) this.field5320.operation4387()) * field5909 * value1.field1149;
        RecoveredType94.operation3339((float) this.field5320.operation4387());
        if (flag5) {
            value1.operation838(0.0F, 0.0F, field5910, field5911, null, () -> this.operation2138(value1, value2, value6));
        }
        RecoveredType214.operation4415(floatValue12, floatValue13, floatValue10, floatValue11, field5912 * value1.field1149, value1.field1149);
        RecoveredType94.operation3371(floatValue12, floatValue13, floatValue10, floatValue11, field5913 * value1.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5914));
        if (flag5) {
            value1.operation838(floatValue12, floatValue13, floatValue10, floatValue11, null, () -> {
            });
        }
        RecoveredType86.operation1554(value6.field7573, floatValue12 + field5915 * value1.field1149, floatValue13 + field5916 * value1.field1149, field5917 * value1.field1149, RecoveredType63.noDecorations(RecoveredType214.operation4416()));
        RecoveredType94.operation3414(value1.field1148, floatValue12 + field5918 * value1.field1149, floatValue13 + field5919 * value1.field1149, floatValue10 - field5920 * value1.field1149, field5921 * value1.field1149);
        RecoveredType267.operation4839(RecoveredType95.SEMI, value6.field7569, floatValue12 + field5922 * value1.field1149, floatValue13 + field5923 * value1.field1149, field5924 * value1.field1149, RecoveredType293.field16518);
        RecoveredType94.operation3311(value1.field1148);
        if (!flag8) {
            RecoveredType267.operation4839(RecoveredType95.SEMI, value6.field7582 > 1 ? "Стаков по " + value6.field7582 : field5925, floatValue12 + field5926 * value1.field1149, floatValue13 + field5927 * value1.field1149, field5928 * value1.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field5929));
            RecoveredType214.operation4427(value1, value2.field7485, floatValue12 + floatValue10 - field5930 * value1.field1149 - field5931 * value1.field1149, floatValue13 + field5932 * value1.field1149, field5933 * value1.field1149, field5934 * value1.field1149, flag5, field5935);
        }
        float floatValue14 = floatValue13 + (flag8 ? field5936 : field5937) * value1.field1149;
        if (flag7_2) {
            if (flag9) {
                floatValue14 = this.operation2162(value1, field5938, value6.field7574, floatValue12, floatValue14, floatValue10, flag5, () -> value6.field7574 = !value6.field7574);
            }
            floatValue14 = this.operation2162(value1, field5939, value6.field7575, floatValue12, floatValue14, floatValue10, flag5, () -> value6.field7575 = !value6.field7575);
            floatValue14 = this.operation2162(value1, field5940, value6.field7576, floatValue12, floatValue14, floatValue10, flag5, () -> value6.field7576 = !value6.field7576);
            if (value6.field7568 == Items.NETHERITE_BOOTS) {
                floatValue14 = this.operation2162(value1, "Подводная ходьба" + (value6.field7577 > 0 ? " " + value6.field7577 : ""), value6.field7577 > 0, floatValue12, floatValue14, floatValue10, flag5, () -> value6.field7577 = (value6.field7577 + 1) % 3);
            }
        }
        if (value6.field7568 == Items.NETHERITE_SWORD) {
            floatValue14 = this.operation2162(value1, "Отдача" + (value6.field7578 == -1 ? field5941 : (value6.field7578 > 0 ? " " + value6.field7578 : "")), value6.field7578 != 0, floatValue12, floatValue14, floatValue10, flag5, () -> value6.field7578 = value6.field7578 == 0 ? -1 : (value6.field7578 == -1 ? 1 : (value6.field7578 == 1 ? 2 : 0)));
        }
        float floatValue15 = value1.operation860(field5942, flag5 && RecoveredType293.operation4920(value1.field1150, value1.field1151, floatValue12 + field5943 * value1.field1149, floatValue13 + floatValue11 - field5944 * value1.field1149, floatValue10 - field5945 * value1.field1149, field5946 * value1.field1149));
        RecoveredType94.operation3371(floatValue12 + field5947 * value1.field1149, floatValue13 + floatValue11 - field5948 * value1.field1149, floatValue10 - field5949 * value1.field1149, field5950 * value1.field1149, 2.0F * value1.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field5951 + field5952 * floatValue15));
        RecoveredType94.operation3397(floatValue12 + field5953 * value1.field1149, floatValue13 + floatValue11 - field5954 * value1.field1149, floatValue10 - field5955 * value1.field1149, field5956 * value1.field1149, 2.0F * value1.field1149, field5957 * value1.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5958 + field5959 * floatValue15));
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, field5960, floatValue12 + (floatValue10 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field5961, field5962 * value1.field1149)) / 2.0F, floatValue13 + floatValue11 - field5963 * value1.field1149, field5964 * value1.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, 1.0F - field5965 * floatValue15));
        if (flag5) {
            value1.operation838(floatValue12 + field5966 * value1.field1149, floatValue13 + floatValue11 - field5967 * value1.field1149, floatValue10 - field5968 * value1.field1149, field5969 * value1.field1149, null, () -> this.operation2138(value1, value2, value6));
        }
        RecoveredType94.operation3415();
    }

    private void operation2138(RecoveredType22 value1_2, RecoveredType280 value2_2, RecoveredType280.NestedType599 value3) {
        if (value1_2.field1165 == value2_2.field7485) {
            value1_2.field1165 = null;
        }
        value3.field7570 = value3.field7568 != Items.NETHERITE_HELMET && value3.field7568 != Items.NETHERITE_CHESTPLATE && value3.field7568 != Items.NETHERITE_LEGGINGS && value3.field7568 != Items.NETHERITE_BOOTS && value3.field7568 != Items.NETHERITE_SWORD && value3.field7568 != Items.MACE && value3.field7568 != Items.CROSSBOW && value3.field7568 != Items.NETHERITE_PICKAXE ? Math.max(1, (int) RecoveredType351.operation3183(value2_2.field7485.getValueRestored5059())) : 1;
        while (!value3.field7581.isEmpty() && value2_2.operation2662(value3) > value2_2.operation2668(value3)) {
            value3.field7581.remove(value3.field7581.size() - 1);
        }
        value2_2.field7484 = -1;
        value2_2.operation2658();
    }

    public boolean operation2140(float floatValue1, float floatValue2, double doubleValue3, float floatValue5) {
        if (RecoveredType280.getInstance().field7488 && RecoveredType280.getInstance().field7487 != null && RecoveredType293.operation4920(floatValue1, floatValue2, RecoveredType280.getInstance().field7487[0], RecoveredType280.getInstance().field7487[1], RecoveredType280.getInstance().field7487[2], RecoveredType280.getInstance().field7487[3])) {
            float floatValue10002 = (float) doubleValue3 * field5336;
            RecoveredType280.getInstance().field7486.field709 = RecoveredType22.operation855(RecoveredType280.getInstance().field7486.field709 - floatValue10002 * floatValue5, 0.0F, RecoveredType280.getInstance().field7486.field711);
        }
        if (RecoveredType280.getInstance().field7483 != null && RecoveredType293.operation4920(floatValue1, floatValue2, RecoveredType280.getInstance().field7483[0], RecoveredType280.getInstance().field7483[1], RecoveredType280.getInstance().field7483[2], RecoveredType280.getInstance().field7483[3])) {
            float floatValue6_4 = (float) doubleValue3 * field5337;
            RecoveredType280.getInstance().field7482.field709 = RecoveredType22.operation855(RecoveredType280.getInstance().field7482.field709 - floatValue6_4 * floatValue5, 0.0F, RecoveredType280.getInstance().field7482.field711);
        }
        return true;
    }

    private int operation2142(float floatValue1_2, float floatValue2_2) {
        for (int index3 = 0; index3 < 4; index3++) {
            if (RecoveredType293.operation4920(floatValue1_2, floatValue2_2, this.field5330 + field5340 * this.field5327 + index3 * field5341 * this.field5327, this.field5331 + field5342 * this.field5327, field5343 * this.field5327, field5344 * this.field5327)) {
                return index3;
            }
        }
        return -1;
    }

    public float operation2143() {
        this.field5315.operation4384(this.field5316 ? 1.0 : 0.0);
        return (float) this.field5315.operation4387();
    }

    public static RecoveredType219 getInstance() {
        if (field5314 == null) {
            field5314 = new RecoveredType219();
        }
        return field5314;
    }

    private float operation2148(int intValue1) {
        return intValue1 == 40 ? this.field5325 + field5347 * this.field5327 : (intValue1 >= 36 ? this.field5325 - field5348 * this.field5327 : this.field5325 + (intValue1 < 9 ? intValue1 : (intValue1 - 9) % 9) * field5349 * this.field5327);
    }

    private void operation2150(RecoveredType22 value1_3, float floatValue2_3, float floatValue3_2, boolean flag4, float floatValue5_2, float floatValue6) {
        RecoveredType280 value7 = RecoveredType280.getInstance();
        float floatValue8 = (floatValue2_3 - field5360 * value1_3.field1149) / 2.0F;
        float floatValue9 = (floatValue3_2 - field5361 * value1_3.field1149) / 2.0F + floatValue6;
        this.field5323.operation4384(value7.field7488 ? 1.0 : 0.0);
        if (this.field5323.operation4387() > field5362) {
            RecoveredType94.operation3339((float) this.field5323.operation4387());
            this.operation2156(value1_3, value7, floatValue8, floatValue9 + (1.0F - (float) this.field5323.operation4387()) * field5363 * value1_3.field1149, flag4 && value7.field7488, floatValue5_2);
            RecoveredType94.operation3415();
        }
        if (!(this.field5323.operation4387() > field5364)) {
            RecoveredType94.operation3339(1.0F - (float) this.field5323.operation4387());
            flag4 = flag4 && !value7.field7488;
            RecoveredType214.operation4415(floatValue8, floatValue9, field5365 * value1_3.field1149, field5366 * value1_3.field1149, field5367 * value1_3.field1149, value1_3.field1149);
            RecoveredType214.operation4415(floatValue8 + field5368 * value1_3.field1149, floatValue9, field5369 * value1_3.field1149, field5370 * value1_3.field1149, field5371 * value1_3.field1149, value1_3.field1149);
            if (flag4) {
                value1_3.operation838(floatValue8, floatValue9, field5372 * value1_3.field1149, field5373 * value1_3.field1149, null, () -> {
                });
            }
            if (flag4) {
                value1_3.operation838(floatValue8 + field5374 * value1_3.field1149, floatValue9, field5375 * value1_3.field1149, field5376 * value1_3.field1149, null, () -> {
                });
            }
            RecoveredType214.operation4421(value1_3, floatValue8, floatValue9, field5377 * value1_3.field1149, field5378, false, TEXT_AUTO_COLLECTOR, field5379, field5380, field5381);
            RecoveredType214.operation4421(value1_3, floatValue8 + field5382 * value1_3.field1149, floatValue9, field5383 * value1_3.field1149, field5384, true, field5385, field5386, field5387, field5388);
            String text10 = "";
            float floatValue11_2 = 0.0F;
            float floatValue12_2 = 0.0F;
            for (int index13 = 0; index13 < value7.field7479.size(); index13++) {
                int index14 = index13 % 13;
                int index15 = index13 / 13;
                float floatValue16 = floatValue8 + field5389 * value1_3.field1149 + index14 * field5390 * value1_3.field1149;
                float floatValue17 = floatValue9 + field5391 * value1_3.field1149 + index15 * field5392 * value1_3.field1149;
                RecoveredType280.NestedType599 value18 = index13 < value7.field7479.size() ? value7.field7479.get(index13) : null;
                float floatValue19 = value1_3.operation860("cl:cell:" + index13, flag4 && value18 != null && RecoveredType293.operation4920(value1_3.field1150, value1_3.field1151, floatValue16, floatValue17, field5393 * value1_3.field1149, field5394 * value1_3.field1149));
                RecoveredType94.operation3371(floatValue16, floatValue17, field5395 * value1_3.field1149, field5396 * value1_3.field1149, field5397 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5398 + (value18 != null && value18.field7572 ? field5399 : 0.0F) + field5400 * floatValue19));
                RecoveredType94.operation3397(floatValue16, floatValue17, field5401 * value1_3.field1149, field5402 * value1_3.field1149, field5403 * value1_3.field1149, field5404 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, value18 != null && value18.field7572 ? field5405 : field5406 + field5407 * floatValue19));
                if (value18 != null) {
                    RecoveredType86.operation1554(value18.field7573, floatValue16 + field5408 * value1_3.field1149, floatValue17 + field5409 * value1_3.field1149, field5410 * value1_3.field1149, RecoveredType63.noDecorations(RecoveredType214.operation4416() * (value18.field7572 ? 1.0F : field5411)));
                    if (value18.field7570 > 1) {
                        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, String.valueOf(value18.field7570), floatValue16 + field5412 * value1_3.field1149 - 1.0F * value1_3.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, String.valueOf(value18.field7570), field5413 * value1_3.field1149), floatValue17 + field5414 * value1_3.field1149 - field5415 * value1_3.field1149, field5416 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, value18.field7572 ? 1.0F : field5417));
                    }
                    if (flag4 && value7.field7484 < 0 && RecoveredType293.operation4920(value1_3.field1150, value1_3.field1151, floatValue16, floatValue17, field5418 * value1_3.field1149, field5419 * value1_3.field1149)) {
                        text10 = value18.field7569;
                        floatValue11_2 = floatValue16 + field5420 * value1_3.field1149;
                        floatValue12_2 = floatValue17;
                    }
                    int index20 = index13;
                    if (flag4) {
                        value1_3.operation859(floatValue16, floatValue17, field5421 * value1_3.field1149, field5422 * value1_3.field1149, null, () -> {
                            value18.field7572 = !value18.field7572;
                            value7.operation2658();
                        }, () -> {
                            value7.field7484 = index20;
                            value7.field7485.operation5055(String.valueOf(value18.field7570));
                            this.field5320.operation4386(0.0);
                        });
                    }
                }
            }
            if (!text10.isEmpty()) {
                this.field5317 = text10;
                this.field5318 = floatValue11_2;
                this.field5319 = floatValue12_2;
            }
            float floatValue29 = value1_3.operation860(field5423, !text10.isEmpty());
            if (floatValue29 > field5424 && !this.field5317.isEmpty()) {
                float floatValue30 = RecoveredType267.operation4834(RecoveredType95.SEMI, this.field5317, field5425 * value1_3.field1149) + field5426 * value1_3.field1149;
                float floatValue32 = Math.max(floatValue8 + field5427 * value1_3.field1149, Math.min(floatValue8 + field5428 * value1_3.field1149 - floatValue30, this.field5318 - floatValue30 / 2.0F));
                float floatValue34 = (this.field5319 - field5429 * value1_3.field1149 < floatValue9 + field5430 * value1_3.field1149 ? this.field5319 + field5431 * value1_3.field1149 : this.field5319 - field5432 * value1_3.field1149) + (1.0F - floatValue29) * field5433 * value1_3.field1149;
                RecoveredType94.operation3339(floatValue29);
                RecoveredType214.operation4415(floatValue32, floatValue34, floatValue30, field5434 * value1_3.field1149, 2.0F * value1_3.field1149, value1_3.field1149);
                RecoveredType94.operation3371(floatValue32, floatValue34, floatValue30, field5435 * value1_3.field1149, 2.0F * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5436));
                RecoveredType94.operation3397(floatValue32, floatValue34, floatValue30, field5437 * value1_3.field1149, 2.0F * value1_3.field1149, field5438 * value1_3.field1149, RecoveredType293.field16534);
                RecoveredType267.operation4839(RecoveredType95.SEMI, this.field5317, floatValue32 + field5439 * value1_3.field1149, floatValue34 + field5440 * value1_3.field1149, field5441 * value1_3.field1149, RecoveredType293.field16518);
                RecoveredType94.operation3415();
            }
            float floatValue31 = value1_3.operation860(field5442, flag4 && RecoveredType293.operation4920(value1_3.field1150, value1_3.field1151, floatValue8 + field5443 * value1_3.field1149, floatValue9 + field5444 * value1_3.field1149, field5445 * value1_3.field1149, field5446 * value1_3.field1149));
            RecoveredType94.operation3371(floatValue8 + field5447 * value1_3.field1149, floatValue9 + field5448 * value1_3.field1149, field5449 * value1_3.field1149, field5450 * value1_3.field1149, 2.0F * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field5451 + field5452 * floatValue31));
            RecoveredType94.operation3397(floatValue8 + field5453 * value1_3.field1149, floatValue9 + field5454 * value1_3.field1149, field5455 * value1_3.field1149, field5456 * value1_3.field1149, 2.0F * value1_3.field1149, field5457 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5458 + field5459 * floatValue31));
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, field5460, floatValue8 + field5461 * value1_3.field1149 + (field5462 * value1_3.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field5463, field5464 * value1_3.field1149)) / 2.0F, floatValue9 + field5465 * value1_3.field1149, field5466 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, 1.0F - field5467 * floatValue31));
            if (flag4) {
                value1_3.operation838(floatValue8 + field5468 * value1_3.field1149, floatValue9 + field5469 * value1_3.field1149, field5470 * value1_3.field1149, field5471 * value1_3.field1149, null, () -> value7.operation2661());
            }
            float floatValue33 = value1_3.operation860(field5472, flag4 && RecoveredType293.operation4920(value1_3.field1150, value1_3.field1151, floatValue8 + field5473 * value1_3.field1149, floatValue9 + field5474 * value1_3.field1149, field5475 * value1_3.field1149, field5476 * value1_3.field1149));
            RecoveredType94.operation3371(floatValue8 + field5477 * value1_3.field1149, floatValue9 + field5478 * value1_3.field1149, field5479 * value1_3.field1149, field5480 * value1_3.field1149, 2.0F * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5481 + field5482 * floatValue33));
            RecoveredType94.operation3397(floatValue8 + field5483 * value1_3.field1149, floatValue9 + field5484 * value1_3.field1149, field5485 * value1_3.field1149, field5486 * value1_3.field1149, 2.0F * value1_3.field1149, field5487 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5488 + field5489 * floatValue33));
            RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, field5490, floatValue8 + field5491 * value1_3.field1149 + (field5492 * value1_3.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field5493, field5494 * value1_3.field1149)) / 2.0F, floatValue9 + field5495 * value1_3.field1149, field5496 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, 1.0F - field5497 * floatValue33));
            if (flag4) {
                value1_3.operation838(floatValue8 + field5498 * value1_3.field1149, floatValue9 + field5499 * value1_3.field1149, field5500 * value1_3.field1149, field5501 * value1_3.field1149, null, () -> {
                    value7.field7484 = -1;
                    value7.field7488 = true;
                });
            }
            float floatValue35 = floatValue8 + field5502 * value1_3.field1149;
            RecoveredType267.operation4839(RecoveredType95.SEMI, field5503, floatValue35 + field5504 * value1_3.field1149, floatValue9 + field5505 * value1_3.field1149, field5506 * value1_3.field1149, RecoveredType293.field16518);
            RecoveredType267.operation4839(RecoveredType95.SEMI, field5507, floatValue35 + field5508 * value1_3.field1149, floatValue9 + field5509 * value1_3.field1149, field5510 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field5511));
            RecoveredType214.operation4427(value1_3, value7.field7481, floatValue35 + field5512 * value1_3.field1149, floatValue9 + field5513 * value1_3.field1149, field5514 * value1_3.field1149, field5515 * value1_3.field1149, flag4, field5516);
            float floatValue36 = value1_3.operation860(field5517, flag4 && RecoveredType293.operation4920(value1_3.field1150, value1_3.field1151, floatValue35 + field5518 * value1_3.field1149, floatValue9 + field5519 * value1_3.field1149, field5520 * value1_3.field1149, field5521 * value1_3.field1149));
            RecoveredType94.operation3371(floatValue35 + field5522 * value1_3.field1149, floatValue9 + field5523 * value1_3.field1149, field5524 * value1_3.field1149, field5525 * value1_3.field1149, 2.0F * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5526 + field5527 * floatValue36));
            RecoveredType94.operation3397(floatValue35 + field5528 * value1_3.field1149, floatValue9 + field5529 * value1_3.field1149, field5530 * value1_3.field1149, field5531 * value1_3.field1149, 2.0F * value1_3.field1149, field5532 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5533 + field5534 * floatValue36));
            value1_3.operation822(field5535, floatValue35 + field5536 * value1_3.field1149, floatValue9 + field5537 * value1_3.field1149, field5538 * value1_3.field1149, RecoveredType293.operation4911(RecoveredType293.field16520, RecoveredType293.field16518, floatValue36));
            if (flag4) {
                value1_3.operation838(floatValue35 + field5539 * value1_3.field1149, floatValue9 + field5540 * value1_3.field1149, field5541 * value1_3.field1149, field5542 * value1_3.field1149, null, () -> value7.operation2661());
            }
            float floatValue37 = floatValue9 + field5543 * value1_3.field1149;
            float floatValue38 = field5544 * value1_3.field1149 - field5545 * value1_3.field1149;
            value7.field7483 = new float[] { floatValue35, floatValue37, field5546 * value1_3.field1149, floatValue38 };
            value7.field7482.field711 = Math.max(0.0F, value7.field7480.size() * field5547 * value1_3.field1149 - floatValue38);
            value7.field7482.operation688(floatValue5_2);
            if (value7.field7480.isEmpty()) {
                RecoveredType267.operation4839(RecoveredType95.SEMI, field5548, floatValue35 + (field5549 * value1_3.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI, field5550, field5551 * value1_3.field1149)) / 2.0F, floatValue37 + field5552 * value1_3.field1149, field5553 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field5554));
            }
            RecoveredType94.operation3414(value1_3.field1148, floatValue35 + 2.0F * value1_3.field1149, floatValue37, field5555 * value1_3.field1149, floatValue38);
            RecoveredType195.operation4257(floatValue35 + 2.0F * value1_3.field1149, floatValue37, field5556 * value1_3.field1149, floatValue38, 2.0F * value1_3.field1149, 2.0F * value1_3.field1149, 2.0F * value1_3.field1149, 2.0F * value1_3.field1149);
            float[] floatValue39 = new float[] { floatValue35 + 2.0F * value1_3.field1149, floatValue37, field5557 * value1_3.field1149, floatValue38 };
            for (int index21 = 0; index21 < value7.field7480.size(); index21++) {
                RecoveredType280.NestedType600 value22 = value7.field7480.get(index21);
                float floatValue23 = floatValue37 + index21 * field5558 * value1_3.field1149 - value7.field7482.operation689();
                if (!(floatValue23 + field5559 * value1_3.field1149 < floatValue37 - 2.0F) && !(floatValue23 > floatValue37 + floatValue38 + 2.0F)) {
                    float floatValue24 = value1_3.operation860("cl:prow:" + index21, flag4 && RecoveredType293.operation4920(value1_3.field1150, value1_3.field1151, floatValue35 + field5560 * value1_3.field1149, floatValue23, field5561 * value1_3.field1149, field5562 * value1_3.field1149));
                    RecoveredType94.operation3414(value1_3.field1148, floatValue35 + field5563 * value1_3.field1149, floatValue23, field5564 * value1_3.field1149, field5565 * value1_3.field1149);
                    RecoveredType267.operation4839(RecoveredType95.SEMI, value22.field7586, floatValue35 + field5566 * value1_3.field1149, floatValue23 + 2.0F * value1_3.field1149, field5567 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field5568 + field5569 * floatValue24));
                    RecoveredType94.operation3311(value1_3.field1148);
                    float floatValue25 = floatValue35 + field5570 * value1_3.field1149;
                    float floatValue26 = floatValue35 + field5571 * value1_3.field1149;
                    RecoveredType94.operation3371(floatValue26, floatValue23, field5572 * value1_3.field1149, field5573 * value1_3.field1149, 2.0F * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5574));
                    RecoveredType94.operation3397(floatValue26, floatValue23, field5575 * value1_3.field1149, field5576 * value1_3.field1149, 2.0F * value1_3.field1149, field5577 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5578 + field5579 * value1_3.operation860("cl:pdh:" + index21, flag4 && RecoveredType293.operation4920(value1_3.field1150, value1_3.field1151, floatValue26, floatValue23, field5580 * value1_3.field1149, field5581 * value1_3.field1149))));
                    value1_3.operation822(field5582, floatValue26 + field5583 * value1_3.field1149, floatValue23 + field5584 * value1_3.field1149, field5585 * value1_3.field1149, RecoveredType293.operation4911(RecoveredType293.field16520, RecoveredType293.field16518, value1_3.operation860("cl:pdh:" + index21, flag4 && RecoveredType293.operation4920(value1_3.field1150, value1_3.field1151, floatValue26, floatValue23, field5586 * value1_3.field1149, field5587 * value1_3.field1149))));
                    int index27 = index21;
                    if (flag4) {
                        value1_3.operation838(floatValue35 + field5588 * value1_3.field1149, floatValue23, field5589 * value1_3.field1149, field5590 * value1_3.field1149, floatValue39, () -> value7.operation2663(value22));
                    }
                    if (flag4) {
                        value1_3.operation838(floatValue26, floatValue23, field5591 * value1_3.field1149, field5592 * value1_3.field1149, floatValue39, () -> {
                            value7.field7480.remove(index27);
                            value7.operation2658();
                        });
                    }
                }
            }
            RecoveredType195.operation4250();
            RecoveredType94.operation3311(value1_3.field1148);
            if (value7.field7482.field711 > 0.0F) {
                RecoveredType94.operation3371(floatValue35 + field5593 * value1_3.field1149, floatValue37 + (floatValue38 - field5594 * value1_3.field1149) * (value7.field7482.operation689() / value7.field7482.field711), field5595 * value1_3.field1149, field5596 * value1_3.field1149, field5597 * value1_3.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5598));
            }
            if (value7.field7484 >= 0 && value7.field7484 < value7.field7479.size()) {
                this.field5321 = value7.field7484;
            }
            this.field5320.operation4384(value7.field7484 >= 0 && value7.field7484 < value7.field7479.size() ? 1.0 : 0.0);
            if (this.field5320.operation4387() > field5599 && this.field5321 >= 0 && this.field5321 < value7.field7479.size()) {
                this.operation2137(value1_3, value7, floatValue8, floatValue9, flag4 && value7.field7484 >= 0);
            }
            RecoveredType94.operation3415();
        }
    }

    public void operation2151() {
        if (!this.field5316) {
            this.field5316 = true;
        }
    }

    private void operation2156(RecoveredType22 value1_4, RecoveredType280 value2_3, float floatValue3_3, float floatValue4_2, boolean flag5_2, float floatValue6_2) {
        RecoveredType214.operation4415(floatValue3_3, floatValue4_2, field5600 * value1_4.field1149, field5601 * value1_4.field1149, field5602 * value1_4.field1149, value1_4.field1149);
        RecoveredType214.operation4415(floatValue3_3 + field5603 * value1_4.field1149, floatValue4_2, field5604 * value1_4.field1149, field5605 * value1_4.field1149, field5606 * value1_4.field1149, value1_4.field1149);
        if (flag5_2) {
            value1_4.operation838(floatValue3_3, floatValue4_2, field5607 * value1_4.field1149, field5608 * value1_4.field1149, null, () -> {
            });
        }
        if (flag5_2) {
            value1_4.operation838(floatValue3_3 + field5609 * value1_4.field1149, floatValue4_2, field5610 * value1_4.field1149, field5611 * value1_4.field1149, null, () -> {
            });
        }
        RecoveredType214.operation4421(value1_4, floatValue3_3, floatValue4_2, field5612 * value1_4.field1149, field5613, true, field5614, field5615, field5616, field5617);
        RecoveredType214.operation4421(value1_4, floatValue3_3 + field5618 * value1_4.field1149, floatValue4_2, field5619 * value1_4.field1149, field5620, false, field5621, field5622, field5623, field5624);
        value2_3.field7487 = new float[] { floatValue3_3, floatValue4_2 + field5625 * value1_4.field1149, field5626 * value1_4.field1149, field5627 * value1_4.field1149 };
        int intValue7 = 0;
        for (RecoveredType280.NestedType599 value9 : value2_3.field7479) {
            if (value9.field7572) {
                intValue7++;
            }
        }
        value2_3.field7486.field711 = Math.max(0.0F, intValue7 * field5628 * value1_4.field1149 - field5629 * value1_4.field1149);
        value2_3.field7486.operation688(floatValue6_2);
        if (intValue7 == 0) {
            RecoveredType267.operation4839(RecoveredType95.SEMI, field5630, floatValue3_3 + (field5631 * value1_4.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI, field5632, field5633 * value1_4.field1149)) / 2.0F, floatValue4_2 + field5634 * value1_4.field1149, field5635 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field5636));
        }
        RecoveredType94.operation3414(value1_4.field1148, floatValue3_3 + 2.0F * value1_4.field1149, floatValue4_2 + field5637 * value1_4.field1149, field5638 * value1_4.field1149, field5639 * value1_4.field1149);
        RecoveredType195.operation4257(floatValue3_3 + 2.0F * value1_4.field1149, floatValue4_2 + field5640 * value1_4.field1149, field5641 * value1_4.field1149, field5642 * value1_4.field1149, 2.0F * value1_4.field1149, 2.0F * value1_4.field1149, 2.0F * value1_4.field1149, 2.0F * value1_4.field1149);
        float[] floatValue15_2 = new float[] { floatValue3_3 + 2.0F * value1_4.field1149, floatValue4_2 + field5643 * value1_4.field1149, field5644 * value1_4.field1149, field5645 * value1_4.field1149 };
        int intValue16 = 0;
        for (int index10 = 0; index10 < value2_3.field7479.size(); index10++) {
            RecoveredType280.NestedType599 value11 = value2_3.field7479.get(index10);
            if (value11.field7572) {
                float floatValue12_3 = floatValue4_2 + field5646 * value1_4.field1149 + intValue16++ * field5647 * value1_4.field1149 - value2_3.field7486.operation689();
                if (!(floatValue12_3 + field5648 * value1_4.field1149 < floatValue4_2 + field5649 * value1_4.field1149) && !(floatValue12_3 > floatValue4_2 + field5650 * value1_4.field1149)) {
                    float floatValue13_2 = value1_4.operation860("cl:lrow:" + index10, flag5_2 && this.field5324 < 0 && RecoveredType293.operation4920(value1_4.field1150, value1_4.field1151, floatValue3_3 + field5651 * value1_4.field1149, floatValue12_3, field5652 * value1_4.field1149, field5653 * value1_4.field1149));
                    RecoveredType94.operation3371(floatValue3_3 + field5654 * value1_4.field1149, floatValue12_3, field5655 * value1_4.field1149, field5656 * value1_4.field1149, 2.0F * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5657 + field5658 * floatValue13_2 + (value2_3.operation2662(value11) >= value2_3.operation2668(value11) ? field5659 : 0.0F)));
                    RecoveredType94.operation3397(floatValue3_3 + field5660 * value1_4.field1149, floatValue12_3, field5661 * value1_4.field1149, field5662 * value1_4.field1149, 2.0F * value1_4.field1149, field5663 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, value2_3.operation2662(value11) >= value2_3.operation2668(value11) ? field5664 : field5665 + field5666 * floatValue13_2));
                    RecoveredType86.operation1554(value11.field7573, floatValue3_3 + field5667 * value1_4.field1149, floatValue12_3 + field5668 * value1_4.field1149, field5669 * value1_4.field1149, RecoveredType63.noDecorations(RecoveredType214.operation4416() * (value2_3.operation2662(value11) < value2_3.operation2668(value11) && this.field5324 != index10 ? 1.0F : field5670)));
                    RecoveredType94.operation3414(value1_4.field1148, floatValue3_3 + field5671 * value1_4.field1149, floatValue12_3, field5672 * value1_4.field1149, field5673 * value1_4.field1149);
                    RecoveredType267.operation4839(RecoveredType95.SEMI, value11.field7569, floatValue3_3 + field5674 * value1_4.field1149, floatValue12_3 + field5675 * value1_4.field1149, field5676 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, value2_3.operation2662(value11) >= value2_3.operation2668(value11) ? field5677 : field5678 + field5679 * floatValue13_2));
                    RecoveredType94.operation3311(value1_4.field1148);
                    if (value2_3.operation2668(value11) > 1) {
                        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, value2_3.operation2662(value11) + "/" + value2_3.operation2668(value11), floatValue3_3 + field5680 * value1_4.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, value2_3.operation2662(value11) + "/" + value2_3.operation2668(value11), field5681 * value1_4.field1149), floatValue12_3 + field5682 * value1_4.field1149, field5683 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, value2_3.operation2662(value11) >= value2_3.operation2668(value11) ? field5684 : field5685));
                    } else if (value11.field7570 > 1) {
                        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, String.valueOf(value11.field7570), floatValue3_3 + field5686 * value1_4.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, String.valueOf(value11.field7570), field5687 * value1_4.field1149), floatValue12_3 + field5688 * value1_4.field1149, field5689 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, value2_3.operation2662(value11) >= value2_3.operation2668(value11) ? field5690 : field5691));
                    }
                    int index14_2 = index10;
                    if (flag5_2) {
                        value1_4.operation859(floatValue3_3 + field5692 * value1_4.field1149, floatValue12_3, field5693 * value1_4.field1149, field5694 * value1_4.field1149, floatValue15_2, () -> {
                            if (value2_3.operation2662(value11) < value2_3.operation2668(value11)) {
                                this.field5324 = index14_2;
                            }
                        }, () -> {
                            value2_3.operation2659(value11);
                            value2_3.operation2658();
                        });
                    }
                }
            }
        }
        RecoveredType195.operation4250();
        RecoveredType94.operation3311(value1_4.field1148);
        if (value2_3.field7486.field711 > 0.0F) {
            RecoveredType94.operation3371(floatValue3_3 + field5695 * value1_4.field1149, floatValue4_2 + field5696 * value1_4.field1149 + (field5697 * value1_4.field1149 - field5698 * value1_4.field1149) * (value2_3.field7486.operation689() / value2_3.field7486.field711), field5699 * value1_4.field1149, field5700 * value1_4.field1149, field5701 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5702));
        }
        this.field5325 = floatValue3_3 + field5703 * value1_4.field1149;
        this.field5326 = floatValue4_2 + field5704 * value1_4.field1149;
        this.field5327 = value1_4.field1149;
        for (int index17 = 0; index17 <= 40; index17++) {
            RecoveredType280.NestedType599 value19 = value2_3.operation2664(index17);
            float floatValue21 = value1_4.operation860("cl:slot:" + index17, flag5_2 && RecoveredType293.operation4920(value1_4.field1150, value1_4.field1151, this.operation2148(index17), this.operation2172(index17), field5705 * value1_4.field1149, field5706 * value1_4.field1149));
            RecoveredType94.operation3371(this.operation2148(index17), this.operation2172(index17), field5707 * value1_4.field1149, field5708 * value1_4.field1149, field5709 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5710 + (value19 != null ? field5711 : 0.0F) + (this.field5324 >= 0 ? field5712 : field5713) * floatValue21));
            RecoveredType94.operation3397(this.operation2148(index17), this.operation2172(index17), field5714 * value1_4.field1149, field5715 * value1_4.field1149, field5716 * value1_4.field1149, field5717 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, (value19 != null ? field5718 : field5719) + (this.field5324 >= 0 ? field5720 : field5721) * floatValue21));
            if (value19 == null && index17 >= 36) {
                RecoveredType86.operation1554(field5322[index17 - 36], this.operation2148(index17) + field5722 * value1_4.field1149, this.operation2172(index17) + field5723 * value1_4.field1149, field5724 * value1_4.field1149, RecoveredType63.noDecorations(RecoveredType214.operation4416() * field5725));
            }
            if (value19 != null) {
                RecoveredType86.operation1554(value19.field7573, this.operation2148(index17) + field5726 * value1_4.field1149, this.operation2172(index17) + field5727 * value1_4.field1149, field5728 * value1_4.field1149, RecoveredType63.noDecorations(RecoveredType214.operation4416()));
            }
            if (value19 != null && value2_3.operation2660(value19) > 1) {
                RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, String.valueOf(value2_3.operation2660(value19)), this.operation2148(index17) + field5729 * value1_4.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, String.valueOf(value2_3.operation2660(value19)), field5730 * value1_4.field1149), this.operation2172(index17) + field5731 * value1_4.field1149, field5732 * value1_4.field1149, RecoveredType293.field16518);
            }
            if (value19 != null && value19.field7568 == Items.BUNDLE && value2_3.field7489.containsKey(index17) && value2_3.field7489.get(index17).stream().anyMatch(value0 -> !value0.isEmpty())) {
                RecoveredType94.operation3371(this.operation2148(index17) + field5733 * value1_4.field1149, this.operation2172(index17) + field5734 * value1_4.field1149, field5735 * value1_4.field1149, field5736 * value1_4.field1149, field5737 * value1_4.field1149, RecoveredType293.field16524);
            }
            int index22 = index17;
            if (flag5_2) {
                value1_4.operation859(this.operation2148(index17), this.operation2172(index17), field5738 * value1_4.field1149, field5739 * value1_4.field1149, null, () -> {
                    if (value19 != null) {
                        if (value19.field7568 == Items.BUNDLE) {
                            value2_3.field7490 = index22;
                            this.field5328.operation4386(0.0);
                        } else {
                            this.field5324 = value2_3.field7479.indexOf(value19);
                            value19.field7581.remove(Integer.valueOf(index22));
                        }
                    }
                }, () -> {
                    if (value19 != null) {
                        value2_3.operation2657(index22);
                        value2_3.operation2658();
                    }
                });
            }
        }
        RecoveredType267.operation4839(RecoveredType95.SEMI, field5740, floatValue3_3 + field5741 * value1_4.field1149, floatValue4_2 + field5742 * value1_4.field1149, field5743 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field5744));
        RecoveredType267.operation4839(RecoveredType95.SEMI, field5745, floatValue3_3 + field5746 * value1_4.field1149, floatValue4_2 + field5747 * value1_4.field1149, field5748 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field5749));
        float floatValue18 = value1_4.operation860(field5750, flag5_2 && RecoveredType293.operation4920(value1_4.field1150, value1_4.field1151, floatValue3_3 + field5751 * value1_4.field1149, floatValue4_2 + field5752 * value1_4.field1149, field5753 * value1_4.field1149, field5754 * value1_4.field1149));
        RecoveredType94.operation3371(floatValue3_3 + field5755 * value1_4.field1149, floatValue4_2 + field5756 * value1_4.field1149, field5757 * value1_4.field1149, field5758 * value1_4.field1149, 2.0F * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field5759 + field5760 * floatValue18));
        RecoveredType94.operation3397(floatValue3_3 + field5761 * value1_4.field1149, floatValue4_2 + field5762 * value1_4.field1149, field5763 * value1_4.field1149, field5764 * value1_4.field1149, 2.0F * value1_4.field1149, field5765 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5766 + field5767 * floatValue18));
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, field5768, floatValue3_3 + field5769 * value1_4.field1149 + (field5770 * value1_4.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field5771, field5772 * value1_4.field1149)) / 2.0F, floatValue4_2 + field5773 * value1_4.field1149, field5774 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, 1.0F - field5775 * floatValue18));
        if (flag5_2) {
            value1_4.operation838(floatValue3_3 + field5776 * value1_4.field1149, floatValue4_2 + field5777 * value1_4.field1149, field5778 * value1_4.field1149, field5779 * value1_4.field1149, null, () -> {
                this.field5324 = -1;
                value2_3.field7488 = false;
                value2_3.operation2658();
            });
        }
        float floatValue20 = value1_4.operation860(field5780, flag5_2 && RecoveredType293.operation4920(value1_4.field1150, value1_4.field1151, floatValue3_3 + field5781 * value1_4.field1149, floatValue4_2 + field5782 * value1_4.field1149, field5783 * value1_4.field1149, field5784 * value1_4.field1149));
        RecoveredType94.operation3371(floatValue3_3 + field5785 * value1_4.field1149, floatValue4_2 + field5786 * value1_4.field1149, field5787 * value1_4.field1149, field5788 * value1_4.field1149, 2.0F * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5789 + field5790 * floatValue20));
        RecoveredType94.operation3397(floatValue3_3 + field5791 * value1_4.field1149, floatValue4_2 + field5792 * value1_4.field1149, field5793 * value1_4.field1149, field5794 * value1_4.field1149, 2.0F * value1_4.field1149, field5795 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5796 + field5797 * floatValue20));
        RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, field5798, floatValue3_3 + field5799 * value1_4.field1149 + (field5800 * value1_4.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, field5801, field5802 * value1_4.field1149)) / 2.0F, floatValue4_2 + field5803 * value1_4.field1149, field5804 * value1_4.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, 1.0F - field5805 * floatValue20));
        if (flag5_2) {
            value1_4.operation838(floatValue3_3 + field5806 * value1_4.field1149, floatValue4_2 + field5807 * value1_4.field1149, field5808 * value1_4.field1149, field5809 * value1_4.field1149, null, () -> {
                this.operation2159();
                AutoCollector.getInstance().operation1227();
            });
        }
        if (value2_3.field7490 >= 0 && (value2_3.operation2664(value2_3.field7490) == null || value2_3.operation2664(value2_3.field7490).field7568 != Items.BUNDLE)) {
            value2_3.field7490 = -1;
        }
        if (value2_3.field7490 >= 0) {
            this.field5329 = value2_3.field7490;
        }
        this.field5328.operation4384(value2_3.field7490 >= 0 ? 1.0 : 0.0);
        if (this.field5328.operation4387() > field5810 && this.field5329 >= 0) {
            this.operation2175(value1_4, value2_3, floatValue3_3, floatValue4_2, flag5_2 && value2_3.field7490 >= 0);
        }
    }

    public void operation2159() {
        this.field5316 = false;
        this.field5324 = -1;
        RecoveredType280.getInstance().field7490 = -1;
        RecoveredType280.getInstance().field7488 = false;
        RecoveredType280.getInstance().operation2658();
    }

    public boolean operation2160() {
        if (RecoveredType280.getInstance().field7490 >= 0) {
            RecoveredType280.getInstance().field7490 = -1;
            RecoveredType280.getInstance().operation2658();
            return true;
        } else if (RecoveredType280.getInstance().field7484 >= 0) {
            RecoveredType280.getInstance().field7484 = -1;
            RecoveredType280.getInstance().operation2658();
            return true;
        } else if (RecoveredType280.getInstance().field7488) {
            this.field5324 = -1;
            RecoveredType280.getInstance().field7488 = false;
            RecoveredType280.getInstance().operation2658();
            return true;
        } else if (!this.field5316) {
            return false;
        } else {
            this.field5316 = false;
            RecoveredType280.getInstance().operation2658();
            return true;
        }
    }

    private float operation2162(RecoveredType22 value1_5, String text2, boolean flag3, float floatValue4_3, float floatValue5_3, float floatValue6_3, boolean flag7, Runnable value8) {
        RecoveredType94.operation3371(floatValue4_3 + field5970 * value1_5.field1149, floatValue5_3, field5971 * value1_5.field1149, field5972 * value1_5.field1149, field5973 * value1_5.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, flag3 ? field5974 : field5975));
        RecoveredType94.operation3397(floatValue4_3 + field5976 * value1_5.field1149, floatValue5_3, field5977 * value1_5.field1149, field5978 * value1_5.field1149, field5979 * value1_5.field1149, field5980 * value1_5.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, flag3 ? field5981 : field5982));
        RecoveredType267.operation4839(RecoveredType95.SEMI, text2, floatValue4_3 + field5983 * value1_5.field1149, floatValue5_3 + field5984 * value1_5.field1149, field5985 * value1_5.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, flag3 ? 1.0F : field5986));
        if (flag7) {
            value1_5.operation838(floatValue4_3 + field5987 * value1_5.field1149, floatValue5_3, floatValue6_3 - field5988 * value1_5.field1149, field5989 * value1_5.field1149, null, value8);
        }
        return floatValue5_3 + field5990 * value1_5.field1149;
    }

    private int operation2167(float floatValue1_3, float floatValue2_4) {
        for (int index3_2 = 0; index3_2 <= 40; index3_2++) {
            if (RecoveredType293.operation4920(floatValue1_3, floatValue2_4, this.operation2148(index3_2), this.operation2172(index3_2), field5345 * this.field5327, field5346 * this.field5327)) {
                return index3_2;
            }
        }
        return -1;
    }

    public boolean isField5316() {
        return this.field5316;
    }

    private RecoveredType219() {
        this.field5315 = new RecoveredType220(field5332).operation4386(0.0);
        this.field5317 = "";
        this.field5320 = new RecoveredType220(field5333).operation4386(0.0);
        this.field5321 = -1;
        this.field5323 = new RecoveredType220(field5334).operation4386(0.0);
        this.field5324 = -1;
        this.field5328 = new RecoveredType220(field5335).operation4386(0.0);
        this.field5329 = -1;
    }

    private float operation2172(int intValue1_2) {
        return intValue1_2 == 40 || intValue1_2 < 9 ? this.field5326 + field5350 * this.field5327 : (intValue1_2 >= 36 ? this.field5326 + (39 - intValue1_2) * field5351 * this.field5327 : this.field5326 + (intValue1_2 - 9) / 9 * field5352 * this.field5327);
    }

    private void operation2175(RecoveredType22 value1_6, RecoveredType280 value2_4, float floatValue3_4, float floatValue4_4, boolean flag5_3) {
        ArrayList list6 = value2_4.field7489.getOrDefault(this.field5329, new ArrayList<>(List.of("", "", "", "")));
        this.field5330 = floatValue3_4 + field5811 * value1_6.field1149 + (field5812 * value1_6.field1149 - field5813 * value1_6.field1149) / 2.0F;
        this.field5331 = floatValue4_4 + (field5814 * value1_6.field1149 - field5815 * value1_6.field1149) / 2.0F + (1.0F - (float) this.field5328.operation4387()) * field5816 * value1_6.field1149;
        RecoveredType94.operation3339((float) this.field5328.operation4387());
        if (flag5_3) {
            value1_6.operation838(floatValue3_4 + field5817 * value1_6.field1149, floatValue4_4, field5818 * value1_6.field1149, field5819 * value1_6.field1149, null, () -> {
                value2_4.field7490 = -1;
                value2_4.operation2658();
            });
        }
        RecoveredType214.operation4415(this.field5330, this.field5331, field5820 * value1_6.field1149, field5821 * value1_6.field1149, field5822 * value1_6.field1149, value1_6.field1149);
        RecoveredType94.operation3371(this.field5330, this.field5331, field5823 * value1_6.field1149, field5824 * value1_6.field1149, field5825 * value1_6.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5826));
        if (flag5_3) {
            value1_6.operation838(this.field5330, this.field5331, field5827 * value1_6.field1149, field5828 * value1_6.field1149, null, () -> {
            });
        }
        RecoveredType86.operation1554(value2_4.operation2664(this.field5329) == null ? new ItemStack(Items.BUNDLE) : value2_4.operation2664(this.field5329).field7573, this.field5330 + field5829 * value1_6.field1149, this.field5331 + field5830 * value1_6.field1149, field5831 * value1_6.field1149, RecoveredType63.noDecorations(RecoveredType214.operation4416()));
        RecoveredType267.operation4839(RecoveredType95.SEMI, field5832, this.field5330 + field5833 * value1_6.field1149, this.field5331 + field5834 * value1_6.field1149, field5835 * value1_6.field1149, RecoveredType293.field16518);
        for (int index7 = 0; index7 < 4; index7++) {
            float floatValue8_2 = this.field5330 + field5836 * value1_6.field1149 + index7 * field5837 * value1_6.field1149;
            float floatValue9_2 = this.field5331 + field5838 * value1_6.field1149;
            RecoveredType280.NestedType599 value10 = ((String) list6.get(index7)).isEmpty() ? null : value2_4.operation2665((String) list6.get(index7));
            float floatValue11_3 = value1_6.operation860("cl:bcell:" + index7, flag5_3 && RecoveredType293.operation4920(value1_6.field1150, value1_6.field1151, floatValue8_2, floatValue9_2, field5839 * value1_6.field1149, field5840 * value1_6.field1149));
            RecoveredType94.operation3371(floatValue8_2, floatValue9_2, field5841 * value1_6.field1149, field5842 * value1_6.field1149, field5843 * value1_6.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5844 + (value10 != null ? field5845 : 0.0F) + (this.field5324 >= 0 ? field5846 : field5847) * floatValue11_3));
            RecoveredType94.operation3397(floatValue8_2, floatValue9_2, field5848 * value1_6.field1149, field5849 * value1_6.field1149, field5850 * value1_6.field1149, field5851 * value1_6.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, (value10 != null ? field5852 : field5853) + (this.field5324 >= 0 ? field5854 : field5855) * floatValue11_3));
            if (value10 != null) {
                RecoveredType86.operation1554(value10.field7573, floatValue8_2 + field5856 * value1_6.field1149, floatValue9_2 + field5857 * value1_6.field1149, field5858 * value1_6.field1149, RecoveredType63.noDecorations(RecoveredType214.operation4416()));
            }
            if (value10 != null && value2_4.operation2660(value10) > 1) {
                RecoveredType267.operation4839(RecoveredType95.SEMI_BOLD, String.valueOf(value2_4.operation2660(value10)), floatValue8_2 + field5859 * value1_6.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI_BOLD, String.valueOf(value2_4.operation2660(value10)), field5860 * value1_6.field1149), floatValue9_2 + field5861 * value1_6.field1149, field5862 * value1_6.field1149, RecoveredType293.field16518);
            }
            int index12 = index7;
            if (flag5_3) {
                value1_6.operation859(floatValue8_2, floatValue9_2, field5863 * value1_6.field1149, field5864 * value1_6.field1149, null, () -> {
                    if (value10 != null) {
                        this.field5324 = value2_4.field7479.indexOf(value10);
                        list6.set(index12, "");
                    }
                }, () -> {
                    list6.set(index12, "");
                    value2_4.operation2658();
                });
            }
        }
        RecoveredType267.operation4839(RecoveredType95.SEMI, field5865, this.field5330 + (field5866 * value1_6.field1149 - RecoveredType267.operation4834(RecoveredType95.SEMI, field5867, field5868 * value1_6.field1149)) / 2.0F, this.field5331 + field5869 * value1_6.field1149, field5870 * value1_6.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field5871));
        float floatValue13_3 = value1_6.operation860(field5872, flag5_3 && RecoveredType293.operation4920(value1_6.field1150, value1_6.field1151, this.field5330 + field5873 * value1_6.field1149, this.field5331 + field5874 * value1_6.field1149, field5875 * value1_6.field1149, field5876 * value1_6.field1149));
        RecoveredType94.operation3371(this.field5330 + field5877 * value1_6.field1149, this.field5331 + field5878 * value1_6.field1149, field5879 * value1_6.field1149, field5880 * value1_6.field1149, 2.0F * value1_6.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, field5881 + field5882 * floatValue13_3));
        RecoveredType94.operation3397(this.field5330 + field5883 * value1_6.field1149, this.field5331 + field5884 * value1_6.field1149, field5885 * value1_6.field1149, field5886 * value1_6.field1149, 2.0F * value1_6.field1149, field5887 * value1_6.field1149, RecoveredType293.operation4922(RecoveredType293.field16524, field5888 + field5889 * floatValue13_3));
        RecoveredType267.operation4841(RecoveredType95.SEMI_BOLD, field5890, this.field5330 + field5891 * value1_6.field1149, this.field5331 + field5892 * value1_6.field1149, field5893 * value1_6.field1149, RecoveredType293.operation4922(RecoveredType293.field16518, 1.0F - field5894 * floatValue13_3));
        if (flag5_3) {
            value1_6.operation838(this.field5330 + field5895 * value1_6.field1149, this.field5331 + field5896 * value1_6.field1149, field5897 * value1_6.field1149, field5898 * value1_6.field1149, null, () -> {
                value2_4.field7490 = -1;
                value2_4.operation2658();
            });
        }
        RecoveredType94.operation3415();
    }

    public void operation2181(RecoveredType22 value1_7, float floatValue2_5, float floatValue3_5, float floatValue4_5, float floatValue5_4) {
        if (!(floatValue4_5 < field5353)) {
            value1_7.field1161 = value1_7.field1160.size();
            RecoveredType94.operation3371(0.0F, 0.0F, floatValue2_5, floatValue3_5, 0.0F, RecoveredType293.operation4922(RecoveredType24.field1283, floatValue4_5));
            if (this.field5316 && floatValue4_5 > field5354) {
                value1_7.operation838(0.0F, 0.0F, floatValue2_5, floatValue3_5, null, () -> this.operation2159());
            }
            RecoveredType94.operation3339(floatValue4_5);
            this.operation2150(value1_7, floatValue2_5, floatValue3_5, this.field5316 && floatValue4_5 > field5355, floatValue5_4, (1.0F - floatValue4_5) * field5356 * value1_7.field1149);
            if (this.field5324 >= 0 && this.field5324 < RecoveredType280.getInstance().field7479.size()) {
                float floatValue10001 = value1_7.field1150 - field5357 * value1_7.field1149;
                float floatValue10002_2 = value1_7.field1151 - field5358 * value1_7.field1149;
                RecoveredType86.operation1554(RecoveredType280.getInstance().field7479.get(this.field5324).field7573, floatValue10001, floatValue10002_2, field5359 * value1_7.field1149, RecoveredType63.noDecorations(RecoveredType214.operation4416()));
            }
            RecoveredType94.operation3415();
        }
    }

    public boolean operation2182(float floatValue1_4, float floatValue2_6) {
        if (this.field5324 < 0) {
            return false;
        } else {
            if (this.field5324 < RecoveredType280.getInstance().field7479.size() && RecoveredType280.getInstance().operation2662(RecoveredType280.getInstance().field7479.get(this.field5324)) < RecoveredType280.getInstance().operation2668(RecoveredType280.getInstance().field7479.get(this.field5324))) {
                if (RecoveredType280.getInstance().field7490 >= 0 && this.operation2142(floatValue1_4, floatValue2_6) != -1 && RecoveredType280.getInstance().field7479.get(this.field5324).field7568 != Items.BUNDLE) {
                    RecoveredType280.getInstance().field7489.computeIfAbsent(RecoveredType280.getInstance().field7490, value0_2 -> new ArrayList<>(List.of("", "", "", ""))).set(this.operation2142(floatValue1_4, floatValue2_6), RecoveredType280.getInstance().field7479.get(this.field5324).field7569);
                } else if ((RecoveredType280.getInstance().field7490 < 0 || !RecoveredType293.operation4920(floatValue1_4, floatValue2_6, this.field5330, this.field5331, field5338 * this.field5327, field5339 * this.field5327)) && this.operation2167(floatValue1_4, floatValue2_6) != -1) {
                    RecoveredType280.getInstance().operation2657(this.operation2167(floatValue1_4, floatValue2_6));
                    RecoveredType280.getInstance().field7479.get(this.field5324).field7581.add(this.operation2167(floatValue1_4, floatValue2_6));
                }
            }
            this.field5324 = -1;
            RecoveredType280.getInstance().operation2658();
            return true;
        }
    }
}
