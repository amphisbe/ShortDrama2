package p034Il;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import io.adjoe.sdk.Playtime;
import io.adjoe.sdk.internal.C3402ILl;
import io.adjoe.sdk.internal.C3403lIII;
import io.adjoe.sdk.internal.I11L;
import io.adjoe.sdk.internal.llI;
import java.time.format.DateTimeFormatter;

/* JADX INFO: renamed from: I丨l.lIIiIlL丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class lIIiIlL {
    public static void IL1Iii(Context context) {
        DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            llI lliIL1Iii = llI.f30634ILil.IL1Iii(context);
            Boolean bool = Boolean.FALSE;
            if (!((Boolean) lliIL1Iii.m10913IL(CmcdConfiguration.KEY_BUFFER_LENGTH, Boolean.class, bool)).booleanValue()) {
                iIlL1.m1228L11I(Playtime.TAG, "Skipping PIR Progress Check, PIR Disabled for SDK");
                return;
            }
            if (((Boolean) lliIL1Iii.m10913IL("w", Boolean.class, bool)).booleanValue()) {
                iIlL1.m1228L11I(Playtime.TAG, "Skipping PIR Progress Check, SDK is disabled");
                return;
            }
            if (C3403lIII.f30629ILil.IL1Iii(context).m109051().isEmpty()) {
                iIlL1.m1228L11I(Playtime.TAG, "Skipping PIR Progress Check, No PIR campaigns installed");
                return;
            }
            long jLongValue = ((Long) lliIL1Iii.m10913IL("bn", Long.class, 0L)).longValue() + 60000;
            if (jLongValue < jCurrentTimeMillis) {
                C3402ILl.f30577IL1Iii.m10856IL().m109331(context);
                lliIL1Iii.m10916lLi1LL("bn", Long.valueOf(jCurrentTimeMillis));
            } else {
                iIlL1.m1228L11I(Playtime.TAG, "Skipping PIR Progress Check, we've checked too recently. Next at " + I11L.m10822lIiI(jLongValue));
            }
        } catch (Exception e) {
            iIlL1.m1231il(Playtime.TAG, "Exception while checking PIR progress", e);
        }
    }
}
