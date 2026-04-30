package com.inmobi.media;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.inmobi.commons.core.configs.AdConfig;
import com.vungle.ads.internal.Constants;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class Pe {
    public static final HashMap f = MapsKt.hashMapOf(TuplesKt.to("Error", "error"), TuplesKt.to("Impression", "Impression"), TuplesKt.to("ClickTracking", "click"), TuplesKt.to("creativeView", "creativeView"), TuplesKt.to("start", "start"), TuplesKt.to("firstQuartile", "firstQuartile"), TuplesKt.to("midpoint", "midpoint"), TuplesKt.to("thirdQuartile", "thirdQuartile"), TuplesKt.to("complete", "complete"), TuplesKt.to("mute", "mute"), TuplesKt.to("unmute", "unmute"), TuplesKt.to("pause", "pause"), TuplesKt.to("resume", "resume"), TuplesKt.to(Constants.TEMPLATE_TYPE_FULLSCREEN, Constants.TEMPLATE_TYPE_FULLSCREEN), TuplesKt.to("exitFullscreen", "exitFullscreen"), TuplesKt.to("closeEndCard", "closeEndCard"));
    public final AdConfig.VastVideoConfig a;
    public final InterfaceC2513z5 b;
    public final Ue c;
    public boolean d;
    public int e;

    public static boolean b(int i) {
        return i == 3;
    }

    public final Ue a(String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.b;
        if (interfaceC2513z5 != null) {
            ((A5) interfaceC2513z5).c("Pe", I6.a("Pe", "TAG", "vastXML = ", str));
        }
        try {
        } catch (XmlPullParserException e) {
            c(100);
            S5 s5 = S5.a;
            C2191f2 event = new C2191f2(e);
            Intrinsics.checkNotNullParameter(event, "event");
            S5.d.a(event);
        } catch (Exception e2) {
            c(900);
            S5 s52 = S5.a;
            S5.d.a(AbstractC2465w5.a(e2, "event"));
        }
        if (TextUtils.isEmpty(str)) {
            c(303);
            return this.c;
        }
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        String[] strArr = {"Wrapper", "InLine"};
        Intrinsics.checkNotNull(xmlPullParserNewPullParser);
        a(xmlPullParserNewPullParser, "VAST");
        if (Intrinsics.areEqual("VAST", xmlPullParserNewPullParser.getName())) {
            a(xmlPullParserNewPullParser, "Ad");
            if (Intrinsics.areEqual("Ad", xmlPullParserNewPullParser.getName())) {
                a(xmlPullParserNewPullParser, strArr);
                if (Intrinsics.areEqual("InLine", xmlPullParserNewPullParser.getName())) {
                    c(xmlPullParserNewPullParser);
                } else if (Intrinsics.areEqual("Wrapper", xmlPullParserNewPullParser.getName())) {
                    f(xmlPullParserNewPullParser);
                } else {
                    InterfaceC2513z5 interfaceC2513z52 = this.b;
                    if (interfaceC2513z52 != null) {
                        Intrinsics.checkNotNullExpressionValue("Pe", "TAG");
                        ((A5) interfaceC2513z52).b("Pe", "VAST Schema validation error: InLine node or Wrapper node at appropriate hierarchy not found");
                    }
                    c(101);
                }
            } else {
                InterfaceC2513z5 interfaceC2513z53 = this.b;
                if (interfaceC2513z53 != null) {
                    Intrinsics.checkNotNullExpressionValue("Pe", "TAG");
                    ((A5) interfaceC2513z53).b("Pe", "VAST Schema validation error: Ad node at appropriate hierarchy not found");
                }
                c(303);
            }
        } else {
            InterfaceC2513z5 interfaceC2513z54 = this.b;
            if (interfaceC2513z54 != null) {
                Intrinsics.checkNotNullExpressionValue("Pe", "TAG");
                ((A5) interfaceC2513z54).b("Pe", "VAST Schema validation error: VAST node at appropriate hierarchy not found");
            }
            c(101);
        }
        return this.c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x08ef, code lost:
    
        r3 = r31.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:537:0x08f1, code lost:
    
        if (r3 == null) goto L539;
     */
    /* JADX WARN: Code restructure failed: missing block: B:538:0x08f3, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue("Pe", "TAG");
        ((com.inmobi.media.A5) r3).b("Pe", "VAST Schema Validation Error. " + r2 + " Media Duration invalid.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:539:0x090e, code lost:
    
        r2 = 101;
        c(101);
        r15 = 0;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0613  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x0864  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(org.xmlpull.v1.XmlPullParser r32) {
        /*
            Method dump skipped, instruction units count: 2474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Pe.c(org.xmlpull.v1.XmlPullParser):void");
    }

    public Pe(AdConfig.VastVideoConfig mVastVideoConfig, InterfaceC2513z5 interfaceC2513z5) {
        Intrinsics.checkNotNullParameter(mVastVideoConfig, "mVastVideoConfig");
        this.a = mVastVideoConfig;
        this.b = interfaceC2513z5;
        this.c = new Ue(CollectionsKt.emptyList(), mVastVideoConfig);
    }

    public final void b(XmlPullParser xmlPullParser) {
        int iD = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && Intrinsics.areEqual(xmlPullParser.getName(), "Extensions") && b(iD)) {
                return;
            }
            if (xmlPullParser.getName() != null && !b(iD)) {
                String name = xmlPullParser.getName();
                if (Intrinsics.areEqual(name, "CompanionAdTracking")) {
                    int iD2 = d(xmlPullParser);
                    while (true) {
                        if (xmlPullParser.getName() == null || !Intrinsics.areEqual(xmlPullParser.getName(), "CompanionAdTracking") || !b(iD2)) {
                            if (xmlPullParser.getName() != null && !b(iD2) && Intrinsics.areEqual("TrackingEvents", xmlPullParser.getName())) {
                                e(xmlPullParser);
                            }
                            iD2 = d(xmlPullParser);
                        }
                    }
                } else if (Intrinsics.areEqual(name, "Extension") && Intrinsics.areEqual(xmlPullParser.getAttributeValue(null, "type"), "AdVerifications")) {
                    a(xmlPullParser);
                }
            }
            iD = d(xmlPullParser);
        }
    }

    public final int d(XmlPullParser xmlPullParser) {
        try {
            return xmlPullParser.next();
        } catch (IOException unused) {
            InterfaceC2513z5 interfaceC2513z5 = this.b;
            if (interfaceC2513z5 == null) {
                return -1;
            }
            Intrinsics.checkNotNullExpressionValue("Pe", "TAG");
            ((A5) interfaceC2513z5).b("Pe", "Parsing failed.");
            return -1;
        } catch (XmlPullParserException unused2) {
            InterfaceC2513z5 interfaceC2513z52 = this.b;
            if (interfaceC2513z52 == null) {
                return -1;
            }
            Intrinsics.checkNotNullExpressionValue("Pe", "TAG");
            ((A5) interfaceC2513z52).b("Pe", "VAST Schema validation error: VAST node at appropriate hierarchy not found.");
            return -1;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:133:0x01b3, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(org.xmlpull.v1.XmlPullParser r13) {
        /*
            Method dump skipped, instruction units count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Pe.f(org.xmlpull.v1.XmlPullParser):void");
    }

    public final void e(XmlPullParser xmlPullParser) {
        int iD = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && Intrinsics.areEqual(xmlPullParser.getName(), "TrackingEvents") && b(iD)) {
                return;
            }
            if (xmlPullParser.getName() != null && Intrinsics.areEqual("Tracking", xmlPullParser.getName()) && !b(iD)) {
                int attributeCount = xmlPullParser.getAttributeCount();
                int i = 0;
                while (true) {
                    if (i >= attributeCount) {
                        break;
                    }
                    if (Intrinsics.areEqual(xmlPullParser.getAttributeName(i), "event")) {
                        String attributeValue = xmlPullParser.getAttributeValue(i);
                        if (d(xmlPullParser) == 4) {
                            HashMap map = f;
                            if (map.containsKey(attributeValue)) {
                                Object obj = map.get(attributeValue);
                                Intrinsics.checkNotNull(obj);
                                String text = xmlPullParser.getText();
                                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                                a((String) obj, text);
                            }
                        }
                    } else {
                        i++;
                    }
                }
            }
            iD = d(xmlPullParser);
        }
    }

    public final void a(XmlPullParser xmlPullParser, String str) {
        InterfaceC2513z5 interfaceC2513z5 = this.b;
        if (interfaceC2513z5 != null) {
            Intrinsics.checkNotNullExpressionValue("Pe", "TAG");
            ((A5) interfaceC2513z5).c("Pe", "name=".concat(str));
        }
        int next = 0;
        while (true) {
            try {
                next = xmlPullParser.next();
            } catch (IOException e) {
                InterfaceC2513z5 interfaceC2513z52 = this.b;
                if (interfaceC2513z52 != null) {
                    StringBuilder sbA = H6.a("Pe", "TAG", "Parsing failed. ");
                    sbA.append(Arrays.toString(e.getStackTrace()));
                    ((A5) interfaceC2513z52).b("Pe", sbA.toString());
                }
            } catch (XmlPullParserException e2) {
                InterfaceC2513z5 interfaceC2513z53 = this.b;
                if (interfaceC2513z53 != null) {
                    StringBuilder sbA2 = H6.a("Pe", "TAG", "VAST Schema validation error: VAST node at appropriate hierarchy not found. ");
                    sbA2.append(Arrays.toString(e2.getStackTrace()));
                    ((A5) interfaceC2513z53).b("Pe", sbA2.toString());
                }
            }
            if (next == 1) {
                return;
            }
            if (xmlPullParser.getName() != null && Intrinsics.areEqual(xmlPullParser.getName(), str)) {
                return;
            }
        }
    }

    public final void a(XmlPullParser xmlPullParser, String[] strArr) {
        int next = 0;
        boolean z = false;
        do {
            try {
                next = xmlPullParser.next();
            } catch (IOException unused) {
                InterfaceC2513z5 interfaceC2513z5 = this.b;
                if (interfaceC2513z5 != null) {
                    Intrinsics.checkNotNullExpressionValue("Pe", "TAG");
                    ((A5) interfaceC2513z5).b("Pe", "Parsing failed.");
                }
            } catch (XmlPullParserException unused2) {
                InterfaceC2513z5 interfaceC2513z52 = this.b;
                if (interfaceC2513z52 != null) {
                    Intrinsics.checkNotNullExpressionValue("Pe", "TAG");
                    ((A5) interfaceC2513z52).b("Pe", "VAST Schema validation error: VAST node at appropriate hierarchy not found.");
                }
            }
            if (next == 1) {
                return;
            }
            if (xmlPullParser.getName() != null) {
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    if (Intrinsics.areEqual(xmlPullParser.getName(), strArr[i])) {
                        z = true;
                        break;
                    }
                    i++;
                }
            }
        } while (!z);
    }

    public final void a(XmlPullParser xmlPullParser, boolean z) {
        String strA;
        int iD = d(xmlPullParser);
        while (true) {
            if (xmlPullParser.getName() != null && Intrinsics.areEqual(xmlPullParser.getName(), "VideoClicks") && b(iD)) {
                return;
            }
            if (xmlPullParser.getName() != null && !b(iD)) {
                String name = xmlPullParser.getName();
                if (Intrinsics.areEqual(name, "ClickThrough")) {
                    if (!z) {
                        return;
                    }
                    if (d(xmlPullParser) == 4) {
                        String text = xmlPullParser.getText();
                        if (text == null || text.length() == 0) {
                            strA = null;
                        } else {
                            Intrinsics.checkNotNull(text);
                            int length = text.length() - 1;
                            int i = 0;
                            boolean z2 = false;
                            while (i <= length) {
                                boolean z3 = Intrinsics.compare((int) text.charAt(!z2 ? i : length), 32) <= 0;
                                if (z2) {
                                    if (!z3) {
                                        break;
                                    } else {
                                        length--;
                                    }
                                } else if (z3) {
                                    i++;
                                } else {
                                    z2 = true;
                                }
                            }
                            strA = I7.a(length, 1, text, i);
                        }
                        this.c.k = strA;
                    }
                } else if (Intrinsics.areEqual(name, "ClickTracking") && d(xmlPullParser) == 4) {
                    String text2 = xmlPullParser.getText();
                    Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                    a("click", text2);
                }
            }
            iD = d(xmlPullParser);
        }
    }

    public final void a(XmlPullParser vastParser) {
        String vendor;
        int iD;
        int iD2 = d(vastParser);
        while (true) {
            if (vastParser.getName() != null && Intrinsics.areEqual(vastParser.getName(), "AdVerifications") && b(iD2)) {
                return;
            }
            if (vastParser.getName() != null && !b(iD2) && Intrinsics.areEqual(vastParser.getName(), "Verification") && (vendor = vastParser.getAttributeValue(null, "vendor")) != null) {
                Intrinsics.checkNotNullParameter(vastParser, "vastParser");
                Intrinsics.checkNotNullParameter(vendor, "vendor");
                int iD3 = d(vastParser);
                String strA = null;
                String string = null;
                while (true) {
                    if (vastParser.getName() != null && Intrinsics.areEqual(vastParser.getName(), "Verification") && b(iD3)) {
                        break;
                    }
                    if (vastParser.getName() != null && !b(iD3)) {
                        String name = vastParser.getName();
                        if (Intrinsics.areEqual(name, "JavaScriptResource")) {
                            String attributeValue = vastParser.getAttributeValue(null, "apiFramework");
                            if (attributeValue != null && StringsKt.startsWith$default(attributeValue, "omid", false, 2, (Object) null) && d(vastParser) == 4) {
                                String text = vastParser.getText();
                                if (text == null || text.length() == 0) {
                                    strA = null;
                                } else {
                                    int length = text.length() - 1;
                                    int i = 0;
                                    boolean z = false;
                                    while (i <= length) {
                                        boolean z2 = Intrinsics.compare((int) text.charAt(!z ? i : length), 32) <= 0;
                                        if (z) {
                                            if (!z2) {
                                                break;
                                            } else {
                                                length--;
                                            }
                                        } else if (z2) {
                                            i++;
                                        } else {
                                            z = true;
                                        }
                                    }
                                    strA = I7.a(length, 1, text, i);
                                }
                            }
                        } else if (Intrinsics.areEqual(name, "VerificationParameters") && ((iD = d(vastParser)) == 4 || iD == 5)) {
                            String text2 = vastParser.getText();
                            if (text2 == null || text2.length() == 0) {
                                string = null;
                            } else {
                                String text3 = vastParser.getText();
                                Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                                string = StringsKt.trim((CharSequence) text3).toString();
                            }
                        }
                    }
                    iD3 = d(vastParser);
                }
                if (URLUtil.isValidUrl(strA)) {
                    Intrinsics.checkNotNull(strA);
                    C2231ha tracker = new C2231ha(vendor, string, strA, null);
                    Ue ue = this.c;
                    ue.getClass();
                    Intrinsics.checkNotNullParameter(tracker, "tracker");
                    ue.h.add(tracker);
                    InterfaceC2513z5 interfaceC2513z5 = this.b;
                    if (interfaceC2513z5 != null) {
                        Intrinsics.checkNotNullExpressionValue("Pe", "TAG");
                        ((A5) interfaceC2513z5).b("Pe", "Omid JavaScript URL found inside VAST : ".concat(strA));
                    }
                }
            }
            iD2 = d(vastParser);
        }
    }

    public final void a(int i) {
        HashMap map = new HashMap();
        map.put("[ERRORCODE]", String.valueOf(i));
        for (U8 u8 : this.c.h) {
            if (Intrinsics.areEqual("error", u8.b)) {
                C2478x2.a.a(T9.a(u8.d, map), u8.c, true, null, Ta.c, this.b);
            }
        }
    }

    public final void a(String str, String str2) {
        String strA;
        if (str2.length() == 0) {
            strA = null;
        } else {
            int length = str2.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) str2.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            strA = I7.a(length, 1, str2, i);
        }
        if (!URLUtil.isValidUrl(strA)) {
            InterfaceC2513z5 interfaceC2513z5 = this.b;
            if (interfaceC2513z5 != null) {
                Intrinsics.checkNotNullExpressionValue("Pe", "TAG");
                ((A5) interfaceC2513z5).b("Pe", "Malformed URL " + strA + " Discarding this tracker");
            }
            Intrinsics.areEqual(str, "Impression");
            return;
        }
        Intrinsics.checkNotNull(strA);
        U8 tracker = new U8(strA, 0, str, null);
        Ue ue = this.c;
        ue.getClass();
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        ue.h.add(tracker);
    }

    public final void c(int i) {
        this.c.l = i;
        a(i);
    }
}
