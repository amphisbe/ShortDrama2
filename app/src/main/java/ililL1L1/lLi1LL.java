package ililL1L1;

import LiiLI.IL;
import com.google.firebase.encoders.EncodingException;
import ii.InterfaceC3374ILl;
import ii.lIiI;
import ililL1L1.lLi1LL;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: ililL1L1.l丨Li1LL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class lLi1LL {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final IL f30431I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final Map f30432IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Map f30433ILil;

    /* JADX INFO: renamed from: ililL1L1.l丨Li1LL$IL1Iii */
    public static final class IL1Iii implements InterfaceC3374ILl {

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public static final IL f15817IL = new IL() { // from class: ililL1L1.I丨L
            @Override // LiiLI.ILil
            public final void IL1Iii(Object obj, Object obj2) {
                lLi1LL.IL1Iii.ILil(obj, (LiiLI.lLi1LL) obj2);
            }
        };

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final Map f30435IL1Iii = new HashMap();

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final Map f30436ILil = new HashMap();

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public IL f30434I1I = f15817IL;

        public static /* synthetic */ void ILil(Object obj, LiiLI.lLi1LL lli1ll) {
            throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public lLi1LL I1I() {
            return new lLi1LL(new HashMap(this.f30435IL1Iii), new HashMap(this.f30436ILil), this.f30434I1I);
        }

        @Override // ii.InterfaceC3374ILl
        /* JADX INFO: renamed from: Ilil, reason: merged with bridge method [inline-methods] */
        public IL1Iii IL1Iii(Class cls, IL il2) {
            this.f30435IL1Iii.put(cls, il2);
            this.f30436ILil.remove(cls);
            return this;
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public IL1Iii m10697IL(lIiI liii) {
            liii.IL1Iii(this);
            return this;
        }
    }

    public static IL1Iii IL1Iii() {
        return new IL1Iii();
    }

    public byte[] I1I(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ILil(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public void ILil(Object obj, OutputStream outputStream) {
        new com.google.firebase.encoders.proto.ILil(outputStream, this.f30432IL1Iii, this.f30433ILil, this.f30431I1I).iIlLiL(obj);
    }

    public lLi1LL(Map map, Map map2, IL il2) {
        this.f30432IL1Iii = map;
        this.f30433ILil = map2;
        this.f30431I1I = il2;
    }
}
