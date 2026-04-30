package com.inmobi.media;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class Bf {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Bf)) {
            return false;
        }
        Bf bf = (Bf) obj;
        return this.a == bf.a && this.b == bf.b && this.c == bf.c && this.d == bf.d;
    }

    public final JSONObject a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("left", B2.a(this.a));
            jSONObject.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, B2.a(this.b));
            jSONObject.put("right", B2.a(this.c));
            jSONObject.put("bottom", B2.a(this.d));
            return jSONObject;
        } catch (Exception e) {
            S5 s5 = S5.a;
            S5.d.a(AbstractC2465w5.a(e, "event"));
            return new JSONObject();
        }
    }

    public final int hashCode() {
        return this.d + ((this.c + ((this.b + (this.a * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Insets(left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + ')';
    }

    public Bf(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }
}
