package LLL;

import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;
import java.io.IOException;
import p143l1IIi1.lL;
import p266.IiL;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class I1I implements IiL {
    @Override // p266.IiL
    public EncodeStrategy IL1Iii(lLi1LL lli1ll) {
        return EncodeStrategy.SOURCE;
    }

    @Override // p266.IL1Iii
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public boolean ILil(lL lLVar, File file, lLi1LL lli1ll) throws Throwable {
        try {
            p048LIl.IL1Iii.m2053lLi1LL(((GifDrawable) lLVar.get()).I1I(), file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("GifEncoder", 5);
            return false;
        }
    }
}
