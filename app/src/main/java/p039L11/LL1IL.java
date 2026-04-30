package p039L11;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import p005IIiI.Ll1;
import p073L1l.IL;
import p143l1IIi1.lL;
import p266.iILLL1;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class LL1IL implements iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Ll1 f22039IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IL f22040ILil;

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public lL IL1Iii(Uri uri, int i, int i2, lLi1LL lli1ll) {
        lL lLVarIL1Iii = this.f22039IL1Iii.IL1Iii(uri, i, i2, lli1ll);
        if (lLVarIL1Iii == null) {
            return null;
        }
        return iIlLiL.IL1Iii(this.f22040ILil, (Drawable) lLVarIL1Iii.get(), i, i2);
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(Uri uri, lLi1LL lli1ll) {
        return "android.resource".equals(uri.getScheme());
    }

    public LL1IL(Ll1 ll1, IL il2) {
        this.f22039IL1Iii = ll1;
        this.f22040ILil = il2;
    }
}
