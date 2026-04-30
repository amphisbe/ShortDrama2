package com.smartdigimkt.p4;

import android.net.NetworkInfo;
import android.os.SystemClock;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.lzx.starrysky.manager.PlaybackStage;
import com.smartdigimkt.j4.t;
import com.smartdigimkt.m4.e;
import com.smartdigimkt.w3.e0;
import com.smartdigimkt.x3.b;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public class i implements com.smartdigimkt.x3.b {
    private static final String e = "EventLogger";
    private static final int f = 3;
    private static final NumberFormat g;

    @Nullable
    private final com.smartdigimkt.m4.e a;
    private final e0.c b = new e0.c();
    private final e0.b c = new e0.b();
    private final long d = SystemClock.elapsedRealtime();

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, t.b bVar, t.c cVar) {
    }

    @Override // com.smartdigimkt.x3.b
    public void b(b.a aVar, int i, long j, long j2) {
    }

    @Override // com.smartdigimkt.x3.b
    public void c(b.a aVar, t.b bVar, t.c cVar) {
    }

    @Override // com.smartdigimkt.x3.b
    public void d(b.a aVar, int i) {
        b(aVar, "audioSessionId", Integer.toString(i));
    }

    @Override // com.smartdigimkt.x3.b
    public void e(b.a aVar) {
        b(aVar, "mediaPeriodCreated");
    }

    @Override // com.smartdigimkt.x3.b
    public void f(b.a aVar) {
        b(aVar, "mediaPeriodReadingStarted");
    }

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        g = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    private static String e(int i) {
        return i != 0 ? i != 1 ? i != 2 ? "?" : "DYNAMIC" : "RESET" : "PREPARED";
    }

    private static String f(int i) {
        if (i == 0) {
            return "default";
        }
        if (i == 1) {
            return "audio";
        }
        if (i == 2) {
            return "video";
        }
        if (i == 3) {
            return "text";
        }
        if (i == 4) {
            return "metadata";
        }
        if (i == 5) {
            return "none";
        }
        if (i < 10000) {
            return "?";
        }
        return "custom (" + i + ")";
    }

    private String i(b.a aVar) {
        String str = "window=" + aVar.c;
        if (aVar.d != null) {
            str = str + ", period=" + aVar.d.a;
            if (aVar.d.a()) {
                str = (str + ", adGroup=" + aVar.d.b) + ", ad=" + aVar.d.c;
            }
        }
        return a(aVar.a - this.d) + ", " + a(aVar.f) + ", " + str;
    }

    public void a(String str) {
    }

    @Override // com.smartdigimkt.x3.b
    public void b(b.a aVar, t.b bVar, t.c cVar) {
    }

    @Override // com.smartdigimkt.x3.b
    public void c(b.a aVar, int i) {
        b(aVar, "repeatMode", c(i));
    }

    @Override // com.smartdigimkt.x3.b
    public void d(b.a aVar) {
        b(aVar, "drmKeysRestored");
    }

    @Override // com.smartdigimkt.x3.b
    public void g(b.a aVar) {
        b(aVar, "drmKeysLoaded");
    }

    @Override // com.smartdigimkt.x3.b
    public void h(b.a aVar) {
        b(aVar, "mediaPeriodReleased");
    }

    public i(@Nullable com.smartdigimkt.m4.e eVar) {
        this.a = eVar;
    }

    private static String d(int i) {
        if (i == 1) {
            return PlaybackStage.IDLE;
        }
        if (i == 2) {
            return PlaybackStage.BUFFERING;
        }
        if (i == 3) {
            return "READY";
        }
        if (i != 4) {
            return "?";
        }
        return "ENDED";
    }

    public void a(String str, Throwable th) {
    }

    @Override // com.smartdigimkt.x3.b
    public void b(b.a aVar, boolean z) {
        b(aVar, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override // com.smartdigimkt.x3.b
    public void c(b.a aVar) {
        b(aVar, "seekProcessed");
    }

    private static String c(int i) {
        if (i == 0) {
            return "OFF";
        }
        if (i == 1) {
            return "ONE";
        }
        if (i != 2) {
            return "?";
        }
        return "ALL";
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, boolean z) {
        b(aVar, "loading", Boolean.toString(z));
    }

    @Override // com.smartdigimkt.x3.b
    public void b(b.a aVar) {
        b(aVar, "seekStarted");
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, boolean z, int i) {
        b(aVar, "state", z + ", " + d(i));
    }

    @Override // com.smartdigimkt.x3.b
    public void b(b.a aVar, int i) {
        int iA = aVar.b.a();
        int iB = aVar.b.b();
        a("timelineChanged [" + i(aVar) + ", periodCount=" + iA + ", windowCount=" + iB + ", reason=" + e(i));
        for (int i2 = 0; i2 < Math.min(iA, 3); i2++) {
            aVar.b.a(i2, this.c);
            a("  period [" + a(this.c.c()) + "]");
        }
        if (iA > 3) {
            a("  ...");
        }
        for (int i3 = 0; i3 < Math.min(iB, 3); i3++) {
            aVar.b.a(i3, this.b);
            a("  window [" + a(this.b.c()) + ", " + this.b.d + ", " + this.b.e + "]");
        }
        if (iB > 3) {
            a("  ...");
        }
        a("]");
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, int i) {
        b(aVar, "positionDiscontinuity", a(i));
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, com.smartdigimkt.w3.v vVar) {
        b(aVar, "playbackParameters", f0.a("speed=%.2f, pitch=%.2f, skipSilence=%s", Float.valueOf(vVar.a), Float.valueOf(vVar.b), Boolean.valueOf(vVar.c)));
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, com.smartdigimkt.w3.g gVar) {
        a(aVar, "playerFailed", (Throwable) gVar);
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, com.smartdigimkt.j4.f0 f0Var, com.smartdigimkt.m4.g gVar) {
        e.a aVar2;
        int i;
        com.smartdigimkt.m4.e eVar = this.a;
        e.a aVarB = eVar != null ? eVar.b() : null;
        if (aVarB == null) {
            b(aVar, "tracksChanged", "[]");
            return;
        }
        a("tracksChanged [" + i(aVar) + ", ");
        int iA = aVarB.a();
        int i2 = 0;
        while (true) {
            String str = "  ]";
            if (i2 >= iA) {
                break;
            }
            com.smartdigimkt.j4.f0 f0VarC = aVarB.c(i2);
            com.smartdigimkt.m4.f fVarA = gVar.a(i2);
            if (f0VarC.a > 0) {
                StringBuilder sb = new StringBuilder();
                i = iA;
                sb.append("  Renderer:");
                sb.append(i2);
                sb.append(" [");
                a(sb.toString());
                int i3 = 0;
                while (i3 < f0VarC.a) {
                    com.smartdigimkt.j4.e0 e0VarA = f0VarC.a(i3);
                    com.smartdigimkt.j4.f0 f0Var2 = f0VarC;
                    String str2 = str;
                    a("    Group:" + i3 + ", adaptive_supported=" + a(e0VarA.a, aVarB.a(i2, i3, false)) + " [");
                    int i4 = 0;
                    while (i4 < e0VarA.a) {
                        a("      " + a(fVarA, e0VarA, i4) + " Track:" + i4 + ", " + com.smartdigimkt.w3.m.c(e0VarA.a(i4)) + ", supported=" + b(aVarB.b(i2, i3, i4)));
                        i4++;
                        aVarB = aVarB;
                    }
                    a("    ]");
                    i3++;
                    f0VarC = f0Var2;
                    str = str2;
                }
                aVar2 = aVarB;
                String str3 = str;
                if (fVarA != null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= fVarA.j()) {
                            break;
                        }
                        com.smartdigimkt.e4.a aVar3 = fVarA.a(i5).d;
                        if (aVar3 != null) {
                            a("    Metadata [");
                            a(aVar3, "      ");
                            a("    ]");
                            break;
                        }
                        i5++;
                    }
                }
                a(str3);
            } else {
                aVar2 = aVarB;
                i = iA;
            }
            i2++;
            iA = i;
            aVarB = aVar2;
        }
        com.smartdigimkt.j4.f0 f0VarC2 = aVarB.c();
        if (f0VarC2.a > 0) {
            a("  Renderer:None [");
            for (int i6 = 0; i6 < f0VarC2.a; i6++) {
                a("    Group:" + i6 + " [");
                com.smartdigimkt.j4.e0 e0VarA2 = f0VarC2.a(i6);
                for (int i7 = 0; i7 < e0VarA2.a; i7++) {
                    a("      " + a(false) + " Track:" + i7 + ", " + com.smartdigimkt.w3.m.c(e0VarA2.a(i7)) + ", supported=" + b(0));
                }
                a("    ]");
            }
            a("  ]");
        }
        a("]");
    }

    @Override // com.smartdigimkt.x3.b
    public void b(b.a aVar, int i, com.smartdigimkt.z3.d dVar) {
        b(aVar, "decoderEnabled", f(i));
    }

    @Override // com.smartdigimkt.x3.b
    public void b(b.a aVar, t.c cVar) {
        b(aVar, "downstreamFormatChanged", com.smartdigimkt.w3.m.c(cVar.c));
    }

    private void b(b.a aVar, String str) {
        a(a(aVar, str));
    }

    private void b(b.a aVar, String str, String str2) {
        a(a(aVar, str, str2));
    }

    private static String b(int i) {
        if (i == 0) {
            return "NO";
        }
        if (i == 1) {
            return "NO_UNSUPPORTED_TYPE";
        }
        if (i == 2) {
            return "NO_UNSUPPORTED_DRM";
        }
        if (i == 3) {
            return "NO_EXCEEDS_CAPABILITIES";
        }
        if (i != 4) {
            return "?";
        }
        return "YES";
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, com.smartdigimkt.e4.a aVar2) {
        a("metadata [" + i(aVar) + ", ");
        a(aVar2, "  ");
        a("]");
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, int i, String str, long j) {
        b(aVar, "decoderInitialized", f(i) + ", " + str);
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, int i, com.smartdigimkt.w3.m mVar) {
        b(aVar, "decoderInputFormatChanged", f(i) + ", " + com.smartdigimkt.w3.m.c(mVar));
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, int i, com.smartdigimkt.z3.d dVar) {
        b(aVar, "decoderDisabled", f(i));
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, int i, long j, long j2) {
        a(aVar, "audioTrackUnderrun", i + ", " + j + ", " + j2 + "]", (Throwable) null);
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, int i, long j) {
        b(aVar, "droppedFrames", Integer.toString(i));
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, int i, int i2, int i3, float f2) {
        b(aVar, "videoSizeChanged", i + ", " + i2);
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, Surface surface) {
        b(aVar, "renderedFirstFrame", surface.toString());
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, t.b bVar, t.c cVar, IOException iOException, boolean z) {
        a(aVar, "loadError", (Exception) iOException);
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, int i, int i2) {
        b(aVar, "viewportSizeChanged", i + ", " + i2);
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, @Nullable NetworkInfo networkInfo) {
        b(aVar, "networkTypeChanged", networkInfo == null ? "none" : networkInfo.toString());
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, t.c cVar) {
        b(aVar, "upstreamDiscarded", com.smartdigimkt.w3.m.c(cVar.c));
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar, Exception exc) {
        a(aVar, "drmSessionManagerError", exc);
    }

    @Override // com.smartdigimkt.x3.b
    public void a(b.a aVar) {
        b(aVar, "drmKeysRemoved");
    }

    private void a(b.a aVar, String str, Throwable th) {
        a(a(aVar, str), th);
    }

    private void a(b.a aVar, String str, String str2, Throwable th) {
        a(a(aVar, str, str2), th);
    }

    private void a(b.a aVar, String str, Exception exc) {
        a(aVar, "internalError", str, exc);
    }

    private void a(com.smartdigimkt.e4.a aVar, String str) {
        for (int i = 0; i < aVar.a(); i++) {
            a(str + aVar.a(i));
        }
    }

    private String a(b.a aVar, String str) {
        return str + " [" + i(aVar) + "]";
    }

    private String a(b.a aVar, String str, String str2) {
        return str + " [" + i(aVar) + ", " + str2 + "]";
    }

    private static String a(long j) {
        return j == -9223372036854775807L ? "?" : g.format(j / 1000.0f);
    }

    private static String a(int i, int i2) {
        if (i < 2) {
            return "N/A";
        }
        if (i2 == 0) {
            return "NO";
        }
        if (i2 == 8) {
            return "YES_NOT_SEAMLESS";
        }
        if (i2 != 16) {
            return "?";
        }
        return "YES";
    }

    private static String a(com.smartdigimkt.m4.f fVar, com.smartdigimkt.j4.e0 e0Var, int i) {
        return a((fVar == null || fVar.f() != e0Var || fVar.c(i) == -1) ? false : true);
    }

    private static String a(boolean z) {
        return z ? "[X]" : "[ ]";
    }

    private static String a(int i) {
        if (i == 0) {
            return "PERIOD_TRANSITION";
        }
        if (i == 1) {
            return "SEEK";
        }
        if (i == 2) {
            return "SEEK_ADJUSTMENT";
        }
        if (i == 3) {
            return "AD_INSERTION";
        }
        if (i != 4) {
            return "?";
        }
        return "INTERNAL";
    }
}
