package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.mc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public final class C2313mc {
    public final int a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2313mc) && this.a == ((C2313mc) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "RenderViewTelemetryData(maxTemplateEvents=" + this.a + ')';
    }

    public C2313mc(int i) {
        this.a = i;
    }
}
