package p173llL1ii;

import android.graphics.Rect;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.C0135;
import com.airbnb.lottie.L11I;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.smartdigimkt.d2.a;
import iIi1.ILL;
import iIi1.iILLL1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p070Ll1.I1I;
import p070Ll1.ILil;
import p070Ll1.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public abstract class llliI {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31720IL1Iii = JsonReader.IL1Iii.IL1Iii("w", "h", "ip", "op", a.W, "v", "layers", "assets", "fonts", "chars", "markers");

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static JsonReader.IL1Iii f31721ILil = JsonReader.IL1Iii.IL1Iii("id", "layers", "w", "h", "p", "u");

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public static final JsonReader.IL1Iii f31719I1I = JsonReader.IL1Iii.IL1Iii("list");

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static final JsonReader.IL1Iii f17523IL = JsonReader.IL1Iii.IL1Iii("cm", "tm", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_RATE);

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    public static L11I IL1Iii(JsonReader jsonReader) {
        float f;
        JsonReader jsonReader2 = jsonReader;
        float fIlil = ILL.Ilil();
        LongSparseArray longSparseArray = new LongSparseArray();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        SparseArrayCompat sparseArrayCompat = new SparseArrayCompat();
        L11I l11i = new L11I();
        jsonReader2.mo3744IL();
        float fILL = 0.0f;
        float fILL2 = 0.0f;
        float fILL3 = 0.0f;
        int iMo3750Ll1 = 0;
        int iMo3750Ll12 = 0;
        while (jsonReader2.mo3752iILLL1()) {
            switch (jsonReader2.iIlLiL(f31720IL1Iii)) {
                case 0:
                    iMo3750Ll1 = jsonReader.mo3750Ll1();
                    jsonReader2 = jsonReader;
                    break;
                case 1:
                    iMo3750Ll12 = jsonReader.mo3750Ll1();
                    jsonReader2 = jsonReader;
                    break;
                case 2:
                    f = fIlil;
                    fILL = (float) jsonReader.ILL();
                    jsonReader2 = jsonReader;
                    fIlil = f;
                    break;
                case 3:
                    f = fIlil;
                    fILL2 = ((float) jsonReader.ILL()) - 0.01f;
                    jsonReader2 = jsonReader;
                    fIlil = f;
                    break;
                case 4:
                    f = fIlil;
                    fILL3 = (float) jsonReader.ILL();
                    jsonReader2 = jsonReader;
                    fIlil = f;
                    break;
                case 5:
                    String[] strArrSplit = jsonReader2.Lil().split("\\.");
                    if (!ILL.m10120il(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        l11i.IL1Iii("Lottie only supports bodymovin >= 4.4.0");
                    }
                    jsonReader2 = jsonReader;
                    break;
                case 6:
                    Ilil(jsonReader2, l11i, arrayList, longSparseArray);
                    jsonReader2 = jsonReader;
                    break;
                case 7:
                    ILil(jsonReader2, l11i, map, map2);
                    jsonReader2 = jsonReader;
                    break;
                case 8:
                    m13689IL(jsonReader2, map3);
                    jsonReader2 = jsonReader;
                    break;
                case 9:
                    I1I(jsonReader2, l11i, sparseArrayCompat);
                    jsonReader2 = jsonReader;
                    break;
                case 10:
                    m13690lLi1LL(jsonReader2, arrayList2);
                    jsonReader2 = jsonReader;
                    break;
                default:
                    jsonReader2.I11li1();
                    jsonReader2.mo3757l();
                    jsonReader2 = jsonReader;
                    break;
            }
        }
        float f2 = fIlil;
        l11i.iIi1(new Rect(0, 0, (int) (iMo3750Ll1 * f2), (int) (iMo3750Ll12 * f2)), fILL, fILL2, fILL3, arrayList, longSparseArray, map, map2, sparseArrayCompat, map3, arrayList2);
        return l11i;
    }

    public static void I1I(JsonReader jsonReader, L11I l11i, SparseArrayCompat sparseArrayCompat) {
        jsonReader.I1I();
        while (jsonReader.mo3752iILLL1()) {
            I1I i1iIL1Iii = AbstractC3697ILl.IL1Iii(jsonReader, l11i);
            sparseArrayCompat.put(i1iIL1Iii.hashCode(), i1iIL1Iii);
        }
        jsonReader.Ilil();
    }

    public static void ILil(JsonReader jsonReader, L11I l11i, Map map, Map map2) {
        jsonReader.I1I();
        while (jsonReader.mo3752iILLL1()) {
            ArrayList arrayList = new ArrayList();
            LongSparseArray longSparseArray = new LongSparseArray();
            jsonReader.mo3744IL();
            int iMo3750Ll1 = 0;
            int iMo3750Ll12 = 0;
            String strLil = null;
            String strLil2 = null;
            String strLil3 = null;
            while (jsonReader.mo3752iILLL1()) {
                int iIIlLiL = jsonReader.iIlLiL(f31721ILil);
                if (iIIlLiL != 0) {
                    if (iIIlLiL != 1) {
                        if (iIIlLiL != 2) {
                            if (iIIlLiL != 3) {
                                if (iIIlLiL != 4) {
                                    if (iIIlLiL != 5) {
                                        jsonReader.I11li1();
                                        jsonReader.mo3757l();
                                    } else {
                                        strLil3 = jsonReader.Lil();
                                    }
                                } else {
                                    strLil2 = jsonReader.Lil();
                                }
                            } else {
                                iMo3750Ll12 = jsonReader.mo3750Ll1();
                            }
                        } else {
                            iMo3750Ll1 = jsonReader.mo3750Ll1();
                        }
                    } else {
                        jsonReader.I1I();
                        while (jsonReader.mo3752iILLL1()) {
                            Layer layerILil = I11L.ILil(jsonReader, l11i);
                            longSparseArray.put(layerILil.m3729IL(), layerILil);
                            arrayList.add(layerILil);
                        }
                        jsonReader.Ilil();
                    }
                } else {
                    strLil = jsonReader.Lil();
                }
            }
            jsonReader.mo3756lLi1LL();
            if (strLil2 != null) {
                C0135 c0135 = new C0135(iMo3750Ll1, iMo3750Ll12, strLil, strLil2, strLil3);
                map2.put(c0135.m3763IL(), c0135);
            } else {
                map.put(strLil, arrayList);
            }
        }
        jsonReader.Ilil();
    }

    public static void Ilil(JsonReader jsonReader, L11I l11i, List list, LongSparseArray longSparseArray) {
        jsonReader.I1I();
        int i = 0;
        while (jsonReader.mo3752iILLL1()) {
            Layer layerILil = I11L.ILil(jsonReader, l11i);
            if (layerILil.m3737lLi1LL() == Layer.LayerType.IMAGE) {
                i++;
            }
            list.add(layerILil);
            longSparseArray.put(layerILil.m3729IL(), layerILil);
            if (i > 4) {
                iILLL1.I1I("You have " + i + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        jsonReader.Ilil();
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static void m13689IL(JsonReader jsonReader, Map map) {
        jsonReader.mo3744IL();
        while (jsonReader.mo3752iILLL1()) {
            if (jsonReader.iIlLiL(f31719I1I) != 0) {
                jsonReader.I11li1();
                jsonReader.mo3757l();
            } else {
                jsonReader.I1I();
                while (jsonReader.mo3752iILLL1()) {
                    ILil iLilIL1Iii = Lil.IL1Iii(jsonReader);
                    map.put(iLilIL1Iii.ILil(), iLilIL1Iii);
                }
                jsonReader.Ilil();
            }
        }
        jsonReader.mo3756lLi1LL();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static void m13690lLi1LL(JsonReader jsonReader, List list) {
        jsonReader.I1I();
        while (jsonReader.mo3752iILLL1()) {
            jsonReader.mo3744IL();
            float fILL = 0.0f;
            String strLil = null;
            float fILL2 = 0.0f;
            while (jsonReader.mo3752iILLL1()) {
                int iIIlLiL = jsonReader.iIlLiL(f17523IL);
                if (iIIlLiL != 0) {
                    if (iIIlLiL != 1) {
                        if (iIIlLiL != 2) {
                            jsonReader.I11li1();
                            jsonReader.mo3757l();
                        } else {
                            fILL2 = (float) jsonReader.ILL();
                        }
                    } else {
                        fILL = (float) jsonReader.ILL();
                    }
                } else {
                    strLil = jsonReader.Lil();
                }
            }
            jsonReader.mo3756lLi1LL();
            list.add(new IiL(strLil, fILL, fILL2));
        }
        jsonReader.Ilil();
    }
}
