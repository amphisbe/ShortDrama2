package com.google.firebase.dynamiclinks;

import android.content.Intent;
import com.google.android.gms.tasks.Task;
import com.google.firebase.dynamiclinks.IL1Iii;
import com.google.firebase.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public abstract class ILil {
    public abstract IL1Iii.I1I IL1Iii();

    public abstract Task ILil(Intent intent);

    public static synchronized ILil I1I() {
        return m6670IL(lLi1LL.m6748lIiI());
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static synchronized ILil m6670IL(lLi1LL lli1ll) {
        return (ILil) lli1ll.m6756il(ILil.class);
    }
}
