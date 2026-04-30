package com.smartdigimkt.g4;

import com.smartdigimkt.e4.a;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class h implements a.b {
    public final String a;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.a;
    }

    public h(String str) {
        this.a = (String) com.smartdigimkt.p4.a.a(str);
    }
}
