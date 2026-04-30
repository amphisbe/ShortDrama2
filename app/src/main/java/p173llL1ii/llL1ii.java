package p173llL1ii;

import android.graphics.Path;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.airbnb.lottie.L11I;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.smartdigimkt.y4.g;
import iIlLiL.IL1Iii;
import java.util.Collections;
import p014ILl.lLi1LL;
import p152lIiI.ILL;
import p152lIiI.IiL;

/* JADX INFO: renamed from: ll丨L1ii.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class llL1ii {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31722IL1Iii = JsonReader.IL1Iii.IL1Iii("nm", g.p, "o", "t", CmcdData.STREAMING_FORMAT_SS, "e", "r", "hd");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31723ILil = JsonReader.IL1Iii.IL1Iii("p", "k");

    public static lLi1LL IL1Iii(JsonReader jsonReader, L11I l11i) {
        p152lIiI.L11I l11i2 = null;
        Path.FillType fillType = Path.FillType.WINDING;
        String strLil = null;
        GradientType gradientType = null;
        IiL iiLM13681iILLL1 = null;
        ILL illM13680L11I = null;
        ILL illM13680L11I2 = null;
        boolean zMo3745IiL = false;
        while (jsonReader.mo3752iILLL1()) {
            switch (jsonReader.iIlLiL(f31722IL1Iii)) {
                case 0:
                    strLil = jsonReader.Lil();
                    break;
                case 1:
                    jsonReader.mo3744IL();
                    int iMo3750Ll1 = -1;
                    while (jsonReader.mo3752iILLL1()) {
                        int iIIlLiL = jsonReader.iIlLiL(f31723ILil);
                        if (iIIlLiL == 0) {
                            iMo3750Ll1 = jsonReader.mo3750Ll1();
                        } else if (iIIlLiL != 1) {
                            jsonReader.I11li1();
                            jsonReader.mo3757l();
                        } else {
                            iiLM13681iILLL1 = IL.m13681iILLL1(jsonReader, l11i, iMo3750Ll1);
                        }
                    }
                    jsonReader.mo3756lLi1LL();
                    break;
                case 2:
                    l11i2 = IL.m13679IiL(jsonReader, l11i);
                    break;
                case 3:
                    gradientType = jsonReader.mo3750Ll1() == 1 ? GradientType.LINEAR : GradientType.RADIAL;
                    break;
                case 4:
                    illM13680L11I = IL.m13680L11I(jsonReader, l11i);
                    break;
                case 5:
                    illM13680L11I2 = IL.m13680L11I(jsonReader, l11i);
                    break;
                case 6:
                    fillType = jsonReader.mo3750Ll1() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                    break;
                case 7:
                    zMo3745IiL = jsonReader.mo3745IiL();
                    break;
                default:
                    jsonReader.I11li1();
                    jsonReader.mo3757l();
                    break;
            }
        }
        if (l11i2 == null) {
            l11i2 = new p152lIiI.L11I(Collections.singletonList(new IL1Iii(100)));
        }
        return new lLi1LL(strLil, gradientType, fillType, iiLM13681iILLL1, l11i2, illM13680L11I, illM13680L11I2, null, null, zMo3745IiL);
    }
}
