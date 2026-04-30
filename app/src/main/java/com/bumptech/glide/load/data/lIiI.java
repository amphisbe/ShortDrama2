package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.lIi丨I, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public abstract class lIiI implements IL {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Object f4538L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final Uri f4539ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final ContentResolver f4540;

    public abstract void Ilil(Object obj);

    @Override // com.bumptech.glide.load.data.IL
    public void cancel() {
    }

    /* JADX INFO: renamed from: l丨Li1LL */
    public abstract Object mo4233lLi1LL(Uri uri, ContentResolver contentResolver);

    @Override // com.bumptech.glide.load.data.IL
    public DataSource I1I() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.IL
    public void ILil() {
        Object obj = this.f4538L11;
        if (obj != null) {
            try {
                Ilil(obj);
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.IL
    /* JADX INFO: renamed from: I丨L */
    public final void mo2083IL(Priority priority, IL.IL1Iii iL1Iii) {
        try {
            Object objMo4233lLi1LL = mo4233lLi1LL(this.f4539ill, this.f4540);
            this.f4538L11 = objMo4233lLi1LL;
            iL1Iii.Ilil(objMo4233lLi1LL);
        } catch (FileNotFoundException e) {
            Log.isLoggable("LocalUriFetcher", 3);
            iL1Iii.mo2105lLi1LL(e);
        }
    }

    public lIiI(ContentResolver contentResolver, Uri uri) {
        this.f4540 = contentResolver;
        this.f4539ill = uri;
    }
}
