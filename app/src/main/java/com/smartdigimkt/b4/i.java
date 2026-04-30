package com.smartdigimkt.b4;

import com.smartdigimkt.e4.a;
import com.smartdigimkt.g4.g;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class i {
    private static final String d = "com.apple.iTunes";
    private static final String e = "iTunSMPB";
    public int a = -1;
    public int b = -1;
    public static final g.b c = new a();
    private static final Pattern f = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    public class a implements g.b {
        @Override // com.smartdigimkt.g4.g.b
        public boolean a(int i, int i2, int i3, int i4, int i5) {
            if (i2 == 67 && i3 == 79 && i4 == 77) {
                return i5 == 77 || i == 2;
            }
            return false;
        }
    }

    public boolean a(int i) {
        int i2 = i >> 12;
        int i3 = i & 4095;
        if (i2 <= 0 && i3 <= 0) {
            return false;
        }
        this.a = i2;
        this.b = i3;
        return true;
    }

    public boolean a(com.smartdigimkt.e4.a aVar) {
        for (int i = 0; i < aVar.a(); i++) {
            a.b bVarA = aVar.a(i);
            if (bVarA instanceof com.smartdigimkt.g4.e) {
                com.smartdigimkt.g4.e eVar = (com.smartdigimkt.g4.e) bVarA;
                if (e.equals(eVar.c) && a(eVar.d)) {
                    return true;
                }
            } else if (bVarA instanceof com.smartdigimkt.g4.i) {
                com.smartdigimkt.g4.i iVar = (com.smartdigimkt.g4.i) bVarA;
                if (d.equals(iVar.b) && e.equals(iVar.c) && a(iVar.d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private boolean a(String str) {
        Matcher matcher = f.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i = Integer.parseInt(matcher.group(1), 16);
            int i2 = Integer.parseInt(matcher.group(2), 16);
            if (i <= 0 && i2 <= 0) {
                return false;
            }
            this.a = i;
            this.b = i2;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean a() {
        return (this.a == -1 || this.b == -1) ? false : true;
    }
}
