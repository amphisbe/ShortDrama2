package p039L11;

import android.graphics.ImageDecoder;
import java.io.InputStream;
import p048LIl.IL1Iii;
import p143l1IIi1.lL;
import p266.iILLL1;
import p266.lLi1LL;

/* JADX INFO: renamed from: L11丨.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public final class l implements iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f22057IL1Iii = new lLi1LL();

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(InputStream inputStream, lLi1LL lli1ll) {
        return true;
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public lL IL1Iii(InputStream inputStream, int i, int i2, lLi1LL lli1ll) {
        return this.f22057IL1Iii.I1I(ImageDecoder.createSource(IL1Iii.ILil(inputStream)), i, i2, lli1ll);
    }
}
