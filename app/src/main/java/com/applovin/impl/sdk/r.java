package com.applovin.impl.sdk;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.net.Uri;
import android.os.OutcomeReceiver;
import android.text.TextUtils;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.measurement.AbstractC1725il;
import com.applovin.impl.o4;
import com.applovin.impl.v4;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class r {
    private final k a;
    private final Executor b;
    private final MeasurementManager e;
    private final IL1Iii.I1I h;
    private final Set c = new HashSet();
    private final Object d = new Object();
    private final AtomicReference f = new AtomicReference(new JSONArray());
    private final d g = new d(this, null);

    public class a implements OutcomeReceiver {
        public a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Failed to register impression", exc);
            }
        }

        public void onResult(Object obj) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Successfully registered impression");
            }
        }
    }

    public class b implements OutcomeReceiver {
        public b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Failed to register click", exc);
            }
        }

        public void onResult(Object obj) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Successfully registered click");
            }
        }
    }

    public class c implements OutcomeReceiver {
        public c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Failed to register conversion", exc);
            }
        }

        public void onResult(Object obj) {
            r.this.a.O();
            if (o.a()) {
                r.this.a.O().a("PrivacySandboxService", "Successfully registered conversion");
            }
        }
    }

    public class d implements OutcomeReceiver {
        private d() {
        }

        public void a(IL1Iii.ILil iLil) {
            throw null;
        }

        public /* synthetic */ d(r rVar, a aVar) {
            this();
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception exc) {
            String str;
            Long l = (Long) r.this.a.a(v4.W6);
            boolean z = l.longValue() == -1;
            r.this.a.O();
            if (o.a()) {
                o oVarO = r.this.a.O();
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to retrieve topics");
                if (z) {
                    str = "";
                } else {
                    str = ", retrying in " + l + " ms";
                }
                sb.append(str);
                oVarO.a("PrivacySandboxService", sb.toString(), exc);
            }
            if (z) {
                return;
            }
            r.this.b(((Boolean) r.this.a.a(v4.Y6)).booleanValue(), l.longValue());
        }

        public /* bridge */ /* synthetic */ void onResult(Object obj) {
            androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(obj);
            a((IL1Iii.ILil) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, long j) {
    }

    private boolean c(String str) {
        synchronized (this.d) {
            try {
                if (this.c.contains(str)) {
                    return false;
                }
                this.c.add(str);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(final List list) {
        a("register impression", new Runnable() { // from class: com.applovin.impl.sdk.LI11
            @Override // java.lang.Runnable
            public final void run() {
                this.f4260ill.a(list);
            }
        });
    }

    public r(k kVar) {
        this.a = kVar;
        this.b = kVar.r0().b();
        Context contextO = k.o();
        this.e = androidx.privacysandbox.ads.adservices.measurement.ILL.IL1Iii(contextO.getSystemService(AbstractC1725il.IL1Iii()));
        androidx.privacysandbox.ads.adservices.topics.IL1Iii.IL1Iii(contextO.getSystemService(IL1Iii.I1I.class));
        if (((Boolean) kVar.a(v4.U6)).booleanValue()) {
            b(((Boolean) kVar.a(v4.X6)).booleanValue(), 0L);
        }
    }

    public void b(final List list, final InputEvent inputEvent) {
        a("register click", new Runnable() { // from class: com.applovin.impl.sdk.Liil1L1l
            @Override // java.lang.Runnable
            public final void run() {
                this.f4265ill.a(list, inputEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list) {
        if (list == null || list.isEmpty() || this.e == null || !o4.e(k.E0)) {
            return;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("PrivacySandboxService", "Registering impression...");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.e.registerSource(Uri.parse((String) it.next()), null, this.b, new a());
        }
    }

    public void b(final String str) {
        a("register conversion trigger event", new Runnable() { // from class: com.applovin.impl.sdk.LiL1
            @Override // java.lang.Runnable
            public final void run() {
                this.f4262ill.a(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final boolean z, final long j) {
        a("retrieve topics", new Runnable() { // from class: com.applovin.impl.sdk.iIl1il丨
            @Override // java.lang.Runnable
            public final void run() {
                this.f4284ill.a(z, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list, InputEvent inputEvent) {
        if (list == null || list.isEmpty() || this.e == null || !o4.e(k.E0)) {
            return;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("PrivacySandboxService", "Registering click...");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            this.e.registerSource(Uri.parse((String) it.next()), inputEvent, this.b, new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) {
        if (TextUtils.isEmpty(str) || this.e == null || !o4.e(k.E0)) {
            return;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("PrivacySandboxService", "Registering conversion: " + str);
        }
        this.e.registerTrigger(Uri.parse(str), this.b, new c());
    }

    public JSONArray a() {
        return (JSONArray) this.f.get();
    }

    private /* synthetic */ void a(IL1Iii.IL1Iii iL1Iii) {
        throw null;
    }

    private void a(String str, Runnable runnable) {
        try {
            this.a.O();
            if (o.a()) {
                this.a.O().a("PrivacySandboxService", "Running operation: " + str);
            }
            runnable.run();
        } catch (Throwable th) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("PrivacySandboxService", "Failed to run operation: " + str, th);
            }
            if (c(str)) {
                this.a.E().a("PrivacySandboxService", str, th);
            }
        }
    }
}
