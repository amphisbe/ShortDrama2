package com.inmobi.media;

import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class X {

    @NotNull
    private final String a;
    private long b;

    @Nullable
    private Map<String, String> c;

    @Nullable
    private String d;

    @Nullable
    private String e;

    @NotNull
    private final String f;

    @NotNull
    private String g;
    private boolean h;

    @NotNull
    private String i;

    @Nullable
    private String j;

    private static /* synthetic */ void b() {
    }

    private static /* synthetic */ void c() {
    }

    @NotNull
    public final X a(long j) {
        this.b = j;
        return this;
    }

    public X(@NotNull String mAdType) {
        Intrinsics.checkNotNullParameter(mAdType, "mAdType");
        this.a = mAdType;
        this.b = Long.MIN_VALUE;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f = string;
        this.g = "";
        this.i = "activity";
    }

    @NotNull
    public final X a(@NotNull Z placement) {
        Intrinsics.checkNotNullParameter(placement, "placement");
        this.b = placement.g();
        this.i = placement.j();
        this.c = placement.f();
        this.g = placement.a();
        return this;
    }

    @NotNull
    public final X b(@Nullable String str) {
        this.j = str;
        return this;
    }

    @NotNull
    public final X c(@Nullable String str) {
        this.d = str;
        return this;
    }

    @NotNull
    public final X d(@NotNull String m10Context) {
        Intrinsics.checkNotNullParameter(m10Context, "m10Context");
        this.i = m10Context;
        return this;
    }

    @NotNull
    public final X e(@Nullable String str) {
        this.e = str;
        return this;
    }

    @NotNull
    public final X a(@NotNull String adSize) {
        Intrinsics.checkNotNullParameter(adSize, "adSize");
        this.g = adSize;
        return this;
    }

    @NotNull
    public final X a(@Nullable Map<String, String> map) {
        this.c = map;
        return this;
    }

    @NotNull
    public final X a(boolean z) {
        this.h = z;
        return this;
    }

    @NotNull
    public final Z a() throws IllegalStateException {
        String str;
        long j = this.b;
        if (j != Long.MIN_VALUE) {
            Map<String, String> map = this.c;
            if (map == null || (str = map.get("tp")) == null) {
                str = "";
            }
            Z z = new Z(j, str, this.a, this.e, null);
            z.d = this.d;
            z.a(this.c);
            z.a(this.g);
            z.b(this.i);
            z.g = this.f;
            z.j = this.h;
            z.k = this.j;
            return z;
        }
        throw new IllegalStateException("When the integration type is IM, IM-Plc can't be empty");
    }
}
