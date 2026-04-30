package com.tapjoy;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class TJAppSetId {
    public void fetch(Context context, TJTaskHandler<String> tJTaskHandler) {
        try {
            AppSet.getClient(context.getApplicationContext()).getAppSetIdInfo().addOnSuccessListener(new com.tapjoy.internal.q0(tJTaskHandler));
        } catch (Exception e) {
            Locale locale = Locale.ENGLISH;
            TapjoyLog.d("AppSetId class not found: " + e.getMessage());
            tJTaskHandler.onComplete("");
        }
    }
}
