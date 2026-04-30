package p034Il;

import android.content.Context;
import com.smartdigimkt.o1.b;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.internal.llI;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: I丨l.丨丨, reason: contains not printable characters */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class AbstractC0028 {
    public static Map I1I(Context context, PlaytimeParams playtimeParams) {
        if (playtimeParams == null || playtimeParams.isEmpty()) {
            playtimeParams = IL1Iii(context);
        }
        HashMap map = new HashMap();
        if (playtimeParams == null) {
            iIlL1.m1228L11I("AhmedMutahar", "Adjoe Params is null");
            return map;
        }
        String str = playtimeParams.uaNetwork;
        if (str != null) {
            map.put("ua_network", str);
        }
        String str2 = playtimeParams.uaChannel;
        if (str2 != null) {
            map.put("ua_channel", str2);
        }
        String str3 = playtimeParams.uaSubPublisherCleartext;
        if (str3 != null) {
            map.put("ua_subpublisher_cleartext", str3);
        }
        String str4 = playtimeParams.uaSubPublisherEncrypted;
        if (str4 != null) {
            map.put("ua_subpublisher_encrypted", str4);
        }
        String str5 = playtimeParams.placement;
        if (str5 != null) {
            map.put("placement", str5);
        }
        return map;
    }

    public static PlaytimeParams IL1Iii(Context context) {
        llI lliIL1Iii = llI.f30634ILil.IL1Iii(context);
        return new PlaytimeParams.Builder().setUaNetwork((String) lliIL1Iii.m10913IL("ah", String.class, null)).setUaChannel((String) lliIL1Iii.m10913IL(b.a3, String.class, null)).setUaSubPublisherCleartext((String) lliIL1Iii.m10913IL("auspc", String.class, null)).setUaSubPublisherEncrypted((String) lliIL1Iii.m10913IL("auspe", String.class, null)).setPlacement((String) lliIL1Iii.m10913IL("aop", String.class, null)).build();
    }

    public static void ILil(Context context, PlaytimeParams playtimeParams) {
        if (context == null || playtimeParams == null) {
            return;
        }
        llI lliIL1Iii = llI.f30634ILil.IL1Iii(context);
        lliIL1Iii.m10916lLi1LL("ah", playtimeParams.uaNetwork);
        lliIL1Iii.m10916lLi1LL(b.a3, playtimeParams.uaChannel);
        lliIL1Iii.m10916lLi1LL("auspc", playtimeParams.uaSubPublisherCleartext);
        lliIL1Iii.m10916lLi1LL("auspe", playtimeParams.uaSubPublisherEncrypted);
        lliIL1Iii.m10916lLi1LL("aop", playtimeParams.placement);
    }
}
