package com.smartdigimkt.h8;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
class k implements com.smartdigimkt.i8.b<Set<String>> {
    static final k a = new k();

    @Override // com.smartdigimkt.i8.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Set<String> a(byte[] bArr, int i, int i2) {
        int i3;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (i2 > 0) {
            f fVar = new f(bArr, i);
            int i4 = i + i2;
            while (true) {
                i3 = fVar.c;
                if (i3 >= i4) {
                    break;
                }
                linkedHashSet.add(fVar.e(fVar.e()));
            }
            if (i3 != i4) {
                throw new IllegalArgumentException("Invalid String set");
            }
        }
        return linkedHashSet;
    }

    private k() {
    }

    @Override // com.smartdigimkt.i8.b
    public String a() {
        return "StringSet";
    }

    @Override // com.smartdigimkt.i8.b
    public byte[] a(Set<String> set) {
        if (set.isEmpty()) {
            return new byte[0];
        }
        int size = set.size();
        int[] iArr = new int[size];
        String[] strArr = new String[size];
        int iF = 0;
        int i = 0;
        for (String str : set) {
            if (str == null) {
                iF += 5;
                iArr[i] = -1;
            } else {
                int iB = f.b(str);
                strArr[i] = str;
                iArr[i] = iB;
                iF += f.f(iB) + iB;
            }
            i++;
        }
        f fVar = new f(iF);
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = iArr[i2];
            fVar.h(i3);
            if (i3 >= 0) {
                fVar.c(strArr[i2]);
            }
        }
        return fVar.b;
    }
}
