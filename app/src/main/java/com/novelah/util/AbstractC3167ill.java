package com.novelah.util;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.net.Uri;
import androidx.webkit.internal.AssetHelper;
import com.example.mvvm.utils.AppUtils;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.share.Sharer;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.widget.ShareDialog;
import com.novelah.storyon.R$string;
import com.ruite.ad.views.LoadingDailog;
import com.safedk.android.utils.Logger;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.novelah.util.il丨l丨, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class AbstractC3167ill {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static List f28894IL1Iii = new ArrayList();

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* JADX INFO: renamed from: com.novelah.util.il丨l丨$IL1Iii */
    public class IL1Iii implements FacebookCallback {
        @Override // com.facebook.FacebookCallback
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Sharer.Result result) {
            LoadingDailog.dismiss();
        }

        @Override // com.facebook.FacebookCallback
        public void onCancel() {
            LoadingDailog.dismiss();
        }

        @Override // com.facebook.FacebookCallback
        public void onError(FacebookException facebookException) {
            LoadingDailog.dismiss();
        }
    }

    public static void IL1Iii(Activity activity, String str, String str2) {
        if (str == null || str2 == null || activity == null) {
            return;
        }
        switch (str) {
            case "System":
                m8542lLi1LL(activity, str2);
                break;
            case "Telegram":
                m8541iILLL1(activity, str2);
                break;
            case "Copy":
                ILil(activity, str2);
                break;
            case "Line":
                m8538IL(activity, str2);
                break;
            case "Zalo":
                m8543il(activity, str2);
                break;
            case "Facebook":
                I1I(activity, str2);
                break;
            case "Messenger":
                Ilil(activity, str2);
                break;
            case "Twitter":
                m8539IiL(activity, str2);
                break;
            case "Whatsapp":
                m8540L11I(activity, str2);
                break;
        }
    }

    public static void ILil(Activity activity, String str) {
        ((ClipboardManager) activity.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, str));
        ILLIi.ILil(activity, R$string.copy_success);
    }

    public static void Ilil(Activity activity, String str) {
        new com.facebook.share.widget.IL1Iii(activity).show(new ShareLinkContent.Builder().setContentUrl(Uri.parse(str)).build());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m8538IL(Activity activity, String str) {
        try {
            if (!AppUtils.INSTANCE.isAvailable(activity, "jp.naver.line.android")) {
                ILLIi.ILil(activity, R$string.please_install);
                return;
            }
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, new Intent("android.intent.action.VIEW", Uri.parse("line://msg/text/" + URLEncoder.encode(str, "UTF-8"))));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public static void m8539IiL(Activity activity, String str) {
        if (!AppUtils.INSTANCE.isAvailable(activity, "com.twitter.android")) {
            ILLIi.ILil(activity, R$string.please_install);
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/*");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setPackage("com.twitter.android");
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, Intent.createChooser(intent, "Share to"));
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public static void m8540L11I(Activity activity, String str) {
        if (!AppUtils.INSTANCE.isAvailable(activity, "com.whatsapp")) {
            ILLIi.ILil(activity, R$string.please_install);
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/*");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setPackage("com.whatsapp");
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, Intent.createChooser(intent, "Share to"));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m8541iILLL1(Activity activity, String str) {
        try {
            if (!AppUtils.INSTANCE.isAvailable(activity, "org.telegram.messenger")) {
                ILLIi.ILil(activity, R$string.please_install);
                return;
            }
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/*");
            intent.putExtra("android.intent.extra.TEXT", str);
            intent.setPackage("org.telegram.messenger");
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, Intent.createChooser(intent, "Share to"));
            LoadingDailog.dismiss();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m8542lLi1LL(Activity activity, String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
        intent.putExtra("android.intent.extra.SUBJECT", "");
        intent.putExtra("android.intent.extra.TEXT", str);
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, intent);
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public static void m8543il(Activity activity, String str) {
        if (!AppUtils.INSTANCE.isAvailable(activity, "com.zing.zalo")) {
            ILLIi.ILil(activity, R$string.please_install);
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/*");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setPackage("com.zing.zalo");
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, Intent.createChooser(intent, "Share to"));
    }

    public static void I1I(Activity activity, String str) {
        new ShareDialog(activity).registerCallback(CallbackManager.Factory.create(), new IL1Iii());
        ShareDialog.show(activity, new ShareLinkContent.Builder().setContentUrl(Uri.parse(str)).build());
    }
}
