package com.google.firebase.heartbeatinfo;

import I1LilL.LL1IL;
import I1LilL.iIi1;
import I1LilL.lLi1LL;
import Ilii.I1I;
import android.content.Context;
import android.util.Base64OutputStream;
import androidx.core.os.UserManagerCompat;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.heartbeatinfo.IL1Iii;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;
import p163li.InterfaceC3670il;
import p263lL1.L11I;
import p263lL1.Lil;
import p263lL1.LlLI1;
import p263lL1.iILLL1;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class IL1Iii implements L11I, HeartBeatInfo {

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public final I1I f27138I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final I1I f27139IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public final Context f27140ILil;

    /* JADX INFO: renamed from: Ilil, reason: collision with root package name */
    public final Executor f27141Ilil;

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final Set f7519IL;

    public IL1Iii(final Context context, final String str, Set set, I1I i1i, Executor executor) {
        this(new I1I() { // from class: 丨l丨L1.I1I
            @Override // Ilii.I1I
            public final Object get() {
                return IL1Iii.m6693IL(context, str);
            }
        }, set, executor, i1i, context);
    }

    public static /* synthetic */ String I1I(IL1Iii iL1Iii) {
        String string;
        synchronized (iL1Iii) {
            try {
                Lil lil = (Lil) iL1Iii.f27139IL1Iii.get();
                List listI1I = lil.I1I();
                lil.ILil();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < listI1I.size(); i++) {
                    LlLI1 llLI1 = (LlLI1) listI1I.get(i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", llLI1.I1I());
                    jSONObject.put("dates", new JSONArray((Collection) llLI1.ILil()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } finally {
                    }
                } finally {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static /* synthetic */ Void m6695lLi1LL(IL1Iii iL1Iii) {
        synchronized (iL1Iii) {
            ((Lil) iL1Iii.f27139IL1Iii.get()).ILL(System.currentTimeMillis(), ((InterfaceC3670il) iL1Iii.f27138I1I.get()).getUserAgent());
        }
        return null;
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatInfo
    public synchronized HeartBeatInfo.HeartBeat IL1Iii(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lil lil = (Lil) this.f27139IL1Iii.get();
        if (!lil.m17001L11I(jCurrentTimeMillis)) {
            return HeartBeatInfo.HeartBeat.NONE;
        }
        lil.m17002iILLL1();
        return HeartBeatInfo.HeartBeat.GLOBAL;
    }

    public IL1Iii(I1I i1i, Set set, Executor executor, I1I i1i2, Context context) {
        this.f27139IL1Iii = i1i;
        this.f7519IL = set;
        this.f27141Ilil = executor;
        this.f27138I1I = i1i2;
        this.f27140ILil = context;
    }

    public static /* synthetic */ IL1Iii Ilil(LL1IL ll1il, lLi1LL lli1ll) {
        return new IL1Iii((Context) lli1ll.IL1Iii(Context.class), ((com.google.firebase.lLi1LL) lli1ll.IL1Iii(com.google.firebase.lLi1LL.class)).m6755llL1ii(), lli1ll.Ilil(iILLL1.class), lli1ll.mo154iILLL1(InterfaceC3670il.class), (Executor) lli1ll.I1I(ll1il));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static /* synthetic */ Lil m6693IL(Context context, String str) {
        return new Lil(context, str);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public static I1LilL.I1I m6694iILLL1() {
        final LL1IL ll1ilIL1Iii = LL1IL.IL1Iii(p062Lii1ii.IL1Iii.class, Executor.class);
        return I1LilL.I1I.m135lLi1LL(IL1Iii.class, L11I.class, HeartBeatInfo.class).ILil(iIi1.m169Ll1(Context.class)).ILil(iIi1.m169Ll1(com.google.firebase.lLi1LL.class)).ILil(iIi1.Lil(iILLL1.class)).ILil(iIi1.m167ILl(InterfaceC3670il.class)).ILil(iIi1.ILL(ll1ilIL1Iii)).m146lLi1LL(new I1LilL.L11I() { // from class: 丨l丨L1.ILil
            @Override // I1LilL.L11I
            public final Object create(lLi1LL lli1ll) {
                return IL1Iii.Ilil(ll1ilIL1Iii, lli1ll);
            }
        }).m142IL();
    }

    @Override // p263lL1.L11I
    public Task ILil() {
        return !UserManagerCompat.isUserUnlocked(this.f27140ILil) ? Tasks.forResult("") : Tasks.call(this.f27141Ilil, new Callable() { // from class: 丨l丨L1.I丨L
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return IL1Iii.I1I(this.f20330ill);
            }
        });
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public Task m6696IiL() {
        return this.f7519IL.size() <= 0 ? Tasks.forResult(null) : !UserManagerCompat.isUserUnlocked(this.f27140ILil) ? Tasks.forResult(null) : Tasks.call(this.f27141Ilil, new Callable() { // from class: 丨l丨L1.l丨Li1LL
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return IL1Iii.m6695lLi1LL(this.f20331ill);
            }
        });
    }
}
