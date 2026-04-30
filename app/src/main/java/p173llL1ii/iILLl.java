package p173llL1ii;

import android.graphics.Path;
import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import iIlLiL.IL1Iii;
import java.util.Collections;
import p014ILl.ILL;
import p152lIiI.lLi1LL;

/* JADX INFO: renamed from: ll丨L1ii.丨iI丨丨LLl, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class iILLl {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31726IL1Iii = JsonReader.IL1Iii.IL1Iii("nm", "c", "o", "fillEnabled", "r", "hd");

    public static ILL IL1Iii(JsonReader jsonReader, L11I l11i) {
        p152lIiI.L11I l11i2 = null;
        String strLil = null;
        lLi1LL lli1llI1I = null;
        boolean zMo3745IiL = false;
        boolean zMo3745IiL2 = false;
        int iMo3750Ll1 = 1;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31726IL1Iii);
            if (iIIlLiL == 0) {
                strLil = jsonReader.Lil();
            } else if (iIIlLiL == 1) {
                lli1llI1I = IL.I1I(jsonReader, l11i);
            } else if (iIIlLiL == 2) {
                l11i2 = IL.m13679IiL(jsonReader, l11i);
            } else if (iIIlLiL == 3) {
                zMo3745IiL = jsonReader.mo3745IiL();
            } else if (iIIlLiL == 4) {
                iMo3750Ll1 = jsonReader.mo3750Ll1();
            } else if (iIIlLiL != 5) {
                jsonReader.I11li1();
                jsonReader.mo3757l();
            } else {
                zMo3745IiL2 = jsonReader.mo3745IiL();
            }
        }
        if (l11i2 == null) {
            l11i2 = new p152lIiI.L11I(Collections.singletonList(new IL1Iii(100)));
        }
        return new ILL(strLil, zMo3745IiL, iMo3750Ll1 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, lli1llI1I, l11i2, zMo3745IiL2);
    }
}
