package com.google.firebase.heartbeatinfo;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public interface HeartBeatInfo {

    public enum HeartBeat {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);

        private final int code;

        public int getCode() {
            return this.code;
        }

        HeartBeat(int i) {
            this.code = i;
        }
    }

    @NonNull
    HeartBeat IL1Iii(@NonNull String str);
}
