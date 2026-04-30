package io.adjoe.sdk.internal;

import android.os.SystemClock;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class b1 {

    public static final class IL1Iii extends b1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public long f30602IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public long f30603ILil;

        public IL1Iii() {
            super(b.a, null);
            I1I();
        }

        @Override // io.adjoe.sdk.internal.b1
        public final Object ILil() {
            return Long.valueOf(this.f30603ILil - this.f30602IL1Iii);
        }

        public final void I1I() {
            this.f30602IL1Iii = SystemClock.uptimeMillis();
        }

        @Override // io.adjoe.sdk.internal.b1
        public final void IL1Iii() {
            this.f30603ILil = SystemClock.uptimeMillis();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {
        public static final b a;
        private static final /* synthetic */ b[] b;

        public static b[] values() {
            return (b[]) b.clone();
        }

        static {
            b bVar = new b();
            a = bVar;
            b[] bVarArr = {bVar};
            b = bVarArr;
            EnumEntriesKt.enumEntries(bVarArr);
        }

        private b() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b1(b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this();
        b bVar2 = b.a;
    }

    public abstract void IL1Iii();

    public abstract Object ILil();

    public b1() {
    }
}
