package p215L1;

import IIllLll1.ILil;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.IL;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public final class LlLI1 implements IL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final ILL f33360IL1Iii = new ILL();

    @Override // com.google.zxing.IL
    public ILil IL1Iii(String str, BarcodeFormat barcodeFormat, int i, int i2, Map map) {
        if (barcodeFormat == BarcodeFormat.UPC_A) {
            return this.f33360IL1Iii.IL1Iii("0".concat(String.valueOf(str)), BarcodeFormat.EAN_13, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(barcodeFormat)));
    }
}
