package com.bytedance.sdk.openadsdk.core.Rct.gb.gb;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.Rct.LQ;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class gq {
    public static Set<LQ> gb(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        LQ lqGb;
        if (xmlPullParser == null) {
            return new HashSet();
        }
        HashSet hashSet = new HashSet();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if ("Verification".equals(xmlPullParser.getName())) {
                    String attributeValue = xmlPullParser.getAttributeValue(jK.Czi, "vendor");
                    String strPFY = null;
                    String strPFY2 = null;
                    String strPFY3 = null;
                    while (true) {
                        if (xmlPullParser.getEventType() != 3 || !"Verification".equals(xmlPullParser.getName())) {
                            xmlPullParser.next();
                            if (xmlPullParser.getEventType() == 2) {
                                String name = xmlPullParser.getName();
                                name.getClass();
                                switch (name) {
                                    case "Tracking":
                                        if (!"verificationNotExecuted".equals(xmlPullParser.getAttributeValue(jK.Czi, "event"))) {
                                            break;
                                        } else {
                                            strPFY3 = jK.pFY(xmlPullParser, "Tracking");
                                            break;
                                        }
                                        break;
                                    case "JavaScriptResource":
                                        if (!"omid".equals(xmlPullParser.getAttributeValue(jK.Czi, "apiFramework"))) {
                                            break;
                                        } else {
                                            strPFY = jK.pFY(xmlPullParser, "JavaScriptResource");
                                            break;
                                        }
                                        break;
                                    case "VerificationParameters":
                                        strPFY2 = jK.pFY(xmlPullParser, "VerificationParameters");
                                        break;
                                }
                            }
                        } else if (!TextUtils.isEmpty(strPFY) && (lqGb = LQ.gb(strPFY, attributeValue, strPFY2, strPFY3)) != null) {
                            hashSet.add(lqGb);
                        }
                    }
                } else {
                    jK.gb(xmlPullParser);
                }
            }
        }
        return hashSet;
    }
}
