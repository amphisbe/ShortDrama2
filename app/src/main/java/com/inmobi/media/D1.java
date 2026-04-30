package com.inmobi.media;

import android.util.SparseArray;
import com.lzx.starrysky.manager.PlaybackStage;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class D1 {
    public static final C1 b;
    public static final SparseArray c;
    public static final D1 d;
    public static final D1 e;
    public static final /* synthetic */ D1[] f;
    public final int a;

    static {
        D1 d1 = new D1(0, 0, "UNKNOWN");
        d = d1;
        D1 d12 = new D1(1, 1, PlaybackStage.PLAYING);
        e = d12;
        D1[] d1Arr = {d1, d12, new D1(2, 2, "PAUSED"), new D1(3, 3, "COMPLETED")};
        f = d1Arr;
        EnumEntriesKt.enumEntries(d1Arr);
        b = new C1();
        c = new SparseArray();
        for (D1 d13 : values()) {
            c.put(d13.a, d13);
        }
    }

    public static D1 valueOf(String str) {
        return (D1) Enum.valueOf(D1.class, str);
    }

    public static D1[] values() {
        return (D1[]) f.clone();
    }

    public D1(int i, int i2, String str) {
        this.a = i2;
    }
}
