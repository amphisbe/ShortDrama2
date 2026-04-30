package com.smartdigimkt.f6;

import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class r extends y0 {
    private static final String b = "CreativeExtensions";
    private static final String c = "CreativeExtension";
    private ArrayList<q> a = new ArrayList<>();

    public ArrayList<q> a() {
        return this.a;
    }

    public r(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, b);
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if (name != null && name.equals(c)) {
                    xmlPullParser.require(2, null, c);
                    this.a.add(new q(xmlPullParser));
                    xmlPullParser.require(3, null, c);
                } else {
                    b(xmlPullParser);
                }
            }
        }
    }
}
