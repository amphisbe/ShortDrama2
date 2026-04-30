package com.bytedance.sdk.openadsdk.core.Rct.gb.gb;

import android.content.Context;
import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class pFY {
    public static com.bytedance.sdk.openadsdk.core.Rct.gb gb(Context context, XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list, int i, double d) throws XmlPullParserException, IOException {
        String name;
        xmlPullParser.require(2, jK.Czi, "InLine");
        com.bytedance.sdk.openadsdk.core.Rct.gb gbVar = new com.bytedance.sdk.openadsdk.core.Rct.gb();
        while (true) {
            if (xmlPullParser.next() == 3 && "InLine".equals(xmlPullParser.getName())) {
                gbVar.gb().LQ(list);
                return gbVar;
            }
            if (xmlPullParser.getEventType() == 2) {
                name = xmlPullParser.getName();
                name.getClass();
                switch (name) {
                    case "AdVerifications":
                        gbVar.gb(gq.gb(xmlPullParser));
                        continue;
                        break;
                    case "Creatives":
                        if (!TextUtils.isEmpty(gbVar.Czi()) && gbVar.ax() != null) {
                            break;
                        } else {
                            while (xmlPullParser.next() != 3) {
                                if (xmlPullParser.getEventType() == 2) {
                                    if ("Creative".equals(xmlPullParser.getName())) {
                                        gb(context, xmlPullParser, gbVar, i, d);
                                    } else {
                                        jK.gb(xmlPullParser);
                                    }
                                }
                            }
                            break;
                        }
                        break;
                    case "Description":
                        gbVar.pFY(jK.pFY(xmlPullParser, name));
                        continue;
                        break;
                    case "Error":
                        list.addAll(jK.gb(xmlPullParser, name));
                        continue;
                        break;
                    case "Extensions":
                        while (true) {
                            if (xmlPullParser.getEventType() == 3 && "Extensions".equals(xmlPullParser.getName())) {
                                continue;
                                break;
                            } else {
                                xmlPullParser.next();
                                if (xmlPullParser.getEventType() == 2 && "AdVerifications".equals(xmlPullParser.getName())) {
                                    gbVar.gb(gq.gb(xmlPullParser));
                                }
                            }
                        }
                        break;
                    case "AdTitle":
                        gbVar.gb(jK.pFY(xmlPullParser, name));
                        continue;
                        break;
                    case "Impression":
                        gbVar.gb().gb(jK.gb(xmlPullParser, name));
                        continue;
                        break;
                }
                jK.gb(xmlPullParser);
            }
        }
    }

    public static void gb(Context context, XmlPullParser xmlPullParser, com.bytedance.sdk.openadsdk.core.Rct.gb gbVar, int i, double d) throws XmlPullParserException, IOException {
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Linear".equals(xmlPullParser.getName()) && TextUtils.isEmpty(gbVar.Czi())) {
                    ax.gb(xmlPullParser, gbVar, i, d);
                } else if ("CompanionAds".equals(xmlPullParser.getName()) && gbVar.ax() == null) {
                    gbVar.gb(gb.gb(context, xmlPullParser));
                } else {
                    jK.gb(xmlPullParser);
                }
            }
        }
    }
}
