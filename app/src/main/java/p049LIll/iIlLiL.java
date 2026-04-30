package p049LIll;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.io.InputStream;
import org.apache.commons.io.IOUtils;
import p049LIll.Lil;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class iIlLiL implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Lil f22612IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Resources f22613ILil;

    public static class I1I implements LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Resources f22614IL1Iii;

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new iIlLiL(this.f22614IL1Iii, llliI.I1I());
        }

        public I1I(Resources resources) {
            this.f22614IL1Iii = resources;
        }
    }

    public static final class IL1Iii implements LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Resources f22615IL1Iii;

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new iIlLiL(this.f22615IL1Iii, iii1.m2094IL(Uri.class, AssetFileDescriptor.class));
        }

        public IL1Iii(Resources resources) {
            this.f22615IL1Iii = resources;
        }
    }

    public static class ILil implements LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Resources f22616IL1Iii;

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new iIlLiL(this.f22616IL1Iii, iii1.m2094IL(Uri.class, InputStream.class));
        }

        public ILil(Resources resources) {
            this.f22616IL1Iii = resources;
        }
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
    public boolean ILil(Integer num) {
        return true;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Uri m2096IL(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f22613ILil.getResourcePackageName(num.intValue()) + IOUtils.DIR_SEPARATOR_UNIX + this.f22613ILil.getResourceTypeName(num.intValue()) + IOUtils.DIR_SEPARATOR_UNIX + this.f22613ILil.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException unused) {
            Log.isLoggable("ResourceLoader", 5);
            return null;
        }
    }

    public iIlLiL(Resources resources, Lil lil) {
        this.f22613ILil = resources;
        this.f22612IL1Iii = lil;
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(Integer num, int i, int i2, lLi1LL lli1ll) {
        Uri uriM2096IL = m2096IL(num);
        if (uriM2096IL == null) {
            return null;
        }
        return this.f22612IL1Iii.IL1Iii(uriM2096IL, i, i2, lli1ll);
    }
}
