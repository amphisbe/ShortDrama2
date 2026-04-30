package com.novelah.util;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.ClipboardManager;
import android.text.TextUtils;
import androidx.room.RoomMasterTable;
import com.example.mvvm.mmkv.MMKVUtils;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.novelah.key.AppConstant;
import com.novelah.key.BusKeyKt;
import com.novelah.net.response.MessageExtra;
import com.novelah.page.author.AuthorActivity;
import com.novelah.page.common.HomeMoreActivity;
import com.novelah.page.grabPoints.GrabPointsActivity;
import com.novelah.page.h5.H5Activity;
import com.novelah.page.h5.H5ActivityOrientationUser;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.login.GoogleFacebook;
import com.novelah.page.me.UserInfoActivity;
import com.novelah.page.message.MessageAndNoticeActivity;
import com.novelah.page.novelDetail.NovelCommentActivity;
import com.novelah.page.novelDetail.NovelDetailActivity;
import com.novelah.page.offer.OfferActivity;
import com.novelah.page.redeemVip.RedeemVipActivity;
import com.novelah.page.reserveTomorrow.ReserveTomorrowActivity;
import com.novelah.page.video.VideoActivity;
import com.novelah.page.wordCollectTask.WordCollectTaskActivity;
import com.novelah.page.wordCollectTask.record.CardRecordActivity;
import com.novelah.storyon.R$string;
import com.novelah.widget.dialog.UnSupportCountyDialog;
import com.safedk.android.utils.Logger;
import com.smartdigimkt.b0.a;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class llliI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static int f28897IL1Iii = 1555;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Intent ILil(Context context, String str, String str2, String str3) {
        MessageExtra messageExtra;
        byte b;
        Context context2 = context;
        com.google.gson.I1I i1i = new com.google.gson.I1I();
        str.getClass();
        byte b2 = -1;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    b2 = 0;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    b2 = 1;
                }
                break;
            case 53:
                if (str.equals("5")) {
                    b = 2;
                    b2 = b;
                }
                break;
            case 55:
                if (str.equals("7")) {
                    b2 = 3;
                }
                break;
            case 1567:
                if (str.equals("10")) {
                    b2 = 4;
                }
                break;
            case 1568:
                if (str.equals("11")) {
                    b = 5;
                    b2 = b;
                }
                break;
            case 1569:
                if (str.equals("12")) {
                    b = 6;
                    b2 = b;
                }
                break;
            case 1570:
                if (str.equals("13")) {
                    b = 7;
                    b2 = b;
                }
                break;
            case 1571:
                if (str.equals("14")) {
                    b = 8;
                    b2 = b;
                }
                break;
            case 1572:
                if (str.equals("15")) {
                    b = 9;
                    b2 = b;
                }
                break;
            case 1573:
                if (str.equals("16")) {
                    b = 10;
                    b2 = b;
                }
                break;
            case 1574:
                if (str.equals("17")) {
                    b = 11;
                    b2 = b;
                }
                break;
            case 1576:
                if (str.equals("19")) {
                    b = 12;
                    b2 = b;
                }
                break;
            case 1598:
                if (str.equals("20")) {
                    b = 13;
                    b2 = b;
                }
                break;
            case 1600:
                if (str.equals("22")) {
                    b = 14;
                    b2 = b;
                }
                break;
            case 1603:
                if (str.equals("25")) {
                    b = 15;
                    b2 = b;
                }
                break;
            case 1604:
                if (str.equals("26")) {
                    b = 16;
                    b2 = b;
                }
                break;
            case 1606:
                if (str.equals("28")) {
                    b = 17;
                    b2 = b;
                }
                break;
            case 1607:
                if (str.equals("29")) {
                    b = 18;
                    b2 = b;
                }
                break;
            case 1629:
                if (str.equals("30")) {
                    b = 19;
                    b2 = b;
                }
                break;
            case 1630:
                if (str.equals("31")) {
                    b = 20;
                    b2 = b;
                }
                break;
            case 1631:
                if (str.equals("32")) {
                    b = 21;
                    b2 = b;
                }
                break;
            case 1632:
                if (str.equals("33")) {
                    b = 22;
                    b2 = b;
                }
                break;
            case 1633:
                if (str.equals("34")) {
                    b = 23;
                    b2 = b;
                }
                break;
            case 1637:
                if (str.equals("38")) {
                    b = 24;
                    b2 = b;
                }
                break;
            case 1660:
                if (str.equals("40")) {
                    b = 25;
                    b2 = b;
                }
                break;
            case 1662:
                if (str.equals(RoomMasterTable.DEFAULT_ID)) {
                    b = 26;
                    b2 = b;
                }
                break;
            case 1663:
                if (str.equals("43")) {
                    b = 27;
                    b2 = b;
                }
                break;
            case 1668:
                if (str.equals("48")) {
                    b = 28;
                    b2 = b;
                }
                break;
            case 1692:
                if (str.equals("51")) {
                    b = 29;
                    b2 = b;
                }
                break;
            case 1693:
                if (str.equals("52")) {
                    b = 30;
                    b2 = b;
                }
                break;
        }
        switch (b2) {
            case 0:
                if (str2 == null || str2.isEmpty()) {
                    return HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City);
                }
                try {
                    return IL1Iii(str2);
                } catch (Exception unused) {
                    return HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City);
                }
            case 1:
            case 25:
                return H5Activity.INSTANCE.getIntent(context2, str2, MainConstant.INTERNAL_JUMP);
            case 2:
                I1I(context2);
            case 3:
                return HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City);
            case 4:
                return H5Activity.INSTANCE.getIntent(context2, AbstractC0675.ILil(MainConstant.APP_H5_SHOURUMINGXI) + "chooseType=1&", MainConstant.APP_H5_SHOURUMINGXI);
            case 5:
                return H5Activity.INSTANCE.getIntent(context2, AbstractC0675.ILil(MainConstant.APP_H5_SHOURUMINGXI), MainConstant.APP_H5_SHOURUMINGXI);
            case 6:
                return H5Activity.INSTANCE.getIntent(context2, AbstractC0675.ILil(MainConstant.APP_H5_INVITEFRIEND));
            case 7:
                return HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Invite);
            case 8:
                return H5Activity.INSTANCE.getIntent(context2, AbstractC0675.ILil(MainConstant.APP_H5_LUCKY_WHEEL), MainConstant.APP_H5_LUCKY_WHEEL);
            case 9:
                return MessageAndNoticeActivity.INSTANCE.getIntent(context2, 0);
            case 10:
                return !com.example.mvvm.utils.Lil.m4426IL().isEmpty() ? HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Invite_Task) : HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City);
            case 11:
                return !com.example.mvvm.utils.Lil.m4426IL().isEmpty() ? OfferActivity.INSTANCE.getIntent(context2, 1) : HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City);
            case 12:
                try {
                    MessageExtra messageExtra2 = (MessageExtra) i1i.m6853Ll1(str3, MessageExtra.class);
                    return (messageExtra2 == null || TextUtils.isEmpty(messageExtra2.getArticleid())) ? HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City) : m8551IL(context2, messageExtra2.getArticleid());
                } catch (Exception unused2) {
                    return HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City);
                }
            case 13:
                return MessageAndNoticeActivity.INSTANCE.getIntent(context2, 1);
            case 14:
                return !com.example.mvvm.utils.Lil.m4426IL().isEmpty() ? UserInfoActivity.INSTANCE.getIntent(context2) : HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City);
            case 15:
                return !com.example.mvvm.utils.Lil.m4426IL().isEmpty() ? OfferActivity.INSTANCE.getIntent(context2, 3) : HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City);
            case 16:
                p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Move_To_Tab_0).I1I("");
                return HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Flow);
            case 17:
                return H5Activity.INSTANCE.getIntent(context2, AbstractC0675.ILil(MainConstant.CASH_OUT_RECORD));
            case 18:
                MessageExtra messageExtra3 = (MessageExtra) i1i.m6853Ll1(str3, MessageExtra.class);
                return (messageExtra3 == null || TextUtils.isEmpty(messageExtra3.getNovelId())) ? HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City) : NovelCommentActivity.INSTANCE.getIntent(context2, messageExtra3.getNovelId());
            case 19:
                p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Move_To_Tab_0).I1I("");
                return HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Flow);
            case 20:
                MessageExtra messageExtra4 = (MessageExtra) i1i.m6853Ll1(str3, MessageExtra.class);
                return (messageExtra4 == null || TextUtils.isEmpty(messageExtra4.getAuthorId())) ? HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City) : AuthorActivity.INSTANCE.getIntent(context2, messageExtra4.getAuthorId());
            case 21:
                return !com.example.mvvm.utils.Lil.m4426IL().isEmpty() ? OfferActivity.INSTANCE.getIntent(context2, 4) : HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City);
            case 22:
                if (!com.example.mvvm.utils.Lil.m4426IL().isEmpty()) {
                    return WordCollectTaskActivity.INSTANCE.getIntent(context2);
                }
            case 23:
                if (!com.example.mvvm.utils.Lil.m4426IL().isEmpty() && (messageExtra = (MessageExtra) i1i.m6853Ll1(str3, MessageExtra.class)) != null && !TextUtils.isEmpty(messageExtra.getArticleid())) {
                    return CardRecordActivity.ILL(context2, messageExtra.getArticleid());
                }
            case 24:
                return H5Activity.INSTANCE.getIntent(context2, AbstractC0675.ILil(MainConstant.SHIWAN_TOP_LIST));
            case 26:
                if (!com.example.mvvm.utils.Lil.m4426IL().isEmpty() && !TextUtils.isEmpty(str2)) {
                    return H5Activity.INSTANCE.getIntent(context2, str2.replace("{gaid}", MMKVUtils.INSTANCE.getString(MainConstant.GOOGLEADID, "")), MainConstant.Dont_Add_Param, true, false);
                }
            case 27:
                if (!com.example.mvvm.utils.Lil.m4426IL().isEmpty() && !TextUtils.isEmpty(str2)) {
                    return H5Activity.INSTANCE.getIntent(context, str2.replace("{gaid}", MMKVUtils.INSTANCE.getString(MainConstant.GOOGLEADID, "")).replace("{custom_user_id}", com.example.mvvm.utils.Lil.m4426IL()), MainConstant.Dont_Add_Param, true, false);
                }
                context2 = context;
                break;
            case 28:
                try {
                    MessageExtra messageExtra5 = (MessageExtra) i1i.m6853Ll1(str3, MessageExtra.class);
                    return (messageExtra5 == null || messageExtra5.getPlayletId() == 0) ? HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City) : VideoActivity.INSTANCE.getIntent(context2, messageExtra5.getPlayletId());
                } catch (Exception unused3) {
                    return HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City);
                }
            case 29:
                return !com.example.mvvm.utils.Lil.m4426IL().isEmpty() ? ReserveTomorrowActivity.INSTANCE.getIntent(context2) : HomeMoreActivity.INSTANCE.getIntent(context2, GoogleFacebook.class.getName());
            case 30:
                return !com.example.mvvm.utils.Lil.m4426IL().isEmpty() ? GrabPointsActivity.INSTANCE.getIntent(context2) : HomeMoreActivity.INSTANCE.getIntent(context2, GoogleFacebook.class.getName());
            default:
                return HomeActivity.INSTANCE.getIntent(context2, HomeActivity.Tab_Book_City);
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m8555lLi1LL(Activity activity, String str, String str2) {
        if (str == null) {
            return;
        }
        switch (str) {
            case "1":
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, IL1Iii(str2));
                break;
            case "2":
                safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, H5Activity.INSTANCE.getIntent(activity, str2), f28897IL1Iii);
                break;
            case "3":
                safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, HomeActivity.INSTANCE.getIntent(activity, HomeActivity.Tab_Book_City));
                break;
            case "4":
                Ilil(MMKVUtils.INSTANCE.getString(MainConstant.WECHAT_BUSINESS, ""), activity);
                break;
            case "5":
                String string = MMKVUtils.INSTANCE.getString(MainConstant.WHATSAPP_BUSINESS, "");
                if (!AbstractC3166Lil.I1I(activity, "com.whatsapp")) {
                    ILLIi.ILil(activity, R$string.not_installed_whatsapp);
                    break;
                } else {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse("whatsapp://send?text= &phone=" + string));
                    safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent);
                    break;
                }
                break;
            case "6":
                safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, H5Activity.INSTANCE.getIntent(activity, str2, MainConstant.Dont_Add_Param, true, true), f28897IL1Iii);
                break;
            case "7":
                safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, H5ActivityOrientationUser.INSTANCE.getIntent(activity, str2), f28897IL1Iii);
                break;
            case "8":
                safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, H5ActivityOrientationUser.INSTANCE.getIntent((Context) activity, str2, MainConstant.Dont_Add_Param, true), f28897IL1Iii);
                break;
            case "10":
                if (LoginUtil.INSTANCE.isLogin(activity)) {
                    WordCollectTaskActivity.INSTANCE.open(activity);
                    break;
                }
                break;
            case "11":
                try {
                    NovelDetailActivity.INSTANCE.open(activity, str2);
                    break;
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static Intent I1I(Context context) {
        return MMKVUtils.INSTANCE.getInt(AppConstant.ALLOW_EXCHANGE, 0) == 1 ? H5Activity.INSTANCE.getIntent(context, AbstractC0675.ILil(MainConstant.APP_H5_WOYAODUIHUAN), MainConstant.APP_H5_WOYAODUIHUAN) : new Intent(context, (Class<?>) RedeemVipActivity.class);
    }

    public static Intent IL1Iii(String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        return intent;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static Intent m8551IL(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) NovelDetailActivity.class);
        intent.putExtra("novelId", str);
        return intent;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m8552IiL(Context context) {
        if (context != null) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, HomeActivity.INSTANCE.getIntent(context, HomeActivity.Tab_Invite_Task));
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m8553L11I(Context context, String str, String str2, String str3) {
        try {
            if ("49".equals(str)) {
                if (!(MMKVUtils.INSTANCE.getInt(AppConstant.APP_CONFIG_SHORT_VIDEO_TAB, 0) == 1) && (context instanceof Activity)) {
                    UnSupportCountyDialog.INSTANCE.open((Activity) context);
                    return;
                }
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, ILil(context, str, str2, str3));
        } catch (Exception e) {
            if ("1".equals(str)) {
                AppUtils.INSTANCE.startBrowser(str2, context);
            } else {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m8554iILLL1(Context context) {
        if (context != null) {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, HomeActivity.INSTANCE.getIntent(context, HomeActivity.Tab_Book_City));
        }
    }

    public static void Ilil(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        ((ClipboardManager) context.getSystemService("clipboard")).setText(str.trim());
        ILLIi.ILil(context, R$string.wechat_id_copied_successfully);
        if (AppUtils.INSTANCE.isAvailable(context, a.G1)) {
            Intent intent = new Intent("android.intent.action.MAIN");
            ComponentName componentName = new ComponentName(a.G1, "com.tencent.mm.ui.LauncherUI");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.addFlags(268435456);
            intent.setComponent(componentName);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
            return;
        }
        ILLIi.ILil(context, R$string.not_installed_wechat);
    }
}
