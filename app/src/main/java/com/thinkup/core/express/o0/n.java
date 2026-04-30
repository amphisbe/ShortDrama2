package com.thinkup.core.express.o0;

import androidx.media3.common.MimeTypes;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public enum n {
    JS("js", "application/x-javascript"),
    CSS("css", "text/css"),
    JPG("jpg", "image/jpeg"),
    JPEG("jpep", "image/jpeg"),
    PNG("png", MimeTypes.IMAGE_PNG),
    WEBP("webp", MimeTypes.IMAGE_WEBP),
    GIF("gif", "image/gif"),
    HTM("htm", "text/html"),
    HTML("html", "text/html");

    private String mm;
    private String mn;

    public final String m() {
        return this.mn;
    }

    public final String o() {
        return this.mm;
    }

    private void m(String str) {
        this.mn = str;
    }

    private static /* synthetic */ n[] n() {
        return new n[]{JS, CSS, JPG, JPEG, PNG, WEBP, GIF, HTM, HTML};
    }

    private void o(String str) {
        this.mm = str;
    }

    n(String str, String str2) {
        this.mm = str;
        this.mn = str2;
    }
}
