package com.bytedance.sdk.openadsdk.core.Rct.gb.gb;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.Rct.ax.gb;
import com.bytedance.sdk.openadsdk.core.Rct.gb.gb.jK;
import com.bytedance.sdk.openadsdk.core.Rct.pFY.ax;
import com.smartdigimkt.o1.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public class ax {
    private static List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> ax(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        return gb(xmlPullParser, false);
    }

    public static void gb(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.Rct.gb gbVar, int i, double d) throws XmlPullParserException, IOException {
        boolean z = false;
        while (true) {
            if (xmlPullParser.next() != 3 || !xmlPullParser.getName().equals("Linear")) {
                if (xmlPullParser.getEventType() == 2) {
                    if (z && TextUtils.isEmpty(gbVar.Czi())) {
                        jK.gb(xmlPullParser);
                    }
                    String name = xmlPullParser.getName();
                    name.getClass();
                    switch (name) {
                        case "VideoClicks":
                            gb(xmlPullParser, gbVar);
                            break;
                        case "Duration":
                            gbVar.gb(pFY(xmlPullParser));
                            break;
                        case "MediaFiles":
                            gb(xmlPullParser, i, d, gbVar);
                            z = true;
                            break;
                        case "Icons":
                            com.bytedance.sdk.openadsdk.core.Rct.pFY pfyGb = gb(xmlPullParser);
                            if (pfyGb != null && gbVar.pFY() == null) {
                                gbVar.gb(pfyGb);
                                break;
                            } else {
                                break;
                            }
                            break;
                        case "TrackingEvents":
                            gb(xmlPullParser, gbVar.gb());
                            break;
                        default:
                            jK.gb(xmlPullParser);
                            break;
                    }
                }
            } else {
                return;
            }
        }
    }

    public static double pFY(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (jK.pFY(xmlPullParser, "Duration").split(":").length != 3) {
            return 0.0d;
        }
        try {
            return (Integer.parseInt(r2[0].trim()) * b.l2) + (Integer.parseInt(r2[1].trim()) * 60) + Float.parseFloat(r2[2].trim());
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    private static String gb(XmlPullParser xmlPullParser, int i, double d, com.bytedance.sdk.openadsdk.core.Rct.gb gbVar) throws XmlPullParserException, IOException {
        double d2 = Double.NEGATIVE_INFINITY;
        String str = null;
        int i2 = Integer.MIN_VALUE;
        int i3 = Integer.MIN_VALUE;
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("MediaFiles")) {
                break;
            }
            if (xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals("MediaFile")) {
                String str2 = jK.Czi;
                String attributeValue = xmlPullParser.getAttributeValue(str2, "type");
                int iPFY = jK.pFY(xmlPullParser.getAttributeValue(str2, "width"));
                int iPFY2 = jK.pFY(xmlPullParser.getAttributeValue(str2, "height"));
                int iPFY3 = jK.pFY(xmlPullParser.getAttributeValue(str2, "bitrate"));
                String strPFY = jK.pFY(xmlPullParser, "MediaFile");
                if (iPFY > 0 && iPFY2 > 0 && com.bytedance.sdk.openadsdk.core.Rct.ax.gq.gb.contains(attributeValue) && !TextUtils.isEmpty(strPFY)) {
                    double dGb = com.bytedance.sdk.openadsdk.core.Rct.ax.gq.gb(i, d, iPFY, iPFY2, iPFY3, attributeValue);
                    if (dGb > d2) {
                        str = strPFY;
                        d2 = dGb;
                        i2 = iPFY;
                        i3 = iPFY2;
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(str)) {
            gbVar.gq(str);
            gbVar.gb(i2);
            gbVar.pFY(i3);
        }
        return str;
    }

    public static com.bytedance.sdk.openadsdk.core.Rct.pFY gb(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String str;
        String str2;
        gb.EnumC0263gb enumC0263gb;
        byte b;
        String str3 = "HTMLResource";
        int i = 2;
        int i2 = 3;
        com.bytedance.sdk.openadsdk.core.Rct.pFY pfy = null;
        while (true) {
            if (xmlPullParser.getEventType() == i2 && xmlPullParser.getName().equals("Icons")) {
                return pfy;
            }
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == i && xmlPullParser.getName().equals("Icon")) {
                String str4 = jK.Czi;
                int iPFY = jK.pFY(xmlPullParser.getAttributeValue(str4, "width"));
                int iPFY2 = jK.pFY(xmlPullParser.getAttributeValue(str4, "height"));
                if (iPFY > 0 && iPFY <= 300 && iPFY2 > 0 && iPFY2 <= 300) {
                    int iGb = com.bytedance.sdk.openadsdk.core.Rct.pFY.gb.gb(xmlPullParser.getAttributeValue(str4, "offset"));
                    int iGb2 = com.bytedance.sdk.openadsdk.core.Rct.pFY.gb.gb(xmlPullParser.getAttributeValue(str4, "duration"));
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    jK.gb gbVar = null;
                    String strPFY = null;
                    while (true) {
                        if (xmlPullParser.next() == i2 && xmlPullParser.getName().equals("Icon")) {
                            if (gbVar != null && (pfy == null || TextUtils.isEmpty(pfy.cHk()))) {
                                com.bytedance.sdk.openadsdk.core.Rct.pFY pfy2 = new com.bytedance.sdk.openadsdk.core.Rct.pFY(iPFY, iPFY2, iGb, iGb2, gbVar.pFY, gbVar.ax, gbVar.gb, arrayList, arrayList2, strPFY);
                                jK.gb(xmlPullParser, "Icons", 3);
                                pfy = pfy2;
                            }
                            i = 2;
                            i2 = 3;
                        } else {
                            int i3 = iPFY2;
                            ArrayList arrayList3 = arrayList;
                            ArrayList arrayList4 = arrayList2;
                            int i4 = iGb2;
                            if (xmlPullParser.getEventType() == 2) {
                                String name = xmlPullParser.getName();
                                name.getClass();
                                byte b2 = -1;
                                switch (name.hashCode()) {
                                    case -1044238411:
                                        if (name.equals("IconViewTracking")) {
                                            b = 0;
                                            b2 = b;
                                        }
                                        break;
                                    case -375340334:
                                        if (name.equals("IFrameResource")) {
                                            b = 1;
                                            b2 = b;
                                        }
                                        break;
                                    case 676623548:
                                        if (name.equals("StaticResource")) {
                                            b2 = 2;
                                        }
                                        break;
                                    case 1030746596:
                                        if (name.equals("IconClicks")) {
                                            b2 = 3;
                                        }
                                        break;
                                    case 1928285401:
                                        if (name.equals(str3)) {
                                            b = 4;
                                            b2 = b;
                                        }
                                        break;
                                }
                                switch (b2) {
                                    case 0:
                                        str2 = str3;
                                        arrayList4.add(new ax.gb(jK.pFY(xmlPullParser, "IconViewTracking")).gb());
                                        break;
                                    case 1:
                                        str2 = str3;
                                        if (gbVar == null) {
                                            gbVar = new jK.gb(jK.pFY(xmlPullParser, "IFrameResource"), gb.EnumC0263gb.NONE, gb.pFY.IFRAME_RESOURCE);
                                        } else {
                                            jK.gb(xmlPullParser);
                                        }
                                        break;
                                    case 2:
                                        str2 = str3;
                                        gb.EnumC0263gb enumC0263gb2 = gb.EnumC0263gb.NONE;
                                        String lowerCase = xmlPullParser.getAttributeValue(jK.Czi, "creativeType").toLowerCase();
                                        Set<String> set = com.bytedance.sdk.openadsdk.core.Rct.ax.gb.gb;
                                        String strPFY2 = (set.contains(lowerCase) || com.bytedance.sdk.openadsdk.core.Rct.ax.gb.pFY.contains(lowerCase)) ? jK.pFY(xmlPullParser, "StaticResource") : null;
                                        if (set.contains(lowerCase)) {
                                            enumC0263gb = gb.EnumC0263gb.IMAGE;
                                        } else {
                                            enumC0263gb = gb.EnumC0263gb.JAVASCRIPT;
                                        }
                                        arrayList = arrayList3;
                                        arrayList2 = arrayList4;
                                        gbVar = new jK.gb(strPFY2, enumC0263gb, gb.pFY.STATIC_RESOURCE);
                                        break;
                                    case 3:
                                        str2 = str3;
                                        while (true) {
                                            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("IconClicks")) {
                                                break;
                                            } else if (xmlPullParser.getEventType() == 2) {
                                                if (xmlPullParser.getName().equals("IconClickThrough")) {
                                                    strPFY = jK.pFY(xmlPullParser, "IconClickThrough");
                                                } else if (xmlPullParser.getName().equals("IconClickTracking")) {
                                                    arrayList3.add(new ax.gb(jK.pFY(xmlPullParser, "IconClickTracking")).gb());
                                                }
                                            }
                                        }
                                        break;
                                    case 4:
                                        if (gbVar == null || gbVar.ax == gb.pFY.IFRAME_RESOURCE) {
                                            str2 = str3;
                                            gbVar = new jK.gb(jK.pFY(xmlPullParser, str3), gb.EnumC0263gb.NONE, gb.pFY.HTML_RESOURCE);
                                            break;
                                        }
                                    default:
                                        str2 = str3;
                                        jK.gb(xmlPullParser);
                                        break;
                                }
                                iPFY2 = i3;
                                iGb2 = i4;
                                str3 = str2;
                                i2 = 3;
                            } else {
                                str2 = str3;
                            }
                            arrayList = arrayList3;
                            arrayList2 = arrayList4;
                            iPFY2 = i3;
                            iGb2 = i4;
                            str3 = str2;
                            i2 = 3;
                        }
                    }
                } else {
                    str = str3;
                    jK.gb(xmlPullParser);
                }
            } else {
                str = str3;
            }
            str3 = str;
            i = 2;
            i2 = 3;
        }
    }

    public static void gb(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.Rct.gq gqVar) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("TrackingEvents")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                if ("Tracking".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(jK.Czi, "event");
                    if (TextUtils.isEmpty(attributeValue)) {
                        jK.gb(xmlPullParser, "Tracking", 3);
                    } else {
                        attributeValue.getClass();
                        switch (attributeValue) {
                            case "midpoint":
                                gqVar.gb(jK.pFY(xmlPullParser, "Tracking"), 0.5f);
                                break;
                            case "thirdQuartile":
                                gqVar.gb(jK.pFY(xmlPullParser, "Tracking"), 0.75f);
                                break;
                            case "resume":
                                gqVar.ax(gb(xmlPullParser, true));
                                break;
                            case "unmute":
                                gqVar.Rct(gb(xmlPullParser, true));
                                break;
                            case "complete":
                                gqVar.gq(ax(xmlPullParser));
                                break;
                            case "mute":
                                gqVar.Is(gb(xmlPullParser, true));
                                break;
                            case "skip":
                                gqVar.cHk(ax(xmlPullParser));
                                break;
                            case "close":
                                gqVar.jK(ax(xmlPullParser));
                                break;
                            case "pause":
                                gqVar.pFY(gb(xmlPullParser, true));
                                break;
                            case "start":
                            case "creativeView":
                                gqVar.gb(jK.pFY(xmlPullParser, "Tracking"), 0L);
                                break;
                            case "firstQuartile":
                                gqVar.gb(jK.pFY(xmlPullParser, "Tracking"), 0.25f);
                                break;
                        }
                    }
                } else if (xmlPullParser.getEventType() == 4) {
                    xmlPullParser.nextTag();
                } else {
                    jK.gb(xmlPullParser);
                }
            }
        }
    }

    private static void gb(XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.Rct.gb gbVar) throws XmlPullParserException, IOException {
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getName().equals("VideoClicks")) {
                return;
            }
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                name.getClass();
                if (!name.equals("ClickThrough")) {
                    if (name.equals("ClickTracking")) {
                        gbVar.gb().Czi(jK.gb(xmlPullParser, "ClickTracking"));
                    } else {
                        jK.gb(xmlPullParser);
                    }
                } else {
                    gbVar.ax(jK.pFY(xmlPullParser, "ClickThrough"));
                }
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> gb(XmlPullParser xmlPullParser, boolean z) throws XmlPullParserException, IOException {
        return jK.gb(xmlPullParser, "Tracking", z);
    }
}
