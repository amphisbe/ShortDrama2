package com.smartdigimkt.o4;

import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
final class j {
    private static final String a = "exo_";
    private static final String b = "exo_redir";
    private static final String c = "exo_len";

    public static long a(i iVar) {
        return iVar.a("exo_len", -1L);
    }

    @Nullable
    public static Uri b(i iVar) {
        String strA = iVar.a("exo_redir", (String) null);
        if (strA == null) {
            return null;
        }
        return Uri.parse(strA);
    }

    public static void a(k kVar, long j) {
        kVar.a("exo_len", j);
    }

    private j() {
    }

    public static void a(k kVar) {
        kVar.a("exo_len");
    }

    public static void b(k kVar) {
        kVar.a("exo_redir");
    }

    public static void a(k kVar, Uri uri) {
        kVar.a("exo_redir", uri.toString());
    }
}
