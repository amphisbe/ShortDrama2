package com.bytedance.adsdk.ugeno.Ofk;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class pFY {
    private final DataSetObservable gb = new DataSetObservable();
    private DataSetObserver pFY;

    public void ax() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.pFY;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.gb.notifyChanged();
    }

    public float gb(int i) {
        return 1.0f;
    }

    public abstract int gb();

    public abstract boolean gb(View view, Object obj);

    public Parcelable pFY() {
        return null;
    }

    public int gb(Object obj) {
        return -1;
    }

    public Object gb(ViewGroup viewGroup, int i) {
        return gb((View) viewGroup, i);
    }

    public void gb(ViewGroup viewGroup, int i, Object obj) {
        gb((View) viewGroup, i, obj);
    }

    @Deprecated
    public Object gb(View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void gb(View view, int i, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void gb(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.pFY = dataSetObserver;
        }
    }
}
