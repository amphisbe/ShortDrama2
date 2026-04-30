package com.novelah.widget.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class I1IILIIL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public boolean f28981I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public i1lL1l f28982IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public Activity f28983ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Button f28984Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public boolean f13444IL = false;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String f13445IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public TextView f13446L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public View f13447iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Button f13448lLi1LL;

    public class IL1Iii implements DialogInterface.OnDismissListener {
        public IL1Iii() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            I1IILIIL.this.f28981I1I = false;
        }
    }

    public Button I1I() {
        if (this.f13448lLi1LL == null) {
            this.f13448lLi1LL = (Button) this.f13447iILLL1.findViewById(R$id.button_meesagedialog_cancel);
        }
        return this.f13448lLi1LL;
    }

    public void ILL() {
        try {
            Activity activity = this.f28983ILil;
            if (activity != null && !activity.isDestroyed() && !this.f28983ILil.isFinishing()) {
                m8696IL().show();
                this.f28981I1I = true;
            }
        } catch (Exception unused) {
        }
    }

    public void ILil() {
        try {
            if (this.f28981I1I) {
                m8696IL().dismiss();
            }
            this.f28981I1I = false;
        } catch (Exception unused) {
        }
    }

    public TextView Ilil() {
        if (this.f13446L11I == null) {
            this.f13446L11I = (TextView) this.f13447iILLL1.findViewById(R$id.textView_messagedialog_message);
        }
        return this.f13446L11I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Dialog m8696IL() {
        return this.f28982IL1Iii;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public void m8698L11I(String str) {
        this.f13445IiL = str;
        TextView textView = (TextView) this.f13447iILLL1.findViewById(R$id.textView_messagedialog_title);
        textView.setText(str);
        if (TextUtils.isEmpty(str)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final void m8699iILLL1() {
        i1lL1l i1ll1l = new i1lL1l(this.f28983ILil, 2132018511);
        this.f28982IL1Iii = i1ll1l;
        WindowManager.LayoutParams attributes = i1ll1l.getWindow().getAttributes();
        attributes.width = -1;
        attributes.horizontalWeight = 1.0f;
        this.f28982IL1Iii.addContentView(this.f13447iILLL1, attributes);
        this.f28982IL1Iii.setOnDismissListener(new IL1Iii());
        this.f28981I1I = false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Button m8700lLi1LL() {
        if (this.f28984Ilil == null) {
            this.f28984Ilil = (Button) this.f13447iILLL1.findViewById(R$id.button_meesagedialog_ok);
        }
        return this.f28984Ilil;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public void m8701il(View view) {
        WindowManager.LayoutParams attributes = this.f28982IL1Iii.getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.horizontalWeight = 1.0f;
        m8696IL().getWindow().getAttributes().horizontalWeight = 1.0f;
        m8696IL().setContentView(view, attributes);
        this.f13447iILLL1 = view;
        this.f28981I1I = false;
    }

    public I1IILIIL(Activity activity) {
        this.f28983ILil = activity;
        this.f13447iILLL1 = LayoutInflater.from(activity).inflate(R$layout.uicomp_message_dialog, (ViewGroup) null);
        m8699iILLL1();
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public void m8697IiL(boolean z) {
        m8696IL().setCancelable(z);
    }
}
