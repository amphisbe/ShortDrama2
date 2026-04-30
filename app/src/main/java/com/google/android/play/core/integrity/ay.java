package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import p019IlILil.iILLL1;
import p019IlILil.llliI;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
final class ay {
    private final llliI a;
    private final llliI b;

    public final ax a(Activity activity, TaskCompletionSource taskCompletionSource, iILLL1 iilll1) {
        Context context = (Context) this.a.a();
        context.getClass();
        t tVar = (t) this.b.a();
        tVar.getClass();
        activity.getClass();
        iilll1.getClass();
        return new ax(context, tVar, activity, taskCompletionSource, iilll1);
    }

    public ay(llliI lllii, llliI lllii2) {
        this.a = lllii;
        this.b = lllii2;
    }
}
