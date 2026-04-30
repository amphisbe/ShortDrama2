package p173llL1ii;

import com.airbnb.lottie.L11I;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.parser.moshi.JsonReader;
import iIi1.iILLL1;
import p152lIiI.lIiI;

/* JADX INFO: renamed from: ll丨L1ii.丨l丨, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public abstract class l {
    public static Mask IL1Iii(JsonReader jsonReader, L11I l11i) {
        String strMo3742ILl;
        jsonReader.mo3744IL();
        Mask.MaskMode maskMode = null;
        lIiI liiiILL = null;
        p152lIiI.L11I l11iM13679IiL = null;
        boolean zMo3745IiL = false;
        while (jsonReader.mo3752iILLL1()) {
            strMo3742ILl = jsonReader.mo3742ILl();
            strMo3742ILl.getClass();
            switch (strMo3742ILl) {
                case "o":
                    l11iM13679IiL = IL.m13679IiL(jsonReader, l11i);
                    break;
                case "pt":
                    liiiILL = IL.ILL(jsonReader, l11i);
                    break;
                case "inv":
                    zMo3745IiL = jsonReader.mo3745IiL();
                    break;
                case "mode":
                    String strLil = jsonReader.Lil();
                    strLil.getClass();
                    switch (strLil) {
                        case "a":
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            break;
                        case "i":
                            l11i.IL1Iii("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            maskMode = Mask.MaskMode.MASK_MODE_INTERSECT;
                            break;
                        case "n":
                            maskMode = Mask.MaskMode.MASK_MODE_NONE;
                            break;
                        case "s":
                            maskMode = Mask.MaskMode.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            iILLL1.I1I("Unknown mask mode " + strMo3742ILl + ". Defaulting to Add.");
                            maskMode = Mask.MaskMode.MASK_MODE_ADD;
                            break;
                    }
                    break;
                default:
                    jsonReader.mo3757l();
                    break;
            }
        }
        jsonReader.mo3756lLi1LL();
        return new Mask(maskMode, liiiILL, l11iM13679IiL, zMo3745IiL);
    }
}
