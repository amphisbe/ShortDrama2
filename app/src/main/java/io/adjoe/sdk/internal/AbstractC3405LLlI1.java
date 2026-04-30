package io.adjoe.sdk.internal;

import java.time.format.DateTimeFormatter;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import p139il1Li.L111;

/* JADX INFO: renamed from: io.adjoe.sdk.internal.丨丨LLlI1, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public abstract class AbstractC3405LLlI1 {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public static final ILil f30670IL1Iii = new ILil(null);

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public static final Object f30671ILil = new Object();

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.丨丨LLlI1$IL1Iii */
    public static final class IL1Iii {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final long f30672I1I;

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public final String f30673IL1Iii;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final String f30674ILil;

        public IL1Iii(long j) {
            Intrinsics.checkNotNullParameter("bf", "semKey");
            this.f30674ILil = "bf";
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.f30673IL1Iii = string;
            this.f30672I1I = j;
        }

        public final String I1I() {
            return this.f30673IL1Iii;
        }

        public final long IL1Iii() {
            return this.f30672I1I;
        }

        /* JADX WARN: Can't wrap try/catch for region: R(17:92|10|11|(2:93|12)|(1:14)(2:20|(1:22)(2:23|(1:25)(2:26|(1:28)(2:29|(1:31)(2:32|(15:34|(1:36)(1:37)|(1:39)|40|(1:45)(1:46)|47|94|48|(1:50)(2:54|(1:56)(2:57|(1:59)(2:60|(1:62)(2:63|(1:65)(2:66|(9:68|(1:70)|(1:72)|73|(1:78)(1:79)|80|(1:86)|87|88)(2:74|75))))))|51|(0)(0)|80|(2:82|86)(0)|87|88)(2:41|42))))))|15|(0)(0)|47|94|48|(0)(0)|51|(0)(0)|80|(0)(0)|87|88) */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0141, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x01e9, code lost:
        
            r1.printStackTrace();
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0109 A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:10:0x001e, B:12:0x0040, B:14:0x0052, B:45:0x0109, B:47:0x010f, B:48:0x0128, B:50:0x013a, B:80:0x01f1, B:82:0x01f9, B:84:0x0201, B:87:0x0239, B:86:0x0207, B:54:0x0144, B:56:0x0150, B:57:0x015b, B:59:0x0167, B:60:0x0172, B:62:0x017e, B:63:0x0189, B:65:0x0195, B:66:0x01a2, B:68:0x01ae, B:70:0x01b2, B:72:0x01b7, B:73:0x01bb, B:74:0x01c8, B:75:0x01e8, B:76:0x01e9, B:20:0x0061, B:22:0x006d, B:23:0x0078, B:25:0x0084, B:26:0x008f, B:28:0x009b, B:29:0x00a6, B:31:0x00b2, B:32:0x00bb, B:34:0x00c7, B:36:0x00cb, B:39:0x00d2, B:40:0x00d6, B:41:0x00e3, B:42:0x0103, B:43:0x0104), top: B:92:0x001e, inners: #1, #2 }] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x010e  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x013a A[Catch: all -> 0x005b, ClassCastException -> 0x0141, TryCatch #2 {ClassCastException -> 0x0141, blocks: (B:48:0x0128, B:50:0x013a, B:54:0x0144, B:56:0x0150, B:57:0x015b, B:59:0x0167, B:60:0x0172, B:62:0x017e, B:63:0x0189, B:65:0x0195, B:66:0x01a2, B:68:0x01ae, B:70:0x01b2, B:72:0x01b7, B:73:0x01bb, B:74:0x01c8, B:75:0x01e8), top: B:94:0x0128, outer: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0144 A[Catch: all -> 0x005b, ClassCastException -> 0x0141, TryCatch #2 {ClassCastException -> 0x0141, blocks: (B:48:0x0128, B:50:0x013a, B:54:0x0144, B:56:0x0150, B:57:0x015b, B:59:0x0167, B:60:0x0172, B:62:0x017e, B:63:0x0189, B:65:0x0195, B:66:0x01a2, B:68:0x01ae, B:70:0x01b2, B:72:0x01b7, B:73:0x01bb, B:74:0x01c8, B:75:0x01e8), top: B:94:0x0128, outer: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x01ee  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x01ef  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x01f9 A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:10:0x001e, B:12:0x0040, B:14:0x0052, B:45:0x0109, B:47:0x010f, B:48:0x0128, B:50:0x013a, B:80:0x01f1, B:82:0x01f9, B:84:0x0201, B:87:0x0239, B:86:0x0207, B:54:0x0144, B:56:0x0150, B:57:0x015b, B:59:0x0167, B:60:0x0172, B:62:0x017e, B:63:0x0189, B:65:0x0195, B:66:0x01a2, B:68:0x01ae, B:70:0x01b2, B:72:0x01b7, B:73:0x01bb, B:74:0x01c8, B:75:0x01e8, B:76:0x01e9, B:20:0x0061, B:22:0x006d, B:23:0x0078, B:25:0x0084, B:26:0x008f, B:28:0x009b, B:29:0x00a6, B:31:0x00b2, B:32:0x00bb, B:34:0x00c7, B:36:0x00cb, B:39:0x00d2, B:40:0x00d6, B:41:0x00e3, B:42:0x0103, B:43:0x0104), top: B:92:0x001e, inners: #1, #2 }] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x0207 A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:10:0x001e, B:12:0x0040, B:14:0x0052, B:45:0x0109, B:47:0x010f, B:48:0x0128, B:50:0x013a, B:80:0x01f1, B:82:0x01f9, B:84:0x0201, B:87:0x0239, B:86:0x0207, B:54:0x0144, B:56:0x0150, B:57:0x015b, B:59:0x0167, B:60:0x0172, B:62:0x017e, B:63:0x0189, B:65:0x0195, B:66:0x01a2, B:68:0x01ae, B:70:0x01b2, B:72:0x01b7, B:73:0x01bb, B:74:0x01c8, B:75:0x01e8, B:76:0x01e9, B:20:0x0061, B:22:0x006d, B:23:0x0078, B:25:0x0084, B:26:0x008f, B:28:0x009b, B:29:0x00a6, B:31:0x00b2, B:32:0x00bb, B:34:0x00c7, B:36:0x00cb, B:39:0x00d2, B:40:0x00d6, B:41:0x00e3, B:42:0x0103, B:43:0x0104), top: B:92:0x001e, inners: #1, #2 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void ILil(io.adjoe.sdk.internal.llI r15) {
            /*
                Method dump skipped, instruction units count: 575
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.AbstractC3405LLlI1.IL1Iii.ILil(io.adjoe.sdk.internal.llI):void");
        }

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final boolean m10974IL() {
            DateTimeFormatter dateTimeFormatter = I11L.f30561IL1Iii;
            return System.currentTimeMillis() >= this.f30672I1I;
        }

        public final String toString() {
            StringBuilder sbIL1Iii = L111.IL1Iii("AdjoeSem{semUUID='");
            sbIL1Iii.append(this.f30673IL1Iii);
            sbIL1Iii.append("', semKey='");
            sbIL1Iii.append(this.f30674ILil);
            sbIL1Iii.append("', expiryTime=");
            sbIL1Iii.append(I11L.m10822lIiI(this.f30672I1I));
            sbIL1Iii.append(AbstractJsonLexerKt.END_OBJ);
            return sbIL1Iii.toString();
        }
    }

    /* JADX INFO: renamed from: io.adjoe.sdk.internal.丨丨LLlI1$ILil */
    public static final class ILil {
        public ILil() {
        }

        public /* synthetic */ ILil(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00fa A[Catch: all -> 0x0048, TryCatch #0 {all -> 0x0048, blocks: (B:4:0x0011, B:6:0x002d, B:8:0x003f, B:39:0x00fa, B:41:0x0100, B:48:0x0110, B:49:0x011c, B:14:0x004e, B:16:0x005a, B:17:0x0066, B:19:0x0072, B:20:0x007e, B:22:0x008a, B:23:0x0097, B:25:0x00a3, B:26:0x00ac, B:28:0x00b8, B:30:0x00bc, B:33:0x00c3, B:34:0x00c7, B:35:0x00d4, B:36:0x00f4, B:37:0x00f5), top: B:54:0x0011, inners: #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x010a A[DONT_GENERATE] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x010c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final io.adjoe.sdk.internal.AbstractC3405LLlI1.IL1Iii IL1Iii(io.adjoe.sdk.internal.llI r11) {
            /*
                Method dump skipped, instruction units count: 353
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.adjoe.sdk.internal.AbstractC3405LLlI1.ILil.IL1Iii(io.adjoe.sdk.internal.llI):io.adjoe.sdk.internal.丨丨LLlI1$IL1Iii");
        }
    }
}
