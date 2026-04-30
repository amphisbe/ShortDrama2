package io.adjoe.sdk.internal;

import android.content.BroadcastReceiver;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DeviceStatusTracker extends BroadcastReceiver {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onReceive(android.content.Context r5, android.content.Intent r6) {
        /*
            r4 = this;
            if (r6 == 0) goto L68
            java.lang.String r0 = r6.getAction()     // Catch: java.lang.Exception -> L2c
            if (r0 == 0) goto L68
            java.lang.String r6 = r6.getAction()     // Catch: java.lang.Exception -> L2c
            int r0 = r6.hashCode()     // Catch: java.lang.Exception -> L2c
            r1 = 257757490(0xf5d1132, float:1.0899453E-29)
            r2 = 1
            r3 = 2
            if (r0 == r1) goto L38
            r1 = 798292259(0x2f94f923, float:2.7098065E-10)
            if (r0 == r1) goto L2e
            r1 = 823795052(0x311a1d6c, float:2.2426674E-9)
            if (r0 == r1) goto L22
            goto L42
        L22:
            java.lang.String r0 = "android.intent.action.USER_PRESENT"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Exception -> L2c
            if (r6 == 0) goto L42
            r6 = r3
            goto L43
        L2c:
            r5 = move-exception
            goto L63
        L2e:
            java.lang.String r0 = "android.intent.action.BOOT_COMPLETED"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Exception -> L2c
            if (r6 == 0) goto L42
            r6 = r2
            goto L43
        L38:
            java.lang.String r0 = "android.intent.action.DREAMING_STOPPED"
            boolean r6 = r6.equals(r0)     // Catch: java.lang.Exception -> L2c
            if (r6 == 0) goto L42
            r6 = 0
            goto L43
        L42:
            r6 = -1
        L43:
            if (r6 == 0) goto L50
            if (r6 == r2) goto L4a
            if (r6 == r3) goto L4a
            goto L68
        L4a:
            io.adjoe.sdk.internal.l丨Li1LL$IL1Iii r6 = io.adjoe.sdk.internal.lLi1LL.f30650IL1Iii     // Catch: java.lang.Exception -> L2c
            r6.IL1Iii(r5)     // Catch: java.lang.Exception -> L2c
            return
        L50:
            io.adjoe.sdk.internal.llI$IL1Iii r6 = io.adjoe.sdk.internal.llI.f30634ILil     // Catch: java.lang.Exception -> L2c
            io.adjoe.sdk.internal.llI r6 = r6.IL1Iii(r5)     // Catch: java.lang.Exception -> L2c
            java.lang.String r0 = "o"
            java.lang.Boolean r1 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L2c
            r6.m10916lLi1LL(r0, r1)     // Catch: java.lang.Exception -> L2c
            io.adjoe.sdk.internal.l丨Li1LL$IL1Iii r6 = io.adjoe.sdk.internal.lLi1LL.f30650IL1Iii     // Catch: java.lang.Exception -> L2c
            r6.IL1Iii(r5)     // Catch: java.lang.Exception -> L2c
            return
        L63:
            java.lang.String r6 = "Pokemon"
            p034Il.iIlL1.m1230lLi1LL(r6, r5)
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.DeviceStatusTracker.onReceive(android.content.Context, android.content.Intent):void");
    }
}
