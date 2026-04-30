package com.airbnb.lottie.model.content;

import android.graphics.Paint;
import com.airbnb.lottie.C1750LLlI1;
import java.util.List;
import p014ILl.I1I;
import p075L11I.I11li1;
import p152lIiI.L11I;
import p152lIiI.iILLL1;
import p152lIiI.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class ShapeStroke implements I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final List f24630I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final String f24631IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final iILLL1 f24632ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final L11I f24633Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final lLi1LL f3648IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final LineJoinType f3649IiL;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public final float f3650L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public final LineCapType f3651iILLL1;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public final iILLL1 f3652lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public final boolean f3653il;

    public enum LineCapType {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap toPaintCap() {
            int i = IL1Iii.f24634IL1Iii[ordinal()];
            return i != 1 ? i != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    public enum LineJoinType {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join toPaintJoin() {
            int i = IL1Iii.f24635ILil[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f24634IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final /* synthetic */ int[] f24635ILil;

        static {
            int[] iArr = new int[LineJoinType.values().length];
            f24635ILil = iArr;
            try {
                iArr[LineJoinType.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24635ILil[LineJoinType.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24635ILil[LineJoinType.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[LineCapType.values().length];
            f24634IL1Iii = iArr2;
            try {
                iArr2[LineCapType.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24634IL1Iii[LineCapType.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24634IL1Iii[LineCapType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public lLi1LL I1I() {
        return this.f3648IL;
    }

    @Override // p014ILl.I1I
    public p075L11I.I1I IL1Iii(C1750LLlI1 c1750LLlI1, com.airbnb.lottie.model.layer.IL1Iii iL1Iii) {
        return new I11li1(c1750LLlI1, iL1Iii, this);
    }

    public boolean ILL() {
        return this.f3653il;
    }

    public LineCapType ILil() {
        return this.f3651iILLL1;
    }

    public LineJoinType Ilil() {
        return this.f3649IiL;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public iILLL1 m3698IL() {
        return this.f24632ILil;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public String m3699IiL() {
        return this.f24631IL1Iii;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public L11I m3700L11I() {
        return this.f24633Ilil;
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public float m3701iILLL1() {
        return this.f3650L11I;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public List m3702lLi1LL() {
        return this.f24630I1I;
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public iILLL1 m3703il() {
        return this.f3652lLi1LL;
    }

    public ShapeStroke(String str, iILLL1 iilll1, List list, lLi1LL lli1ll, L11I l11i, iILLL1 iilll12, LineCapType lineCapType, LineJoinType lineJoinType, float f, boolean z) {
        this.f24631IL1Iii = str;
        this.f24632ILil = iilll1;
        this.f24630I1I = list;
        this.f3648IL = lli1ll;
        this.f24633Ilil = l11i;
        this.f3652lLi1LL = iilll12;
        this.f3651iILLL1 = lineCapType;
        this.f3649IiL = lineJoinType;
        this.f3650L11I = f;
        this.f3653il = z;
    }
}
