package com.smartdigimkt.j4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes8.dex */
public final class f0 implements Parcelable {
    public final int a;
    private final e0[] b;
    private int c;
    public static final f0 d = new f0(new e0[0]);
    public static final Parcelable.Creator<f0> CREATOR = new a();

    public class a implements Parcelable.Creator<f0> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f0 createFromParcel(Parcel parcel) {
            return new f0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public f0[] newArray(int i) {
            return new f0[i];
        }
    }

    public f0(e0... e0VarArr) {
        this.b = e0VarArr;
        this.a = e0VarArr.length;
    }

    public e0 a(int i) {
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
        if (obj != null && f0.class == obj.getClass()) {
            f0 f0Var = (f0) obj;
            if (this.a == f0Var.a && Arrays.equals(this.b, f0Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int a(e0 e0Var) {
        for (int i = 0; i < this.a; i++) {
            if (this.b[i] == e0Var) {
                return i;
            }
        }
        return -1;
    }

    public int hashCode() {
        if (this.c == 0) {
            this.c = Arrays.hashCode(this.b);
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

    public f0(Parcel parcel) {
        int i = parcel.readInt();
        this.a = i;
        this.b = new e0[i];
        for (int i2 = 0; i2 < this.a; i2++) {
            this.b[i2] = (e0) parcel.readParcelable(e0.class.getClassLoader());
        }
    }

    public boolean a() {
        return this.a == 0;
    }
}
