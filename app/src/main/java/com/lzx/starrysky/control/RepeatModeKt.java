package com.lzx.starrysky.control;

import kotlin.Metadata;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0004\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0006"}, d2 = {"isModeNone", "", "", "isModeOne", "isModeShuffle", "isModeReverse", "starrysky_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RepeatModeKt {
    public static final boolean isModeNone(int i) {
        return i == 100;
    }

    public static final boolean isModeOne(int i) {
        return i == 200;
    }

    public static final boolean isModeReverse(int i) {
        return i == 400;
    }

    public static final boolean isModeShuffle(int i) {
        return i == 300;
    }
}
