package com.bytedance.adsdk.pFY.jK;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.bytedance.adsdk.pFY.ax.ax.jK;
import com.smartdigimkt.o1.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public class ED {
    public static com.bytedance.adsdk.pFY.ax.ax.jK gb(com.bytedance.adsdk.pFY.Czi czi) {
        Rect rectGq = czi.gq();
        List list = Collections.EMPTY_LIST;
        return new com.bytedance.adsdk.pFY.ax.ax.jK(list, czi, "__container", -1L, jK.gb.PRE_COMP, -1L, null, list, new com.bytedance.adsdk.pFY.ax.gb.Rct(), 0, 0, 0, 0.0f, 0.0f, rectGq.width(), rectGq.height(), null, null, list, jK.pFY.NONE, null, false, null, null);
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.pFY.jK.ED$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] gb;

        static {
            int[] iArr = new int[jK.pFY.values().length];
            gb = iArr;
            try {
                iArr[jK.pFY.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                gb[jK.pFY.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static com.bytedance.adsdk.pFY.ax.ax.jK gb(JsonReader jsonReader, com.bytedance.adsdk.pFY.Czi czi) throws IOException {
        Float f;
        int i;
        jK.pFY pfy = jK.pFY.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        jsonReader.beginObject();
        String strNextString = "UNSET";
        String strNextString2 = null;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        jK.pFY pfy2 = pfy;
        com.bytedance.adsdk.pFY.ax.gb.Is isGb = null;
        com.bytedance.adsdk.pFY.ax.gb.pFY pfyGb = null;
        com.bytedance.adsdk.pFY.ax.pFY.gb gbVarGb = null;
        LQ lqGb = null;
        float fNextDouble = 0.0f;
        float fCzi = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        Float f2 = fValueOf;
        long jNextInt = -1;
        float fNextDouble5 = 1.0f;
        int color = 0;
        int iNextInt = 0;
        int iNextInt2 = 0;
        boolean zNextBoolean = false;
        com.bytedance.adsdk.pFY.ax.gb.Rct rctGb = null;
        com.bytedance.adsdk.pFY.ax.gb.LQ lqCHk = null;
        long jNextInt2 = 0;
        jK.gb gbVar = null;
        String strNextString3 = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "parent":
                    jNextInt = jsonReader.nextInt();
                    break;
                case "shapes":
                    f = f2;
                    i = color;
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.bytedance.adsdk.pFY.ax.pFY.ax axVarGb = Ofk.gb(jsonReader, czi);
                        if (axVarGb != null) {
                            arrayList2.add(axVarGb);
                        }
                    }
                    jsonReader.endArray();
                    f2 = f;
                    color = i;
                    break;
                case "h":
                    f = f2;
                    i = color;
                    fNextDouble3 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.pFY.cHk.cHk.gb()));
                    f2 = f;
                    color = i;
                    break;
                case "t":
                    f = f2;
                    i = color;
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String strNextName2 = jsonReader.nextName();
                        strNextName2.getClass();
                        if (strNextName2.equals("a")) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                isGb = pFY.gb(jsonReader, czi);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (!strNextName2.equals("d")) {
                            jsonReader.skipValue();
                        } else {
                            lqCHk = gq.cHk(jsonReader, czi);
                        }
                    }
                    jsonReader.endObject();
                    f2 = f;
                    color = i;
                    break;
                case "w":
                    f = f2;
                    i = color;
                    fNextDouble2 = (float) (jsonReader.nextDouble() * ((double) com.bytedance.adsdk.pFY.cHk.cHk.gb()));
                    f2 = f;
                    color = i;
                    break;
                case "cl":
                    strNextString2 = jsonReader.nextString();
                    break;
                case "ef":
                    f = f2;
                    jsonReader.beginArray();
                    ArrayList arrayList3 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String strNextName3 = jsonReader.nextName();
                            strNextName3.getClass();
                            if (!strNextName3.equals("nm")) {
                                if (!strNextName3.equals("ty")) {
                                    jsonReader.skipValue();
                                } else {
                                    int iNextInt3 = jsonReader.nextInt();
                                    if (iNextInt3 == 29) {
                                        gbVarGb = jK.gb(jsonReader, czi);
                                    } else if (iNextInt3 == 25) {
                                        lqGb = new Is().gb(jsonReader, czi);
                                    }
                                }
                            } else {
                                arrayList3.add(jsonReader.nextString());
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    czi.gb("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(String.valueOf(arrayList3)));
                    f2 = f;
                    break;
                case "hd":
                    zNextBoolean = jsonReader.nextBoolean();
                    break;
                case "ip":
                    fNextDouble = (float) jsonReader.nextDouble();
                    break;
                case "ks":
                    rctGb = ax.gb(jsonReader, czi);
                    break;
                case "nm":
                    strNextString = jsonReader.nextString();
                    break;
                case "op":
                    fCzi = (float) jsonReader.nextDouble();
                    break;
                case "sc":
                    color = Color.parseColor(jsonReader.nextString());
                    break;
                case "sh":
                    iNextInt2 = (int) (jsonReader.nextInt() * com.bytedance.adsdk.pFY.cHk.cHk.gb());
                    break;
                case "sr":
                    fNextDouble5 = (float) jsonReader.nextDouble();
                    break;
                case "st":
                    fNextDouble4 = (float) jsonReader.nextDouble();
                    break;
                case "sw":
                    f = f2;
                    iNextInt = (int) (jsonReader.nextInt() * com.bytedance.adsdk.pFY.cHk.cHk.gb());
                    f2 = f;
                    break;
                case "tm":
                    pfyGb = gq.gb(jsonReader, czi, false);
                    break;
                case "tt":
                    f = f2;
                    int iNextInt4 = jsonReader.nextInt();
                    if (iNextInt4 >= jK.pFY.values().length) {
                        czi.gb("Unsupported matte type: ".concat(String.valueOf(iNextInt4)));
                        i = color;
                        f2 = f;
                        color = i;
                        break;
                    } else {
                        pfy2 = jK.pFY.values()[iNextInt4];
                        int i2 = AnonymousClass1.gb[pfy2.ordinal()];
                        if (i2 == 1) {
                            czi.gb("Unsupported matte type: Luma");
                        } else if (i2 == 2) {
                            czi.gb("Unsupported matte type: Luma Inverted");
                        }
                        czi.gb(1);
                        f2 = f;
                        break;
                    }
                    break;
                case "ty":
                    f = f2;
                    int iNextInt5 = jsonReader.nextInt();
                    gbVar = jK.gb.UNKNOWN;
                    if (iNextInt5 < gbVar.ordinal()) {
                        gbVar = jK.gb.values()[iNextInt5];
                    }
                    f2 = f;
                    break;
                case "ind":
                    f = f2;
                    jNextInt2 = jsonReader.nextInt();
                    f2 = f;
                    break;
                case "refId":
                    strNextString3 = jsonReader.nextString();
                    break;
                case "masksProperties":
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList.add(Wm.gb(jsonReader, czi));
                    }
                    czi.gb(arrayList.size());
                    jsonReader.endArray();
                    f = f2;
                    i = color;
                    f2 = f;
                    color = i;
                    break;
                default:
                    jsonReader.skipValue();
                    f = f2;
                    i = color;
                    f2 = f;
                    color = i;
                    break;
            }
        }
        Float f3 = f2;
        int i3 = color;
        jsonReader.endObject();
        ArrayList arrayList4 = new ArrayList();
        if (fNextDouble > 0.0f) {
            arrayList4.add(new com.bytedance.adsdk.pFY.Czi.gb(czi, f3, f3, null, 0.0f, Float.valueOf(fNextDouble)));
        }
        if (fCzi <= 0.0f) {
            fCzi = czi.Czi();
        }
        arrayList4.add(new com.bytedance.adsdk.pFY.Czi.gb(czi, fValueOf2, fValueOf2, null, fNextDouble, Float.valueOf(fCzi)));
        arrayList4.add(new com.bytedance.adsdk.pFY.Czi.gb(czi, f3, f3, null, fCzi, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString.endsWith(".ai") || b.a3.equals(strNextString2)) {
            czi.gb("Convert your Illustrator layers to shape layers.");
        }
        return new com.bytedance.adsdk.pFY.ax.ax.jK(arrayList2, czi, strNextString, jNextInt2, gbVar, jNextInt, strNextString3, arrayList, rctGb, iNextInt, iNextInt2, i3, fNextDouble5, fNextDouble4, fNextDouble2, fNextDouble3, lqCHk, isGb, arrayList4, pfy2, pfyGb, zNextBoolean, gbVarGb, lqGb);
    }
}
