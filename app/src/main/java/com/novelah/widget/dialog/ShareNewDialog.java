package com.novelah.widget.dialog;

import LlIILI.IL1Iii;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.example.mvvm.utils.AppUtils;
import com.example.mvvm.utils.MainConstant;
import com.google.android.gms.common.util.CollectionUtils;
import com.lxj.xpopup.core.BasePopupView;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.App;
import com.novelah.net.response.GetNovelShareUrlResp;
import com.novelah.page.home.HomeActivity;
import com.novelah.page.read.ReadSettingUtil;
import com.novelah.storyon.R$drawable;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.AbstractC3167ill;
import com.novelah.util.AbstractC3169il;
import com.safedk.android.utils.Logger;
import java.util.List;
import p025I.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ShareNewDialog extends CenterPopupView {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public boolean f13584IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public String f13585L11;

    /* JADX INFO: renamed from: LLL, reason: collision with root package name */
    public String f29023LLL;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public List f13586LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13587ill;

    /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
    public String f13588lliiI1;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public String f13589;

    public class IL1Iii implements View.OnClickListener {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final /* synthetic */ CheckBox f13590ill;

        public IL1Iii(CheckBox checkBox) {
            this.f13590ill = checkBox;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f13590ill.setChecked(!r2.isChecked());
            App.INSTANCE.setShowShare(this.f13590ill.isChecked());
        }
    }

    public ShareNewDialog(Activity activity, String str, String str2, String str3, List list, boolean z) {
        super(activity);
        this.f13587ill = activity;
        this.f13589 = str2;
        this.f13585L11 = str3;
        this.f13586LlIl = list;
        this.f29023LLL = str;
        this.f13584IIiI = z;
    }

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_share_new;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public /* synthetic */ void m8768L11I(View view) {
        Activity activity = this.f13587ill;
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, HomeActivity.INSTANCE.getIntent(activity, HomeActivity.Tab_Invite));
        dismiss();
    }

    private void copy() {
        if (App.INSTANCE.getShowShare()) {
            return;
        }
        new IL1Iii.C0067IL1Iii(this.f13587ill).ILil(new CopyDialog(this.f13587ill)).show();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public BasePopupView show() {
        Activity activity = this.f13587ill;
        if (activity == null) {
            return null;
        }
        if (androidx.activity.Ll1.IL1Iii(activity)) {
            Activity activity2 = this.f13587ill;
            if (activity2.isDestroyed() || activity2.isFinishing()) {
                return null;
            }
        }
        return super.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public /* synthetic */ void m8767IiL(View view) {
        dismiss();
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        TextView textView = (TextView) findViewById(R$id.tv_title);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R$id.rl_container);
        LinearLayout linearLayout = (LinearLayout) findViewById(R$id.ll_content);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R$id.ll_checkbox);
        TextView textView2 = (TextView) findViewById(R$id.tv_share_content);
        TextView textView3 = (TextView) findViewById(R$id.tv_share_type);
        TextView textView4 = (TextView) findViewById(R$id.tv_checkbox);
        TextView textView5 = (TextView) findViewById(R$id.tv_share_explain);
        CheckBox checkBox = (CheckBox) findViewById(R$id.iv_checkbox);
        RecyclerView recyclerView = (RecyclerView) findViewById(R$id.recycler_view);
        ShareAdapter shareAdapter = new ShareAdapter(this.f13586LlIl, this.f13589, this.f13587ill);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f13587ill, 0, false));
        recyclerView.setAdapter(shareAdapter);
        ImageView imageView = (ImageView) findViewById(R$id.iv_close_dialog);
        View viewFindViewById = findViewById(R$id.v);
        View viewFindViewById2 = findViewById(R$id.v1);
        if (!ReadSettingUtil.INSTANCE.isDay() && TextUtils.isEmpty(this.f13588lliiI1)) {
            relativeLayout.setBackgroundResource(R$drawable.bg_dialog_share_new2);
            linearLayout.setBackgroundResource(R$drawable.bg_share_new2);
            viewFindViewById.setBackgroundColor(Color.parseColor("#555555"));
            viewFindViewById2.setBackgroundColor(Color.parseColor("#555555"));
            textView.setTextColor(Color.parseColor("#ACACAC"));
            textView.setTextColor(Color.parseColor("#9F9E9E"));
            textView2.setTextColor(Color.parseColor("#999999"));
            textView3.setTextColor(Color.parseColor("#888888"));
            textView4.setTextColor(Color.parseColor("#666666"));
            textView5.setTextColor(Color.parseColor("#ACACAC"));
            checkBox.setBackgroundResource(2131231415);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.novelah.widget.dialog.LIiiILi
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13496ill.m8767IiL(view);
            }
        });
        AppUtils appUtils = AppUtils.INSTANCE;
        com.novelah.util.LLL.IL1Iii(this.f13587ill, textView5, appUtils.getString(this.f13587ill, R$string.Share_books_with_friends), appUtils.getString(this.f13587ill, R$string.Share_books_with_friends2), new View.OnClickListener() { // from class: com.novelah.widget.dialog.lIlIl
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f13635ill.m8768L11I(view);
            }
        });
        linearLayout2.setOnClickListener(new IL1Iii(checkBox));
        textView2.setText(this.f13589);
        shareAdapter.setOnItemClickListener(new IiL() { // from class: com.novelah.widget.dialog.丨iI丨Ii丨1
            @Override // p025I.IiL
            public final void IL1Iii(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                this.f29032IL1Iii.m8771il(baseQuickAdapter, view, i);
            }
        });
        if (this.f13584IIiI) {
            linearLayout2.setVisibility(0);
        } else {
            linearLayout2.setVisibility(8);
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onDismiss() {
        super.onDismiss();
        Ll1.f29009IL1Iii = false;
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onShow() {
        super.onShow();
        Ll1.f29009IL1Iii = true;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final /* synthetic */ void m8771il(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (!AbstractC3169il.I1I(view.getId()) && !CollectionUtils.isEmpty(this.f13586LlIl)) {
            try {
                if (MainConstant.COPY.equals(((GetNovelShareUrlResp.Origin) this.f13586LlIl.get(i)).originCode)) {
                    copy();
                    AbstractC3167ill.IL1Iii(this.f13587ill, ((GetNovelShareUrlResp.Origin) this.f13586LlIl.get(i)).originCode, this.f13589);
                } else if (!MainConstant.WHATSAPP.equals(((GetNovelShareUrlResp.Origin) this.f13586LlIl.get(i)).originCode) && !MainConstant.Line.equals(((GetNovelShareUrlResp.Origin) this.f13586LlIl.get(i)).originCode) && !MainConstant.Telegram.equals(((GetNovelShareUrlResp.Origin) this.f13586LlIl.get(i)).originCode)) {
                    AbstractC3167ill.IL1Iii(this.f13587ill, ((GetNovelShareUrlResp.Origin) this.f13586LlIl.get(i)).originCode, this.f13589);
                } else {
                    AbstractC3167ill.IL1Iii(this.f13587ill, ((GetNovelShareUrlResp.Origin) this.f13586LlIl.get(i)).originCode, this.f13585L11);
                }
                dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public ShareNewDialog(Activity activity, String str, String str2, String str3, List list, String str4) {
        super(activity);
        this.f13587ill = activity;
        this.f13589 = str2;
        this.f13585L11 = str3;
        this.f13586LlIl = list;
        this.f13584IIiI = false;
        this.f13588lliiI1 = str4;
        this.f29023LLL = str;
    }
}
