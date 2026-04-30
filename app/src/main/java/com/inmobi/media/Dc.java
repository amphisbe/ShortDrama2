package com.inmobi.media;

import com.inmobi.commons.utils.json.Constructor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class Dc {
    public Constructor a;

    @NotNull
    public final Constructor<Object> a() {
        return this.a;
    }

    public Dc(Constructor constructor) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        this.a = constructor;
    }

    public final void a(@NotNull Constructor<Object> constructor) {
        Intrinsics.checkNotNullParameter(constructor, "<set-?>");
        this.a = constructor;
    }
}
