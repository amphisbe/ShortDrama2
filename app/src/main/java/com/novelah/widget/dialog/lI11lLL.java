package com.novelah.widget.dialog;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.webkit.internal.AssetHelper;
import com.example.mvvm.utils.MainConstant;
import com.facebook.CallbackManager;
import com.facebook.FacebookCallback;
import com.facebook.FacebookException;
import com.facebook.share.Sharer;
import com.facebook.share.model.ShareLinkContent;
import com.facebook.share.widget.ShareDialog;
import com.novelah.net.response.GetShareInfoResponse;
import com.novelah.page.h5.H5Activity;
import com.novelah.util.ILLIi;
import com.ruite.ad.views.LoadingDailog;
import com.safedk.android.utils.Logger;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public class lI11lLL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public Activity f29027IL1Iii;

    public class IL1Iii implements FacebookCallback {
        public IL1Iii() {
        }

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

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m8792IL(String str, String str2) {
    }

    public static GetShareInfoResponse Ilil(List list, String str) {
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            GetShareInfoResponse getShareInfoResponse = (GetShareInfoResponse) it.next();
            if (TextUtils.equals(getShareInfoResponse.getCode(), str)) {
                return getShareInfoResponse;
            }
        }
        return null;
    }

    public void I1I(String str, String str2, String str3, String str4, String str5) {
        if (str5.equals(MainConstant.TWITTER)) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/*");
            intent.putExtra("android.intent.extra.TEXT", str4);
            intent.setPackage("com.twitter.android");
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.f29027IL1Iii, Intent.createChooser(intent, "Share to"));
            LoadingDailog.dismiss();
            return;
        }
        if (str5.equals(MainConstant.WHATSAPP)) {
            Intent intent2 = new Intent("android.intent.action.SEND");
            intent2.setType("text/*");
            intent2.putExtra("android.intent.extra.TEXT", str4);
            intent2.setPackage("com.whatsapp");
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.f29027IL1Iii, Intent.createChooser(intent2, "Share to"));
            LoadingDailog.dismiss();
            return;
        }
        if (str5.equals(MainConstant.FACEBOOK)) {
            new ShareDialog(this.f29027IL1Iii).registerCallback(CallbackManager.Factory.create(), new IL1Iii());
            ShareDialog.show(this.f29027IL1Iii, new ShareLinkContent.Builder().setContentUrl(Uri.parse(str4)).build());
            LoadingDailog.dismiss();
            return;
        }
        if (str5.equals(MainConstant.MESSENGER)) {
            new com.facebook.share.widget.IL1Iii(this.f29027IL1Iii).show(new ShareLinkContent.Builder().setContentUrl(Uri.parse(str4)).build());
            LoadingDailog.dismiss();
            return;
        }
        if (str5.equals(MainConstant.Line)) {
            m8796lLi1LL(str4);
            LoadingDailog.dismiss();
        } else if (str5.equals(MainConstant.Telegram)) {
            m8793IiL(str4);
            LoadingDailog.dismiss();
        } else if (!str5.equals(MainConstant.Zalo)) {
            LoadingDailog.dismiss();
        } else {
            m8794L11I(str4);
            LoadingDailog.dismiss();
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final void m8793IiL(String str) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/*");
            intent.putExtra("android.intent.extra.TEXT", str);
            intent.setPackage("org.telegram.messenger");
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.f29027IL1Iii, Intent.createChooser(intent, "Share to"));
            LoadingDailog.dismiss();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final void m8794L11I(String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/*");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setPackage("com.zing.zalo");
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.f29027IL1Iii, Intent.createChooser(intent, "Share to"));
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public void m8795iILLL1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
        intent.putExtra("android.intent.extra.SUBJECT", str);
        intent.putExtra("android.intent.extra.TEXT", str4);
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.f29027IL1Iii, intent);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final void m8796lLi1LL(String str) {
        try {
            safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(this.f29027IL1Iii, new Intent("android.intent.action.VIEW", Uri.parse("line://msg/text/" + URLEncoder.encode(str, "UTF-8"))));
        } catch (Exception unused) {
        }
    }

    public lI11lLL(Activity activity) {
        this.f29027IL1Iii = activity;
    }

    public void IL1Iii(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        str5.getClass();
        switch (str5) {
            case "0":
                ILLIi.I1I(this.f29027IL1Iii, str6);
                break;
            case "1":
                if (!TextUtils.isEmpty(str7)) {
                    H5Activity.INSTANCE.open(this.f29027IL1Iii, str7);
                    break;
                }
                break;
            case "4":
                LoadingDailog.show(this.f29027IL1Iii, 2131952574);
                I1I(str, str2, str3, str4, str8);
                break;
            case "5":
                m8792IL(str4, str7);
                break;
            case "6":
                m8795iILLL1(str, str2, str3, str4, "", str5, str6, str7);
                break;
        }
    }

    public void ILil(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        str5.getClass();
        switch (str5) {
            case "0":
                ILLIi.I1I(this.f29027IL1Iii, str6);
                break;
            case "1":
                if (!TextUtils.isEmpty(str7)) {
                    H5Activity.INSTANCE.open(this.f29027IL1Iii, str7);
                    break;
                }
                break;
            case "4":
                LoadingDailog.show(this.f29027IL1Iii, 2131952574);
                I1I(str, str2, str3, str4, str8);
                break;
            case "5":
                m8792IL(str4, str7);
                break;
            case "6":
                m8795iILLL1(str, str2, str3, str4, "", str5, str6, str7);
                break;
        }
    }
}
