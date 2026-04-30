package p052LLIl11l;

import LliLiLl.IiL;
import LliLiLl.iILLL1;
import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import com.safedk.android.analytics.brandsafety.m;
import com.safedk.android.analytics.events.RedirectEvent;
import java.util.Locale;
import p026I1L.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class IL1Iii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f22702IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL f22703ILil;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final Uri f22700I1I = MediaStore.Files.getContentUri(RedirectEvent.h);

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final String[] f1527IL = {"_id", "_data", "mime_type", "width", "height", "duration", "_size", "bucket_display_name", "_display_name", "bucket_id", "date_added", "orientation"};

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public static final String[] f22701Ilil = {"_id", "_data", "mime_type", "width", "height", "duration", "_size", "bucket_display_name", "_display_name", "bucket_id", "date_added", "orientation", "COUNT(*) AS count"};

    public abstract void loadAllAlbum(iILLL1 iilll1);

    public abstract void loadOnlyInAppDirAllMedia(LliLiLl.lLi1LL lli1ll);

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract void mo2186lLi1LL(long j, int i, int i2, IiL iiL);

    public lLi1LL IL1Iii() {
        return this.f22703ILil;
    }

    public Context ILil() {
        return this.f22702IL1Iii;
    }

    public IL1Iii(Context context, lLi1LL lli1ll) {
        this.f22702IL1Iii = context;
        this.f22703ILil = lli1ll;
    }

    public String I1I() {
        long j;
        if (IL1Iii().f684llL1ii == 0) {
            j = Long.MAX_VALUE;
        } else {
            j = IL1Iii().f684llL1ii;
        }
        return String.format(Locale.CHINA, "%d <%s duration and duration <= %d", Long.valueOf(Math.max(0L, IL1Iii().f683lIlii)), m.ae, Long.valueOf(j));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String Ilil() {
        /*
            r10 = this;
            I丨1L.l丨Li1LL r0 = r10.IL1Iii()
            java.util.List r0 = r0.f646IIiI
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>(r0)
            java.util.Iterator r0 = r1.iterator()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r3 = -1
        L15:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L99
            java.lang.Object r4 = r0.next()
            java.lang.String r4 = (java.lang.String) r4
            boolean r5 = android.text.TextUtils.isEmpty(r4)
            if (r5 == 0) goto L28
            goto L15
        L28:
            I丨1L.l丨Li1LL r5 = r10.IL1Iii()
            int r5 = r5.f21862IL1Iii
            int r6 = p026I1L.IL.m1102IL()
            java.lang.String r7 = "audio"
            java.lang.String r8 = "image"
            if (r5 != r6) goto L45
            boolean r5 = r4.startsWith(r8)
            if (r5 != 0) goto L15
            boolean r5 = r4.startsWith(r7)
            if (r5 == 0) goto L79
            goto L15
        L45:
            I丨1L.l丨Li1LL r5 = r10.IL1Iii()
            int r5 = r5.f21862IL1Iii
            int r6 = p026I1L.IL.I1I()
            java.lang.String r9 = "video"
            if (r5 != r6) goto L60
            boolean r5 = r4.startsWith(r7)
            if (r5 != 0) goto L15
            boolean r5 = r4.startsWith(r9)
            if (r5 == 0) goto L79
            goto L15
        L60:
            I丨1L.l丨Li1LL r5 = r10.IL1Iii()
            int r5 = r5.f21862IL1Iii
            int r6 = p026I1L.IL.ILil()
            if (r5 != r6) goto L79
            boolean r5 = r4.startsWith(r9)
            if (r5 != 0) goto L15
            boolean r5 = r4.startsWith(r8)
            if (r5 == 0) goto L79
            goto L15
        L79:
            int r3 = r3 + 1
            if (r3 != 0) goto L80
            java.lang.String r5 = " AND "
            goto L82
        L80:
            java.lang.String r5 = " OR "
        L82:
            r2.append(r5)
            java.lang.String r5 = "mime_type"
            r2.append(r5)
            java.lang.String r5 = "='"
            r2.append(r5)
            r2.append(r4)
            java.lang.String r4 = "'"
            r2.append(r4)
            goto L15
        L99:
            I丨1L.l丨Li1LL r0 = r10.IL1Iii()
            int r0 = r0.f21862IL1Iii
            int r3 = p026I1L.IL.m1102IL()
            if (r0 == r3) goto Lbc
            I丨1L.l丨Li1LL r0 = r10.IL1Iii()
            boolean r0 = r0.f702LLlI1
            if (r0 != 0) goto Lbc
            java.lang.String r0 = p026I1L.I1I.Lil()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto Lbc
            java.lang.String r0 = " AND (mime_type!='image/gif')"
            r2.append(r0)
        Lbc:
            java.lang.String r0 = r2.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p052LLIl11l.IL1Iii.Ilil():java.lang.String");
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public String m2185IL() {
        long j;
        if (IL1Iii().f21893llliI == 0) {
            j = Long.MAX_VALUE;
        } else {
            j = IL1Iii().f21893llliI;
        }
        return String.format(Locale.CHINA, "%d <%s _size and _size <= %d", Long.valueOf(Math.max(0L, IL1Iii().f700l)), m.ae, Long.valueOf(j));
    }
}
