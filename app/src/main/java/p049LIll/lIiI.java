package p049LIll;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import java.io.File;
import java.io.FileNotFoundException;
import llI.I11L;
import p049LIll.Lil;
import p266.lLi1LL;

/* JADX INFO: renamed from: LI丨丨l丨l.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class lIiI implements Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Context f22622IL1Iii;

    /* JADX INFO: renamed from: LI丨丨l丨l.lIi丨I$IL1Iii */
    public static final class IL1Iii implements LlLI1 {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Context f22623IL1Iii;

        @Override // p049LIll.LlLI1
        /* JADX INFO: renamed from: I丨L */
        public Lil mo2076IL(iIi1 iii1) {
            return new lIiI(this.f22623IL1Iii);
        }

        public IL1Iii(Context context) {
            this.f22623IL1Iii = context;
        }
    }

    /* JADX INFO: renamed from: LI丨丨l丨l.lIi丨I$ILil */
    public static class ILil implements IL {

        /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
        public static final String[] f1465L11 = {"_data"};

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final Context f1466ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Uri f1467;

        @Override // com.bumptech.glide.load.data.IL
        public void ILil() {
        }

        @Override // com.bumptech.glide.load.data.IL
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.IL
        public DataSource I1I() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.IL
        public Class IL1Iii() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.IL
        /* JADX INFO: renamed from: I丨L */
        public void mo2083IL(Priority priority, IL.IL1Iii iL1Iii) {
            Cursor cursorQuery = this.f1466ill.getContentResolver().query(this.f1467, f1465L11, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    cursorQuery.close();
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
            if (!TextUtils.isEmpty(string)) {
                iL1Iii.Ilil(new File(string));
                return;
            }
            iL1Iii.mo2105lLi1LL(new FileNotFoundException("Failed to find file path for: " + this.f1467));
        }

        public ILil(Context context, Uri uri) {
            this.f1466ill = context;
            this.f1467 = uri;
        }
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public Lil.IL1Iii IL1Iii(Uri uri, int i, int i2, lLi1LL lli1ll) {
        return new Lil.IL1Iii(new p121ili11.IL(uri), new ILil(this.f22622IL1Iii, uri));
    }

    public lIiI(Context context) {
        this.f22622IL1Iii = context;
    }

    @Override // p049LIll.Lil
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(Uri uri) {
        return I11L.I1I(uri);
    }
}
