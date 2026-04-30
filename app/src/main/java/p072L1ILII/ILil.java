package p072L1ILII;

import androidx.collection.SparseArrayCompat;
import com.zhy.adapter.recyclerview.base.ViewHolder;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public class ILil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public SparseArrayCompat f23334IL1Iii = new SparseArrayCompat();

    public void I1I(ViewHolder viewHolder, Object obj, int i) {
        int size = this.f23334IL1Iii.size();
        for (int i2 = 0; i2 < size; i2++) {
            IL1Iii iL1Iii = (IL1Iii) this.f23334IL1Iii.valueAt(i2);
            if (iL1Iii.IL1Iii(obj, i)) {
                iL1Iii.ILil(viewHolder, obj, i);
                return;
            }
        }
        throw new IllegalArgumentException("No ItemViewDelegateManager added that matches position=" + i + " in data source");
    }

    public ILil IL1Iii(int i, IL1Iii iL1Iii) {
        if (this.f23334IL1Iii.get(i) == null) {
            this.f23334IL1Iii.put(i, iL1Iii);
            return this;
        }
        throw new IllegalArgumentException("An ItemViewDelegate is already registered for the viewType = " + i + ". Already registered ItemViewDelegate is " + this.f23334IL1Iii.get(i));
    }

    public ILil ILil(IL1Iii iL1Iii) {
        int size = this.f23334IL1Iii.size();
        if (iL1Iii != null) {
            this.f23334IL1Iii.put(size, iL1Iii);
        }
        return this;
    }

    public int Ilil() {
        return this.f23334IL1Iii.size();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public IL1Iii m2720IL(int i) {
        return (IL1Iii) this.f23334IL1Iii.get(i);
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public int m2721lLi1LL(Object obj, int i) {
        for (int size = this.f23334IL1Iii.size() - 1; size >= 0; size--) {
            if (((IL1Iii) this.f23334IL1Iii.valueAt(size)).IL1Iii(obj, i)) {
                return this.f23334IL1Iii.keyAt(size);
            }
        }
        throw new IllegalArgumentException("No ItemViewDelegate added that matches position=" + i + " in data source");
    }
}
