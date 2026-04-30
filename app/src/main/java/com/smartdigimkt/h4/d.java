package com.smartdigimkt.h4;

import android.os.Parcel;
import android.os.Parcelable;
import com.smartdigimkt.p4.c0;
import com.smartdigimkt.p4.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class d extends com.smartdigimkt.h4.b {
    public static final Parcelable.Creator<d> CREATOR = new a();
    public final long a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;
    public final long g;
    public final List<b> h;
    public final boolean i;
    public final long j;
    public final int k;
    public final int l;
    public final int m;

    public class a implements Parcelable.Creator<d> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d createFromParcel(Parcel parcel) {
            return new d(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public d[] newArray(int i) {
            return new d[i];
        }
    }

    public static final class b {
        public final int a;
        public final long b;
        public final long c;

        public /* synthetic */ b(int i, long j, long j2, a aVar) {
            this(i, j, j2);
        }

        private b(int i, long j, long j2) {
            this.a = i;
            this.b = j;
            this.c = j2;
        }

        public static b a(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        public void b(Parcel parcel) {
            parcel.writeInt(this.a);
            parcel.writeLong(this.b);
            parcel.writeLong(this.c);
        }
    }

    public /* synthetic */ d(Parcel parcel, a aVar) {
        this(parcel);
    }

    private d(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<b> list, boolean z5, long j4, int i, int i2, int i3) {
        this.a = j;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = j2;
        this.g = j3;
        this.h = Collections.unmodifiableList(list);
        this.i = z5;
        this.j = j4;
        this.k = i;
        this.l = i2;
        this.m = i3;
    }

    public static d a(s sVar, long j, c0 c0Var) {
        List list;
        long j2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        int iX;
        int iX2;
        boolean z5;
        int i2;
        long jA;
        long jZ = sVar.z();
        boolean z6 = (sVar.x() & 128) != 0;
        List list2 = Collections.EMPTY_LIST;
        long jZ2 = -9223372036854775807L;
        if (z6) {
            list = list2;
            j2 = -9223372036854775807L;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            i = 0;
            iX = 0;
            iX2 = 0;
        } else {
            int iX3 = sVar.x();
            boolean z7 = (iX3 & 128) != 0;
            boolean z8 = (iX3 & 64) != 0;
            boolean z9 = (iX3 & 32) != 0;
            boolean z10 = (iX3 & 16) != 0;
            long jA2 = (!z8 || z10) ? -9223372036854775807L : g.a(sVar, j);
            if (!z8) {
                int iX4 = sVar.x();
                ArrayList arrayList = new ArrayList(iX4);
                int i3 = 0;
                while (i3 < iX4) {
                    int iX5 = sVar.x();
                    if (z10) {
                        i2 = iX4;
                        jA = -9223372036854775807L;
                    } else {
                        i2 = iX4;
                        jA = g.a(sVar, j);
                    }
                    arrayList.add(new b(iX5, jA, c0Var.b(jA), null));
                    i3++;
                    iX4 = i2;
                }
                list2 = arrayList;
            }
            if (z9) {
                long jX = sVar.x();
                boolean z11 = (128 & jX) != 0;
                jZ2 = ((((jX & 1) << 32) | sVar.z()) * 1000) / 90;
                z5 = z11;
            } else {
                z5 = false;
            }
            int iD = sVar.D();
            long j3 = jA2;
            j2 = jZ2;
            jZ2 = j3;
            iX = sVar.x();
            iX2 = sVar.x();
            i = iD;
            z4 = z5;
            z = z7;
            z2 = z8;
            list = list2;
            z3 = z10;
        }
        return new d(jZ, z6, z, z2, z3, jZ2, c0Var.b(jZ2), list, z4, j2, i, iX, iX2);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f);
        parcel.writeLong(this.g);
        int size = this.h.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            this.h.get(i2).b(parcel);
        }
        parcel.writeByte(this.i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m);
    }

    private d(Parcel parcel) {
        this.a = parcel.readLong();
        this.b = parcel.readByte() == 1;
        this.c = parcel.readByte() == 1;
        this.d = parcel.readByte() == 1;
        this.e = parcel.readByte() == 1;
        this.f = parcel.readLong();
        this.g = parcel.readLong();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(b.a(parcel));
        }
        this.h = Collections.unmodifiableList(arrayList);
        this.i = parcel.readByte() == 1;
        this.j = parcel.readLong();
        this.k = parcel.readInt();
        this.l = parcel.readInt();
        this.m = parcel.readInt();
    }
}
