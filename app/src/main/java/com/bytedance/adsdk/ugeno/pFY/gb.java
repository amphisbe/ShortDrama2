package com.bytedance.adsdk.ugeno.pFY;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.Czi.Ofk;
import java.util.ArrayList;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class gb<E extends ViewGroup> extends ax {
    protected List<ax<View>> gb;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.pFY.gb$gb, reason: collision with other inner class name */
    public static class C0203gb {
        protected boolean BPf;
        protected boolean CJb;
        protected float Czi;
        protected float Db;
        protected boolean ED;
        protected float Is;
        protected float LQ;
        protected float Ofk;
        protected float Rct;
        protected ViewGroup.LayoutParams Wm;
        protected boolean YM;
        protected boolean ZMn;
        protected boolean bwT;
        protected float cHk;
        protected boolean eo;
        protected boolean fw;
        protected float id;
        protected float jK;
        protected boolean kf;
        protected gb lw;
        protected float pn;
        protected float gb = -2.0f;
        protected float pFY = -2.0f;
        protected float ax = 0.0f;
        protected float gq = 0.0f;

        public void gb(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            str.getClass();
            switch (str) {
                case "paddingLeft":
                    this.Is = Ofk.gb(context, str2);
                    this.YM = true;
                    break;
                case "minWidth":
                    this.ax = Ofk.gb(context, str2);
                    break;
                case "height":
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.pFY = -1.0f;
                        break;
                    } else {
                        if (!TextUtils.equals(str2, "wrap_content")) {
                            this.pFY = Ofk.gb(context, str2);
                        } else {
                            this.pFY = -2.0f;
                        }
                        break;
                    }
                    break;
                case "margin":
                    this.jK = Ofk.gb(context, str2);
                    break;
                case "marginTop":
                    this.Ofk = Ofk.gb(context, str2);
                    this.ED = true;
                    break;
                case "padding":
                    this.LQ = Ofk.gb(context, str2);
                    this.kf = true;
                    break;
                case "marginBottom":
                    this.id = Ofk.gb(context, str2);
                    this.bwT = true;
                    break;
                case "minHeight":
                    this.gq = Ofk.gb(context, str2);
                    break;
                case "paddingTop":
                    this.Rct = Ofk.gb(context, str2);
                    this.fw = true;
                    break;
                case "width":
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.gb = -1.0f;
                        break;
                    } else {
                        if (!TextUtils.equals(str2, "wrap_content")) {
                            this.gb = Ofk.gb(context, str2);
                        } else {
                            this.gb = -2.0f;
                        }
                        break;
                    }
                    break;
                case "paddingBottom":
                    this.pn = Ofk.gb(context, str2);
                    this.BPf = true;
                    break;
                case "paddingRight":
                    this.Db = Ofk.gb(context, str2);
                    this.ZMn = true;
                    break;
                case "marginRight":
                    this.Czi = Ofk.gb(context, str2);
                    this.eo = true;
                    break;
                case "marginLeft":
                    this.cHk = Ofk.gb(context, str2);
                    this.CJb = true;
                    break;
            }
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.gb + ", mHeight=" + this.pFY + ", mMargin=" + this.jK + ", mMarginLeft=" + this.cHk + ", mMarginRight=" + this.Czi + ", mMarginTop=" + this.Ofk + ", mMarginBottom=" + this.id + ", mParams=" + this.Wm + AbstractJsonLexerKt.END_OBJ;
        }

        public C0203gb(gb gbVar) {
            this.lw = gbVar;
        }

        public ViewGroup.LayoutParams gb() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) this.gb, (int) this.pFY);
            marginLayoutParams.leftMargin = (int) (this.CJb ? this.cHk : this.jK);
            marginLayoutParams.rightMargin = (int) (this.eo ? this.Czi : this.jK);
            marginLayoutParams.topMargin = (int) (this.ED ? this.Ofk : this.jK);
            marginLayoutParams.bottomMargin = (int) (this.bwT ? this.id : this.jK);
            return marginLayoutParams;
        }
    }

    public gb(Context context) {
        this(context, null);
    }

    public void gb(ax axVar) {
        if (axVar == null) {
            return;
        }
        this.gb.add(axVar);
        View viewIs = axVar.Is();
        if (viewIs != null) {
            ((ViewGroup) this.jK).addView(viewIs);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public void pFY() {
        super.pFY();
    }

    public gb(Context context, gb gbVar) {
        super(context, gbVar);
        this.gb = new ArrayList();
    }

    public C0203gb LQ() {
        return new C0203gb(this);
    }

    public List<ax<View>> id() {
        return this.gb;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public ax pFY(String str) {
        ax<T> axVarJK;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.Rct)) {
            return this;
        }
        for (ax<View> axVar : this.gb) {
            if (axVar != null && (axVarJK = axVar.jK(str)) != 0) {
                return axVarJK;
            }
        }
        return null;
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public ax ax(String str) {
        ax<T> axVarCHk;
        if (!TextUtils.isEmpty(str) && LQ(str) != null) {
            return this;
        }
        for (ax<View> axVar : this.gb) {
            if (axVar != null && (axVarCHk = axVar.cHk(str)) != 0) {
                return axVarCHk;
            }
        }
        return null;
    }

    public void gb(ax axVar, ViewGroup.LayoutParams layoutParams) {
        if (axVar == null) {
            return;
        }
        this.gb.add(axVar);
        View viewIs = axVar.Is();
        if (viewIs != null) {
            ((ViewGroup) this.jK).addView(viewIs, layoutParams);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.pFY.ax
    public ax gb(String str) {
        ax<T> axVarGq;
        if (!TextUtils.isEmpty(str) && TextUtils.equals(str, this.Is)) {
            return this;
        }
        for (ax<View> axVar : this.gb) {
            if (axVar != null && (axVarGq = axVar.gq(str)) != 0) {
                return axVarGq;
            }
        }
        return null;
    }
}
