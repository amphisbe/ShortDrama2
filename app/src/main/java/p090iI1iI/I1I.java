package p090iI1iI;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import p039L11.iILLL1;
import p073L1l.IL;
import p143l1IIi1.lL;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class I1I implements lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final lLi1LL f29935I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL f29936IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final lLi1LL f29937ILil;

    public static lL ILil(lL lLVar) {
        return lLVar;
    }

    public I1I(IL il2, lLi1LL lli1ll, lLi1LL lli1ll2) {
        this.f29936IL1Iii = il2;
        this.f29937ILil = lli1ll;
        this.f29935I1I = lli1ll2;
    }

    @Override // p090iI1iI.lLi1LL
    public lL IL1Iii(lL lLVar, lLi1LL lli1ll) {
        Drawable drawable = (Drawable) lLVar.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f29937ILil.IL1Iii(iILLL1.I1I(((BitmapDrawable) drawable).getBitmap(), this.f29936IL1Iii), lli1ll);
        }
        if (drawable instanceof GifDrawable) {
            return this.f29935I1I.IL1Iii(ILil(lLVar), lli1ll);
        }
        return null;
    }
}
