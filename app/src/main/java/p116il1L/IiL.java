package p116il1L;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: il1L丨.I丨iL, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class IiL implements InterfaceC3391ill {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final String f30339I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final byte[] f30340IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final String f30341ILil;

    @Override // p116il1L.InterfaceC3391ill
    public String IL1Iii() {
        return this.f30339I1I;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final boolean m10556IL() {
        byte[] bArr = this.f30340IL1Iii;
        return bArr == null || bArr.length == 0;
    }

    public IiL(String str, String str2, byte[] bArr) {
        this.f30341ILil = str;
        this.f30339I1I = str2;
        this.f30340IL1Iii = bArr;
    }

    public final byte[] I1I() {
        if (m10556IL()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.f30340IL1Iii);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p116il1L.InterfaceC3391ill
    public CrashlyticsReport.IL.ILil ILil() {
        byte[] bArrI1I = I1I();
        if (bArrI1I == null) {
            return null;
        }
        return CrashlyticsReport.IL.ILil.IL1Iii().ILil(bArrI1I).I1I(this.f30341ILil).IL1Iii();
    }

    @Override // p116il1L.InterfaceC3391ill
    public InputStream getStream() {
        if (m10556IL()) {
            return null;
        }
        return new ByteArrayInputStream(this.f30340IL1Iii);
    }
}
