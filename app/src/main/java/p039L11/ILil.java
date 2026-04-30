package p039L11;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
import p073L1l.IL;
import p143l1IIi1.lL;
import p266.IiL;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class ILil implements IiL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IL f22034IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final IiL f22035ILil;

    @Override // p266.IL1Iii
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public boolean ILil(lL lLVar, File file, lLi1LL lli1ll) {
        return this.f22035ILil.ILil(new iILLL1(((BitmapDrawable) lLVar.get()).getBitmap(), this.f22034IL1Iii), file, lli1ll);
    }

    @Override // p266.IiL
    public EncodeStrategy IL1Iii(lLi1LL lli1ll) {
        return this.f22035ILil.IL1Iii(lli1ll);
    }

    public ILil(IL il2, IiL iiL) {
        this.f22034IL1Iii = il2;
        this.f22035ILil = iiL;
    }
}
