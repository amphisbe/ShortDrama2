package com.bytedance.sdk.openadsdk;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.ax.LQ;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class TTDislikeDialogAbstract extends Dialog implements LQ.pFY {
    protected final LQ ax;
    protected String gb;
    private View gq;
    protected List<FilterWord> pFY;

    public TTDislikeDialogAbstract(@NonNull Context context) {
        super(context);
        LQ lq = new LQ();
        this.ax = lq;
        lq.gb(this);
    }

    public abstract ViewGroup.LayoutParams getLayoutParams();

    public abstract View getLayoutView();

    public void destroy() {
        LQ lq = this.ax;
        if (lq != null) {
            lq.gb();
        }
    }

    public LQ getDislikeManager() {
        return this.ax;
    }

    public void onSuggestionSubmit(String str) {
        LQ lq = this.ax;
        if (lq != null) {
            lq.ax(str);
        }
    }

    public void setMaterialMeta(String str, List<FilterWord> list) {
        this.gb = str;
        this.pFY = list;
        this.ax.gb(str);
        this.ax.gb(this.pFY);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.gq = getLayoutView();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        View view = this.gq;
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        }
        setContentView(view, layoutParams);
    }

    public TTDislikeDialogAbstract(@NonNull Context context, int i) {
        super(context, i);
        LQ lq = new LQ();
        this.ax = lq;
        lq.gb(this);
    }
}
