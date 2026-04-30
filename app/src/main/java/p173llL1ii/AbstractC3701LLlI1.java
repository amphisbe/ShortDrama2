package p173llL1ii;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.L11I;
import com.airbnb.lottie.parser.moshi.JsonReader;
import p014ILl.iILLL1;
import p152lIiI.ILL;
import p152lIiI.lIlii;

/* JADX INFO: renamed from: ll丨L1ii.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class AbstractC3701LLlI1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31731IL1Iii = JsonReader.IL1Iii.IL1Iii("nm", "p", CmcdData.STREAMING_FORMAT_SS, "r", "hd");

    public static iILLL1 IL1Iii(JsonReader jsonReader, L11I l11i) {
        String strLil = null;
        lIlii liliiILil = null;
        ILL illM13680L11I = null;
        p152lIiI.iILLL1 iilll1Ilil = null;
        boolean zMo3745IiL = false;
        while (jsonReader.mo3752iILLL1()) {
            int iIIlLiL = jsonReader.iIlLiL(f31731IL1Iii);
            if (iIIlLiL == 0) {
                strLil = jsonReader.Lil();
            } else if (iIIlLiL == 1) {
                liliiILil = IL1Iii.ILil(jsonReader, l11i);
            } else if (iIIlLiL == 2) {
                illM13680L11I = IL.m13680L11I(jsonReader, l11i);
            } else if (iIIlLiL == 3) {
                iilll1Ilil = IL.Ilil(jsonReader, l11i);
            } else if (iIIlLiL != 4) {
                jsonReader.mo3757l();
            } else {
                zMo3745IiL = jsonReader.mo3745IiL();
            }
        }
        return new iILLL1(strLil, liliiILil, illM13680L11I, iilll1Ilil, zMo3745IiL);
    }
}
