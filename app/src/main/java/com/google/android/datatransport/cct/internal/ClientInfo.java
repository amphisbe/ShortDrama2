package com.google.android.datatransport.cct.internal;

import com.google.android.datatransport.cct.internal.ILil;
import p235i.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes11.dex */
public abstract class ClientInfo {

    public static abstract class IL1Iii {
        public abstract IL1Iii I1I(ClientType clientType);

        public abstract ClientInfo IL1Iii();

        public abstract IL1Iii ILil(iILLL1 iilll1);
    }

    public abstract ClientType I1I();

    public abstract iILLL1 ILil();

    public enum ClientType {
        UNKNOWN(0),
        ANDROID_FIREBASE(23);

        private final int value;

        ClientType(int i) {
            this.value = i;
        }
    }

    public static IL1Iii IL1Iii() {
        return new ILil.C0364ILil();
    }
}
