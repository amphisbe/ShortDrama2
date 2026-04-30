package com.inmobi.media;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Z implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<Z> CREATOR = new Y();
    public final long a;
    public final String b;
    public Map c;
    public String d;
    public final String e;
    public final String f;
    public String g;
    public String h;
    public String i;
    public boolean j;
    public String k;

    public Z(long j, String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
        this.h = "";
        this.i = "activity";
        this.a = j;
        this.b = str;
        this.e = str2;
        this.b = str == null ? "" : str;
        this.f = str3;
    }

    public static /* synthetic */ void c() {
    }

    public static /* synthetic */ void k() {
    }

    public static /* synthetic */ void n() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Z)) {
            return false;
        }
        Z z = (Z) obj;
        return this.a == z.a && Intrinsics.areEqual(this.i, z.i) && Intrinsics.areEqual(this.b, z.b) && Intrinsics.areEqual(this.e, z.e);
    }

    @Nullable
    public final String b() {
        return this.e;
    }

    @NotNull
    public final String d() {
        String str = this.g;
        Intrinsics.checkNotNull(str);
        return str;
    }

    @Nullable
    public final String e() {
        return this.k;
    }

    @Nullable
    public final Map<String, String> f() {
        return this.c;
    }

    public final long g() {
        return this.a;
    }

    @NotNull
    public final String h() {
        return "im";
    }

    public int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.e;
        return this.i.hashCode() + ((i + (str != null ? str.hashCode() : 0)) * 30);
    }

    @Nullable
    public final String i() {
        return this.d;
    }

    @NotNull
    public final String j() {
        return this.i;
    }

    public final long l() {
        return this.a;
    }

    @Nullable
    public final String m() {
        return this.f;
    }

    @Nullable
    public final String o() {
        return this.b;
    }

    public final boolean p() {
        return this.j;
    }

    @NotNull
    public String toString() {
        return String.valueOf(this.a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.a);
        dest.writeString(this.i);
        dest.writeString(this.e);
    }

    public final void a(@Nullable Map<String, String> map) {
        this.c = map;
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.i = str;
    }

    @NotNull
    public final String a() {
        return this.h;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.h = str;
    }

    public Z(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this.h = "";
        String str = "activity";
        this.i = "activity";
        this.a = parcel.readLong();
        String string = parcel.readString();
        if (string != null && !Intrinsics.areEqual(string, "activity") && Intrinsics.areEqual(string, "others")) {
            str = "others";
        }
        this.i = str;
        this.e = parcel.readString();
    }
}
