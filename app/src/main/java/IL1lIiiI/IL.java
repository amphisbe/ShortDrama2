package IL1lIiiI;

import org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences;
import p074L1lI.IiL;

/* JADX INFO: renamed from: IL1lIiiI.I丨L, reason: invalid class name */
/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
public final class IL {

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public static IL f224IL;

    /* JADX INFO: renamed from: I1I, reason: collision with root package name */
    public int f21302I1I;

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public ILil[] f21303IL1Iii;

    /* JADX INFO: renamed from: ILil, reason: collision with root package name */
    public boolean f21304ILil;

    public synchronized void ILil(ILil iLil) {
        if (iLil.f207lLi1LL >= 0) {
            iLil.f21288Ilil = true;
            return;
        }
        if (this.f21304ILil) {
            m312IL();
            int i = this.f21302I1I;
            iLil.f207lLi1LL = i;
            this.f21303IL1Iii[i] = iLil;
        } else {
            int i2 = this.f21302I1I;
            iLil.f207lLi1LL = i2;
            ILil[] iLilArr = this.f21303IL1Iii;
            iLilArr[i2] = iLil;
            int i3 = i2 + 1;
            this.f21302I1I = i3;
            if (i3 == iLilArr.length) {
                this.f21302I1I = 0;
                this.f21304ILil = true;
            }
        }
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public synchronized void m313IiL(long j) {
        try {
            int iI1I = I1I(j);
            int length = this.f21304ILil ? this.f21303IL1Iii.length : this.f21302I1I;
            if (iI1I > length) {
                ILil[] iLilArr = new ILil[iI1I];
                System.arraycopy(this.f21303IL1Iii, 0, iLilArr, 0, length);
                this.f21304ILil = false;
                this.f21302I1I = length;
                this.f21303IL1Iii = iLilArr;
            } else {
                for (int i = iI1I; i < length; i++) {
                    ILil iLil = this.f21303IL1Iii[i];
                    iLil.f207lLi1LL = -1;
                    iLil.f21287ILil.Ilil(iLil);
                }
                ILil[] iLilArr2 = new ILil[iI1I];
                System.arraycopy(this.f21303IL1Iii, 0, iLilArr2, 0, iI1I);
                this.f21304ILil = true;
                this.f21302I1I = 0;
                this.f21303IL1Iii = iLilArr2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public synchronized void m314iILLL1(ILil iLil) {
        try {
            int i = iLil.f207lLi1LL;
            if (i >= 0) {
                if (this.f21304ILil) {
                    this.f21302I1I = this.f21303IL1Iii.length - 1;
                    this.f21304ILil = false;
                } else {
                    this.f21302I1I--;
                }
                iLil.f207lLi1LL = -1;
                ILil[] iLilArr = this.f21303IL1Iii;
                int i2 = this.f21302I1I;
                ILil iLil2 = iLilArr[i2];
                iLilArr[i] = iLil2;
                iLil2.f207lLi1LL = i;
                iLilArr[i2] = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    static {
        final IEclipsePreferences iEclipsePreferencesIL1Iii = IiL.f23362IL1Iii.IL1Iii("org.greenrobot.eclipse.jdt.core");
        f224IL = new IL(Ilil(iEclipsePreferencesIL1Iii));
        iEclipsePreferencesIL1Iii.mo10195L11I(new IEclipsePreferences.ILil() { // from class: IL1lIiiI.I1I
            @Override // org.greenrobot.eclipse.core.runtime.preferences.IEclipsePreferences.ILil
            public final void IL1Iii(IEclipsePreferences.PreferenceChangeEvent preferenceChangeEvent) {
                IL.IL1Iii(iEclipsePreferencesIL1Iii, preferenceChangeEvent);
            }
        });
    }

    public static long Ilil(IEclipsePreferences iEclipsePreferences) {
        return Math.min((long) ((Runtime.getRuntime().maxMemory() / 100.0d) * Math.max(1.0d, Math.min(50.0d, iEclipsePreferences.Ilil("chunkCacheSizePercent", 5.0d)))), (long) (Math.max(iEclipsePreferences.Ilil("chunkCacheSizeMb", 128.0d), 1.0d) * 1024.0d * 1024.0d));
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public static IL m311lLi1LL() {
        return f224IL;
    }

    public final int I1I(long j) {
        return Math.max(1, (int) Math.min(j / 4096, 2147483647L));
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final void m312IL() {
        while (true) {
            ILil[] iLilArr = this.f21303IL1Iii;
            int i = this.f21302I1I;
            ILil iLil = iLilArr[i];
            if (!iLil.f21288Ilil) {
                iLil.f207lLi1LL = -1;
                iLil.f21287ILil.Ilil(iLil);
                this.f21303IL1Iii[this.f21302I1I] = null;
                return;
            }
            iLil.f21288Ilil = false;
            this.f21302I1I = (i + 1) % iLilArr.length;
        }
    }

    public IL(long j) {
        this.f21303IL1Iii = new ILil[I1I(j)];
    }

    public static /* synthetic */ void IL1Iii(IEclipsePreferences iEclipsePreferences, IEclipsePreferences.PreferenceChangeEvent preferenceChangeEvent) {
        String key = preferenceChangeEvent.getKey();
        if (key.equals("chunkCacheSizePercent") | key.equals("chunkCacheSizeMb")) {
            f224IL.m313IiL(Ilil(iEclipsePreferences));
        }
    }
}
