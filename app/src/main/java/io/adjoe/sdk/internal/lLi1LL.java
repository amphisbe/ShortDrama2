package io.adjoe.sdk.internal;

import android.content.Context;
import androidx.work.BackoffPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;
import io.adjoe.sdk.Playtime;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034Il.IIiI;
import p034Il.iIlL1;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final IL1Iii f30650IL1Iii = new IL1Iii(null);

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.l丨Li1LL$IL1Iii */
    public static final class IL1Iii {
        public IL1Iii() {
        }

        public /* synthetic */ IL1Iii(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Can't wrap try/catch for region: R(22:126|3|4|130|5|(1:7)(2:13|(1:15)(2:16|(1:18)(2:19|(1:21)(18:22|125|(2:24|25)(2:28|(4:30|(1:32)(1:33)|(1:35)|36)(2:37|38))|40|41|129|42|(1:44)(2:48|(1:50)(2:51|(1:53)(2:54|(1:56)(2:57|(1:59)(2:60|(13:62|(1:64)(1:65)|(1:67)|68|72|128|73|(1:75)(2:79|(1:81)(8:82|127|(2:84|85)(2:89|(1:91)(2:92|(1:94)(2:95|(8:97|(1:99)(1:100)|(1:102)|103|107|(1:112)(1:111)|113|(2:115|131)(3:(2:120|132)|121|133))(2:104|105))))|86|107|(2:109|112)(0)|113|(0)(0)))|76|107|(0)(0)|113|(0)(0))(2:69|70))))))|45|72|128|73|(0)(0)|76|107|(0)(0)|113|(0)(0)))))|8|40|41|129|42|(0)(0)|45|72|128|73|(0)(0)|76|107|(0)(0)|113|(0)(0)) */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x012a, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x01c9, code lost:
        
            r0.printStackTrace();
            r5 = r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x01f8, code lost:
        
            r0 = e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x01f9, code lost:
        
            r7 = false;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:109:0x02a9 A[Catch: Exception -> 0x004e, TryCatch #1 {Exception -> 0x004e, blocks: (B:3:0x001b, B:5:0x0033, B:7:0x0041, B:40:0x00fe, B:42:0x0112, B:44:0x0120, B:72:0x01cc, B:73:0x01df, B:75:0x01ed, B:107:0x02a0, B:109:0x02a9, B:120:0x02c7, B:121:0x02cb, B:79:0x01fc, B:81:0x0206, B:82:0x0212, B:85:0x021d, B:106:0x029d, B:89:0x022b, B:91:0x0236, B:92:0x0243, B:94:0x024d, B:95:0x025a, B:97:0x0264, B:99:0x0268, B:102:0x026f, B:103:0x0273, B:104:0x0280, B:105:0x029c, B:48:0x012d, B:50:0x0137, B:51:0x0142, B:53:0x014c, B:54:0x0156, B:56:0x0160, B:57:0x016d, B:59:0x0177, B:60:0x0184, B:62:0x0190, B:64:0x0194, B:67:0x019b, B:68:0x019f, B:69:0x01ac, B:70:0x01c8, B:71:0x01c9, B:13:0x0057, B:15:0x0061, B:16:0x006b, B:18:0x0075, B:19:0x0081, B:21:0x008b, B:22:0x0098, B:25:0x00a7, B:39:0x00fb, B:28:0x00b5, B:30:0x00c2, B:32:0x00c6, B:35:0x00cd, B:36:0x00d1, B:37:0x00de, B:38:0x00fa), top: B:126:0x001b, inners: #4 }] */
        /* JADX WARN: Removed duplicated region for block: B:112:0x02bb  */
        /* JADX WARN: Removed duplicated region for block: B:115:0x02bf  */
        /* JADX WARN: Removed duplicated region for block: B:116:0x02c0  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0120 A[Catch: Exception -> 0x004e, ClassCastException -> 0x012a, TryCatch #4 {ClassCastException -> 0x012a, blocks: (B:42:0x0112, B:44:0x0120, B:48:0x012d, B:50:0x0137, B:51:0x0142, B:53:0x014c, B:54:0x0156, B:56:0x0160, B:57:0x016d, B:59:0x0177, B:60:0x0184, B:62:0x0190, B:64:0x0194, B:67:0x019b, B:68:0x019f, B:69:0x01ac, B:70:0x01c8), top: B:129:0x0112, outer: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x012d A[Catch: Exception -> 0x004e, ClassCastException -> 0x012a, TryCatch #4 {ClassCastException -> 0x012a, blocks: (B:42:0x0112, B:44:0x0120, B:48:0x012d, B:50:0x0137, B:51:0x0142, B:53:0x014c, B:54:0x0156, B:56:0x0160, B:57:0x016d, B:59:0x0177, B:60:0x0184, B:62:0x0190, B:64:0x0194, B:67:0x019b, B:68:0x019f, B:69:0x01ac, B:70:0x01c8), top: B:129:0x0112, outer: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:75:0x01ed A[Catch: Exception -> 0x004e, ClassCastException -> 0x01f8, TryCatch #1 {Exception -> 0x004e, blocks: (B:3:0x001b, B:5:0x0033, B:7:0x0041, B:40:0x00fe, B:42:0x0112, B:44:0x0120, B:72:0x01cc, B:73:0x01df, B:75:0x01ed, B:107:0x02a0, B:109:0x02a9, B:120:0x02c7, B:121:0x02cb, B:79:0x01fc, B:81:0x0206, B:82:0x0212, B:85:0x021d, B:106:0x029d, B:89:0x022b, B:91:0x0236, B:92:0x0243, B:94:0x024d, B:95:0x025a, B:97:0x0264, B:99:0x0268, B:102:0x026f, B:103:0x0273, B:104:0x0280, B:105:0x029c, B:48:0x012d, B:50:0x0137, B:51:0x0142, B:53:0x014c, B:54:0x0156, B:56:0x0160, B:57:0x016d, B:59:0x0177, B:60:0x0184, B:62:0x0190, B:64:0x0194, B:67:0x019b, B:68:0x019f, B:69:0x01ac, B:70:0x01c8, B:71:0x01c9, B:13:0x0057, B:15:0x0061, B:16:0x006b, B:18:0x0075, B:19:0x0081, B:21:0x008b, B:22:0x0098, B:25:0x00a7, B:39:0x00fb, B:28:0x00b5, B:30:0x00c2, B:32:0x00c6, B:35:0x00cd, B:36:0x00d1, B:37:0x00de, B:38:0x00fa), top: B:126:0x001b, inners: #4 }] */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01fc A[Catch: Exception -> 0x004e, ClassCastException -> 0x01f8, TryCatch #1 {Exception -> 0x004e, blocks: (B:3:0x001b, B:5:0x0033, B:7:0x0041, B:40:0x00fe, B:42:0x0112, B:44:0x0120, B:72:0x01cc, B:73:0x01df, B:75:0x01ed, B:107:0x02a0, B:109:0x02a9, B:120:0x02c7, B:121:0x02cb, B:79:0x01fc, B:81:0x0206, B:82:0x0212, B:85:0x021d, B:106:0x029d, B:89:0x022b, B:91:0x0236, B:92:0x0243, B:94:0x024d, B:95:0x025a, B:97:0x0264, B:99:0x0268, B:102:0x026f, B:103:0x0273, B:104:0x0280, B:105:0x029c, B:48:0x012d, B:50:0x0137, B:51:0x0142, B:53:0x014c, B:54:0x0156, B:56:0x0160, B:57:0x016d, B:59:0x0177, B:60:0x0184, B:62:0x0190, B:64:0x0194, B:67:0x019b, B:68:0x019f, B:69:0x01ac, B:70:0x01c8, B:71:0x01c9, B:13:0x0057, B:15:0x0061, B:16:0x006b, B:18:0x0075, B:19:0x0081, B:21:0x008b, B:22:0x0098, B:25:0x00a7, B:39:0x00fb, B:28:0x00b5, B:30:0x00c2, B:32:0x00c6, B:35:0x00cd, B:36:0x00d1, B:37:0x00de, B:38:0x00fa), top: B:126:0x001b, inners: #4 }] */
        /* JADX WARN: Type inference failed for: r11v1 */
        /* JADX WARN: Type inference failed for: r11v2 */
        /* JADX WARN: Type inference failed for: r11v21 */
        /* JADX WARN: Type inference failed for: r11v25 */
        /* JADX WARN: Type inference failed for: r11v26 */
        /* JADX WARN: Type inference failed for: r11v27 */
        /* JADX WARN: Type inference failed for: r11v28 */
        /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Class] */
        /* JADX WARN: Type inference failed for: r13v18 */
        /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Boolean, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r13v4 */
        /* JADX WARN: Type inference failed for: r13v5 */
        /* JADX WARN: Type inference failed for: r13v6 */
        /* JADX WARN: Type inference failed for: r15v17 */
        /* JADX WARN: Type inference failed for: r15v18 */
        /* JADX WARN: Type inference failed for: r15v19 */
        /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.Number, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r15v20 */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Boolean, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r5v5 */
        /* JADX WARN: Type inference failed for: r5v7 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void IL1Iii(android.content.Context r21) {
            /*
                Method dump skipped, instruction units count: 776
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.lLi1LL.IL1Iii.IL1Iii(android.content.Context):void");
        }

        public final void ILil(Context context) {
            iIlL1.m1228L11I(Playtime.TAG, "running trigger worker");
            if (!IIiI.ILil()) {
                iIlL1.I1I(Playtime.TAG, "WorkManager can only be triggered on main process");
                return;
            }
            try {
                OneTimeWorkRequest.Builder builderAddTag = new OneTimeWorkRequest.Builder(TriggerWorker.class).addTag("TriggerWorker");
                Intrinsics.checkNotNullExpressionValue(builderAddTag, "addTag(...)");
                OneTimeWorkRequest.Builder builder = builderAddTag;
                builder.setBackoffCriteria(BackoffPolicy.LINEAR, 10000L, TimeUnit.MILLISECONDS);
                builder.setInitialDelay(5L, TimeUnit.SECONDS);
                OneTimeWorkRequest oneTimeWorkRequestBuild = builder.build();
                Intrinsics.checkNotNullExpressionValue(oneTimeWorkRequestBuild, "build(...)");
                Intrinsics.checkNotNull(context);
                WorkManager.getInstance(context).enqueueUniqueWork("RUN_TRIGGER", ExistingWorkPolicy.KEEP, oneTimeWorkRequestBuild);
            } catch (Exception e) {
                iIlL1.m1226IiL(Playtime.TAG, "Unable to startTriggerWorker", e);
            }
        }
    }
}
