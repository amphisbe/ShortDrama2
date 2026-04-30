package com.novelah.dialog;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.annotation.NonNull;
import com.blankj.utilcode.util.llL1ii;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.lxj.xpopup.core.AttachPopupView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.util.AbstractC0675;
import com.novelah.util.AbstractC3166Lil;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ImportLocalBooksDialog extends AttachPopupView {
    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_import_books_local_layout;
    }

    public ImportLocalBooksDialog(@NonNull Context context) {
        super(context);
    }

    public final /* synthetic */ void ILL(View view) {
        com.novelah.util.llliI.m8554iILLL1(getContext());
        dismiss();
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public final /* synthetic */ void m7438Ll1(View view) {
        String linkurl;
        if (AbstractC3166Lil.I1I(getContext(), "com.read.readtool")) {
            m7439lIiI(getContext(), "com.read.readtool");
        } else {
            if (AbstractC0675.I1I(MainConstant.READ_TOOL_JUMP_URL) != null) {
                linkurl = AbstractC0675.I1I(MainConstant.READ_TOOL_JUMP_URL).getLinkurl();
            } else {
                linkurl = "";
            }
            AppUtils appUtils = AppUtils.INSTANCE;
            if (llL1ii.ILil(linkurl)) {
                linkurl = "https://play.google.com/store/apps/details?id=com.read.readtool";
            }
            appUtils.startBrowserGooglePlay(linkurl, getContext());
        }
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getPopupWidth() {
        return super.getPopupWidth();
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public void m7439lIiI(Context context, String str) {
        try {
            Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, launchIntentForPackage);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        findViewById(R$id.rl_home).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.IL1Iii
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8490ill.ILL(view);
            }
        });
        findViewById(R$id.rl_readtool).setOnClickListener(new View.OnClickListener() { // from class: com.novelah.dialog.ILil
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f8492ill.m7438Ll1(view);
            }
        });
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
    }
}
