package org.htmlcleaner;

import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public enum BelongsTo {
    HEAD_AND_BODY(TtmlNode.COMBINE_ALL),
    HEAD("head"),
    BODY("body");

    private final String dbCode;

    public static BelongsTo toValue(Object obj) {
        if (obj instanceof BelongsTo) {
            return (BelongsTo) obj;
        }
        if (obj == null) {
            return null;
        }
        String strTrim = obj.toString().trim();
        for (BelongsTo belongsTo : values()) {
            if (belongsTo.getDbCode().equalsIgnoreCase(strTrim) || belongsTo.name().equalsIgnoreCase(strTrim)) {
                return belongsTo;
            }
        }
        return null;
    }

    public String getDbCode() {
        return this.dbCode;
    }

    BelongsTo(String str) {
        this.dbCode = str;
    }
}
