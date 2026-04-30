package com.novelah.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.lxj.xpopup.core.CenterPopupView;
import com.novelah.net.J2KCallBack;
import com.novelah.net.JavaToKotlinNet;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;
import com.novelah.storyon.R$string;
import com.novelah.util.ILLIi;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class AddToCollectDialog extends CenterPopupView implements View.OnClickListener {

    /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
    public IL1Iii f13351IIiI;

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public TextView f13352L11;

    /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
    public TextView f13353LlIl;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public Activity f13354ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public long f13355;

    public interface IL1Iii {
        void ok();
    }

    public AddToCollectDialog(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout.dialog_add_to_collect;
    }

    public AddToCollectDialog(Activity activity, long j, IL1Iii iL1Iii) {
        super(activity);
        this.f13354ill = activity;
        this.f13355 = j;
        this.f13351IIiI = iL1Iii;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final /* synthetic */ void m8642iILLL1(Object obj) {
        if (obj == null) {
            dismiss();
            this.f13351IIiI.ok();
        } else if (obj instanceof String) {
            ILLIi.I1I(this.f13354ill, getResources().getString(R$string.addToMyCollectSuccess));
            dismiss();
            this.f13351IIiI.ok();
        }
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public void m8643lLi1LL() {
        JavaToKotlinNet.INSTANCE.addToCollect(this.f13355 + "", new J2KCallBack() { // from class: com.novelah.widget.dialog.丨il
            @Override // com.novelah.net.J2KCallBack
            public final void backT(Object obj) {
                this.f29033IL1Iii.m8642iILLL1(obj);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != 2131362040) {
            if (id != 2131363261) {
                return;
            }
            m8643lLi1LL();
        } else {
            dismiss();
            this.f13351IIiI.ok();
        }
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public void onCreate() {
        super.onCreate();
        this.f13352L11 = (TextView) findViewById(R$id.cancel_tv);
        this.f13353LlIl = (TextView) findViewById(R$id.ok_tv);
        this.f13352L11.setOnClickListener(this);
        this.f13353LlIl.setOnClickListener(this);
    }
}
