package com.bytedance.sdk.openadsdk.ax;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.bwT;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.utils.Lb;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class gq extends TTDislikeDialogAbstract {
    private gb gq;
    private String jK;

    public interface gb {
        void gb();

        void gb(int i, FilterWord filterWord);

        void pFY();
    }

    public gq(Context context, String str, List<FilterWord> list) {
        super(context, bwT.cHk(context, "tt_dislikeDialog"));
        this.gb = str;
        this.pFY = list;
    }

    private void pFY() {
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.bytedance.sdk.openadsdk.ax.gq.1
            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                if (gq.this.gq != null) {
                    gb unused = gq.this.gq;
                }
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.bytedance.sdk.openadsdk.ax.gq.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (gq.this.gq != null) {
                    gq.this.gq.pFY();
                }
            }
        });
    }

    public void gb(gb gbVar) {
        this.gq = gbVar;
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public View getLayoutView() {
        return new id(getContext(), this.ax, this.pFY);
    }

    public void gb(String str) {
        this.jK = str;
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract
    public ViewGroup.LayoutParams getLayoutParams() {
        return new ViewGroup.LayoutParams(Lb.ax(getContext()) - 120, -2);
    }

    @Override // com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract, android.app.Dialog
    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            setCanceledOnTouchOutside(true);
            setCancelable(true);
            gb();
            pFY();
            setMaterialMeta(this.gb, this.pFY);
        } catch (Throwable unused) {
            dismiss();
        }
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
        } catch (WindowManager.BadTokenException unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.ax.LQ.pFY
    public void gb(int i) {
        FilterWord filterWordPFY;
        if (LQ.ax == i) {
            dismiss();
            return;
        }
        if (LQ.jK == i) {
            gb gbVar = this.gq;
            if (gbVar != null) {
                gbVar.gb();
                return;
            }
            return;
        }
        if (LQ.pFY != i || (filterWordPFY = this.ax.pFY()) == null || LQ.gb.equals(filterWordPFY)) {
            return;
        }
        gb gbVar2 = this.gq;
        if (gbVar2 != null) {
            try {
                gbVar2.gb(0, filterWordPFY);
            } catch (Throwable unused) {
            }
        }
        dismiss();
    }

    private void gb() {
        Window window = getWindow();
        if (window == null || window.getAttributes() == null) {
            return;
        }
        window.getAttributes().windowAnimations = 0;
    }
}
