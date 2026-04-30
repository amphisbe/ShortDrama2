package llI;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import com.bumptech.glide.load.data.IiL;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class llliI implements IL {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public InputStream f17332L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Uri f17333ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final C1 f17334;

    @Override // com.bumptech.glide.load.data.IL
    public void cancel() {
    }

    public static class IL1Iii implements l {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final String[] f31484ILil = {"_data"};

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ContentResolver f31485IL1Iii;

        public IL1Iii(ContentResolver contentResolver) {
            this.f31485IL1Iii = contentResolver;
        }

        @Override // llI.l
        public Cursor IL1Iii(Uri uri) {
            return this.f31485IL1Iii.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f31484ILil, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    public static class ILil implements l {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public static final String[] f31486ILil = {"_data"};

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final ContentResolver f31487IL1Iii;

        public ILil(ContentResolver contentResolver) {
            this.f31487IL1Iii = contentResolver;
        }

        @Override // llI.l
        public Cursor IL1Iii(Uri uri) {
            return this.f31487IL1Iii.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f31486ILil, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static llliI m13457iILLL1(Context context, Uri uri) {
        return Ilil(context, uri, new ILil(context.getContentResolver()));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static llliI m13458lLi1LL(Context context, Uri uri) {
        return Ilil(context, uri, new IL1Iii(context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.IL
    public DataSource I1I() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.IL
    public Class IL1Iii() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.IL
    public void ILil() {
        InputStream inputStream = this.f17332L11;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final InputStream m13459IiL() throws Throwable {
        InputStream inputStreamM13460IL = this.f17334.m13460IL(this.f17333ill);
        int iIL1Iii = inputStreamM13460IL != null ? this.f17334.IL1Iii(this.f17333ill) : -1;
        return iIL1Iii != -1 ? new IiL(inputStreamM13460IL, iIL1Iii) : inputStreamM13460IL;
    }

    public llliI(Uri uri, C1 c1) {
        this.f17333ill = uri;
        this.f17334 = c1;
    }

    public static llliI Ilil(Context context, Uri uri, l lVar) {
        return new llliI(uri, new C1(com.bumptech.glide.ILil.I1I(context).m4182il().m4220iILLL1(), lVar, com.bumptech.glide.ILil.I1I(context).Ilil(), context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.IL
    /* JADX INFO: renamed from: I丨L */
    public void mo2083IL(Priority priority, IL.IL1Iii iL1Iii) throws Throwable {
        try {
            InputStream inputStreamM13459IiL = m13459IiL();
            this.f17332L11 = inputStreamM13459IiL;
            iL1Iii.Ilil(inputStreamM13459IiL);
        } catch (FileNotFoundException e) {
            Log.isLoggable("MediaStoreThumbFetcher", 3);
            iL1Iii.mo2105lLi1LL(e);
        }
    }
}
