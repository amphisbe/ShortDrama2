package com.airbnb.lottie;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.layer.Layer;
import iIi1.AbstractC3359il;
import iIi1.iILLL1;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p070Ll1.IiL;

/* JADX INFO: renamed from: com.airbnb.lottie.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public class L11I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Map f24584I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public float f24586ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public boolean f3612ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public Map f24588Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public Map f3613IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public LongSparseArray f3614IiL;

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public float f3615Ll1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public List f3616L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public SparseArrayCompat f3617iILLL1;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public float f3618lIiI;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public List f3619lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Rect f3620il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final C1747ill f24585IL1Iii = new C1747ill();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final HashSet f24587ILil = new HashSet();

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public int f24589Lil = 0;

    public void I11li1(boolean z) {
        this.f3612ILl = z;
    }

    public SparseArrayCompat I1I() {
        return this.f3617iILLL1;
    }

    public List ILL() {
        return this.f3616L11I;
    }

    public Rect ILil() {
        return this.f3620il;
    }

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public C1747ill m3651ILl() {
        return this.f24585IL1Iii;
    }

    public float Ilil() {
        return this.f3615Ll1 - this.f24586ILL;
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public float m3653IiL(float f) {
        return AbstractC3359il.m10141L11I(this.f24586ILL, this.f3615Ll1, f);
    }

    public List Lil(String str) {
        return (List) this.f24584I1I.get(str);
    }

    public float LlLI1() {
        return this.f24586ILL;
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public IiL m3654Ll1(String str) {
        int size = this.f3619lLi1LL.size();
        for (int i = 0; i < size; i++) {
            IiL iiL = (IiL) this.f3619lLi1LL.get(i);
            if (iiL.IL1Iii(str)) {
                return iiL;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public float m3655L11I() {
        return this.f3618lIiI;
    }

    public void iIi1(Rect rect, float f, float f2, float f3, List list, LongSparseArray longSparseArray, Map map, Map map2, SparseArrayCompat sparseArrayCompat, Map map3, List list2) {
        this.f3620il = rect;
        this.f24586ILL = f;
        this.f3615Ll1 = f2;
        this.f3618lIiI = f3;
        this.f3616L11I = list;
        this.f3614IiL = longSparseArray;
        this.f24584I1I = map;
        this.f3613IL = map2;
        this.f3617iILLL1 = sparseArrayCompat;
        this.f24588Ilil = map3;
        this.f3619lLi1LL = list2;
    }

    public Layer iIlLiL(long j) {
        return (Layer) this.f3614IiL.get(j);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public Map m3656iILLL1() {
        return this.f24588Ilil;
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public int m3657lIiI() {
        return this.f24589Lil;
    }

    /* JADX INFO: renamed from: lI丨lii, reason: contains not printable characters */
    public void m3658lIlii(int i) {
        this.f24589Lil += i;
    }

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public boolean m3659llL1ii() {
        return this.f3612ILl;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public float m3660lLi1LL() {
        return this.f3615Ll1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator it = this.f3616L11I.iterator();
        while (it.hasNext()) {
            sb.append(((Layer) it.next()).m3740l("\t"));
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public Map m3661il() {
        return this.f3613IL;
    }

    /* JADX INFO: renamed from: 丨lL, reason: contains not printable characters */
    public void m3662lL(boolean z) {
        this.f24585IL1Iii.ILil(z);
    }

    public void IL1Iii(String str) {
        iILLL1.I1I(str);
        this.f24587ILil.add(str);
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public float m3652IL() {
        return (long) ((Ilil() / this.f3618lIiI) * 1000.0f);
    }
}
