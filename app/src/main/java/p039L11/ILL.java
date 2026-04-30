package p039L11;

import android.graphics.ImageDecoder;
import java.nio.ByteBuffer;
import p143l1IIi1.lL;
import p266.iILLL1;
import p266.lLi1LL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class ILL implements iILLL1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final lLi1LL f22033IL1Iii = new lLi1LL();

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public boolean ILil(ByteBuffer byteBuffer, lLi1LL lli1ll) {
        return true;
    }

    @Override // p266.iILLL1
    /* JADX INFO: renamed from: I1I, reason: merged with bridge method [inline-methods] */
    public lL IL1Iii(ByteBuffer byteBuffer, int i, int i2, lLi1LL lli1ll) {
        return this.f22033IL1Iii.I1I(ImageDecoder.createSource(byteBuffer), i, i2, lli1ll);
    }
}
