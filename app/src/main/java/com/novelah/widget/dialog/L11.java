package com.novelah.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.widget.TextView;
import com.novelah.key.BusKeyKt;
import com.novelah.storyon.R$id;
import com.novelah.storyon.R$layout;

/* JADX INFO: renamed from: com.novelah.widget.dialog.L11丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class L11 extends Dialog {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public String f13488ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public TextView f13489;

    /* JADX INFO: renamed from: com.novelah.widget.dialog.L11丨$IL1Iii */
    public class IL1Iii implements DialogInterface.OnDismissListener {
        public IL1Iii() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            p2691lIii.IL1Iii.IL1Iii(BusKeyKt.Hide_System_Bar).I1I("");
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !isShowing()) {
            return true;
        }
        dismiss();
        return true;
    }

    public L11(Context context, String str, boolean z) {
        super(context, 2132017462);
        this.f13488ill = str;
        IL1Iii(str, z);
    }

    public final void IL1Iii(String str, boolean z) {
        setContentView(R$layout.dialog_view);
        TextView textView = (TextView) findViewById(R$id.tvcontent);
        this.f13489 = textView;
        textView.setText(str);
        setCanceledOnTouchOutside(z);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.alpha = 0.8f;
        getWindow().setAttributes(attributes);
        setCancelable(z);
        setOnDismissListener(new IL1Iii());
    }
}
