package com.bytedance.sdk.openadsdk.ax;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.component.utils.CJb;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.ax.Rct;
import com.bytedance.sdk.openadsdk.ax.gq;
import com.bytedance.sdk.openadsdk.core.OR;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class ax implements OR {
    private gq ax;
    public Rct gb;
    private boolean gq;
    private OR.gb jK;
    private final Context pFY;

    private void gb(String str, List<FilterWord> list, String str2, bwT bwt) {
        this.ax = new gq(this.pFY, str, list);
        Rct rct = new Rct(this.pFY, this.ax.getDislikeManager());
        this.gb = rct;
        rct.gb(str2, bwt);
        this.gb.gb(new Rct.gb() { // from class: com.bytedance.sdk.openadsdk.ax.ax.1
            @Override // com.bytedance.sdk.openadsdk.ax.Rct.gb
            public void gb() {
            }

            @Override // com.bytedance.sdk.openadsdk.ax.Rct.gb
            public void ax() {
                ax.this.gb();
            }

            @Override // com.bytedance.sdk.openadsdk.ax.Rct.gb
            public void gb(int i, FilterWord filterWord, String str3) {
                ax.this.ax.onSuggestionSubmit(str3);
                ax.this.gb();
            }

            @Override // com.bytedance.sdk.openadsdk.ax.Rct.gb
            public void pFY() {
                ax.this.gb();
            }
        });
        this.ax.gb(new gq.gb() { // from class: com.bytedance.sdk.openadsdk.ax.ax.2
            @Override // com.bytedance.sdk.openadsdk.ax.gq.gb
            public void gb() {
                ax.this.gb(true);
                if (ax.this.ax != null && ax.this.ax.isShowing()) {
                    ax.this.ax.hide();
                }
                ax.this.gq();
            }

            @Override // com.bytedance.sdk.openadsdk.ax.gq.gb
            public void pFY() {
                try {
                    if (ax.this.jK != null) {
                        ax.this.jK.gb();
                    }
                } catch (Throwable th) {
                    CJb.gb("TTAdDislikeImpl", "dislike callback cancel error: ", th);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ax.gq.gb
            public void gb(int i, FilterWord filterWord) {
                try {
                    if (!filterWord.hasSecondOptions() && ax.this.jK != null) {
                        ax.this.jK.gb(i, filterWord.getName());
                    }
                    filterWord.getName();
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gq() {
        Context context = this.pFY;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.gb.isShowing()) {
            return;
        }
        this.gb.show();
    }

    public boolean ax() {
        return this.gq;
    }

    @Override // com.bytedance.sdk.openadsdk.core.OR
    public void pFY() {
        gq gqVar = this.ax;
        if (gqVar != null) {
            gqVar.destroy();
        }
    }

    public ax(Context context, String str, List<FilterWord> list, String str2, bwT bwt) {
        this.pFY = context;
        gb(str, list, str2, bwt);
    }

    @Override // com.bytedance.sdk.openadsdk.core.OR
    public void gb() {
        Context context = this.pFY;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.ax.isShowing()) {
            return;
        }
        this.ax.show();
    }

    @Override // com.bytedance.sdk.openadsdk.core.OR
    public void gb(OR.gb gbVar) {
        this.jK = gbVar;
    }

    public void gb(String str) {
        gq gqVar = this.ax;
        if (gqVar != null) {
            gqVar.gb(str);
        }
    }

    public void gb(boolean z) {
        this.gq = z;
    }
}
