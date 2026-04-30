package liIi;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.credentials.IL1Iii;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class LLL {
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static boolean m13107IL(SharedPreferences sharedPreferences, boolean z) {
        return sharedPreferences.contains("proxy_retention") && sharedPreferences.getBoolean("proxy_retention", false) == z;
    }

    public static boolean I1I(Context context) {
        return ILil(context).getBoolean("proxy_notification_initialized", false);
    }

    public static SharedPreferences ILil(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    public static void Ilil(Context context, boolean z) {
        SharedPreferences.Editor editorEdit = ILil(context).edit();
        editorEdit.putBoolean("proxy_notification_initialized", z);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static void m13108iILLL1(Context context, boolean z) {
        SharedPreferences.Editor editorEdit = ILil(context).edit();
        editorEdit.putBoolean("proxy_retention", z);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m13109lLi1LL(final Context context, l1IIi1 l1iii1, final boolean z) {
        if (PlatformVersion.isAtLeastQ() && !m13107IL(ILil(context), z)) {
            l1iii1.m13146il(z).addOnSuccessListener(new IL1Iii(), new OnSuccessListener() { // from class: liIi.l丨liiI1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    LLL.m13108iILLL1(context, z);
                }
            });
        }
    }
}
