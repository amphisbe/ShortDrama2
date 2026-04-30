package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Binder;
import android.os.Process;
import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.IiL;

/* JADX INFO: renamed from: com.google.firebase.messaging.iI丨LLL1, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public class iILLL1 extends Binder {

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final IL1Iii f7571ill;

    /* JADX INFO: renamed from: com.google.firebase.messaging.iI丨LLL1$IL1Iii */
    public interface IL1Iii {
        Task<Void> IL1Iii(Intent intent);
    }

    public iILLL1(IL1Iii iL1Iii) {
        this.f7571ill = iL1Iii;
    }

    public void ILil(final IiL.IL1Iii iL1Iii) {
        if (Binder.getCallingUid() == Process.myUid()) {
            Log.isLoggable("FirebaseMessaging", 3);
            this.f7571ill.IL1Iii(iL1Iii.f27202IL1Iii).addOnCompleteListener(new androidx.credentials.IL1Iii(), new OnCompleteListener() { // from class: liIi.丨i1丨1i
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    iL1Iii.m6822IL();
                }
            });
            return;
        }
        throw new SecurityException("Binding only allowed within app");
    }
}
