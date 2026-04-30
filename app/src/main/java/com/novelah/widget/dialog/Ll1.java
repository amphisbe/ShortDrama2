package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import com.example.mvvm.utils.AppUtils;
import com.novelah.net.J2KCallBack;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.net.response.GetNovelShareUrlResp;
import com.novelah.page.read.ReadActivity;
import com.novelah.util.LoginUtil;
import com.ruite.ad.views.LoadingDailog;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class Ll1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static boolean f29009IL1Iii;

    public static void I1I(final Activity activity, final String str, final boolean z) {
        if (!f29009IL1Iii && LoginUtil.INSTANCE.isLogin(activity)) {
            LoadingDailog.show(activity, AppUtils.INSTANCE.getString(activity, 2131952574));
            JavaToKotlinNet.INSTANCE.getNovelShareUrlReq(str, new J2KCallBack() { // from class: com.novelah.widget.dialog.Lll丨I11
                @Override // com.novelah.net.J2KCallBack
                public final void backT(Object obj) {
                    Ll1.IL1Iii(activity, str, z, obj);
                }
            });
        }
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m8714IL(final Activity activity, final String str, boolean z) {
        if (!f29009IL1Iii && LoginUtil.INSTANCE.isLogin(activity)) {
            LoadingDailog.show(activity, AppUtils.INSTANCE.getString(activity, 2131952574));
            JavaToKotlinNet.INSTANCE.getNovelShareUrlReq(str, new J2KCallBack() { // from class: com.novelah.widget.dialog.IL1
                @Override // com.novelah.net.J2KCallBack
                public final void backT(Object obj) {
                    Ll1.ILil(activity, str, obj);
                }
            });
        }
    }

    public static /* synthetic */ void IL1Iii(Activity activity, String str, boolean z, Object obj) {
        LoadingDailog.dismiss();
        if (obj == null) {
            LoadingDailog.dismiss();
        } else if (obj instanceof GetNovelShareUrlResp) {
            GetNovelShareUrlResp getNovelShareUrlResp = (GetNovelShareUrlResp) obj;
            new IL1Iii.C0067IL1Iii(activity).iIi1(new ReadActivity.XPOPLifeCallBack()).ILil(new ShareNewDialog(activity, str, getNovelShareUrlResp.getShareContent(), getNovelShareUrlResp.shareContentSelf, getNovelShareUrlResp.originList, z)).show();
        }
    }

    public static /* synthetic */ void ILil(Activity activity, String str, Object obj) {
        LoadingDailog.dismiss();
        if (obj != null && (obj instanceof GetNovelShareUrlResp)) {
            GetNovelShareUrlResp getNovelShareUrlResp = (GetNovelShareUrlResp) obj;
            new IL1Iii.C0067IL1Iii(activity).ILil(new ShareNewDialog(activity, str, getNovelShareUrlResp.getShareContent(), getNovelShareUrlResp.shareContentSelf, getNovelShareUrlResp.originList, "read")).show();
        }
    }
}
