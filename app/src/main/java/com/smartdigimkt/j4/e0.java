package com.smartdigimkt.j4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class e0 implements Parcelable {
    public static final Parcelable.Creator<e0> CREATOR = new a();
    public final int a;
    private final com.smartdigimkt.w3.m[] b;
    private int c;

    public class a implements Parcelable.Creator<e0> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e0 createFromParcel(Parcel parcel) {
            return new e0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e0[] newArray(int i) {
            return new e0[i];
        }
    }

    public e0(com.smartdigimkt.w3.m... mVarArr) {
        com.smartdigimkt.p4.a.b(mVarArr.length > 0);
        this.b = mVarArr;
        this.a = mVarArr.length;
    }

    public com.smartdigimkt.w3.m a(int i) {
        return this.b[i];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e0.class == obj.getClass()) {
            e0 e0Var = (e0) obj;
            if (this.a == e0Var.a && Arrays.equals(this.b, e0Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int a(com.smartdigimkt.w3.m mVar) {
        int i = 0;
        while (true) {
            com.smartdigimkt.w3.m[] mVarArr = this.b;
            if (i >= mVarArr.length) {
                return -1;
            }
            if (mVar == mVarArr[i]) {
                return i;
            }
            i++;
        }
    }

    public int hashCode() {
        if (this.c == 0) {
            this.c = Arrays.hashCode(this.b) + 527;
        }
        return this.c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        for (int i2 = 0; i2 < this.a; i2++) {
            parcel.writeParcelable(this.b[i2], 0);
        }
    }

    public e0(Parcel parcel) {
        int i = parcel.readInt();
        this.a = i;
        this.b = new com.smartdigimkt.w3.m[i];
        for (int i2 = 0; i2 < this.a; i2++) {
            this.b[i2] = (com.smartdigimkt.w3.m) parcel.readParcelable(com.smartdigimkt.w3.m.class.getClassLoader());
        }
    }
}
