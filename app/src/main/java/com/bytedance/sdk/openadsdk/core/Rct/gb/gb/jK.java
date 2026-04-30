package com.bytedance.sdk.openadsdk.core.Rct.gb.gb;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.Rct.ax.gb;
import com.bytedance.sdk.openadsdk.core.Rct.gb.pFY;
import com.bytedance.sdk.openadsdk.core.Rct.pFY.ax;
import com.bytedance.sdk.openadsdk.core.model.bwT;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public class jK extends com.bytedance.sdk.openadsdk.core.Rct.gb.pFY {
    public static final String Czi = null;

    public static class gb {
        gb.pFY ax;
        String gb;
        String gq;
        gb.EnumC0263gb pFY;
        final List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> jK = new ArrayList();
        final List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> cHk = new ArrayList();
        float Czi = Float.MIN_VALUE;

        public gb() {
        }

        public void gb(String str, gb.EnumC0263gb enumC0263gb, gb.pFY pfy) {
            this.gb = str;
            this.pFY = enumC0263gb;
            this.ax = pfy;
        }

        public void pFY(String str) {
            this.cHk.add(new ax.gb(str).gb());
        }

        public void gb(String str) {
            this.jK.add(new ax.gb(str).gb());
        }

        public gb(String str, gb.EnumC0263gb enumC0263gb, gb.pFY pfy) {
            gb(str, enumC0263gb, pfy);
        }
    }

    public static int pFY(String str) {
        if (TextUtils.isEmpty(str)) {
            return Integer.MIN_VALUE;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return Integer.MIN_VALUE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.openadsdk.core.Rct.gb.pFY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.sdk.openadsdk.core.Rct.gb gb(java.lang.String r5, java.io.File r6, java.util.List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> r7) throws java.lang.Throwable {
        /*
            r4 = this;
            r0 = 0
            r4.jK = r0
            android.content.Context r1 = r4.pFY
            r2 = 0
            if (r1 != 0) goto Lc
            r5 = -1
            r4.jK = r5
            return r2
        Lc:
            boolean r1 = android.text.TextUtils.isEmpty(r5)
            if (r1 == 0) goto L18
            if (r6 != 0) goto L18
            r5 = -2
            r4.jK = r5
            return r2
        L18:
            boolean r1 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            java.lang.String r3 = "UTF-8"
            if (r1 != 0) goto L2c
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            byte[] r5 = r5.getBytes(r3)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            goto L32
        L2a:
            r5 = move-exception
            goto L5c
        L2c:
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L4f
            r6 = r5
        L32:
            org.xmlpull.v1.XmlPullParser r5 = android.util.Xml.newPullParser()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            java.lang.String r1 = "http://xmlpull.org/v1/doc/features.html#process-namespaces"
            r5.setFeature(r1, r0)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            r5.setInput(r6, r3)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            r5.nextTag()     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            com.bytedance.sdk.openadsdk.core.Rct.gb r5 = r4.gb(r5, r7)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            r4.gb(r5)     // Catch: java.lang.Throwable -> L4c java.lang.Exception -> L50
            r6.close()     // Catch: java.io.IOException -> L4b
        L4b:
            return r5
        L4c:
            r5 = move-exception
            r2 = r6
            goto L5c
        L4f:
            r6 = r2
        L50:
            r5 = -3
            r4.jK = r5     // Catch: java.lang.Throwable -> L4c
            r4.gb(r2)     // Catch: java.lang.Throwable -> L4c
            if (r6 == 0) goto L5b
            r6.close()     // Catch: java.io.IOException -> L5b
        L5b:
            return r2
        L5c:
            if (r2 == 0) goto L61
            r2.close()     // Catch: java.io.IOException -> L61
        L61:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Rct.gb.gb.jK.gb(java.lang.String, java.io.File, java.util.List):com.bytedance.sdk.openadsdk.core.Rct.gb");
    }

    public jK(Context context, int i, int i2) {
        super(context, i, i2);
    }

    private void ax(String str) {
        com.bytedance.sdk.openadsdk.core.Rct.gb.gb gbVar;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        List listSingletonList = Collections.singletonList(new ax.gb(str).gb());
        if (this.gb > 0) {
            gbVar = com.bytedance.sdk.openadsdk.core.Rct.gb.gb.NO_ADS_VAST_RESPONSE;
        } else {
            gbVar = com.bytedance.sdk.openadsdk.core.Rct.gb.gb.UNDEFINED_ERROR;
        }
        com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb(com.bytedance.sdk.openadsdk.core.Rct.pFY.ax.gb((bwT) null, (List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax>) listSingletonList, gbVar, -1L, (String) null, (String) null), (ax.pFY) null);
    }

    public static String pFY(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String strTrim;
        String str2 = Czi;
        xmlPullParser.require(2, str2, str);
        if (xmlPullParser.next() == 4) {
            strTrim = xmlPullParser.getText().trim();
            xmlPullParser.nextTag();
        } else {
            strTrim = "";
        }
        xmlPullParser.require(3, str2, str);
        return strTrim;
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x00e1, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:116)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:71)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v10, types: [com.bytedance.sdk.openadsdk.core.Rct.gb] */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v25 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.bytedance.sdk.openadsdk.core.Rct.gb.gb.jK, com.bytedance.sdk.openadsdk.core.Rct.gb.pFY] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.bytedance.sdk.openadsdk.core.Rct.gb pFY(org.xmlpull.v1.XmlPullParser r19, java.util.List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Rct.gb.gb.jK.pFY(org.xmlpull.v1.XmlPullParser, java.util.List):com.bytedance.sdk.openadsdk.core.Rct.gb");
    }

    private void gb(com.bytedance.sdk.openadsdk.core.Rct.gb gbVar) {
        if (this.cHk == null) {
            this.cHk = new pFY.gb();
        }
        pFY.gb gbVar2 = this.cHk;
        gbVar2.gb = this.jK;
        gbVar2.pFY = this.gb;
        if (gbVar != null) {
            gbVar2.ax = gbVar.gb().pFY.size() <= 0;
        }
    }

    private com.bytedance.sdk.openadsdk.core.Rct.gb gb(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list) throws Throwable {
        XmlPullParser xmlPullParser2;
        List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list2;
        XmlPullParser xmlPullParser3;
        List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> list3;
        xmlPullParser.require(2, Czi, "VAST");
        boolean z = false;
        String strPFY = null;
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                if ("Error".equals(name)) {
                    strPFY = pFY(xmlPullParser, name);
                } else {
                    if ("Ad".equals(name)) {
                        if (gb(xmlPullParser.getAttributeValue(Czi, "sequence"))) {
                            while (true) {
                                if (xmlPullParser.next() == 3 && "Ad".equals(xmlPullParser.getName())) {
                                    xmlPullParser2 = xmlPullParser;
                                    list2 = list;
                                    z = true;
                                    break;
                                }
                                if (xmlPullParser.getEventType() == 2) {
                                    String name2 = xmlPullParser.getName();
                                    if ("InLine".equals(name2)) {
                                        xmlPullParser3 = xmlPullParser;
                                        list3 = list;
                                        com.bytedance.sdk.openadsdk.core.Rct.gb gbVarGb = pFY.gb(this.pFY, xmlPullParser3, list3, this.ax, this.gq);
                                        if (gbVarGb != null) {
                                            if (!TextUtils.isEmpty(gbVarGb.Czi())) {
                                                return gbVarGb;
                                            }
                                            this.jK = -6;
                                            return null;
                                        }
                                    } else {
                                        xmlPullParser3 = xmlPullParser;
                                        list3 = list;
                                        if ("Wrapper".equals(name2)) {
                                            com.bytedance.sdk.openadsdk.core.Rct.gb gbVarPFY = pFY(xmlPullParser3, list3);
                                            if (gbVarPFY != null) {
                                                return gbVarPFY;
                                            }
                                        } else {
                                            gb(xmlPullParser3);
                                        }
                                    }
                                    xmlPullParser = xmlPullParser3;
                                    list = list3;
                                }
                            }
                        } else {
                            gb(xmlPullParser);
                            z = true;
                        }
                    } else {
                        xmlPullParser2 = xmlPullParser;
                        list2 = list;
                        gb(xmlPullParser2);
                    }
                    xmlPullParser = xmlPullParser2;
                    list = list2;
                }
            }
        }
        if (!z) {
            this.jK = -4;
            ax(strPFY);
        }
        if (this.jK == 0) {
            this.jK = -5;
        }
        return null;
    }

    public static List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> gb(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        return gb(xmlPullParser, str, false);
    }

    public static List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> gb(XmlPullParser xmlPullParser, String str, boolean z) throws XmlPullParserException, IOException {
        return gb(pFY(xmlPullParser, str), z);
    }

    public static void gb(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            throw new IllegalStateException();
        }
        int i = 1;
        while (i != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i++;
            } else if (next == 3) {
                i--;
            }
        }
    }

    public static void gb(XmlPullParser xmlPullParser, String str, int i) throws XmlPullParserException, IOException {
        while (xmlPullParser.getEventType() != 1) {
            if (str.equals(xmlPullParser.getName()) && xmlPullParser.getEventType() == i) {
                return;
            } else {
                xmlPullParser.next();
            }
        }
    }

    private static List<com.bytedance.sdk.openadsdk.core.Rct.pFY.ax> gb(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return Collections.singletonList(new ax.gb(str).gb(z).gb());
    }
}
