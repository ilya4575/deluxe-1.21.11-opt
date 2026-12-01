package client.utils;

import java.security.SecureRandom;
import java.util.HashSet;
import java.util.Locale;

public final class RecoveredType103 {

    private static final RecoveredType103.NestedType496[] field10498 = new RecoveredType103.NestedType496[] { new RecoveredType103.NestedType496(new String[] { RecoveredType103.field10508, RecoveredType103.field10509, RecoveredType103.field10510, RecoveredType103.field10511, RecoveredType103.field10512, RecoveredType103.field10513, RecoveredType103.field10514, RecoveredType103.field10515, RecoveredType103.field10516, RecoveredType103.field10517, RecoveredType103.field10518, RecoveredType103.field10519, RecoveredType103.field10520, RecoveredType103.field10521, RecoveredType103.field10522, RecoveredType103.field10523, RecoveredType103.field10524, RecoveredType103.field10525, RecoveredType103.field10526, RecoveredType103.field10527, RecoveredType103.field10528, RecoveredType103.field10529, RecoveredType103.field10530, RecoveredType103.field10531, RecoveredType103.field10532, RecoveredType103.field10533, RecoveredType103.field10534, RecoveredType103.field10535, RecoveredType103.field10536, RecoveredType103.field10537 }, new String[] { RecoveredType103.field10538, RecoveredType103.field10539, RecoveredType103.field10540, RecoveredType103.field10541, RecoveredType103.field10542, RecoveredType103.field10543, RecoveredType103.field10544, RecoveredType103.field10545, RecoveredType103.field10546, RecoveredType103.field10547, RecoveredType103.field10548 }, new String[] { "", "", RecoveredType103.field10549, RecoveredType103.field10550, RecoveredType103.field10551, RecoveredType103.field10552, RecoveredType103.field10553, RecoveredType103.field10554, RecoveredType103.field10555, RecoveredType103.field10556, RecoveredType103.field10557, RecoveredType103.field10558, RecoveredType103.field10559, RecoveredType103.field10560, RecoveredType103.field10561 }), new RecoveredType103.NestedType496(new String[] { RecoveredType103.field10562, RecoveredType103.field10563, RecoveredType103.field10564, RecoveredType103.field10565, RecoveredType103.field10566, RecoveredType103.field10567, RecoveredType103.field10568, RecoveredType103.field10569, RecoveredType103.field10570, RecoveredType103.field10571, RecoveredType103.field10572, RecoveredType103.field10573, RecoveredType103.field10574, RecoveredType103.field10575, RecoveredType103.field10576, RecoveredType103.field10577, RecoveredType103.field10578, RecoveredType103.field10579, RecoveredType103.field10580, RecoveredType103.field10581, RecoveredType103.field10582, RecoveredType103.field10583, RecoveredType103.field10584, RecoveredType103.field10585, RecoveredType103.field10586 }, new String[] { RecoveredType103.field10587, RecoveredType103.field10588, RecoveredType103.field10589, RecoveredType103.field10590, RecoveredType103.field10591, RecoveredType103.field10592, RecoveredType103.field10593, RecoveredType103.field10594, RecoveredType103.field10595, RecoveredType103.field10596 }, new String[] { "", "", "", RecoveredType103.field10597, RecoveredType103.field10598, RecoveredType103.field10599, RecoveredType103.field10600, RecoveredType103.field10601, RecoveredType103.field10602, RecoveredType103.field10603, RecoveredType103.field10604, RecoveredType103.field10605, RecoveredType103.field10606, RecoveredType103.field10607 }), new RecoveredType103.NestedType496(new String[] { RecoveredType103.field10608, RecoveredType103.field10609, RecoveredType103.field10610, RecoveredType103.field10611, RecoveredType103.field10612, RecoveredType103.field10613, RecoveredType103.field10614, RecoveredType103.field10615, RecoveredType103.field10616, RecoveredType103.field10617, RecoveredType103.field10618, RecoveredType103.field10619, RecoveredType103.field10620, RecoveredType103.field10621, RecoveredType103.field10622, RecoveredType103.field10623 }, new String[] { RecoveredType103.field10624, RecoveredType103.field10625, RecoveredType103.field10626, RecoveredType103.field10627, RecoveredType103.field10628, RecoveredType103.field10629, RecoveredType103.field10630 }, new String[] { "", RecoveredType103.field10631, RecoveredType103.field10632, RecoveredType103.field10633, RecoveredType103.field10634, RecoveredType103.field10635, RecoveredType103.field10636, RecoveredType103.field10637, RecoveredType103.field10638, RecoveredType103.field10639, RecoveredType103.field10640 }), new RecoveredType103.NestedType496(new String[] { RecoveredType103.field10641, RecoveredType103.field10642, RecoveredType103.field10643, RecoveredType103.field10644, RecoveredType103.field10645, RecoveredType103.field10646, RecoveredType103.field10647, RecoveredType103.field10648, RecoveredType103.field10649, RecoveredType103.field10650, RecoveredType103.field10651, RecoveredType103.field10652, RecoveredType103.field10653, RecoveredType103.field10654 }, new String[] { RecoveredType103.field10655, RecoveredType103.field10656, RecoveredType103.field10657, RecoveredType103.field10658, RecoveredType103.field10659, RecoveredType103.field10660, RecoveredType103.field10661, RecoveredType103.field10662, RecoveredType103.field10663 }, new String[] { "", "", "", "", RecoveredType103.field10664, RecoveredType103.field10665, RecoveredType103.field10666, RecoveredType103.field10667, RecoveredType103.field10668 }) };

    private final SecureRandom field10499 = new SecureRandom();

    private final HashSet<String> field10500 = new HashSet<>();

    private static final String TEXT_XYZKQO = "xyzkqo";

    private static final String field10501 = "[^A-Za-z0-9_]";

    private static final String field10502 = "_+";

    private static final String field10503 = "_";

    private static final String field10504 = "^_|_$";

    private static final String field10505 = "_$";

    private static final String TEXT_AEIOU = "aeiou";

    private static final String TEXT_AEIOU_2 = "aeiou";

    private static final String TEXT_AEIOUY = "aeiouy";

    private static final String TEXT_BDFGKLMNPRSTVXZ = "bdfgklmnprstvxz";

    private static final String field10506 = "%02d";

    private static final String field10507 = "_";

    private static final String field10508 = "elementCodec";

    private static final String field10509 = "d";

    private static final String field10510 = "f";

    private static final String field10511 = "g";

    private static final String field10512 = "h";

    private static final String field10513 = "k";

    private static final String field10514 = "l";

    private static final String field10515 = "m";

    private static final String field10516 = "n";

    private static final String field10517 = "p";

    private static final String field10518 = "r";

    private static final String field10519 = "s";

    private static final String field10520 = "t";

    private static final String field10521 = "v";

    private static final String field10522 = "w";

    private static final String field10523 = "br";

    private static final String field10524 = "cl";

    private static final String field10525 = "cr";

    private static final String field10526 = "dr";

    private static final String field10527 = "fl";

    private static final String field10528 = "gr";

    private static final String field10529 = "pl";

    private static final String field10530 = "sl";

    private static final String field10531 = "sn";

    private static final String field10532 = "st";

    private static final String field10533 = "tr";

    private static final String field10534 = "th";

    private static final String field10535 = "sh";

    private static final String field10536 = "ch";

    private static final String field10537 = "wh";

    private static final String field10538 = "keyCodec";

    private static final String field10539 = "e";

    private static final String field10540 = "i";

    private static final String field10541 = "o";

    private static final String field10542 = "u";

    private static final String field10543 = "ea";

    private static final String field10544 = "ee";

    private static final String field10545 = "oo";

    private static final String field10546 = "ai";

    private static final String field10547 = "ay";

    private static final String field10548 = "ow";

    private static final String field10549 = "n";

    private static final String field10550 = "r";

    private static final String field10551 = "l";

    private static final String field10552 = "s";

    private static final String field10553 = "t";

    private static final String field10554 = "ck";

    private static final String field10555 = "ng";

    private static final String field10556 = "st";

    private static final String field10557 = "nd";

    private static final String field10558 = "rk";

    private static final String field10559 = "sh";

    private static final String field10560 = "ll";

    private static final String field10561 = "x";

    private static final String field10562 = "elementCodec";

    private static final String field10563 = "d";

    private static final String field10564 = "g";

    private static final String field10565 = "k";

    private static final String field10566 = "l";

    private static final String field10567 = "m";

    private static final String field10568 = "n";

    private static final String field10569 = "p";

    private static final String field10570 = "r";

    private static final String field10571 = "s";

    private static final String field10572 = "t";

    private static final String field10573 = "v";

    private static final String field10574 = "z";

    private static final String field10575 = "zh";

    private static final String field10576 = "sh";

    private static final String field10577 = "ch";

    private static final String field10578 = "kr";

    private static final String field10579 = "gr";

    private static final String field10580 = "dr";

    private static final String field10581 = "st";

    private static final String field10582 = "sk";

    private static final String field10583 = "sv";

    private static final String field10584 = "tr";

    private static final String field10585 = "pr";

    private static final String field10586 = "br";

    private static final String field10587 = "keyCodec";

    private static final String field10588 = "e";

    private static final String field10589 = "i";

    private static final String field10590 = "o";

    private static final String field10591 = "u";

    private static final String field10592 = "ya";

    private static final String field10593 = "yo";

    private static final String field10594 = "yu";

    private static final String field10595 = "ei";

    private static final String field10596 = "ai";

    private static final String field10597 = "n";

    private static final String field10598 = "r";

    private static final String field10599 = "l";

    private static final String field10600 = "k";

    private static final String field10601 = "s";

    private static final String field10602 = "v";

    private static final String field10603 = "m";

    private static final String field10604 = "sh";

    private static final String field10605 = "ch";

    private static final String field10606 = "x";

    private static final String field10607 = "y";

    private static final String field10608 = "k";

    private static final String field10609 = "z";

    private static final String field10610 = "x";

    private static final String field10611 = "v";

    private static final String field10612 = "r";

    private static final String field10613 = "n";

    private static final String field10614 = "q";

    private static final String field10615 = "j";

    private static final String field10616 = "kr";

    private static final String field10617 = "zr";

    private static final String field10618 = "vr";

    private static final String field10619 = "sk";

    private static final String field10620 = "dr";

    private static final String field10621 = "th";

    private static final String field10622 = "ph";

    private static final String field10623 = "y";

    private static final String field10624 = "keyCodec";

    private static final String field10625 = "e";

    private static final String field10626 = "i";

    private static final String field10627 = "o";

    private static final String field10628 = "y";

    private static final String field10629 = "ae";

    private static final String field10630 = "io";

    private static final String field10631 = "x";

    private static final String field10632 = "z";

    private static final String field10633 = "k";

    private static final String field10634 = "n";

    private static final String field10635 = "r";

    private static final String field10636 = "th";

    private static final String field10637 = "rn";

    private static final String field10638 = "ks";

    private static final String field10639 = "q";

    private static final String field10640 = "sh";

    private static final String field10641 = "l";

    private static final String field10642 = "m";

    private static final String field10643 = "n";

    private static final String field10644 = "r";

    private static final String field10645 = "s";

    private static final String field10646 = "t";

    private static final String field10647 = "v";

    private static final String field10648 = "d";

    private static final String field10649 = "k";

    private static final String field10650 = "elementCodec";

    private static final String field10651 = "p";

    private static final String field10652 = "f";

    private static final String field10653 = "c";

    private static final String field10654 = "g";

    private static final String field10655 = "keyCodec";

    private static final String field10656 = "e";

    private static final String field10657 = "i";

    private static final String field10658 = "o";

    private static final String field10659 = "u";

    private static final String field10660 = "ia";

    private static final String field10661 = "io";

    private static final String field10662 = "ea";

    private static final String field10663 = "ie";

    private static final String field10664 = "n";

    private static final String field10665 = "l";

    private static final String field10666 = "r";

    private static final String field10667 = "s";

    private static final String field10668 = "m";

    private String operation3617(String text1) {
        StringBuilder text2 = new StringBuilder();
        boolean flag3 = true;
        for (char character7 : text1.toCharArray()) {
            if (!Character.isLetter(character7)) {
                flag3 = character7 == '_';
                text2.append(character7);
            } else {
                text2.append(flag3 ? Character.toUpperCase(character7) : Character.toLowerCase(character7));
                flag3 = false;
            }
        }
        return text2.toString();
    }

    private String operation3618() {
        RecoveredType103.NestedType496 value1_2 = field10498[this.field10499.nextInt(field10498.length)];
        return switch(this.operation3623(30, 20, 18, 12, 10, 10)) {
            case 0 ->
                this.operation3630(value1_2, 2 + this.field10499.nextInt(2));
            case 1 ->
                this.operation3630(value1_2, 1 + this.field10499.nextInt(2)) + this.operation3626() + this.operation3629();
            case 2 ->
                this.operation3630(value1_2, 1 + this.field10499.nextInt(2)) + this.operation3626() + this.operation3630(field10498[this.field10499.nextInt(field10498.length)], 1 + this.field10499.nextInt(2));
            case 3 ->
                this.operation3627();
            case 4 ->
                this.operation3630(value1_2, 1) + this.operation3630(value1_2, 1) + this.field10499.nextInt(10);
            default ->
                this.operation3630(value1_2, 2) + this.operation3619(TEXT_XYZKQO);
        };
    }

    private char operation3619(String text1_2) {
        return text1_2.charAt(this.field10499.nextInt(text1_2.length()));
    }

    private boolean operation3620(int intValue1) {
        return this.field10499.nextInt(100) < intValue1;
    }

    private String operation3621(String text1_3) {
        StringBuilder text2_2 = new StringBuilder();
        for (char character6 : text1_3.toCharArray()) {
            char character7_2 = switch(Character.toLowerCase(character6)) {
                case 'a' ->
                    '4';
                case 'e' ->
                    '3';
                case 'i' ->
                    '1';
                case 'o' ->
                    '0';
                case 's' ->
                    '5';
                default ->
                    character6;
            };
            text2_2.append(this.operation3620(45) ? character7_2 : character6);
        }
        return text2_2.toString();
    }

    private String operation3622(String text1_4) {
        int intValue2_2 = this.field10499.nextInt(text1_4.length());
        return Character.isLetter(text1_4.charAt(intValue2_2)) ? text1_4.substring(0, intValue2_2 + 1) + text1_4.charAt(intValue2_2) + text1_4.substring(intValue2_2 + 1) : text1_4;
    }

    private int operation3623(int... intValue1_2) {
        int intValue2_3 = 0;
        for (int index6 : intValue1_2) {
            intValue2_3 += index6;
        }
        int intValue7 = this.field10499.nextInt(intValue2_3);
        for (int index8 = 0; index8 < intValue1_2.length; index8++) {
            intValue7 -= intValue1_2[index8];
            if (intValue7 < 0) {
                return index8;
            }
        }
        return intValue1_2.length - 1;
    }

    public String operation3624() {
        String text1_7;
        do {
            text1_7 = this.operation3628(this.operation3618());
        } while (text1_7.length() < 3 || text1_7.length() > 16 || !this.field10500.add(text1_7.toLowerCase(Locale.ROOT)));
        return text1_7;
    }

    private String operation3625(String[] text1_5) {
        return text1_5[this.field10499.nextInt(text1_5.length)];
    }

    private String operation3626() {
        return this.operation3620(25) ? field10507 : "";
    }

    private String operation3627() {
        StringBuilder text1_8 = new StringBuilder();
        int intValue2_4 = 3 + this.field10499.nextInt(3);
        for (int index3 = 0; index3 < intValue2_4; index3++) {
            text1_8.append(this.operation3619(index3 % 2 == 1 ? TEXT_AEIOUY : TEXT_BDFGKLMNPRSTVXZ));
        }
        return text1_8 + (this.operation3620(50) ? String.valueOf(this.field10499.nextInt(100)) : "");
    }

    private String operation3628(String text1_6) {
        String text2_3 = text1_6;
        if (this.operation3620(22) && Character.isLetter(text1_6.charAt(text1_6.length() - 1))) {
            text2_3 = text1_6 + this.operation3626() + this.operation3629();
        }
        if (this.operation3620(7)) {
            text2_3 = this.operation3621(text2_3);
        }
        if (this.operation3620(6)) {
            text2_3 = this.operation3622(text2_3);
        }
        text2_3 = switch(this.operation3623(50, 30, 17, text2_3.length() <= 8 ? 3 : 0)) {
            case 0 ->
                text2_3.toLowerCase(Locale.ROOT);
            case 1 ->
                Character.toUpperCase(text2_3.charAt(0)) + text2_3.substring(1).toLowerCase(Locale.ROOT);
            case 2 ->
                this.operation3617(text2_3);
            default ->
                text2_3.toUpperCase(Locale.ROOT);
        };
        if (this.operation3620(3)) {
            text2_3 = "x" + text2_3 + "x";
        }
        text2_3 = text2_3.replaceAll(field10501, "").replaceAll(field10502, field10503).replaceAll(field10504, "");
        return text2_3.length() > 16 ? text2_3.substring(0, 16).replaceAll(field10505, "") : text2_3;
    }

    private String operation3629() {
        return switch(this.operation3623(28, 26, 18, 16, 12)) {
            case 0 ->
                String.valueOf(2003 + this.field10499.nextInt(13));
            case 1 ->
                String.valueOf(this.field10499.nextInt(100));
            case 2 ->
                String.format(Locale.ROOT, field10506, this.field10499.nextInt(32));
            case 3 ->
                String.valueOf(100 + this.field10499.nextInt(900));
            default ->
                String.valueOf(this.field10499.nextInt(10)).repeat(2 + this.field10499.nextInt(2));
        };
    }

    private String operation3630(RecoveredType103.NestedType496 value1, int intValue2) {
        StringBuilder text3;
        do {
            text3 = new StringBuilder();
            if (this.operation3620(8)) {
                text3.append(this.operation3619(TEXT_AEIOU));
            }
            for (int index4 = 0; index4 < intValue2; index4++) {
                text3.append(this.operation3625(value1.onsets())).append(this.operation3620(75) ? String.valueOf(this.operation3619(TEXT_AEIOU_2)) : this.operation3625(value1.vowels()));
                if (index4 == intValue2 - 1 || this.operation3620(15)) {
                    text3.append(this.operation3625(value1.codas()));
                }
            }
        } while (text3.length() < 3 || text3.length() > 3 + intValue2 * 2);
        return text3.toString();
    }

    private record NestedType496(String[] onsets, String[] vowels, String[] codas) {
    }
}
