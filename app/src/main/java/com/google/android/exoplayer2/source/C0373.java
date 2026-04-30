package com.google.android.exoplayer2.source;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Consumer;

/* JADX INFO: renamed from: com.google.android.exoplayer2.source.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class C0373 {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Consumer f26132I1I;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final SparseArray f26134ILil = new SparseArray();

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public int f26133IL1Iii = -1;

    public void ILil() {
        for (int i = 0; i < this.f26134ILil.size(); i++) {
            this.f26132I1I.accept(this.f26134ILil.valueAt(i));
        }
        this.f26133IL1Iii = -1;
        this.f26134ILil.clear();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public void m5306IL(int i) {
        int i2 = 0;
        while (i2 < this.f26134ILil.size() - 1) {
            int i3 = i2 + 1;
            if (i < this.f26134ILil.keyAt(i3)) {
                return;
            }
            this.f26132I1I.accept(this.f26134ILil.valueAt(i2));
            this.f26134ILil.removeAt(i2);
            int i4 = this.f26133IL1Iii;
            if (i4 > 0) {
                this.f26133IL1Iii = i4 - 1;
            }
            i2 = i3;
        }
    }

    public void I1I(int i) {
        for (int size = this.f26134ILil.size() - 1; size >= 0 && i < this.f26134ILil.keyAt(size); size--) {
            this.f26132I1I.accept(this.f26134ILil.valueAt(size));
            this.f26134ILil.removeAt(size);
        }
        this.f26133IL1Iii = this.f26134ILil.size() > 0 ? Math.min(this.f26133IL1Iii, this.f26134ILil.size() - 1) : -1;
    }

    public void IL1Iii(int i, Object obj) {
        if (this.f26133IL1Iii == -1) {
            Assertions.checkState(this.f26134ILil.size() == 0);
            this.f26133IL1Iii = 0;
        }
        if (this.f26134ILil.size() > 0) {
            SparseArray sparseArray = this.f26134ILil;
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            Assertions.checkArgument(i >= iKeyAt);
            if (iKeyAt == i) {
                Consumer consumer = this.f26132I1I;
                SparseArray sparseArray2 = this.f26134ILil;
                consumer.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f26134ILil.append(i, obj);
    }

    public Object Ilil(int i) {
        if (this.f26133IL1Iii == -1) {
            this.f26133IL1Iii = 0;
        }
        while (true) {
            int i2 = this.f26133IL1Iii;
            if (i2 <= 0 || i >= this.f26134ILil.keyAt(i2)) {
                break;
            }
            this.f26133IL1Iii--;
        }
        while (this.f26133IL1Iii < this.f26134ILil.size() - 1 && i >= this.f26134ILil.keyAt(this.f26133IL1Iii + 1)) {
            this.f26133IL1Iii++;
        }
        return this.f26134ILil.valueAt(this.f26133IL1Iii);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public boolean m5307iILLL1() {
        return this.f26134ILil.size() == 0;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public Object m5308lLi1LL() {
        return this.f26134ILil.valueAt(r0.size() - 1);
    }

    public C0373(Consumer consumer) {
        this.f26132I1I = consumer;
    }
}
