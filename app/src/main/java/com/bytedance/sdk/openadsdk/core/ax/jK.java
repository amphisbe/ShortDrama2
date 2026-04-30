package com.bytedance.sdk.openadsdk.core.ax;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.bytedance.sdk.openadsdk.core.ax.cHk;
import com.bytedance.sdk.openadsdk.core.model.ED;
import com.bytedance.sdk.openadsdk.utils.Lb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class jK {
    private final View.OnAttachStateChangeListener Czi;
    private final cHk.gb Ofk;
    private final cHk.pFY cHk;
    private ED gb;
    private cHk pFY;
    private List<gb> ax = new ArrayList();
    private final String gq = "BannerSwiperManager";
    private int jK = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        cHk chk;
        ED ed = this.gb;
        if (ed != null && ed.pFY() == 1 && (chk = this.pFY) != null) {
            chk.cHk();
        }
        if (this.jK >= 0) {
            pFY(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gq() {
        cHk chk;
        ED ed = this.gb;
        if (ed != null && ed.pFY() == 1 && (chk = this.pFY) != null) {
            chk.jK();
        }
        int i = this.jK;
        if (i >= 0) {
            gb(i);
            pFY(this.jK);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void jK() {
        if (this.gb == null) {
            this.gb = new ED();
        }
        this.pFY.gb(TextUtils.equals(this.gb.gb(), "vertical") ? 1 : 0).gb(TtmlNode.TEXT_EMPHASIS_MARK_DOT).ax(false).gq(this.gb.gq() == 1).gb(this.gb.pFY() == 1).ax(this.gb.id()).jK(this.gb.LQ() == 1).gq(this.gb.Ofk()).pFY(this.gb.ax() == 1).Ofk(this.gb.jK()).id(this.gb.cHk()).Czi(this.gb.Czi());
        this.pFY.setOnPageChangeListener(new com.bytedance.adsdk.ugeno.cHk.ax() { // from class: com.bytedance.sdk.openadsdk.core.ax.jK.4
            @Override // com.bytedance.adsdk.ugeno.cHk.ax
            public void gb(boolean z, int i, float f, int i2) {
            }

            @Override // com.bytedance.adsdk.ugeno.cHk.ax
            public void gb(boolean z, int i, int i2, boolean z2, boolean z3) {
                jK.this.ax(i);
                jK.this.jK = i;
                jK.this.gb(i);
                jK.this.pFY(i);
            }

            @Override // com.bytedance.adsdk.ugeno.cHk.ax
            public void gb(boolean z, int i) {
                if (i == 1 || i == 2) {
                    jK.this.pFY(-1);
                } else if (i == 0) {
                    jK jKVar = jK.this;
                    jKVar.gb(jKVar.jK);
                }
            }
        });
        pFY(this.ax);
        this.pFY.ax();
    }

    public jK(ED ed, Context context, int i, int i2) {
        cHk.pFY pfy = new cHk.pFY() { // from class: com.bytedance.sdk.openadsdk.core.ax.jK.1
            @Override // com.bytedance.sdk.openadsdk.core.ax.cHk.pFY
            public void gb(boolean z) {
                try {
                    if (z) {
                        jK.this.gq();
                    } else {
                        jK.this.ax();
                    }
                } catch (Throwable unused) {
                }
            }
        };
        this.cHk = pfy;
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.ax.jK.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                jK.this.jK();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (jK.this.ax != null && !jK.this.ax.isEmpty()) {
                    for (int i3 = 0; i3 < jK.this.ax.size(); i3++) {
                        ((gb) jK.this.ax.get(i3)).cHk();
                    }
                }
                jK.this.jK = -1;
                if (jK.this.pFY != null) {
                    jK.this.pFY.gq();
                }
            }
        };
        this.Czi = onAttachStateChangeListener;
        cHk.gb gbVar = new cHk.gb() { // from class: com.bytedance.sdk.openadsdk.core.ax.jK.3
            @Override // com.bytedance.sdk.openadsdk.core.ax.cHk.gb
            public void gb(boolean z) {
                if (z) {
                    jK.this.gq();
                } else {
                    jK.this.ax();
                }
            }
        };
        this.Ofk = gbVar;
        this.gb = ed;
        cHk chk = new cHk(context);
        this.pFY = chk;
        chk.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.pFY.setSwiperWindowFocusChangedListener(pfy);
        this.pFY.setSwiperVisibleChangeListener(gbVar);
        gb(context, i, i2);
    }

    public void gb(Context context, float f, float f2) {
        int iPFY = Lb.pFY(context, f);
        int iPFY2 = Lb.pFY(context, f2);
        ViewGroup.LayoutParams layoutParams = this.pFY.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iPFY, iPFY2);
        }
        layoutParams.width = iPFY;
        layoutParams.height = iPFY2;
        this.pFY.setLayoutParams(layoutParams);
    }

    public void pFY(int i) {
        gb gbVar;
        for (int i2 = 0; i2 < this.ax.size(); i2++) {
            try {
                if (i2 != i && (gbVar = this.ax.get(i2)) != null) {
                    gbVar.id();
                }
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax(int i) {
        gb gbVar;
        try {
            int i2 = this.jK;
            if (i2 != -1 && i2 != i && (gbVar = this.ax.get(i2)) != null) {
                gbVar.gq();
                gbVar.Ofk();
            }
            gb gbVar2 = this.ax.get(i);
            if (gbVar2 != null) {
                gbVar2.jK();
            }
        } catch (Throwable unused) {
        }
    }

    private void pFY(List<gb> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            this.pFY.gb(list.get(i).gb());
        }
    }

    public void gb(List<gb> list) {
        this.ax = list;
    }

    public View pFY() {
        return this.pFY;
    }

    public void gb(final int i) {
        gb gbVar;
        try {
            final int size = this.ax.size();
            if (i < size && (gbVar = this.ax.get(i)) != null) {
                gbVar.gb(new com.bytedance.sdk.openadsdk.gb.gb.pFY() { // from class: com.bytedance.sdk.openadsdk.core.ax.jK.5
                    @Override // com.bytedance.sdk.openadsdk.gb.gb.pFY
                    public void gb() {
                        int i2 = i + 1;
                        if (i2 >= size) {
                            return;
                        }
                        jK.this.gb(i2);
                    }
                });
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void gb() {
        if (this.pFY != null) {
            try {
                List<gb> list = this.ax;
                if (list != null && !list.isEmpty()) {
                    for (int i = 0; i < this.ax.size(); i++) {
                        this.ax.get(i).Czi();
                    }
                }
                this.jK = -1;
                this.pFY.gq();
                this.pFY.setSwiperWindowFocusChangedListener(null);
                this.pFY.setSwiperVisibleChangeListener(null);
                this.pFY.removeOnAttachStateChangeListener(this.Czi);
                this.pFY = null;
            } catch (Throwable unused) {
            }
        }
    }
}
