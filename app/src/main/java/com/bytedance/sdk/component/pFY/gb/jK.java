package com.bytedance.sdk.component.pFY.gb;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes6.dex */
public final class jK extends Db {
    List<String> gb;
    List<String> pFY;

    public static final class gb {
        private final List<String> gb = new ArrayList();
        private final List<String> pFY = new ArrayList();

        public gb gb(String str, String str2) {
            this.gb.add(str);
            this.pFY.add(str2);
            return this;
        }

        public jK gb() {
            return new jK(this.gb, this.pFY);
        }
    }

    public jK(List<String> list, List<String> list2) {
        this.gb = list;
        this.pFY = list2;
    }
}
