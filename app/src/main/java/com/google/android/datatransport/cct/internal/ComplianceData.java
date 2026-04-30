package com.google.android.datatransport.cct.internal;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.I1I;
import p235i.iIi1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class ComplianceData {

    public static abstract class IL1Iii {
        public abstract IL1Iii I1I(ProductIdOrigin productIdOrigin);

        public abstract ComplianceData IL1Iii();

        public abstract IL1Iii ILil(iIi1 iii1);
    }

    public enum ProductIdOrigin {
        NOT_SET(0),
        EVENT_OVERRIDE(5);

        private static final SparseArray<ProductIdOrigin> valueMap;
        private final int value;

        static {
            ProductIdOrigin productIdOrigin = NOT_SET;
            ProductIdOrigin productIdOrigin2 = EVENT_OVERRIDE;
            SparseArray<ProductIdOrigin> sparseArray = new SparseArray<>();
            valueMap = sparseArray;
            sparseArray.put(0, productIdOrigin);
            sparseArray.put(5, productIdOrigin2);
        }

        @Nullable
        public static ProductIdOrigin forNumber(int i) {
            return valueMap.get(i);
        }

        public int getValue() {
            return this.value;
        }

        ProductIdOrigin(int i) {
            this.value = i;
        }
    }

    public abstract ProductIdOrigin I1I();

    public abstract iIi1 ILil();

    public static IL1Iii IL1Iii() {
        return new I1I.ILil();
    }
}
