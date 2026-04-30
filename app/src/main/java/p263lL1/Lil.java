package p263lL1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.smartdigimkt.n8.g;
import java.text.SimpleDateFormat;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes5.dex */
public class Lil {

    /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
    public final SharedPreferences f33965IL1Iii;

    public synchronized List I1I() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.f33965IL1Iii.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(m16998IL(System.currentTimeMillis()));
                    if (!hashSet.isEmpty()) {
                        arrayList.add(LlLI1.IL1Iii(entry.getKey(), new ArrayList(hashSet)));
                    }
                }
            }
            m17000Ll1(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final synchronized void IL1Iii() {
        try {
            long j = this.f33965IL1Iii.getLong("fire-count", 0L);
            String key = "";
            String str = null;
            for (Map.Entry<String, ?> entry : this.f33965IL1Iii.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str2 : (Set) entry.getValue()) {
                        if (str == null || str.compareTo(str2) > 0) {
                            key = entry.getKey();
                            str = str2;
                        }
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f33965IL1Iii.getStringSet(key, new HashSet()));
            hashSet.remove(str);
            this.f33965IL1Iii.edit().putStringSet(key, hashSet).putLong("fire-count", j - 1).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void ILL(long j, String str) {
        String strM16998IL = m16998IL(j);
        if (this.f33965IL1Iii.getString("last-used-date", "").equals(strM16998IL)) {
            String strIlil = Ilil(strM16998IL);
            if (strIlil == null) {
                return;
            }
            if (strIlil.equals(str)) {
                return;
            }
            m17003lIiI(str, strM16998IL);
            return;
        }
        long j2 = this.f33965IL1Iii.getLong("fire-count", 0L);
        if (j2 + 1 == 30) {
            IL1Iii();
            j2 = this.f33965IL1Iii.getLong("fire-count", 0L);
        }
        HashSet hashSet = new HashSet(this.f33965IL1Iii.getStringSet(str, new HashSet()));
        hashSet.add(strM16998IL);
        this.f33965IL1Iii.edit().putStringSet(str, hashSet).putLong("fire-count", j2 + 1).putString("last-used-date", strM16998IL).commit();
    }

    public synchronized void ILil() {
        try {
            SharedPreferences.Editor editorEdit = this.f33965IL1Iii.edit();
            int i = 0;
            for (Map.Entry<String, ?> entry : this.f33965IL1Iii.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    String strM16998IL = m16998IL(System.currentTimeMillis());
                    String key = entry.getKey();
                    if (set.contains(strM16998IL)) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(strM16998IL);
                        i++;
                        editorEdit.putStringSet(key, hashSet);
                    } else {
                        editorEdit.remove(key);
                    }
                }
            }
            if (i == 0) {
                editorEdit.remove("fire-count");
            } else {
                editorEdit.putLong("fire-count", i);
            }
            editorEdit.commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized String Ilil(String str) {
        for (Map.Entry<String, ?> entry : this.f33965IL1Iii.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (str.equals((String) it.next())) {
                        return entry.getKey();
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
    public final synchronized String m16998IL(long j) {
        if (Build.VERSION.SDK_INT >= 26) {
            return new Date(j).toInstant().atOffset(ZoneOffset.UTC).toLocalDateTime().format(DateTimeFormatter.ISO_LOCAL_DATE);
        }
        return new SimpleDateFormat(g.b, Locale.UK).format(new Date(j));
    }

    /* JADX INFO: renamed from: I丨iL, reason: contains not printable characters */
    public final synchronized void m16999IiL(String str) {
        try {
            String strIlil = Ilil(str);
            if (strIlil == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.f33965IL1Iii.getStringSet(strIlil, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.f33965IL1Iii.edit().remove(strIlil).commit();
            } else {
                this.f33965IL1Iii.edit().putStringSet(strIlil, hashSet).commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ll丨1, reason: contains not printable characters */
    public synchronized void m17000Ll1(long j) {
        this.f33965IL1Iii.edit().putLong("fire-global", j).commit();
    }

    /* JADX INFO: renamed from: L丨1丨1丨I, reason: contains not printable characters */
    public synchronized boolean m17001L11I(long j) {
        return m17005il("fire-global", j);
    }

    /* JADX INFO: renamed from: iI丨LLL1, reason: contains not printable characters */
    public synchronized void m17002iILLL1() {
        String strM16998IL = m16998IL(System.currentTimeMillis());
        this.f33965IL1Iii.edit().putString("last-used-date", strM16998IL).commit();
        m16999IiL(strM16998IL);
    }

    /* JADX INFO: renamed from: lIi丨I, reason: contains not printable characters */
    public final synchronized void m17003lIiI(String str, String str2) {
        m16999IiL(str2);
        HashSet hashSet = new HashSet(this.f33965IL1Iii.getStringSet(str, new HashSet()));
        hashSet.add(str2);
        this.f33965IL1Iii.edit().putStringSet(str, hashSet).commit();
    }

    /* JADX INFO: renamed from: l丨Li1LL, reason: contains not printable characters */
    public synchronized boolean m17004lLi1LL(long j, long j2) {
        return m16998IL(j).equals(m16998IL(j2));
    }

    /* JADX INFO: renamed from: 丨il, reason: contains not printable characters */
    public synchronized boolean m17005il(String str, long j) {
        if (!this.f33965IL1Iii.contains(str)) {
            this.f33965IL1Iii.edit().putLong(str, j).commit();
            return true;
        }
        if (m17004lLi1LL(this.f33965IL1Iii.getLong(str, -1L), j)) {
            return false;
        }
        this.f33965IL1Iii.edit().putLong(str, j).commit();
        return true;
    }

    public Lil(Context context, String str) {
        this.f33965IL1Iii = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }
}
