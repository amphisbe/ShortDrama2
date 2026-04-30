package com.bumptech.glide.load.data;

import android.content.res.AssetManager;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.IL;
import java.io.IOException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class ILil implements IL {

    /* JADX INFO: renamed from: L11丨, reason: contains not printable characters */
    public Object f4529L11;

    /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
    public final String f4530ill;

    /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
    public final AssetManager f4531;

    public abstract void Ilil(Object obj);

    @Override // com.bumptech.glide.load.data.IL
    public void cancel() {
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public abstract Object mo4239lLi1LL(AssetManager assetManager, String str);

    @Override // com.bumptech.glide.load.data.IL
    public DataSource I1I() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.IL
    public void ILil() {
        Object obj = this.f4529L11;
        if (obj == null) {
            return;
        }
        try {
            Ilil(obj);
        } catch (IOException unused) {
        }
    }

    @Override // com.bumptech.glide.load.data.IL
    /* JADX INFO: renamed from: I丨L */
    public void mo2083IL(Priority priority, IL.IL1Iii iL1Iii) {
        try {
            Object objMo4239lLi1LL = mo4239lLi1LL(this.f4531, this.f4530ill);
            this.f4529L11 = objMo4239lLi1LL;
            iL1Iii.Ilil(objMo4239lLi1LL);
        } catch (IOException e) {
            Log.isLoggable("AssetPathFetcher", 3);
            iL1Iii.mo2105lLi1LL(e);
        }
    }

    public ILil(AssetManager assetManager, String str) {
        this.f4531 = assetManager;
        this.f4530ill = str;
    }
}
