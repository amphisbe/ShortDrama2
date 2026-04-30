package org.jdom2;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.jdom2.Content;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ProcessingInstruction extends Content {
    private static final long serialVersionUID = 200;
    protected transient Map<String, String> mapData;
    protected String rawData;
    protected String target;

    public ProcessingInstruction() {
        super(Content.CType.ProcessingInstruction);
        this.mapData = null;
    }

    private static int[] extractQuotedString(String str) {
        boolean z = false;
        int i = 0;
        char c = '\"';
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\"' || cCharAt == '\'') {
                if (!z) {
                    i = i2 + 1;
                    z = true;
                    c = cCharAt;
                } else if (c == cCharAt) {
                    return new int[]{i, i2};
                }
            }
        }
        return null;
    }

    private static final String toString(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append("=\"");
            sb.append(entry.getValue());
            sb.append("\" ");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public ProcessingInstruction setData(String str) {
        String strM15523lIlii = IiL.m15523lIlii(str);
        if (strM15523lIlii != null) {
            throw new IllegalDataException(str, strM15523lIlii);
        }
        this.rawData = str;
        this.mapData = parseData(str);
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        r10 = r10.substring(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006d, code lost:
    
        if (r2.length() <= 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        r0.put(r2, r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.Map<java.lang.String, java.lang.String> parseData(java.lang.String r10) {
        /*
            r9 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.String r10 = r10.trim()
        L9:
            java.lang.String r1 = r10.trim()
            java.lang.String r2 = ""
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L73
            r1 = 0
            char r3 = r10.charAt(r1)
            r4 = 1
            r6 = r1
            r5 = r4
        L1d:
            int r7 = r10.length()
            if (r5 >= r7) goto L64
            char r7 = r10.charAt(r5)
            r8 = 61
            if (r7 != r8) goto L53
            java.lang.String r2 = r10.substring(r6, r5)
            java.lang.String r2 = r2.trim()
            int r3 = r5 + 1
            java.lang.String r3 = r10.substring(r3)
            int[] r3 = extractQuotedString(r3)
            if (r3 != 0) goto L42
            java.util.Map r10 = java.util.Collections.EMPTY_MAP
            return r10
        L42:
            r1 = r3[r1]
            int r1 = r1 + r5
            int r1 = r1 + r4
            r6 = r3[r4]
            int r6 = r6 + r5
            int r6 = r6 + r4
            java.lang.String r1 = r10.substring(r1, r6)
            r3 = r3[r4]
            int r3 = r3 + r4
            int r5 = r5 + r3
            goto L65
        L53:
            boolean r3 = java.lang.Character.isWhitespace(r3)
            if (r3 == 0) goto L60
            boolean r3 = java.lang.Character.isWhitespace(r7)
            if (r3 != 0) goto L60
            r6 = r5
        L60:
            int r5 = r5 + 1
            r3 = r7
            goto L1d
        L64:
            r1 = r2
        L65:
            java.lang.String r10 = r10.substring(r5)
            int r3 = r2.length()
            if (r3 <= 0) goto L9
            r0.put(r2, r1)
            goto L9
        L73:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jdom2.ProcessingInstruction.parseData(java.lang.String):java.util.Map");
    }

    @Override // org.jdom2.Content
    public ProcessingInstruction detach() {
        return (ProcessingInstruction) super.detach();
    }

    public String getData() {
        return this.rawData;
    }

    public List<String> getPseudoAttributeNames() {
        return new ArrayList(this.mapData.keySet());
    }

    public String getPseudoAttributeValue(String str) {
        return this.mapData.get(str);
    }

    public String getTarget() {
        return this.target;
    }

    @Override // org.jdom2.Content
    public String getValue() {
        return this.rawData;
    }

    public boolean removePseudoAttribute(String str) {
        if (this.mapData.remove(str) == null) {
            return false;
        }
        this.rawData = toString(this.mapData);
        return true;
    }

    @Override // org.jdom2.Content
    public ProcessingInstruction setParent(Parent parent) {
        return (ProcessingInstruction) super.setParent(parent);
    }

    public ProcessingInstruction(String str) {
        this(str, "");
    }

    public ProcessingInstruction setPseudoAttribute(String str, String str2) {
        String strM15523lIlii = IiL.m15523lIlii(str);
        if (strM15523lIlii == null) {
            String strM15523lIlii2 = IiL.m15523lIlii(str2);
            if (strM15523lIlii2 == null) {
                this.mapData.put(str, str2);
                this.rawData = toString(this.mapData);
                return this;
            }
            throw new IllegalDataException(str2, strM15523lIlii2);
        }
        throw new IllegalDataException(str, strM15523lIlii);
    }

    public ProcessingInstruction setTarget(String str) {
        String strIIi1 = IiL.iIi1(str);
        if (strIIi1 == null) {
            this.target = str;
            return this;
        }
        throw new IllegalTargetException(str, strIIi1);
    }

    public ProcessingInstruction(String str, Map<String, String> map) {
        super(Content.CType.ProcessingInstruction);
        this.mapData = null;
        setTarget(str);
        setData(map);
    }

    @Override // org.jdom2.Content, org.jdom2.ILil
    public ProcessingInstruction clone() {
        ProcessingInstruction processingInstruction = (ProcessingInstruction) super.clone();
        processingInstruction.mapData = parseData(this.rawData);
        return processingInstruction;
    }

    public ProcessingInstruction setData(Map<String, String> map) {
        String string = toString(map);
        String strM15523lIlii = IiL.m15523lIlii(string);
        if (strM15523lIlii == null) {
            this.rawData = string;
            this.mapData = new LinkedHashMap(map);
            return this;
        }
        throw new IllegalDataException(string, strM15523lIlii);
    }

    public String toString() {
        return "[ProcessingInstruction: " + new org.jdom2.output.IL1Iii().m15538L11I(this) + "]";
    }

    public ProcessingInstruction(String str, String str2) {
        super(Content.CType.ProcessingInstruction);
        this.mapData = null;
        setTarget(str);
        setData(str2);
    }
}
