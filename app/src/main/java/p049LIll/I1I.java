package p049LIll;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p266.IL1Iii;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class I1I implements IL1Iii {
    @Override // p266.IL1Iii
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public boolean ILil(ByteBuffer byteBuffer, File file, lLi1LL lli1ll) throws Throwable {
        try {
            p048LIl.IL1Iii.m2053lLi1LL(byteBuffer, file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("ByteBufferEncoder", 3);
            return false;
        }
    }
}
