package p173llL1ii;

import android.graphics.Color;
import com.airbnb.lottie.parser.moshi.JsonReader;

/* JADX INFO: renamed from: ll丨L1ii.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class IiL implements L11 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final IiL f31693IL1Iii = new IiL();

    @Override // p173llL1ii.L11
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public Integer IL1Iii(JsonReader jsonReader, float f) {
        boolean z;
        double dILL;
        if (jsonReader.mo3755lIlii() == JsonReader.Token.BEGIN_ARRAY) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jsonReader.I1I();
        }
        double dILL2 = jsonReader.ILL();
        double dILL3 = jsonReader.ILL();
        double dILL4 = jsonReader.ILL();
        if (jsonReader.mo3755lIlii() == JsonReader.Token.NUMBER) {
            dILL = jsonReader.ILL();
        } else {
            dILL = 1.0d;
        }
        if (z) {
            jsonReader.Ilil();
        }
        if (dILL2 <= 1.0d && dILL3 <= 1.0d && dILL4 <= 1.0d) {
            dILL2 *= 255.0d;
            dILL3 *= 255.0d;
            dILL4 *= 255.0d;
            if (dILL <= 1.0d) {
                dILL *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dILL, (int) dILL2, (int) dILL3, (int) dILL4));
    }
}
