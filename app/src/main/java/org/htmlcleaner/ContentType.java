package org.htmlcleaner;

import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public enum ContentType {
    all(TtmlNode.COMBINE_ALL),
    none("none"),
    text("text");

    private final String dbCode;

    public static ContentType toValue(Object obj) {
        if (obj instanceof ContentType) {
            return (ContentType) obj;
        }
        if (obj == null) {
            return null;
        }
        String strTrim = obj.toString().trim();
        for (ContentType contentType : values()) {
            if (contentType.getDbCode().equalsIgnoreCase(strTrim) || contentType.name().equalsIgnoreCase(strTrim)) {
                return contentType;
            }
        }
        return null;
    }

    public String getDbCode() {
        return this.dbCode;
    }

    ContentType(String str) {
        this.dbCode = str;
    }
}
