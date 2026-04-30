package p173llL1ii;

import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import p014ILl.IL1Iii;

/* JADX INFO: renamed from: ll丨L1ii.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class lLi1LL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31724IL1Iii = JsonReader.IL1Iii.IL1Iii("ef");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31725ILil = JsonReader.IL1Iii.IL1Iii("ty", "v");

    public static IL1Iii ILil(JsonReader jsonReader, L11I l11i) {
        IL1Iii iL1Iii = null;
        while (jsonReader.mo3752iILLL1()) {
            if (jsonReader.iIlLiL(f31724IL1Iii) != 0) {
                jsonReader.I11li1();
                jsonReader.mo3757l();
            } else {
                jsonReader.I1I();
                while (jsonReader.mo3752iILLL1()) {
                    IL1Iii IL1Iii2 = IL1Iii(jsonReader, l11i);
                    if (IL1Iii2 != null) {
                        iL1Iii = IL1Iii2;
                    }
                }
                jsonReader.Ilil();
            }
        }
        return iL1Iii;
    }

    public static IL1Iii IL1Iii(JsonReader jsonReader, L11I l11i) {
        jsonReader.mo3744IL();
        IL1Iii iL1Iii = null;
        while (true) {
            boolean z = false;
            while (jsonReader.mo3752iILLL1()) {
                int iIIlLiL = jsonReader.iIlLiL(f31725ILil);
                if (iIIlLiL != 0) {
                    if (iIIlLiL != 1) {
                        jsonReader.I11li1();
                        jsonReader.mo3757l();
                    } else if (z) {
                        iL1Iii = new IL1Iii(IL.Ilil(jsonReader, l11i));
                    } else {
                        jsonReader.mo3757l();
                    }
                } else if (jsonReader.mo3750Ll1() == 0) {
                    z = true;
                }
            }
            jsonReader.mo3756lLi1LL();
            return iL1Iii;
        }
    }
}
