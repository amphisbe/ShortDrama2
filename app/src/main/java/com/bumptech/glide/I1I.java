package com.bumptech.glide;

import android.content.Context;
import androidx.collection.ArrayMap;
import com.bumptech.glide.ILil;
import com.bumptech.glide.lLi1LL;
import com.bumptech.glide.manager.Lil;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p073L1l.C1304il;
import p073L1l.IL;
import p143l1IIi1.Ll1;
import p243iILLl.C3802il;
import p243iILLl.IL1Iii;
import p243iILLl.IiL;
import p243iILLl.L11I;
import p243iILLl.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class I1I {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public Ll1 f24845I1I;

    /* JADX INFO: renamed from: ILL, reason: collision with root package name */
    public com.bumptech.glide.manager.I1I f24847ILL;

    /* JADX INFO: renamed from: IL丨丨l, reason: contains not printable characters */
    public Lil.ILil f4464ILl;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public p073L1l.ILil f24849Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IL f4465IL;

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public p029IIi.IL1Iii f4466IiL;

    /* JADX INFO: renamed from: Lil, reason: collision with root package name */
    public p029IIi.IL1Iii f24850Lil;

    /* JADX INFO: renamed from: LlLI1, reason: collision with root package name */
    public boolean f24851LlLI1;

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public IL1Iii.InterfaceC1139IL1Iii f4468L11I;

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public p029IIi.IL1Iii f4469iILLL1;

    /* JADX INFO: renamed from: ll丨L1ii, reason: contains not printable characters */
    public List f4471llL1ii;

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public L11I f4472lLi1LL;

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public C3802il f4473il;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f24846IL1Iii = new ArrayMap();

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL.IL1Iii f24848ILil = new lLi1LL.IL1Iii();

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public int f4467Ll1 = 4;

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public ILil.IL1Iii f4470lIiI = new IL1Iii();

    /* JADX INFO: renamed from: com.bumptech.glide.I1I$I1I, reason: collision with other inner class name */
    public static final class C0176I1I {
    }

    public class IL1Iii implements ILil.IL1Iii {
        public IL1Iii() {
        }

        @Override // com.bumptech.glide.ILil.IL1Iii
        public p184li11.IL build() {
            return new p184li11.IL();
        }
    }

    public static final class ILil {
    }

    public com.bumptech.glide.ILil IL1Iii(Context context, List list, p002I1L11L.IL1Iii iL1Iii) {
        if (this.f4469iILLL1 == null) {
            this.f4469iILLL1 = p029IIi.IL1Iii.ILL();
        }
        if (this.f4466IiL == null) {
            this.f4466IiL = p029IIi.IL1Iii.m1155iILLL1();
        }
        if (this.f24850Lil == null) {
            this.f24850Lil = p029IIi.IL1Iii.Ilil();
        }
        if (this.f4473il == null) {
            this.f4473il = new C3802il.IL1Iii(context).IL1Iii();
        }
        if (this.f24847ILL == null) {
            this.f24847ILL = new com.bumptech.glide.manager.lLi1LL();
        }
        if (this.f4465IL == null) {
            int iILil = this.f4473il.ILil();
            if (iILil > 0) {
                this.f4465IL = new p073L1l.Ll1(iILil);
            } else {
                this.f4465IL = new p073L1l.lLi1LL();
            }
        }
        if (this.f24849Ilil == null) {
            this.f24849Ilil = new C1304il(this.f4473il.IL1Iii());
        }
        if (this.f4472lLi1LL == null) {
            this.f4472lLi1LL = new IiL(this.f4473il.m16373IL());
        }
        if (this.f4468L11I == null) {
            this.f4468L11I = new iILLL1(context);
        }
        if (this.f24845I1I == null) {
            this.f24845I1I = new Ll1(this.f4472lLi1LL, this.f4468L11I, this.f4466IiL, this.f4469iILLL1, p029IIi.IL1Iii.m1154Ll1(), this.f24850Lil, this.f24851LlLI1);
        }
        List list2 = this.f4471llL1ii;
        if (list2 == null) {
            this.f4471llL1ii = Collections.EMPTY_LIST;
        } else {
            this.f4471llL1ii = Collections.unmodifiableList(list2);
        }
        return new com.bumptech.glide.ILil(context, this.f24845I1I, this.f4472lLi1LL, this.f4465IL, this.f24849Ilil, new Lil(this.f4464ILl), this.f24847ILL, this.f4467Ll1, this.f4470lIiI, this.f24846IL1Iii, this.f4471llL1ii, list, iL1Iii, this.f24848ILil.ILil());
    }

    public void ILil(Lil.ILil iLil) {
        this.f4464ILl = iLil;
    }
}
