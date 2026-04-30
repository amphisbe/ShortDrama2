package p243iILLl;

import androidx.core.util.Pools;
import iI.AbstractC3352il;
import iI.Ll1;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p048LIl.IiL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class ILL {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final IiL f33559IL1Iii = new IiL(1000);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Pools.Pool f33560ILil = AbstractC3352il.m9996IL(10, new IL1Iii());

    public class IL1Iii implements AbstractC3352il.IL {
        public IL1Iii() {
        }

        @Override // iI.AbstractC3352il.IL
        /* JADX INFO: renamed from: ILil, reason: merged with bridge method [inline-methods] */
        public ILil IL1Iii() {
            try {
                return new ILil(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static final class ILil implements AbstractC3352il.iILLL1 {

        /* JADX INFO: renamed from: il丨l丨, reason: contains not printable characters */
        public final MessageDigest f19800ill;

        /* JADX INFO: renamed from: 丨丨丨丨, reason: contains not printable characters */
        public final Ll1 f19801 = Ll1.IL1Iii();

        @Override // iI.AbstractC3352il.iILLL1
        public Ll1 Ilil() {
            return this.f19801;
        }

        public ILil(MessageDigest messageDigest) {
            this.f19800ill = messageDigest;
        }
    }

    public final String IL1Iii(p266.ILil iLil) {
        ILil iLil2 = (ILil) p048LIl.ILL.m2054IL(this.f33560ILil.acquire());
        try {
            iLil.IL1Iii(iLil2.f19800ill);
            return p048LIl.Ll1.llliI(iLil2.f19800ill.digest());
        } finally {
            this.f33560ILil.release(iLil2);
        }
    }

    public String ILil(p266.ILil iLil) {
        String strIL1Iii;
        synchronized (this.f33559IL1Iii) {
            strIL1Iii = (String) this.f33559IL1Iii.m2058iILLL1(iLil);
        }
        if (strIL1Iii == null) {
            strIL1Iii = IL1Iii(iLil);
        }
        synchronized (this.f33559IL1Iii) {
            this.f33559IL1Iii.ILL(iLil, strIL1Iii);
        }
        return strIL1Iii;
    }
}
