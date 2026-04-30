package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.Czi;
import com.bytedance.sdk.openadsdk.core.pFY.ax;
import com.bytedance.sdk.openadsdk.core.pFY.pFY;
import com.bytedance.sdk.openadsdk.utils.Dy;
import com.bytedance.sdk.openadsdk.utils.Lb;
import com.bytedance.sdk.openadsdk.utils.iwK;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class YM {
    private com.bytedance.sdk.openadsdk.gb.pFY.cHk Czi;
    private com.bytedance.sdk.openadsdk.core.pFY.pFY Db;
    private com.bykv.vk.openvk.gb.gb.gb.gq.ax Is;
    private final com.bytedance.sdk.openadsdk.gb.pFY.gb LQ;
    private long Ofk;
    private final Context ax;
    private final String cHk;
    private final com.bytedance.sdk.openadsdk.core.model.bwT gb;
    private final PAGNativeAd gq;
    private com.bytedance.sdk.openadsdk.BPf.gb.gb.cHk pFY;
    private com.bytedance.sdk.openadsdk.core.pFY.gb pn;
    private List<View> jK = new ArrayList();
    private final com.bytedance.sdk.openadsdk.gq.Czi id = new com.bytedance.sdk.openadsdk.gq.Czi();
    private final AtomicBoolean Rct = new AtomicBoolean(false);

    public static class gb implements View.OnLayoutChangeListener {
        private final com.bytedance.sdk.openadsdk.gq.Czi gb;
        private final ViewGroup pFY;

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.gb.gb(System.currentTimeMillis(), vA.gb(this.pFY));
        }

        public gb(com.bytedance.sdk.openadsdk.gq.Czi czi, ViewGroup viewGroup) {
            this.gb = czi;
            this.pFY = viewGroup;
        }
    }

    private void ax(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.core.model.bwT bwt;
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.jK != null) {
                JSONArray jSONArray = new JSONArray();
                for (View view : this.jK) {
                    if (view != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("width", view.getWidth());
                            jSONObject2.put("height", view.getHeight());
                            jSONObject2.put("alpha", view.getAlpha());
                        } catch (Throwable unused) {
                        }
                        jSONArray.put(jSONObject2);
                    }
                }
                jSONObject.put("image_view", jSONArray.toString());
            }
            if (viewGroup != null) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("width", viewGroup.getWidth());
                    jSONObject3.put("height", viewGroup.getHeight());
                    jSONObject3.put("alpha", viewGroup.getAlpha());
                } catch (Throwable unused2) {
                }
                jSONObject.put("root_view", jSONObject3.toString());
            }
            if (this.LQ.Ofk() != null) {
                JSONObject jSONObject4 = new JSONObject();
                try {
                    jSONObject4.put("width", Lb.ax(this.ax, r11.getWidth()) * 1.0f);
                    jSONObject4.put("height", Lb.ax(this.ax, r11.getHeight()) * 1.0f);
                } catch (Throwable unused3) {
                }
                jSONObject.put("media_view", jSONObject4.toString());
            }
            com.bytedance.sdk.openadsdk.core.id.CJb cJbPFY = this.LQ.pFY();
            if (cJbPFY != null && (bwt = this.gb) != null) {
                jSONObject.put("dynamic_show_type", bwt.KiD());
                cJbPFY.gb(jSONObject, this.gb);
            }
            com.bytedance.sdk.openadsdk.gq.ax.gb(this.gb, this.cHk, jSONObject);
            com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(this.gb);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.CJb.gb("InteractionManager", "onShowFun json error", e);
        }
    }

    private Czi gq(ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof Czi) {
                return (Czi) childAt;
            }
        }
        return null;
    }

    private Czi pFY(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, com.bytedance.sdk.openadsdk.gb.pFY.cHk chk) {
        this.Czi = chk;
        viewGroup.addOnLayoutChangeListener(new gb(this.id, viewGroup));
        this.jK = list;
        Czi cziGq = gq(viewGroup);
        if (cziGq == null) {
            cziGq = new Czi(this.ax, viewGroup, false);
            viewGroup.addView(cziGq);
        }
        cziGq.gb();
        cziGq.setRefClickViews(list2);
        if (list != null) {
            for (View view : this.jK) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        cziGq.setRefCreativeViews(list3);
        return cziGq;
    }

    public YM(Context context, PAGNativeAd pAGNativeAd, com.bytedance.sdk.openadsdk.core.model.bwT bwt, String str, com.bytedance.sdk.openadsdk.gb.pFY.gb gbVar) {
        this.gq = pAGNativeAd;
        this.gb = bwt;
        this.ax = context;
        this.cHk = str;
        this.LQ = gbVar;
        if (bwt.Kq() == 4) {
            this.pFY = com.bytedance.sdk.openadsdk.BPf.gb.gb.Czi.gb(context, str);
        }
    }

    public com.bytedance.sdk.openadsdk.gq.Czi gb() {
        return this.id;
    }

    public void gb(View view, int i) {
        com.bytedance.sdk.openadsdk.gb.pFY.cHk chk = this.Czi;
        if (chk != null) {
            chk.onAdClicked();
        }
    }

    public void gb(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, @Nullable View view, com.bytedance.sdk.openadsdk.gb.pFY.cHk chk) {
        gb(viewGroup, list, list2, list3, chk);
        gb(viewGroup, view);
        gb(viewGroup, list2, list3);
    }

    private void gb(@NonNull ViewGroup viewGroup, List<View> list, List<View> list2, @Nullable List<View> list3, com.bytedance.sdk.openadsdk.gb.pFY.cHk chk) {
        this.Czi = chk;
        viewGroup.addOnLayoutChangeListener(new gb(this.id, viewGroup));
        this.jK = list;
        gb(list2, (com.bytedance.sdk.openadsdk.core.pFY.ax) null);
        if (list != null) {
            for (View view : this.jK) {
                if (view != null) {
                    view.setTag(520093762, Boolean.TRUE);
                }
            }
            if (list3 != null) {
                list3.addAll(list);
            }
        }
        gb(list3, (com.bytedance.sdk.openadsdk.core.pFY.ax) null);
    }

    private void pFY(com.bytedance.sdk.openadsdk.core.pFY.pFY pfy, com.bytedance.sdk.openadsdk.core.pFY.gb gbVar) {
        com.bytedance.sdk.openadsdk.gb.pFY.gb gbVar2 = this.LQ;
        if (gbVar2 != null && gbVar2.pFY() != null) {
            com.bytedance.sdk.openadsdk.core.id.CJb cJbPFY = this.LQ.pFY();
            if ((pfy instanceof com.bytedance.sdk.openadsdk.core.id.id) && (gbVar instanceof com.bytedance.sdk.openadsdk.core.id.Ofk)) {
                cJbPFY.setClickListener((com.bytedance.sdk.openadsdk.core.id.id) pfy);
                cJbPFY.setClickCreativeListener((com.bytedance.sdk.openadsdk.core.id.Ofk) gbVar);
            }
            cJbPFY.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.jK() { // from class: com.bytedance.sdk.openadsdk.core.YM.3
                @Override // com.bytedance.sdk.openadsdk.core.widget.jK
                public void gb() {
                    if (YM.this.Czi != null) {
                        YM.this.Czi.onAdClicked();
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.gb.pFY.gb gbVar3 = this.LQ;
        if (gbVar3 != null && gbVar3.gb() != null) {
            this.LQ.gb().setOnClickListener(gbVar);
            this.LQ.gb().setOnTouchListener(gbVar);
        }
        com.bytedance.sdk.openadsdk.gb.pFY.gb gbVar4 = this.LQ;
        if (gbVar4 != null) {
            gbVar4.gb(gbVar);
            this.LQ.gb(pfy);
        }
    }

    private void gb(List<View> list, com.bytedance.sdk.openadsdk.core.pFY.ax axVar) {
        if (com.bytedance.sdk.component.utils.Db.pFY(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(axVar);
                    view.setOnTouchListener(axVar);
                }
            }
        }
    }

    public void gb(com.bykv.vk.openvk.gb.gb.gb.gq.ax axVar) {
        this.Is = axVar;
        com.bytedance.sdk.openadsdk.core.pFY.pFY pfy = this.Db;
        if (pfy != null) {
            pfy.gb(axVar);
        }
        com.bytedance.sdk.openadsdk.core.pFY.gb gbVar = this.pn;
        if (gbVar != null) {
            gbVar.gb(axVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(ViewGroup viewGroup) {
        this.id.gb(System.currentTimeMillis(), vA.gb(viewGroup));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY() {
        if (this.Ofk > 0) {
            com.bytedance.sdk.openadsdk.gq.ax.gb(String.valueOf(SystemClock.elapsedRealtime() - this.Ofk), this.gb, this.cHk, this.id);
            this.Ofk = 0L;
        }
    }

    private void gb(@NonNull ViewGroup viewGroup, @Nullable View view) {
        HashMap map = new HashMap();
        map.put("click_scence", 1);
        Context contextGb = viewGroup != null ? com.bytedance.sdk.component.utils.pFY.gb(viewGroup) : null;
        if (contextGb == null) {
            contextGb = this.ax;
        }
        if (this.gb.sF() == 2) {
            com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.gb;
            String str = this.cHk;
            this.Db = new com.bytedance.sdk.openadsdk.core.id.id(contextGb, bwt, str, iwK.gb(str));
        } else {
            com.bytedance.sdk.openadsdk.core.model.bwT bwt2 = this.gb;
            String str2 = this.cHk;
            this.Db = new com.bytedance.sdk.openadsdk.core.pFY.pFY(contextGb, bwt2, str2, iwK.gb(str2));
        }
        this.Db.gb(viewGroup);
        this.Db.gb(this.Is);
        this.Db.pFY(view);
        this.Db.gb(this.pFY);
        this.Db.gb(this.gq);
        this.Db.gb(map);
        this.Db.gb(new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.core.YM.1
            @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY.gb
            public void gb(View view2, int i) {
                if (YM.this.Czi != null) {
                    YM.this.Czi.onAdClicked();
                }
            }
        });
        if (this.gb.sF() == 2) {
            Context context = this.ax;
            com.bytedance.sdk.openadsdk.core.model.bwT bwt3 = this.gb;
            String str3 = this.cHk;
            this.pn = new com.bytedance.sdk.openadsdk.core.id.Ofk(context, bwt3, str3, iwK.gb(str3));
        } else {
            Context context2 = this.ax;
            com.bytedance.sdk.openadsdk.core.model.bwT bwt4 = this.gb;
            String str4 = this.cHk;
            this.pn = new com.bytedance.sdk.openadsdk.core.pFY.gb(context2, bwt4, str4, iwK.gb(str4));
        }
        this.pn.gb(viewGroup);
        this.pn.gb(this.Is);
        this.pn.pFY(view);
        this.pn.gb(this.pFY);
        this.pn.gb(this.gq);
        this.pn.gb(map);
        this.pn.gb(new pFY.gb() { // from class: com.bytedance.sdk.openadsdk.core.YM.2
            @Override // com.bytedance.sdk.openadsdk.core.pFY.pFY.gb
            public void gb(View view2, int i) {
                if (YM.this.Czi != null) {
                    YM.this.Czi.onAdClicked();
                }
                com.bytedance.sdk.openadsdk.Wm.pFY.jK.gb(YM.this.gb, 9);
                YM.this.LQ.Db();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pFY(ViewGroup viewGroup, View view) {
        com.bytedance.sdk.openadsdk.core.Rct.gq gqVarGb;
        if (this.Rct.get()) {
            return;
        }
        this.Rct.set(true);
        if (this.gq instanceof com.bytedance.sdk.openadsdk.gb.pFY.gb.ax) {
            com.bytedance.sdk.openadsdk.core.id.CJb cJbPFY = this.LQ.pFY();
            if (cJbPFY != null) {
                cJbPFY.fw();
            }
            ((com.bytedance.sdk.openadsdk.gb.pFY.gb.ax) this.gq).gb(true);
        }
        this.id.gb(System.currentTimeMillis(), vA.gb(viewGroup));
        this.Ofk = SystemClock.elapsedRealtime();
        ax(viewGroup);
        com.bytedance.sdk.openadsdk.gb.pFY.cHk chk = this.Czi;
        if (chk != null) {
            chk.gb(this.gq);
        }
        if (this.gb.PQ()) {
            iwK.gb(this.gb, view);
        }
        com.bytedance.sdk.openadsdk.core.model.gq gqVarBuU = this.gb.BuU();
        if (gqVarBuU == null || (gqVarGb = gqVarBuU.gb()) == null) {
            return;
        }
        gqVarGb.gb(0L);
    }

    private void gb(@NonNull ViewGroup viewGroup, Czi czi, List<View> list, @Nullable List<View> list2) {
        com.bytedance.sdk.openadsdk.core.pFY.pFY pfy = this.Db;
        if (pfy == null || this.pn == null) {
            return;
        }
        czi.gb(list, pfy);
        czi.gb(list2, this.pn);
        gb(this.Db, this.pn);
        gb(czi, viewGroup);
    }

    private void gb(@NonNull ViewGroup viewGroup, List<View> list, @Nullable List<View> list2) {
        com.bytedance.sdk.openadsdk.core.pFY.pFY pfy = this.Db;
        if (pfy == null || this.pn == null) {
            return;
        }
        gb(list, pfy);
        gb(list2, this.pn);
        gb(this.Db, this.pn);
        gb(viewGroup);
    }

    private void gb(com.bytedance.sdk.openadsdk.core.pFY.pFY pfy, com.bytedance.sdk.openadsdk.core.pFY.gb gbVar) {
        if (this.gb.sF() == 2) {
            pFY(pfy, gbVar);
        } else {
            gb(gbVar);
        }
    }

    private void gb(com.bytedance.sdk.openadsdk.core.pFY.gb gbVar) {
        if (com.bytedance.sdk.openadsdk.core.settings.Db.Bt().ax(String.valueOf(this.gb.ItR()))) {
            com.bytedance.sdk.openadsdk.gb.pFY.gb gbVar2 = this.LQ;
            if (gbVar2 != null && gbVar2.gb() != null) {
                this.LQ.gb().setOnClickListener(gbVar);
                this.LQ.gb().setOnTouchListener(gbVar);
            }
            com.bytedance.sdk.openadsdk.gb.pFY.gb gbVar3 = this.LQ;
            if (gbVar3 != null) {
                gbVar3.gb(gbVar);
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.gb.pFY.gb gbVar4 = this.LQ;
        if (gbVar4 != null && gbVar4.gb() != null) {
            PAGMediaView pAGMediaViewGb = this.LQ.gb();
            com.bytedance.sdk.openadsdk.core.pFY.ax axVar = new com.bytedance.sdk.openadsdk.core.pFY.ax() { // from class: com.bytedance.sdk.openadsdk.core.YM.4
                @Override // com.bytedance.sdk.openadsdk.core.pFY.ax
                public void gb(View view, float f, float f2, float f3, float f4, SparseArray<ax.gb> sparseArray, boolean z) {
                    if (view instanceof PAGVideoMediaView) {
                        ((PAGVideoMediaView) view).handleInterruptVideo();
                    }
                }
            };
            pAGMediaViewGb.setOnClickListener(axVar);
            pAGMediaViewGb.setOnTouchListener(axVar);
        }
        com.bytedance.sdk.openadsdk.gb.pFY.gb gbVar5 = this.LQ;
        if (gbVar5 != null) {
            gbVar5.gb((com.bytedance.sdk.openadsdk.core.pFY.gb) null);
        }
    }

    private void gb(Czi czi, final ViewGroup viewGroup) {
        czi.setCallback(new Czi.gb() { // from class: com.bytedance.sdk.openadsdk.core.YM.5
            @Override // com.bytedance.sdk.openadsdk.core.Czi.gb
            public void gb(boolean z) {
                YM.this.gb(z, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.Czi.gb
            public void gb() {
                YM.this.pFY(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.core.Czi.gb
            public void pFY() {
                YM.this.pFY();
            }

            @Override // com.bytedance.sdk.openadsdk.core.Czi.gb
            public void gb(View view) {
                YM.this.pFY(viewGroup, view);
            }
        });
    }

    private void gb(final ViewGroup viewGroup) {
        Dy.gb(viewGroup, true, 5, false, new Dy.pFY() { // from class: com.bytedance.sdk.openadsdk.core.YM.6
            @Override // com.bytedance.sdk.openadsdk.utils.Dy.pFY
            public void gb(boolean z) {
                YM.this.gb(z, viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.Dy.pFY
            public void gb() {
                YM.this.pFY(viewGroup);
            }

            @Override // com.bytedance.sdk.openadsdk.utils.Dy.pFY
            public void pFY() {
                YM.this.pFY();
            }

            @Override // com.bytedance.sdk.openadsdk.utils.Dy.pFY
            public void gb(View view, boolean z) {
                if (!z) {
                    com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(YM.this.gb, 8);
                } else {
                    com.bytedance.sdk.openadsdk.Wm.gb.ax.gb(YM.this.gb, 4);
                    YM.this.pFY(viewGroup, view);
                }
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gb(boolean z, ViewGroup viewGroup) {
        if (z && this.gb.zDC() && !this.gb.ED()) {
            this.gb.cHk(true);
            com.bytedance.sdk.openadsdk.core.model.bwT bwt = this.gb;
            com.bytedance.sdk.openadsdk.gq.ax.gb(bwt, this.cHk, bwt.IrV());
        }
        if (!z && this.Ofk > 0) {
            String strValueOf = String.valueOf(SystemClock.elapsedRealtime() - this.Ofk);
            this.id.gb(System.currentTimeMillis(), vA.gb(viewGroup));
            com.bytedance.sdk.openadsdk.gq.ax.gb(strValueOf, this.gb, this.cHk, this.id);
            this.Ofk = 0L;
            return;
        }
        this.id.gb(System.currentTimeMillis(), vA.gb(viewGroup));
        this.Ofk = SystemClock.elapsedRealtime();
    }
}
