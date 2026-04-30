package p124ill;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import llI.I11L;
import p049LIll.Lil;
import p049LIll.LlLI1;
import p049LIll.iIi1;
import p266.lLi1LL;

/* JADX INFO: renamed from: il丨l丨.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes.dex */
public final class IL implements Lil {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final Lil f30455I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f30456IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Lil f30457ILil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Class f15825IL;

    /* JADX INFO: renamed from: il丨l丨.I丨L$I1I */
    public static final class I1I extends IL1Iii {
        public I1I(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: il丨l丨.I丨L$IL1Iii */
    public static abstract class IL1Iii implements LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f30458IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Class f30459ILil;

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public final Lil mo2076IL(iIi1 iii1) {
            return new IL(this.f30458IL1Iii, iii1.m2094IL(File.class, this.f30459ILil), iii1.m2094IL(Uri.class, this.f30459ILil), this.f30459ILil);
        }

        public IL1Iii(Context context, Class cls) {
            this.f30458IL1Iii = context;
            this.f30459ILil = cls;
        }
    }

    /* JADX INFO: renamed from: il丨l丨.I丨L$ILil */
    public static final class ILil extends IL1Iii {
        public ILil(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    /* JADX INFO: renamed from: il丨l丨.I丨L$I丨L, reason: invalid class name and collision with other inner class name */
    public static final class C1065IL implements com.bumptech.glide.load.data.IL {

        /* JADX INFO: renamed from: l丨丨i11, reason: contains not printable characters */
        public static final String[] f15826li11 = {"_data"};

        /* JADX INFO: renamed from: I1L丨11L, reason: contains not printable characters */
        public volatile boolean f15827I1L11L;

        /* JADX INFO: renamed from: IIi丨丨I, reason: contains not printable characters */
        public final int f15828IIiI;

        /* JADX INFO: renamed from: ILL丨Ii, reason: contains not printable characters */
        public volatile com.bumptech.glide.load.data.IL f15829ILLIi;

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public final Lil f15830L11;

        /* JADX INFO: renamed from: LLL, reason: collision with root package name */
        public final lLi1LL f30460LLL;

        /* JADX INFO: renamed from: LlIl丨, reason: contains not printable characters */
        public final Uri f15831LlIl;

        /* JADX INFO: renamed from: iI1i丨I, reason: contains not printable characters */
        public final Class f15832iI1iI;

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Context f15833ill;

        /* JADX INFO: renamed from: l丨liiI1, reason: contains not printable characters */
        public final int f15834lliiI1;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Lil f15835;

        /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
        public final File m10716IiL(Uri uri) {
            try {
                Cursor cursorQuery = this.f15833ill.getContentResolver().query(uri, f15826li11, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } finally {
            }
        }

        @Override // com.bumptech.glide.load.data.IL
        public void cancel() {
            this.f15827I1L11L = true;
            com.bumptech.glide.load.data.IL il2 = this.f15829ILLIi;
            if (il2 != null) {
                il2.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.IL
        public DataSource I1I() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.IL
        public Class IL1Iii() {
            return this.f15832iI1iI;
        }

        @Override // com.bumptech.glide.load.data.IL
        public void ILil() {
            com.bumptech.glide.load.data.IL il2 = this.f15829ILLIi;
            if (il2 != null) {
                il2.ILil();
            }
        }

        /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
        public final boolean m10717iILLL1() {
            return this.f15833ill.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        public C1065IL(Context context, Lil lil, Lil lil2, Uri uri, int i, int i2, lLi1LL lli1ll, Class cls) {
            this.f15833ill = context.getApplicationContext();
            this.f15835 = lil;
            this.f15830L11 = lil2;
            this.f15831LlIl = uri;
            this.f15828IIiI = i;
            this.f15834lliiI1 = i2;
            this.f30460LLL = lli1ll;
            this.f15832iI1iI = cls;
        }

        public final Lil.IL1Iii Ilil() {
            Uri requireOriginal;
            if (Environment.isExternalStorageLegacy()) {
                return this.f15835.IL1Iii(m10716IiL(this.f15831LlIl), this.f15828IIiI, this.f15834lliiI1, this.f30460LLL);
            }
            if (I11L.IL1Iii(this.f15831LlIl)) {
                return this.f15830L11.IL1Iii(this.f15831LlIl, this.f15828IIiI, this.f15834lliiI1, this.f30460LLL);
            }
            if (m10717iILLL1()) {
                requireOriginal = MediaStore.setRequireOriginal(this.f15831LlIl);
            } else {
                requireOriginal = this.f15831LlIl;
            }
            return this.f15830L11.IL1Iii(requireOriginal, this.f15828IIiI, this.f15834lliiI1, this.f30460LLL);
        }

        @Override // com.bumptech.glide.load.data.IL
        /* JADX INFO: renamed from: I丨L */
        public void mo2083IL(Priority priority, IL.IL1Iii iL1Iii) {
            try {
                com.bumptech.glide.load.data.IL ilM10718lLi1LL = m10718lLi1LL();
                if (ilM10718lLi1LL == null) {
                    iL1Iii.mo2105lLi1LL(new IllegalArgumentException("Failed to build fetcher for: " + this.f15831LlIl));
                    return;
                }
                this.f15829ILLIi = ilM10718lLi1LL;
                if (this.f15827I1L11L) {
                    cancel();
                } else {
                    ilM10718lLi1LL.mo2083IL(priority, iL1Iii);
                }
            } catch (FileNotFoundException e) {
                iL1Iii.mo2105lLi1LL(e);
            }
        }

        /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
        public final com.bumptech.glide.load.data.IL m10718lLi1LL() {
            Lil.IL1Iii iL1IiiIlil = Ilil();
            if (iL1IiiIlil != null) {
                return iL1IiiIlil.f22593I1I;
            }
            return null;
        }
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(Uri uri, int i, int i2, lLi1LL lli1ll) {
        return new Lil.IL1Iii(new p121ili11.IL(uri), new C1065IL(this.f30456IL1Iii, this.f30457ILil, this.f30455I1I, uri, i, i2, lli1ll, this.f15825IL));
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && I11L.I1I(uri);
    }

    public IL(Context context, Lil lil, Lil lil2, Class cls) {
        this.f30456IL1Iii = context.getApplicationContext();
        this.f30457ILil = lil;
        this.f30455I1I = lil2;
        this.f15825IL = cls;
    }
}
