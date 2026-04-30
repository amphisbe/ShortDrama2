package p173llL1ii;

import com.airbnb.lottie.parser.moshi.JsonReader;
import iIlLiL.IL;

/* JADX INFO: renamed from: ll丨L1ii.l1IIi1丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class l1IIi1 implements L11 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final l1IIi1 f31712IL1Iii = new l1IIi1();

    @Override // p173llL1ii.L11
    /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
    public IL IL1Iii(JsonReader jsonReader, float f) {
        boolean z;
        if (jsonReader.mo3755lIlii() == JsonReader.Token.BEGIN_ARRAY) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            jsonReader.I1I();
        }
        float fILL = (float) jsonReader.ILL();
        float fILL2 = (float) jsonReader.ILL();
        while (jsonReader.mo3752iILLL1()) {
            jsonReader.mo3757l();
        }
        if (z) {
            jsonReader.Ilil();
        }
        return new IL((fILL / 100.0f) * f, (fILL2 / 100.0f) * f);
    }
}
