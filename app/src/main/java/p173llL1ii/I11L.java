package p173llL1ii;

import android.graphics.Color;
import android.graphics.Rect;
import com.airbnb.lottie.L11I;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.smartdigimkt.q0.b;
import iIi1.ILL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p014ILl.I1I;
import p152lIiI.Lil;
import p152lIiI.LlLI1;
import p152lIiI.iILLL1;
import p152lIiI.llL1ii;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public abstract class I11L {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31675IL1Iii = JsonReader.IL1Iii.IL1Iii("nm", b.W0, "refId", "ty", "parent", "sw", "sh", com.smartdigimkt.o1.b.f29305I1, "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31676ILil = JsonReader.IL1Iii.IL1Iii("d", "a");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31674I1I = JsonReader.IL1Iii.IL1Iii("ty", "nm");

    public static /* synthetic */ class IL1Iii {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public static final /* synthetic */ int[] f31677IL1Iii;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f31677IL1Iii = iArr;
            try {
                iArr[Layer.MatteType.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f31677IL1Iii[Layer.MatteType.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static Layer ILil(JsonReader jsonReader, L11I l11i) {
        Float f;
        Layer.MatteType matteType = Layer.MatteType.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonReader.mo3744IL();
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        llL1ii lll1iiM13675iILLL1 = null;
        Lil lilM13678IL = null;
        LlLI1 llLI1IL1Iii = null;
        iILLL1 iilll1M13682lLi1LL = null;
        p014ILl.IL1Iii iL1IiiILil = null;
        ILL illILil = null;
        long jMo3750Ll1 = 0;
        int iMo3750Ll1 = 0;
        int iMo3750Ll12 = 0;
        int iMo3750Ll13 = 0;
        boolean zMo3745IiL = false;
        float fILL = 1.0f;
        long jMo3750Ll12 = -1;
        float fILL2 = 0.0f;
        float fM3660lLi1LL = 0.0f;
        float fILL3 = 0.0f;
        Layer.MatteType matteType2 = matteType;
        String strLil = "UNSET";
        String strLil2 = null;
        Layer.LayerType layerType = null;
        String strLil3 = null;
        int iMo3750Ll14 = 0;
        int color = 0;
        while (jsonReader.mo3752iILLL1()) {
            switch (jsonReader.iIlLiL(f31675IL1Iii)) {
                case 0:
                    strLil = jsonReader.Lil();
                    break;
                case 1:
                    jMo3750Ll1 = jsonReader.mo3750Ll1();
                    break;
                case 2:
                    strLil3 = jsonReader.Lil();
                    break;
                case 3:
                    int iMo3750Ll15 = jsonReader.mo3750Ll1();
                    layerType = Layer.LayerType.UNKNOWN;
                    if (iMo3750Ll15 < layerType.ordinal()) {
                        layerType = Layer.LayerType.values()[iMo3750Ll15];
                    }
                    break;
                case 4:
                    jMo3750Ll12 = jsonReader.mo3750Ll1();
                    break;
                case 5:
                    iMo3750Ll1 = (int) (jsonReader.mo3750Ll1() * ILL.Ilil());
                    break;
                case 6:
                    iMo3750Ll14 = (int) (jsonReader.mo3750Ll1() * ILL.Ilil());
                    break;
                case 7:
                    color = Color.parseColor(jsonReader.Lil());
                    break;
                case 8:
                    lll1iiM13675iILLL1 = I1I.m13675iILLL1(jsonReader, l11i);
                    break;
                case 9:
                    int iMo3750Ll16 = jsonReader.mo3750Ll1();
                    if (iMo3750Ll16 < Layer.MatteType.values().length) {
                        matteType2 = Layer.MatteType.values()[iMo3750Ll16];
                        int i = IL1Iii.f31677IL1Iii[matteType2.ordinal()];
                        if (i == 1) {
                            l11i.IL1Iii("Unsupported matte type: Luma");
                        } else if (i == 2) {
                            l11i.IL1Iii("Unsupported matte type: Luma Inverted");
                        }
                        l11i.m3658lIlii(1);
                    } else {
                        l11i.IL1Iii("Unsupported matte type: " + iMo3750Ll16);
                    }
                    break;
                case 10:
                    jsonReader.I1I();
                    while (jsonReader.mo3752iILLL1()) {
                        arrayList.add(l.IL1Iii(jsonReader, l11i));
                    }
                    l11i.m3658lIlii(arrayList.size());
                    jsonReader.Ilil();
                    break;
                case 11:
                    jsonReader.I1I();
                    while (jsonReader.mo3752iILLL1()) {
                        I1I i1iIL1Iii = L11I.IL1Iii(jsonReader, l11i);
                        if (i1iIL1Iii != null) {
                            arrayList2.add(i1iIL1Iii);
                        }
                    }
                    jsonReader.Ilil();
                    break;
                case 12:
                    jsonReader.mo3744IL();
                    while (jsonReader.mo3752iILLL1()) {
                        int iIIlLiL = jsonReader.iIlLiL(f31676ILil);
                        if (iIIlLiL == 0) {
                            lilM13678IL = IL.m13678IL(jsonReader, l11i);
                        } else if (iIIlLiL != 1) {
                            jsonReader.I11li1();
                            jsonReader.mo3757l();
                        } else {
                            jsonReader.I1I();
                            if (jsonReader.mo3752iILLL1()) {
                                llLI1IL1Iii = ILil.IL1Iii(jsonReader, l11i);
                            }
                            while (jsonReader.mo3752iILLL1()) {
                                jsonReader.mo3757l();
                            }
                            jsonReader.Ilil();
                        }
                    }
                    jsonReader.mo3756lLi1LL();
                    break;
                case 13:
                    jsonReader.I1I();
                    ArrayList arrayList3 = new ArrayList();
                    while (jsonReader.mo3752iILLL1()) {
                        jsonReader.mo3744IL();
                        while (jsonReader.mo3752iILLL1()) {
                            int iIIlLiL2 = jsonReader.iIlLiL(f31674I1I);
                            if (iIIlLiL2 == 0) {
                                int iMo3750Ll17 = jsonReader.mo3750Ll1();
                                if (iMo3750Ll17 == 29) {
                                    iL1IiiILil = lLi1LL.ILil(jsonReader, l11i);
                                } else if (iMo3750Ll17 == 25) {
                                    illILil = new Ll1().ILil(jsonReader, l11i);
                                }
                            } else if (iIIlLiL2 != 1) {
                                jsonReader.I11li1();
                                jsonReader.mo3757l();
                            } else {
                                arrayList3.add(jsonReader.Lil());
                            }
                        }
                        jsonReader.mo3756lLi1LL();
                    }
                    jsonReader.Ilil();
                    l11i.IL1Iii("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    break;
                case 14:
                    fILL = (float) jsonReader.ILL();
                    break;
                case 15:
                    fILL3 = (float) jsonReader.ILL();
                    break;
                case 16:
                    iMo3750Ll12 = (int) (jsonReader.mo3750Ll1() * ILL.Ilil());
                    break;
                case 17:
                    iMo3750Ll13 = (int) (jsonReader.mo3750Ll1() * ILL.Ilil());
                    break;
                case 18:
                    fILL2 = (float) jsonReader.ILL();
                    break;
                case 19:
                    fM3660lLi1LL = (float) jsonReader.ILL();
                    break;
                case 20:
                    iilll1M13682lLi1LL = IL.m13682lLi1LL(jsonReader, l11i, false);
                    break;
                case 21:
                    strLil2 = jsonReader.Lil();
                    break;
                case 22:
                    zMo3745IiL = jsonReader.mo3745IiL();
                    break;
                default:
                    jsonReader.I11li1();
                    jsonReader.mo3757l();
                    break;
            }
        }
        jsonReader.mo3756lLi1LL();
        ArrayList arrayList4 = new ArrayList();
        if (fILL2 > 0.0f) {
            f = fValueOf2;
            arrayList4.add(new iIlLiL.IL1Iii(l11i, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(fILL2)));
        } else {
            f = fValueOf2;
        }
        if (fM3660lLi1LL <= 0.0f) {
            fM3660lLi1LL = l11i.m3660lLi1LL();
        }
        arrayList4.add(new iIlLiL.IL1Iii(l11i, fValueOf, fValueOf, null, fILL2, Float.valueOf(fM3660lLi1LL)));
        arrayList4.add(new iIlLiL.IL1Iii(l11i, f, f, null, fM3660lLi1LL, Float.valueOf(Float.MAX_VALUE)));
        if (strLil.endsWith(".ai") || com.smartdigimkt.o1.b.a3.equals(strLil2)) {
            l11i.IL1Iii("Convert your Illustrator layers to shape layers.");
        }
        return new Layer(arrayList2, l11i, strLil, jMo3750Ll1, layerType, jMo3750Ll12, strLil3, arrayList, lll1iiM13675iILLL1, iMo3750Ll1, iMo3750Ll14, color, fILL, fILL3, iMo3750Ll12, iMo3750Ll13, lilM13678IL, llLI1IL1Iii, arrayList4, matteType2, iilll1M13682lLi1LL, zMo3745IiL, iL1IiiILil, illILil);
    }

    public static Layer IL1Iii(L11I l11i) {
        Rect rectILil = l11i.ILil();
        List list = Collections.EMPTY_LIST;
        return new Layer(list, l11i, "__container", -1L, Layer.LayerType.PRE_COMP, -1L, null, list, new llL1ii(), 0, 0, 0, 0.0f, 0.0f, rectILil.width(), rectILil.height(), null, null, list, Layer.MatteType.NONE, null, false, null, null);
    }
}
