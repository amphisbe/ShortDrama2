package p173llL1ii;

import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import iIi1.ILL;
import p247il.C3804il;

/* JADX INFO: renamed from: ll丨L1ii.L丨lLLL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class LlLLL {
    public static C3804il IL1Iii(JsonReader jsonReader, L11I l11i) {
        boolean z;
        if (jsonReader.mo3755lIlii() == JsonReader.Token.BEGIN_OBJECT) {
            z = true;
        } else {
            z = false;
        }
        return new C3804il(l11i, I11li1.I1I(jsonReader, l11i, ILL.Ilil(), C3699lIII.f31714IL1Iii, z, false));
    }
}
