package com.bytedance.sdk.component.pFY.gb;

import androidx.browser.trusted.sharing.ShareTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public abstract class Rct {
    public Is gb;
    public com.bytedance.sdk.component.ax.gb.gb pFY = new com.bytedance.sdk.component.ax.gb.gb();

    public static class gb {
        int Czi;
        String Ofk;
        Czi ax;
        Db cHk;
        com.bytedance.sdk.component.pFY.gb.gb gb;
        String gq;
        Object jK;
        Map<String, List<String>> pFY;

        public gb() {
            this.pFY = new HashMap();
        }

        public gb gb(com.bytedance.sdk.component.pFY.gb.gb gbVar) {
            this.gb = gbVar;
            return this;
        }

        public gb pFY(String str) {
            return gb(Czi.ax(str));
        }

        public gb gb(String str) {
            this.Ofk = str;
            return this;
        }

        public gb pFY(String str, String str2) {
            if (!this.pFY.containsKey(str)) {
                this.pFY.put(str, new ArrayList());
            }
            this.pFY.get(str).add(str2);
            return this;
        }

        public gb(Rct rct) {
            this.ax = rct.pFY();
            this.gq = rct.ax();
            this.pFY = rct.gq();
            this.jK = rct.gb();
            this.cHk = rct.Ofk();
            this.gb = rct.jK();
            this.Czi = rct.Czi();
            this.Ofk = rct.cHk();
        }

        public gb gb(int i) {
            this.Czi = i;
            return this;
        }

        public gb gb(Object obj) {
            this.jK = obj;
            return this;
        }

        public gb gb(Czi czi) {
            this.ax = czi;
            return this;
        }

        public Rct pFY() {
            return new Rct() { // from class: com.bytedance.sdk.component.pFY.gb.Rct.gb.1
                @Override // com.bytedance.sdk.component.pFY.gb.Rct
                public int Czi() {
                    return gb.this.Czi;
                }

                @Override // com.bytedance.sdk.component.pFY.gb.Rct
                public Db Ofk() {
                    return gb.this.cHk;
                }

                @Override // com.bytedance.sdk.component.pFY.gb.Rct
                public String ax() {
                    return gb.this.gq;
                }

                @Override // com.bytedance.sdk.component.pFY.gb.Rct
                public String cHk() {
                    return gb.this.Ofk;
                }

                @Override // com.bytedance.sdk.component.pFY.gb.Rct
                public Object gb() {
                    return gb.this.jK;
                }

                @Override // com.bytedance.sdk.component.pFY.gb.Rct
                public Map gq() {
                    return gb.this.pFY;
                }

                @Override // com.bytedance.sdk.component.pFY.gb.Rct
                public com.bytedance.sdk.component.pFY.gb.gb jK() {
                    return gb.this.gb;
                }

                @Override // com.bytedance.sdk.component.pFY.gb.Rct
                public Czi pFY() {
                    return gb.this.ax;
                }

                public String toString() {
                    return "";
                }
            };
        }

        public gb gb(String str, String str2) {
            return pFY(str, str2);
        }

        public gb gb() {
            return gb(ShareTarget.METHOD_GET, (Db) null);
        }

        private gb gb(String str, Db db) {
            this.gq = str;
            this.cHk = db;
            return this;
        }

        public gb gb(Db db) {
            return gb("POST", db);
        }
    }

    public abstract int Czi();

    public Db Ofk() {
        return null;
    }

    public abstract String ax();

    public abstract String cHk();

    public abstract Object gb();

    public void gb(Is is) {
        this.gb = is;
    }

    public abstract Map<String, List<String>> gq();

    public abstract com.bytedance.sdk.component.pFY.gb.gb jK();

    public abstract Czi pFY();

    public gb id() {
        return new gb(this);
    }
}
