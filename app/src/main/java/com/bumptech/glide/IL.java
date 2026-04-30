package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.ILil;
import iIilII1.iILLL1;
import java.util.List;
import java.util.Map;
import p048LIl.lLi1LL;
import p143l1IIi1.Ll1;

/* JADX INFO: renamed from: com.bumptech.glide.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class IL extends ContextWrapper {

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public static final AbstractC1844il f24855ILL = new IL1Iii();

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final iILLL1 f24856I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final p073L1l.ILil f24857IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL.ILil f24858ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final List f24859Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final ILil.IL1Iii f4484IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final lLi1LL f4485IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final int f4486L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final Ll1 f4487iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final Map f4488lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public p184li11.IL f4489il;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public synchronized p184li11.IL m4183IL() {
        try {
            if (this.f4489il == null) {
                this.f4489il = (p184li11.IL) this.f4484IL.build().m13980iIl1il();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f4489il;
    }

    public List I1I() {
        return this.f24859Ilil;
    }

    public iIilII1.Ll1 IL1Iii(ImageView imageView, Class cls) {
        return this.f24856I1I.IL1Iii(imageView, cls);
    }

    public p073L1l.ILil ILil() {
        return this.f24857IL1Iii;
    }

    public AbstractC1844il Ilil(Class cls) {
        AbstractC1844il abstractC1844il = (AbstractC1844il) this.f4488lLi1LL.get(cls);
        if (abstractC1844il == null) {
            for (Map.Entry entry : this.f4488lLi1LL.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    abstractC1844il = (AbstractC1844il) entry.getValue();
                }
            }
        }
        return abstractC1844il == null ? f24855ILL : abstractC1844il;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public int m4184IiL() {
        return this.f4486L11I;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public Registry m4185L11I() {
        return (Registry) this.f24858ILil.get();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public lLi1LL m4186iILLL1() {
        return this.f4485IiL;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Ll1 m4187lLi1LL() {
        return this.f4487iILLL1;
    }

    public IL(Context context, p073L1l.ILil iLil, lLi1LL.ILil iLil2, iILLL1 iilll1, ILil.IL1Iii iL1Iii, Map map, List list, Ll1 ll1, lLi1LL lli1ll, int i) {
        super(context.getApplicationContext());
        this.f24857IL1Iii = iLil;
        this.f24856I1I = iilll1;
        this.f4484IL = iL1Iii;
        this.f24859Ilil = list;
        this.f4488lLi1LL = map;
        this.f4487iILLL1 = ll1;
        this.f4485IiL = lli1ll;
        this.f4486L11I = i;
        this.f24858ILil = lLi1LL.IL1Iii(iLil2);
    }
}
