package p020IlLLl;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.cache.ContentMetadata;

/* JADX INFO: renamed from: IlL丨Ll.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract /* synthetic */ class IiL {
    public static long IL1Iii(ContentMetadata contentMetadata) {
        return contentMetadata.get("exo_len", -1L);
    }

    public static Uri ILil(ContentMetadata contentMetadata) {
        String str = contentMetadata.get("exo_redir", (String) null);
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }
}
