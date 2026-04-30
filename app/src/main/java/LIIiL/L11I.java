package LIIiL;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.safedk.android.utils.Logger;
import java.io.File;

/* JADX INFO: renamed from: LIIiL.L丨1丨1丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class L11I {
    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static void IL1Iii(Context context, String str) {
        Uri uriFromFile;
        Intent intent = new Intent("android.intent.action.VIEW");
        boolean z = p026I1L.I1I.I1I(str) || p026I1L.I1I.m1092iILLL1(str);
        if (lIiI.m1928lLi1LL()) {
            uriFromFile = z ? Uri.parse(str) : Uri.fromFile(new File(str));
        } else if (!lIiI.IL1Iii()) {
            uriFromFile = z ? Uri.parse(str) : Uri.fromFile(new File(str));
        } else if (z) {
            uriFromFile = Uri.parse(str);
        } else {
            uriFromFile = FileProvider.getUriForFile(context, context.getPackageName() + ".luckProvider", new File(str));
        }
        intent.addFlags(268468224);
        intent.addFlags(1);
        intent.setDataAndType(uriFromFile, "video/*");
        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
    }
}
