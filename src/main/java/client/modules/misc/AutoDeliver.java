package client.modules.misc;

import client.events.RecoveredType145;
import client.events.RecoveredType290;
import client.modules.Category;
import client.modules.Module;
import client.modules.ModuleInfo;
import client.settings.RecoveredType2;
import client.settings.RecoveredType213;
import client.utils.RecoveredType118;
import client.utils.EventListener;
import client.utils.ChatUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.inventory.Inventory;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

@ModuleInfo(name = "AutoDeliver", description = "Автоматическая выдача валюты по заказам FunPay.", category = Category.MISC)
public final class AutoDeliver extends Module {

    private static AutoDeliver field9939;

    public RecoveredType213 field9940;

    public RecoveredType213 field9941;

    public RecoveredType2 field9942;

    public RecoveredType213 field9943;

    private static final Pattern field9944 = Pattern.compile(AutoDeliver.field10056);

    private static final Pattern field9945 = Pattern.compile(AutoDeliver.field10057);

    private static final Pattern field9946 = Pattern.compile(AutoDeliver.field10058);

    private static final Pattern field9947 = Pattern.compile(AutoDeliver.field10059);

    private static final Pattern field9948 = Pattern.compile(AutoDeliver.field10060);

    private final HttpClient field9949;

    private ScheduledExecutorService field9950;

    private String field9951;

    private String field9952;

    private final HashMap<String, String> field9953;

    private String field9954;

    private ArrayList<AutoDeliver.NestedType494> field9955;

    private ArrayList<AutoDeliver.NestedType492> field9956;

    private final ArrayList<String> field9957;

    private final ConcurrentLinkedQueue<AutoDeliver.NestedType493> field9958;

    private long field9959;

    private long field9960;

    private boolean field9961;

    private final EventListener<RecoveredType290> field9962;

    private final EventListener<RecoveredType145> field9963;

    private static final long field9964 = 5L;

    private static final long field9965 = 2147483647L;

    private static final String TEXT_GOLDEN_KEY = "Golden-Key";

    private static final String field9966 = "Ключ сессии FunPay из cookie golden_key.";

    private static final String field9967 = "Цена за 1кк";

    private static final String field9968 = "Своя цена лота без комиссии FunPay, пусто - обслуживать любые заказы на валюту.";

    private static final String field9969 = "Продавать при сумме от ляма";

    private static final String field9970 = "Заказы меньше этой суммы бот возвращает покупателю.";

    private static final double field9971 = 10.0;

    private static final double field9972 = 50.0;

    private static final String field9973 = "Анархия выдачи";

    private static final String field9974 = "Куда бот летит выдавать и куда зовёт покупателя.";

    private static final String TEXT_AN305 = "an305";

    private static final String field9975 = "Укажите Golden-Key в настройках AutoDeliver";

    private static final long field9976 = 4L;

    private static final String field9977 = "https://funpay.com/";

    private static final long field9978 = 5L;

    private static final String TEXT_COOKIE = "cookie";

    private static final String TEXT_USER_LINK_NAME = "user-link-name";

    private static final String TEXT_USERID = "userId";

    private static final String TEXT_CSRF_TOKEN = "csrf-token";

    private static final String TEXT_TYPE = "type";

    private static final String TEXT_CHAT_NODE = "chat_node";

    private static final String field9979 = "id";

    private static final String TEXT_TAG = "tag";

    private static final String field9980 = "00000000";

    private static final String TEXT_NODE = "node";

    private static final String TEXT_LAST_MESSAGE = "last_message";

    private static final String TEXT_CONTENT = "content";

    private static final String TEXT_DATA = "data";

    private static final String TEXT_OBJECTS = "objects";

    private static final String TEXT_CHAT_NODE_2 = "chat_node";

    private static final String TEXT_TYPE_2 = "type";

    private static final String TEXT_DATA_2 = "data";

    private static final String TEXT_MESSAGES = "messages";

    private static final String field9981 = "id";

    private static final String TEXT_AUTHOR = "author";

    private static final String TEXT_AUTHOR_2 = "author";

    private static final String field9982 = "0";

    private static final String TEXT_HTML = "html";

    private static final String TEXT_CHAT_MSG_TEXT = "chat-msg-text";

    private static final String field9983 = "[^a-zA-Zа-яА-Я]";

    private static final String field9984 = "отмена";

    private static final String TEXT_OTMENA = "otmena";

    private static final String field9985 = "↩️ Заказ отменён, средства вернулись на ваш баланс FunPay\n\n\ud83d\udc9b Будем рады видеть вас снова!";

    private static final String field9986 = "[^a-zA-Z0-9_]";

    private static final String field9987 = "да";

    private static final String field9988 = "da";

    private static final String field9989 = "+";

    private static final String field9990 = "✓";

    private static final String field9991 = "⏳ Не вижу ваш оплаченный заказ, напишите мне через минуту — выдам сразу же!";

    private static final String field9992 = "нет";

    private static final String TEXT_NET = "net";

    private static final String field9993 = "-";

    private static final String field9994 = "✗";

    private static final String field9995 = "✏️ Хорошо, напишите ваш игровой ник ещё раз одним сообщением";

    private static final String TEXT_TYPE_3 = "type";

    private static final String TEXT_CHAT_BOOKMARKS = "chat_bookmarks";

    private static final String field9996 = "id";

    private static final String TEXT_TAG_2 = "tag";

    private static final String TEXT_DATA_3 = "data";

    private static final String TEXT_OBJECTS_2 = "objects";

    private static final String TEXT_CHAT_BOOKMARKS_2 = "chat_bookmarks";

    private static final String TEXT_TYPE_4 = "type";

    private static final String TEXT_TAG_3 = "tag";

    private static final String TEXT_DATA_4 = "data";

    private static final String TEXT_HTML_2 = "html";

    private static final String TEXT_CONTACT_ITEM = "contact-item";

    private static final String TEXT_DATA_ID = "data-id";

    private static final String TEXT_DATA_NODE_MSG = "data-node-msg";

    private static final String TEXT_DATA_NODE_MSG_2 = "data-node-msg";

    private static final String TEXT_MEDIA_USER_NAME = "media-user-name";

    private static final String field9997 = "https://funpay.com/orders/trade";

    private static final long field9998 = 5L;

    private static final String TEXT_COOKIE_2 = "cookie";

    private static final String TEXT_ACCEPT = "accept";

    private static final String field9999 = "*/*";

    private static final String TEXT_X_REQUESTED_WITH = "x-requested-with";

    private static final String TEXT_XMLHTTPREQUEST = "XMLHttpRequest";

    private static final String TEXT_TC_ITEM = "tc-item";

    private static final String TEXT_ORDER_DESC = "order-desc";

    private static final String TEXT_ORDER_DESC_2 = "order-desc";

    private static final String TEXT_TC_STATUS = "tc-status";

    private static final String field10000 = "Оплачен";

    private static final String TEXT_TEXT_MUTED = "text-muted";

    private static final String field10001 = "Валюта";

    private static final String TEXT_ORDER_DESC_3 = "order-desc";

    private static final String TEXT_TC_PRICE = "tc-price";

    private static final String field10002 = "[^0-9.]";

    private static final String TEXT_MEDIA_USER_NAME_2 = "media-user-name";

    private static final String TEXT_TC_ORDER = "tc-order";

    private static final String field10003 = "[^0-9.]";

    private static final double field10004 = 0.25;

    private static final String field10005 = "\\D";

    private static final String TEXT_NODE_2 = "node";

    private static final String TEXT_LAST_MESSAGE_2 = "last_message";

    private static final String TEXT_CONTENT_2 = "content";

    private static final String TEXT_ACTION = "action";

    private static final String TEXT_CHAT_MESSAGE = "chat_message";

    private static final String TEXT_DATA_5 = "data";

    private static final String TEXT_TYPE_5 = "type";

    private static final String TEXT_CHAT_NODE_3 = "chat_node";

    private static final String field10006 = "id";

    private static final String TEXT_TAG_4 = "tag";

    private static final String field10007 = "00000000";

    private static final String TEXT_NODE_3 = "node";

    private static final String TEXT_LAST_MESSAGE_3 = "last_message";

    private static final String TEXT_CONTENT_3 = "content";

    private static final String TEXT_DATA_6 = "data";

    private static final String field10008 = "#";

    private static final long field10009 = 5L;

    private static final String TEXT_COOKIE_3 = "cookie";

    private static final String TEXT_MODAL_REFUND = "modal-refund";

    private static final String TEXT_MODAL_REFUND_2 = "modal-refund";

    private static final String field10010 = "</form>";

    private static final String field10011 = "</form>";

    private static final String field10012 = "type=\"hidden\"";

    private static final String TEXT_NAME = "name";

    private static final String TEXT_VALUE = "value";

    private static final String field10013 = "csrf_token=";

    private static final String TEXT_HTTP = "http";

    private static final long field10014 = 5L;

    private static final String TEXT_COOKIE_4 = "cookie";

    private static final String TEXT_ACCEPT_2 = "accept";

    private static final String field10015 = "*/*";

    private static final String TEXT_CONTENT_TYPE = "content-type";

    private static final String field10016 = "application/x-www-form-urlencoded; charset=UTF-8";

    private static final String TEXT_X_REQUESTED_WITH_2 = "x-requested-with";

    private static final String TEXT_XMLHTTPREQUEST_2 = "XMLHttpRequest";

    private static final String field10017 = "https://funpay.com/runner/";

    private static final long field10018 = 5L;

    private static final String TEXT_COOKIE_5 = "cookie";

    private static final String TEXT_ACCEPT_3 = "accept";

    private static final String field10019 = "*/*";

    private static final String TEXT_CONTENT_TYPE_2 = "content-type";

    private static final String field10020 = "application/x-www-form-urlencoded; charset=UTF-8";

    private static final String TEXT_X_REQUESTED_WITH_3 = "x-requested-with";

    private static final String TEXT_XMLHTTPREQUEST_3 = "XMLHttpRequest";

    private static final String TEXT_ERROR = "error";

    private static final String TEXT_ERROR_2 = "error";

    private static final String TEXT_RESPONSE = "response";

    private static final String TEXT_RESPONSE_2 = "response";

    private static final String TEXT_RESPONSE_3 = "response";

    private static final String TEXT_ERROR_3 = "error";

    private static final String TEXT_RESPONSE_4 = "response";

    private static final String TEXT_ERROR_4 = "error";

    private static final String field10021 = "golden_key=";

    private static final String field10022 = "; ";

    private static final String TEXT_SET_COOKIE = "set-cookie";

    private static final String field10023 = ";";

    private static final String field10024 = "golden_key=";

    private static final String field10025 = "&quot;";

    private static final String field10026 = "\"";

    private static final String field10027 = "&#039;";

    private static final String field10028 = "'";

    private static final String field10029 = "&apos;";

    private static final String field10030 = "'";

    private static final String field10031 = "&lt;";

    private static final String field10032 = "<";

    private static final String field10033 = "&gt;";

    private static final String field10034 = ">";

    private static final String field10035 = "&nbsp;";

    private static final String field10036 = " ";

    private static final String field10037 = " ";

    private static final String field10038 = " ";

    private static final String field10039 = "&amp;";

    private static final String field10040 = "&";

    private static final String field10041 = "(?i)§[0-9a-fk-or]";

    private static final String field10042 = "(?i)§[0-9a-fk-or]";

    private static final String field10043 = "присоединился к клану";

    private static final String field10044 = "из казны клана";

    private static final long field10045 = 300L;

    private static final String TEXT_HUB = "hub";

    private static final String field10046 = "Кикнуть";

    private static final String field10047 = "Подтвердить";

    private static final long field10048 = 1500L;

    private static final long field10049 = 5000L;

    private static final String field10050 = "/";

    private static final long field10051 = 2500L;

    private static final long field10052 = 1000000L;

    private static final String field10053 = "Список участников";

    private static final long field10054 = 1500L;

    private static final String TEXT_CLAN_MENU = "clan menu";

    private static final String field10055 = "#";

    private static final String TEXT_DELUXE_FUNPAY_DELIVER = "deluxe-funpay-deliver";

    private static final String field10056 = "data-app-data=\"([^\"]*)\"";

    private static final String field10057 = "<form[^>]*action=\"([^\"]*)\"";

    private static final String field10058 = "<input[^>]*>";

    private static final String field10059 = "(\\d+)\\s*шт\\.";

    private static final String field10060 = "Анархия-(\\d+)";

    private int operation3433() {
        String text1_10 = this.field9943.getValue().replaceAll(field10005, "");
        return text1_10.isEmpty() ? -1 : Integer.parseInt(text1_10);
    }

    private void operation3434(String text1) {
        try {
            HttpResponse value2 = this.field9949.send(HttpRequest.newBuilder(URI.create("https://funpay.com/orders/" + (text1.startsWith(field10008) ? text1.substring(1) : text1) + "/")).timeout(Duration.ofSeconds(field10009)).header(TEXT_COOKIE_3, this.operation3466()).GET().build(), BodyHandlers.ofString());
            this.operation3452(value2);
            String text3 = (String) value2.body();
            if (!text3.contains(TEXT_MODAL_REFUND)) {
                return;
            }
            String text4 = text3.substring(text3.indexOf(TEXT_MODAL_REFUND_2));
            Matcher value5 = field9945.matcher(text4);
            if (!value5.find()) {
                return;
            }
            String text6 = text4.contains(field10010) ? text4.substring(0, text4.indexOf(field10011)) : text4;
            StringBuilder text7 = new StringBuilder();
            Matcher value8 = field9946.matcher(text6);
            while (value8.find()) {
                if (value8.group().contains(field10012)) {
                    text7.append(URLEncoder.encode(this.operation3436(value8.group(), TEXT_NAME), StandardCharsets.UTF_8)).append('=').append(URLEncoder.encode(this.operation3436(value8.group(), TEXT_VALUE), StandardCharsets.UTF_8)).append('&');
                }
            }
            text7.append(field10013).append(URLEncoder.encode(this.field9952 == null ? "" : this.field9952, StandardCharsets.UTF_8));
            this.field9949.send(HttpRequest.newBuilder(URI.create(value5.group(1).startsWith(TEXT_HTTP) ? value5.group(1) : "https://funpay.com" + value5.group(1))).timeout(Duration.ofSeconds(field10014)).header(TEXT_COOKIE_4, this.operation3466()).header(TEXT_ACCEPT_2, field10015).header(TEXT_CONTENT_TYPE, field10016).header(TEXT_X_REQUESTED_WITH_2, TEXT_XMLHTTPREQUEST_2).POST(BodyPublishers.ofString(text7.toString(), StandardCharsets.UTF_8)).build(), BodyHandlers.ofString());
        } catch (Exception exception9) {
        }
    }

    private String operation3436(String text1_2, String text2) {
        Matcher value3 = Pattern.compile(text2 + "=\"([^\"]*)\"").matcher(text1_2);
        return value3.find() ? value3.group(1) : "";
    }

    public static AutoDeliver getInstance() {
        if (field9939 == null) {
            field9939 = new AutoDeliver();
        }
        return field9939;
    }

    private void operation3439() {
        try {
            if (!this.operation3465()) {
                return;
            }
            this.operation3462();
            this.operation3468();
        } catch (Exception exception2) {
            this.field9951 = null;
        }
    }

    private int operation3440() {
        if (DELUXE_CLIENT.world == null) {
            return -1;
        } else {
            ScoreboardObjective value1_5 = DELUXE_CLIENT.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
            if (value1_5 == null) {
                return -1;
            } else {
                Matcher value2_2 = field9948.matcher(value1_5.getDisplayName().getString().replaceAll(field10041, ""));
                return value2_2.find() ? Integer.parseInt(value2_2.group(1)) : -1;
            }
        }
    }

    private boolean operation3442(HttpResponse<String> value1) {
        if (value1.statusCode() != 200) {
            return false;
        } else {
            try {
                JsonObject value2_3 = JsonParser.parseString((String) value1.body()).getAsJsonObject();
                if (value2_3.has(TEXT_ERROR) && !value2_3.get(TEXT_ERROR_2).isJsonNull()) {
                    return false;
                } else {
                    return value2_3.has(TEXT_RESPONSE) && value2_3.get(TEXT_RESPONSE_2).isJsonObject() ? !value2_3.getAsJsonObject(TEXT_RESPONSE_3).has(TEXT_ERROR_3) || value2_3.getAsJsonObject(TEXT_RESPONSE_4).get(TEXT_ERROR_4).isJsonNull() : true;
                }
            } catch (Exception exception3) {
                return false;
            }
        }
    }

    private HttpResponse<String> operation3444(String text1_3, String text2_2) throws Exception {
        String text3_2 = "objects=" + URLEncoder.encode(text1_3 == null ? "" : text1_3, StandardCharsets.UTF_8) + "&request=" + URLEncoder.encode(text2_2 == null ? "" : text2_2, StandardCharsets.UTF_8) + "&csrf_token=" + URLEncoder.encode(this.field9952 == null ? "" : this.field9952, StandardCharsets.UTF_8);
        HttpResponse value4 = this.field9949.send(HttpRequest.newBuilder(URI.create(field10017)).timeout(Duration.ofSeconds(field10018)).header(TEXT_COOKIE_5, this.operation3466()).header(TEXT_ACCEPT_3, field10019).header(TEXT_CONTENT_TYPE_2, field10020).header(TEXT_X_REQUESTED_WITH_3, TEXT_XMLHTTPREQUEST_3).POST(BodyPublishers.ofString(text3_2, StandardCharsets.UTF_8)).build(), BodyHandlers.ofString());
        this.operation3452(value4);
        return value4;
    }

    private String operation3447(String text1_4) {
        return text1_4.replace(field10025, field10026).replace(field10027, field10028).replace(field10029, field10030).replace(field10031, field10032).replace(field10033, field10034).replace(field10035, field10036).replace(field10037, field10038).replace(field10039, field10040);
    }

    private boolean operation3448(double doubleValue1) {
        if (this.field9941.getValue().isBlank()) {
            return true;
        } else {
            try {
                double doubleValue3 = Double.parseDouble(this.field9941.getValue().replace(',', '.').replaceAll(field10003, ""));
                return doubleValue3 <= 0.0 || Math.abs(doubleValue1 - doubleValue3) <= doubleValue3 * field10004;
            } catch (Exception exception5) {
                return true;
            }
        }
    }

    private ArrayList<String> operation3450(String text1_5, String text2_3) {
        ArrayList list3 = new ArrayList();
        Matcher value4_2 = this.operation3458(text2_3).matcher(text1_5);
        int intValue5;
        for (intValue5 = -1; value4_2.find(); intValue5 = Math.max(text1_5.lastIndexOf(60, value4_2.start()), 0)) {
            if (intValue5 != -1) {
                list3.add(text1_5.substring(intValue5, value4_2.start()));
            }
        }
        if (intValue5 != -1) {
            list3.add(text1_5.substring(intValue5));
        }
        return list3;
    }

    private ArrayList<AutoDeliver.NestedType494> operation3451() throws Exception {
        JsonObject value1_6 = new JsonObject();
        value1_6.addProperty(TEXT_TYPE_3, TEXT_CHAT_BOOKMARKS);
        value1_6.addProperty(field9996, this.field9951);
        value1_6.addProperty(TEXT_TAG_2, this.field9954);
        value1_6.addProperty(TEXT_DATA_3, false);
        JsonArray value2_4 = new JsonArray();
        value2_4.add(value1_6);
        ArrayList list3_2 = new ArrayList();
        for (JsonElement value5_2 : JsonParser.parseString(this.operation3444(value2_4.toString(), String.valueOf(false)).body()).getAsJsonObject().getAsJsonArray(TEXT_OBJECTS_2)) {
            JsonObject value6 = value5_2.getAsJsonObject();
            if (TEXT_CHAT_BOOKMARKS_2.equalsIgnoreCase(value6.get(TEXT_TYPE_4).getAsString())) {
                this.field9954 = value6.get(TEXT_TAG_3).getAsString();
                for (String text8 : this.operation3450(value6.getAsJsonObject(TEXT_DATA_4).get(TEXT_HTML_2).getAsString(), TEXT_CONTACT_ITEM)) {
                    AutoDeliver.NestedType494 value9 = new AutoDeliver.NestedType494();
                    value9.field10074 = this.operation3436(text8, TEXT_DATA_ID);
                    value9.field10077 = this.operation3436(text8, TEXT_DATA_NODE_MSG).isEmpty() ? 0L : Long.parseLong(this.operation3436(text8, TEXT_DATA_NODE_MSG_2));
                    value9.field10075 = this.operation3454(text8, TEXT_MEDIA_USER_NAME);
                    if (!value9.field10074.isEmpty() && !value9.field10075.isEmpty()) {
                        list3_2.add(value9);
                    }
                }
            }
        }
        return list3_2;
    }

    private void operation3452(HttpResponse<String> value1_2) {
        for (String text3_3 : value1_2.headers().allValues(TEXT_SET_COOKIE)) {
            String text4_2 = text3_3.split(field10023, 2)[0].trim();
            if (text4_2.indexOf(61) > 0 && !text4_2.startsWith(field10024)) {
                this.field9953.put(text4_2.substring(0, text4_2.indexOf(61)), text4_2.substring(text4_2.indexOf(61) + 1));
            }
        }
    }

    private String operation3454(String text1_6, String text2_4) {
        Matcher value3_2 = this.operation3458(text2_4).matcher(text1_6);
        if (!value3_2.find()) {
            return "";
        } else {
            int intValue4 = text1_6.indexOf(62, value3_2.end());
            while (intValue4 != -1) {
                int intValue5_2 = text1_6.indexOf(60, intValue4 + 1);
                String text6_2 = this.operation3447(intValue5_2 == -1 ? text1_6.substring(intValue4 + 1) : text1_6.substring(intValue4 + 1, intValue5_2)).trim();
                if (!text6_2.isEmpty()) {
                    return text6_2;
                }
                if (intValue5_2 == -1) {
                    return "";
                }
                intValue4 = text1_6.indexOf(62, intValue5_2);
            }
            return "";
        }
    }

    private Pattern operation3458(String text1_7) {
        return Pattern.compile("class=\"[^\"]*(?<![-\\w])" + text1_7 + "(?![-\\w])[^\"]*\"");
    }

    private ArrayList<AutoDeliver.NestedType492> operation3459() {
        ArrayList list1 = new ArrayList();
        try {
            HttpResponse value2_5 = this.field9949.send(HttpRequest.newBuilder(URI.create(field9997)).timeout(Duration.ofSeconds(field9998)).header(TEXT_COOKIE_2, this.operation3466()).header(TEXT_ACCEPT, field9999).header(TEXT_X_REQUESTED_WITH, TEXT_XMLHTTPREQUEST).POST(BodyPublishers.noBody()).build(), BodyHandlers.ofString());
            this.operation3452(value2_5);
            String text3_4 = (String) value2_5.body();
            for (String text5 : this.operation3450(text3_4, TEXT_TC_ITEM)) {
                try {
                    String text6_3 = text5.contains(TEXT_ORDER_DESC) ? text5.substring(text5.indexOf(TEXT_ORDER_DESC_2)) : "";
                    if (this.operation3454(text5, TEXT_TC_STATUS).equalsIgnoreCase(field10000) && this.operation3454(text6_3, TEXT_TEXT_MUTED).contains(field10001)) {
                        String text7_2 = this.operation3454(text5, TEXT_ORDER_DESC_3);
                        int index8 = 1;
                        Matcher value9_2 = field9947.matcher(text7_2);
                        while (value9_2.find()) {
                            index8 = Integer.parseInt(value9_2.group(1));
                        }
                        double doubleValue10 = Double.parseDouble(this.operation3454(text5, TEXT_TC_PRICE).replace(',', '.').replaceAll(field10002, ""));
                        if (this.operation3448(doubleValue10 / index8)) {
                            String text12 = this.operation3454(text5, TEXT_MEDIA_USER_NAME_2);
                            if (!text12.isEmpty()) {
                                list1.add(new AutoDeliver.NestedType492(this.operation3454(text5, TEXT_TC_ORDER), text12, doubleValue10, index8));
                            }
                        }
                    }
                } catch (Exception exception13) {
                }
            }
            return list1;
        } catch (Exception exception14) {
            return null;
        }
    }

    private void operation3460(String text1_8, String text2_5) {
        if (text1_8 != null && !text1_8.isEmpty()) {
            try {
                JsonObject value3_3 = new JsonObject();
                value3_3.addProperty(TEXT_NODE_2, text1_8);
                value3_3.addProperty(TEXT_LAST_MESSAGE_2, -1);
                value3_3.addProperty(TEXT_CONTENT_2, text2_5);
                JsonObject value4_3 = new JsonObject();
                value4_3.addProperty(TEXT_ACTION, TEXT_CHAT_MESSAGE);
                value4_3.add(TEXT_DATA_5, value3_3);
                JsonObject value5_3 = new JsonObject();
                value5_3.addProperty(TEXT_TYPE_5, TEXT_CHAT_NODE_3);
                value5_3.addProperty(field10006, text1_8);
                value5_3.addProperty(TEXT_TAG_4, field10007);
                JsonObject value6_2 = new JsonObject();
                value6_2.addProperty(TEXT_NODE_3, text1_8);
                value6_2.addProperty(TEXT_LAST_MESSAGE_3, -1);
                value6_2.addProperty(TEXT_CONTENT_3, "");
                value5_3.add(TEXT_DATA_6, value6_2);
                JsonArray value7 = new JsonArray();
                value7.add(value5_3);
                if (this.operation3442(this.operation3444(value7.toString(), value4_3.toString()))) {
                    return;
                }
                this.field9951 = null;
                if (this.operation3465()) {
                    this.operation3444(value7.toString(), value4_3.toString());
                }
            } catch (Exception exception8) {
            }
        }
    }

    private AutoDeliver.NestedType492 operation3461(String text1_9) {
        return this.field9956 == null ? null : this.field9956.stream().filter(value1x -> value1x.buyerLogin().equalsIgnoreCase(text1_9)).findFirst().orElse(null);
    }

    private void operation3462() throws Exception {
        ArrayList<AutoDeliver.NestedType494> list1_2 = this.operation3451();
        if (!list1_2.isEmpty()) {
            ArrayList<AutoDeliver.NestedType494> list2 = this.field9955;
            this.field9955 = list1_2;
            if (list2 != null) {
                for (AutoDeliver.NestedType494 value4_4 : (Iterable<AutoDeliver.NestedType494>) (Iterable<?>) (list1_2)) {
                    AutoDeliver.NestedType494 value5_4 = list2.stream().filter(value1x_2 -> value1x_2.field10074.equals(value4_4.field10074)).findFirst().orElse(null);
                    long longValue6 = value5_4 != null ? value5_4.field10077 : 0L;
                    if (value5_4 != null) {
                        value4_4.field10078 = value5_4.field10078;
                        value4_4.field10076 = value5_4.field10076;
                        value4_4.field10079 = value5_4.field10079;
                    }
                    if (value4_4.field10077 > longValue6) {
                        JsonObject value8_2 = new JsonObject();
                        value8_2.addProperty(TEXT_TYPE, TEXT_CHAT_NODE);
                        value8_2.addProperty(field9979, value4_4.field10074);
                        value8_2.addProperty(TEXT_TAG, field9980);
                        JsonObject value9_3 = new JsonObject();
                        value9_3.addProperty(TEXT_NODE, value4_4.field10074);
                        value9_3.addProperty(TEXT_LAST_MESSAGE, -1);
                        value9_3.addProperty(TEXT_CONTENT, "");
                        value8_2.add(TEXT_DATA, value9_3);
                        JsonArray value10 = new JsonArray();
                        value10.add(value8_2);
                        for (JsonElement value12 : JsonParser.parseString(this.operation3444(value10.toString(), String.valueOf(false)).body()).getAsJsonObject().getAsJsonArray(TEXT_OBJECTS)) {
                            JsonObject value13 = value12.getAsJsonObject();
                            if (TEXT_CHAT_NODE_2.equalsIgnoreCase(value13.get(TEXT_TYPE_2).getAsString())) {
                                for (JsonElement value15 : value13.getAsJsonObject(TEXT_DATA_2).getAsJsonArray(TEXT_MESSAGES)) {
                                    JsonObject value16 = value15.getAsJsonObject();
                                    if (value16.get(field9981).getAsLong() > longValue6 && !value16.get(TEXT_AUTHOR).getAsString().equals(this.field9951) && !value16.get(TEXT_AUTHOR_2).getAsString().equals(field9982)) {
                                        String text17 = this.operation3454(value16.get(TEXT_HTML).getAsString(), TEXT_CHAT_MSG_TEXT);
                                        String text18 = text17.replaceAll(field9983, "").toLowerCase();
                                        AutoDeliver.NestedType492 value19 = this.operation3461(value4_4.field10075);
                                        if (value19 == null || value4_4.field10078 != AutoDeliver.NestedType495.NICKNAME || !text18.equals(field9984) && !text18.equals(TEXT_OTMENA)) {
                                            if (value4_4.field10078 == AutoDeliver.NestedType495.NICKNAME) {
                                                value4_4.field10076 = text17.replaceAll(field9986, "");
                                                value4_4.field10078 = AutoDeliver.NestedType495.CONFIRM_NICKNAME;
                                                this.operation3460(value4_4.field10074, "\ud83d\udd0e Проверьте данные перед выдачей\n\n\ud83d\udc64 Ник: " + value4_4.field10076 + "\n\ud83d\udce6 Сумма: " + (value19 != null ? value19.units() : 0) + " кк\n\n✅ Всё верно — напишите «Да» или «+»\n✏️ Ошибся в нике — напишите «Нет» или «-»");
                                            } else if (value4_4.field10078 == AutoDeliver.NestedType495.CONFIRM_NICKNAME) {
                                                if (!text18.equals(field9987) && !text18.equals(field9988) && !text17.contains(field9989) && !text17.contains(field9990)) {
                                                    if (text18.equals(field9992) || text18.equals(TEXT_NET) || text17.contains(field9993) || text17.contains(field9994)) {
                                                        value4_4.field10078 = AutoDeliver.NestedType495.NICKNAME;
                                                        this.operation3460(value4_4.field10074, field9995);
                                                    }
                                                } else if (value19 != null && value19.units() > 0) {
                                                    AutoDeliver.NestedType493 value20 = new AutoDeliver.NestedType493();
                                                    value20.field10061 = value4_4.field10076;
                                                    value20.field10062 = value4_4.field10074;
                                                    value20.field10063 = value19.field10073();
                                                    value20.field10064 = value19.units();
                                                    this.field9958.add(value20);
                                                    this.operation3460(value4_4.field10074, "\ud83d\ude80 Данные приняты, начинаю выдачу!\n\n1️⃣ Зайдите на Анархию-" + this.operation3433() + "\n2️⃣ Примите приглашение в клан — оно уже летит вам\n3️⃣ Дождитесь моего сообщения и напишите /clan withdraw all\n\n\ud83d\udce6 К выдаче: " + value19.units() + " кк");
                                                    value4_4.field10078 = AutoDeliver.NestedType495.DELIVERY;
                                                    value4_4.field10079 = System.currentTimeMillis();
                                                } else {
                                                    this.operation3460(value4_4.field10074, field9991);
                                                }
                                            }
                                        } else {
                                            value4_4.field10078 = null;
                                            this.operation3434(value19.field10073());
                                            this.operation3460(value4_4.field10074, field9985);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    protected void onEnable() {
        if (this.field9940.getValue().isBlank()) {
            ChatUtils.operation2021(field9975);
            this.toggle();
        } else {
            this.field9951 = null;
            this.field9955 = null;
            this.field9956 = null;
            this.field9957.clear();
            this.field9958.clear();
            this.field9961 = false;
            this.field9950 = Executors.newSingleThreadScheduledExecutor(value0 -> {
                Thread value1_7 = new Thread(value0, TEXT_DELUXE_FUNPAY_DELIVER);
                value1_7.setDaemon(true);
                return value1_7;
            });
            this.field9950.scheduleWithFixedDelay(this::operation3439, 0L, field9976, TimeUnit.SECONDS);
        }
    }

    private AutoDeliver() {
        this.field9949 = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(field9964)).followRedirects(Redirect.NORMAL).build();
        this.field9953 = new HashMap<>();
        this.field9954 = Integer.toHexString((int) (System.nanoTime() & field9965));
        this.field9957 = new ArrayList<>();
        this.field9958 = new ConcurrentLinkedQueue<>();
        this.field9962 = value1_3 -> {
            if (DELUXE_CLIENT.player != null && DELUXE_CLIENT.world != null && System.currentTimeMillis() - this.field9959 >= field10045) {
                AutoDeliver.NestedType493 value2_6 = this.field9958.peek();
                if (value2_6 != null) {
                    this.field9961 = false;
                    if (value2_6.field10072) {
                        if (DELUXE_CLIENT.currentScreen != null && DELUXE_CLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler value9_4 && DELUXE_CLIENT.currentScreen.getTitle().getString().contains(field10046)) {
                            Inventory value12_2 = value9_4.getInventory();
                            for (int index13 = 0; index13 < value12_2.size(); index13++) {
                                if (value12_2.getStack(index13).getName().getString().contains(field10047)) {
                                    RecoveredType118.operation1675(index13, 0, SlotActionType.PICKUP, true);
                                    DELUXE_CLIENT.player.closeHandledScreen();
                                    this.field9958.poll();
                                    this.field9959 = System.currentTimeMillis();
                                    if (this.field9950 != null) {
                                        this.field9950.execute(() -> this.operation3460(value2_6.field10062, "✅ Готово, валюта у вас — приятной игры!\n\n\ud83d\ude4f Подтвердите заказ и оставьте отзыв, мне это очень поможет:\n\ud83d\udd17 https://funpay.com/orders/" + (value2_6.field10063.startsWith(field10055) ? value2_6.field10063.substring(1) : value2_6.field10063) + "/\n\n\ud83d\udc9b Спасибо за покупку!"));
                                    }
                                    return;
                                }
                            }
                        }
                        if (System.currentTimeMillis() - value2_6.field10067 >= field10048) {
                            value2_6.field10067 = System.currentTimeMillis();
                            this.field9959 = System.currentTimeMillis();
                            DELUXE_CLIENT.player.networkHandler.sendChatCommand("clan kick " + value2_6.field10061);
                        }
                    } else if (this.operation3440() != this.operation3433()) {
                        if (System.currentTimeMillis() - this.field9960 >= field10049) {
                            this.field9960 = System.currentTimeMillis();
                            this.field9959 = System.currentTimeMillis();
                            DELUXE_CLIENT.player.networkHandler.sendChatCommand(this.field9943.getValue().replace(field10050, ""));
                        }
                    } else if (!value2_6.field10068) {
                        if (DELUXE_CLIENT.getNetworkHandler() != null && DELUXE_CLIENT.getNetworkHandler().getPlayerListEntry(value2_6.field10061) != null) {
                            if (System.currentTimeMillis() - value2_6.field10065 >= field10051) {
                                value2_6.field10065 = System.currentTimeMillis();
                                this.field9959 = System.currentTimeMillis();
                                DELUXE_CLIENT.player.networkHandler.sendChatCommand("clan invite " + value2_6.field10061);
                            }
                        }
                    } else if (!value2_6.field10069) {
                        value2_6.field10069 = true;
                        this.field9959 = System.currentTimeMillis();
                        DELUXE_CLIENT.player.networkHandler.sendChatCommand("clan invest " + value2_6.field10064 * field10052);
                    } else if (value2_6.field10070) {
                        if (!value2_6.field10071) {
                            value2_6.field10071 = true;
                            if (this.field9950 != null) {
                                this.field9950.execute(() -> this.operation3460(value2_6.field10062, "\ud83d\udcb0 Права выданы, ваши " + value2_6.field10064 + " кк уже лежат в казне клана!\n\n\ud83d\udce5 Напишите в игровом чате: /clan withdraw all\n\ud83d\udcb5 Деньги упадут вам сразу же\n\n⚡ После вывода я выкину вас из клана — так и задумано"));
                            }
                        }
                    } else {
                        if (DELUXE_CLIENT.currentScreen != null && DELUXE_CLIENT.player.currentScreenHandler instanceof GenericContainerScreenHandler value3_5) {
                            Inventory value10_2 = value3_5.getInventory();
                            int intValue5_3 = -1;
                            int intValue6 = -1;
                            for (int index7 = 0; index7 < value10_2.size(); index7++) {
                                String text8_2 = value10_2.getStack(index7).getName().getString();
                                if (intValue5_3 == -1 && text8_2.toLowerCase().contains(value2_6.field10061.toLowerCase())) {
                                    intValue5_3 = index7;
                                }
                                if (intValue6 == -1 && text8_2.contains(field10053)) {
                                    intValue6 = index7;
                                }
                            }
                            if (intValue5_3 != -1) {
                                RecoveredType118.operation1675(intValue5_3, 0, SlotActionType.QUICK_MOVE, true);
                                DELUXE_CLIENT.player.closeHandledScreen();
                                value2_6.field10070 = true;
                                this.field9959 = System.currentTimeMillis();
                                return;
                            }
                            if (intValue6 != -1) {
                                RecoveredType118.operation1675(intValue6, 0, SlotActionType.PICKUP, true);
                                this.field9959 = System.currentTimeMillis();
                                return;
                            }
                        }
                        if (System.currentTimeMillis() - value2_6.field10066 >= field10054) {
                            value2_6.field10066 = System.currentTimeMillis();
                            this.field9959 = System.currentTimeMillis();
                            DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_CLAN_MENU);
                        }
                    }
                } else if (!this.field9961) {
                    this.field9961 = true;
                    this.field9959 = System.currentTimeMillis();
                    DELUXE_CLIENT.player.networkHandler.sendChatCommand(TEXT_HUB);
                }
            }
        };
        this.field9963 = value1_4 -> {
            if (value1_4.operation1880() && value1_4.getField4685() instanceof GameMessageS2CPacket packet2) {
                String text6_4 = packet2.content().getString().replaceAll(field10042, "").toLowerCase();
                for (AutoDeliver.NestedType493 value5_5 : this.field9958) {
                    if (value5_5.field10061 != null && text6_4.contains(value5_5.field10061.toLowerCase())) {
                        if (text6_4.contains(field10043)) {
                            value5_5.field10068 = true;
                        } else if (text6_4.contains(field10044)) {
                            value5_5.field10072 = true;
                        }
                    }
                }
            }
        };
        this.field9940 = this.addSetting(new RecoveredType213(TEXT_GOLDEN_KEY, field9966, "", 64));
        this.field9941 = this.addSetting(new RecoveredType213(field9967, field9968, "", 16));
        this.field9942 = this.addSetting(new RecoveredType2(field9969, field9970, field9971, 1.0, field9972, 1.0));
        this.field9943 = this.addSetting(new RecoveredType213(field9973, field9974, TEXT_AN305, 16));
    }

    private boolean operation3465() {
        if (this.field9951 != null) {
            return true;
        } else {
            try {
                this.field9953.clear();
                HttpResponse value1_8 = this.field9949.send(HttpRequest.newBuilder(URI.create(field9977)).timeout(Duration.ofSeconds(field9978)).header(TEXT_COOKIE, "golden_key=" + this.field9940.getValue()).GET().build(), BodyHandlers.ofString());
                if (this.operation3454((String) value1_8.body(), TEXT_USER_LINK_NAME).isEmpty()) {
                    return false;
                } else {
                    Matcher value2_7 = field9944.matcher((CharSequence) value1_8.body());
                    if (!value2_7.find()) {
                        return false;
                    } else {
                        JsonObject value3_4 = JsonParser.parseString(this.operation3447(value2_7.group(1))).getAsJsonObject();
                        this.field9951 = value3_4.get(TEXT_USERID).getAsString();
                        this.field9952 = value3_4.get(TEXT_CSRF_TOKEN).getAsString();
                        this.operation3452(value1_8);
                        this.field9955 = null;
                        return true;
                    }
                }
            } catch (Exception exception4) {
                return false;
            }
        }
    }

    @Override
    protected void onDisable() {
        if (this.field9950 != null) {
            this.field9950.shutdownNow();
        }
        this.field9950 = null;
        this.field9958.clear();
    }

    private String operation3466() {
        StringBuilder text1_11 = new StringBuilder(field10021).append(this.field9940.getValue());
        for (String text3_5 : this.field9953.keySet()) {
            text1_11.append(field10022).append(text3_5).append('=').append(this.field9953.get(text3_5));
        }
        return text1_11.toString();
    }

    private void operation3468() {
        ArrayList<AutoDeliver.NestedType492> list1_3 = this.operation3459();
        if (list1_3 != null) {
            ArrayList<AutoDeliver.NestedType492> list2_2 = this.field9956;
            this.field9956 = list1_3;
            if (list2_2 != null) {
                if (this.field9955 != null) {
                    for (AutoDeliver.NestedType492 value7_2 : (Iterable<AutoDeliver.NestedType492>) (Iterable<?>) (list2_2)) {
                        if (!list1_3.stream().anyMatch(value1x_3 -> value1x_3.field10073().equals(value7_2.field10073()))) {
                            this.field9955.stream().filter(value1x_4 -> value1x_4.field10075.equalsIgnoreCase(value7_2.buyerLogin())).filter(value0_2 -> value0_2.field10078 != null).findFirst().ifPresent(value0_3 -> value0_3.field10078 = null);
                        }
                    }
                    for (AutoDeliver.NestedType492 value8_3 : (Iterable<AutoDeliver.NestedType492>) (Iterable<?>) (list1_3)) {
                        if (!this.field9957.contains(value8_3.field10073())) {
                            this.field9957.add(value8_3.field10073());
                            this.field9955.stream().filter(value1x_5 -> value1x_5.field10075.equalsIgnoreCase(value8_3.buyerLogin())).filter(value0_4 -> value0_4.field10078 == null).findFirst().ifPresent(value2x -> {
                                if (value8_3.units() < this.field9942.getValueRestored2128()) {
                                    this.operation3434(value8_3.field10073());
                                    this.operation3460(value2x.field10074, "❌ Минимальный заказ — " + this.field9942.operation2119() + " кк, ваш меньше\n\n\ud83d\udcb8 Средства уже вернулись на ваш баланс FunPay, извините за неудобство!");
                                } else {
                                    this.operation3460(value2x.field10074, "\ud83d\udc4b Привет! На связи автовыдача валюты — cracked by t.me/readysrs\n\n\ud83d\udce6 Ваш заказ: " + value8_3.units() + " кк\n✏️ Напишите ваш игровой ник одним сообщением\n\nℹ️ Передумали? Напишите «Отмена» — сразу вернём средства");
                                    value2x.field10078 = AutoDeliver.NestedType495.NICKNAME;
                                }
                            });
                        }
                    }
                }
            } else {
                for (AutoDeliver.NestedType492 value4_5 : (Iterable<AutoDeliver.NestedType492>) (Iterable<?>) (list1_3)) {
                    this.field9957.add(value4_5.field10073());
                }
            }
        }
    }

    private record NestedType492(String field10073, String buyerLogin, double price, int units) {
    }

    private static final class NestedType493 {

        private String field10061;

        private String field10062;

        private String field10063;

        private int field10064;

        private long field10065;

        private long field10066;

        private long field10067;

        private boolean field10068;

        private boolean field10069;

        private boolean field10070;

        private boolean field10071;

        private boolean field10072;
    }

    private static final class NestedType494 {

        private String field10074;

        private String field10075;

        private String field10076;

        private long field10077;

        private AutoDeliver.NestedType495 field10078;

        private long field10079;
    }

    private static enum NestedType495 {

        NICKNAME, CONFIRM_NICKNAME, DELIVERY
    }
}
