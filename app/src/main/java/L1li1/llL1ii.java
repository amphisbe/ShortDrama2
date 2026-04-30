package L1li1;

import L1li1.IL;
import android.util.Base64;
import com.google.android.datatransport.Priority;

/* JADX INFO: renamed from: L1li1.ll丨L1ii, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes3.dex */
public abstract class llL1ii {

    /* JADX INFO: renamed from: L1li1.ll丨L1ii$IL1Iii */
    public static abstract class IL1Iii {
        public abstract IL1Iii I1I(byte[] bArr);

        public abstract llL1ii IL1Iii();

        public abstract IL1Iii ILil(String str);

        /* JADX INFO: renamed from: I丨L */
        public abstract IL1Iii mo1667IL(Priority priority);
    }

    public abstract byte[] I1I();

    public abstract String ILil();

    /* JADX INFO: renamed from: I丨L */
    public abstract Priority mo1666IL();

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", ILil(), mo1666IL(), I1I() == null ? "" : Base64.encodeToString(I1I(), 2));
    }

    public static IL1Iii IL1Iii() {
        return new IL.ILil().mo1667IL(Priority.DEFAULT);
    }

    public boolean Ilil() {
        if (I1I() != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public llL1ii m1670lLi1LL(Priority priority) {
        return IL1Iii().ILil(ILil()).mo1667IL(priority).I1I(I1I()).IL1Iii();
    }
}
