package com.thinkup.core.common.on;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class n0o extends ooo<n0n> {
    public static final int m = 2;
    public static final int o = 1;
    public int n;
    private String nnn;
    public long o0;
    private String o000;
    private String o00m;
    private String o00n;
    private String o00o;
    private String o0m0;
    private int o0mm;
    private String o0mn;
    private long o0mo;
    private String o0n0;
    private String o0nm;
    private String o0nn;
    private String o0no;
    private String o0o0;
    private String o0om;
    private String o0on;
    private String o0oo;
    String oo = "";

    private String n00() {
        return this.nnn;
    }

    private String n0m() {
        return this.o00o;
    }

    private String n0n() {
        return this.o00m;
    }

    private String n0o() {
        return this.o000;
    }

    private String nm0() {
        return this.o0on;
    }

    private int nmm() {
        return this.n;
    }

    private String nmo() {
        return this.o0m0;
    }

    private String no0() {
        return this.o00n;
    }

    private String nom() {
        return this.o0oo;
    }

    private String non() {
        return this.o0om;
    }

    private String noo() {
        return this.o0o0;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final /* synthetic */ List m(oon oonVar) {
        boolean z;
        n0n n0nVar = (n0n) oonVar;
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (TextUtils.equals(String.valueOf(n0nVar.nm()), "0") && !TextUtils.isEmpty(this.oom)) {
            arrayList.add(this.oom);
        }
        if (TextUtils.equals(String.valueOf(n0nVar.nm()), "2")) {
            String strNo = n0nVar.no();
            if (!TextUtils.isEmpty(this.oom)) {
                arrayList.add(this.oom);
            }
            String strO0 = o0(n0nVar);
            if (!TextUtils.isEmpty(strO0)) {
                arrayList.add(strO0);
            }
            if (arrayList.size() == 0) {
                stringBuffer.append(strNo);
                stringBuffer.append(" url,");
            }
        }
        if (TextUtils.equals(String.valueOf(n0nVar.nm()), "1")) {
            if (TextUtils.isEmpty(this.o0o)) {
                stringBuffer.append("icon_u,");
                z = false;
            } else {
                arrayList.add(this.o0o);
                z = true;
            }
            if (TextUtils.isEmpty(this.o0n)) {
                stringBuffer.append("full_u,");
                z = false;
            } else {
                arrayList.add(this.o0n);
            }
            if (TextUtils.isEmpty(this.oom)) {
                stringBuffer.append("video_u,");
                z = false;
            } else {
                arrayList.add(this.oom);
            }
        } else {
            z = true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(n0nVar.nm());
        if (TextUtils.equals(sb.toString(), "3")) {
            if (TextUtils.isEmpty(this.o0o)) {
                stringBuffer.append("icon_u,");
                z = false;
            } else {
                arrayList.add(this.o0o);
            }
            if (TextUtils.isEmpty(this.o0n)) {
                stringBuffer.append("full_u,");
                z = false;
            } else {
                arrayList.add(this.o0n);
            }
            if (this.omn == 1) {
                if (TextUtils.isEmpty(this.oom)) {
                    stringBuffer.append("video_u,");
                    z = false;
                } else {
                    arrayList.add(this.oom);
                }
            }
        }
        if (TextUtils.equals(String.valueOf(n0nVar.nm()), "4")) {
            if (!TextUtils.isEmpty(this.oom)) {
                arrayList.add(this.oom);
                if (!TextUtils.isEmpty(this.o0n)) {
                    arrayList.add(this.o0n);
                }
            } else if (TextUtils.isEmpty(this.o0n)) {
                stringBuffer.append("full_u,");
                z = false;
            } else {
                arrayList.add(this.o0n);
            }
        }
        if (z) {
            return arrayList;
        }
        this.oo = stringBuffer.substring(0, stringBuffer.length() - 1);
        return null;
    }

    public final void mnm(String str) {
        this.o0no = str;
    }

    public final void mnn(String str) {
        this.o0nm = str;
    }

    public final void mno(String str) {
        this.o0n0 = str;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final /* synthetic */ List n(oon oonVar) {
        n0n n0nVar = (n0n) oonVar;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.equals(String.valueOf(n0nVar.nm()), "2")) {
            String strO0 = o0(n0nVar);
            if (!TextUtils.isEmpty(strO0) && TextUtils.equals(strO0, this.o0n) && !TextUtils.isEmpty(this.o0o)) {
                arrayList.add(this.o0o);
            }
        }
        return arrayList;
    }

    @Override // com.thinkup.core.common.on.ooo
    public final int o() {
        return 1;
    }

    private String mmm() {
        return this.o0nn;
    }

    private String mmn() {
        return this.o0mn;
    }

    private String mn0() {
        return this.o0n0;
    }

    private String mnm() {
        return this.o0nm;
    }

    private int mnn() {
        return this.o0mm;
    }

    private String mno() {
        return this.o0no;
    }

    private String nmm(String str) {
        try {
            JSONObject jSONObject = new JSONObject(this.o0nn);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                str = str.replaceAll("\\{" + next + "\\}", jSONObject.optString(next));
            }
        } catch (Throwable unused) {
        }
        return str;
    }

    private long nmn() {
        return this.o0;
    }

    private long nn0() {
        return this.o0mo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    @Override // com.thinkup.core.common.on.ooo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String o0(com.thinkup.core.common.on.n0n r4) {
        /*
            r3 = this;
            int r0 = r4.nm()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "2"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L7c
            java.lang.String r4 = r4.no()
            int r0 = r4.hashCode()
            r1 = 1
            r2 = 2
            switch(r0) {
                case -559799608: goto L3c;
                case 1507809730: goto L32;
                case 1507809854: goto L28;
                case 1622564786: goto L1e;
                default: goto L1d;
            }
        L1d:
            goto L46
        L1e:
            java.lang.String r0 = "728x90"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L46
            r4 = r2
            goto L47
        L28:
            java.lang.String r0 = "320x90"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L46
            r4 = 0
            goto L47
        L32:
            java.lang.String r0 = "320x50"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L46
            r4 = 3
            goto L47
        L3c:
            java.lang.String r0 = "300x250"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L46
            r4 = r1
            goto L47
        L46:
            r4 = -1
        L47:
            if (r4 == 0) goto L6e
            if (r4 == r1) goto L63
            if (r4 == r2) goto L58
            java.lang.String r4 = r3.o0mn
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L79
            java.lang.String r4 = r3.o0mn
            return r4
        L58:
            java.lang.String r4 = r3.o0nm
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L79
            java.lang.String r4 = r3.o0nm
            return r4
        L63:
            java.lang.String r4 = r3.o0no
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L79
            java.lang.String r4 = r3.o0no
            return r4
        L6e:
            java.lang.String r4 = r3.o0n0
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 != 0) goto L79
            java.lang.String r4 = r3.o0n0
            return r4
        L79:
            java.lang.String r4 = r3.o0n
            return r4
        L7c:
            java.lang.String r4 = ""
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.thinkup.core.common.on.n0o.o0(com.thinkup.core.common.on.n0n):java.lang.String");
    }

    @Override // com.thinkup.core.common.on.ooo
    public final String m0() {
        return this.oo;
    }

    public final void n00(String str) {
        this.nnn = str;
    }

    public final void n0m(String str) {
        this.o00o = str;
    }

    public final void n0n(String str) {
        this.o00m = str;
    }

    public final void n0o(String str) {
        this.o000 = str;
    }

    public final void nm0(String str) {
        this.o0on = str;
    }

    public final void nmo(String str) {
        this.o0m0 = str;
    }

    public final void no0(String str) {
        this.o00n = str;
    }

    public final void nom(String str) {
        this.o0oo = str;
    }

    public final void non(String str) {
        this.o0om = str;
    }

    public final void noo(String str) {
        this.o0o0 = str;
    }

    public final void o(String str) {
        this.o0nn = str;
    }

    public final void o(int i) {
        this.o0mm = i;
    }

    public final void o(long j) {
        this.o0mo = j;
    }

    public final boolean o(n0n n0nVar) {
        return n0nVar == null || System.currentTimeMillis() - this.o0mo > n0nVar.oo0();
    }

    private List<String> n(n0n n0nVar) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.equals(String.valueOf(n0nVar.nm()), "2")) {
            String strO0 = o0(n0nVar);
            if (!TextUtils.isEmpty(strO0) && TextUtils.equals(strO0, this.o0n) && !TextUtils.isEmpty(this.o0o)) {
                arrayList.add(this.o0o);
            }
        }
        return arrayList;
    }

    public final void m(String str) {
        this.o0mn = str;
    }

    private void m(int i) {
        this.n = i;
    }

    private void m(long j) {
        this.o0 = j;
    }

    private List<String> m(n0n n0nVar) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (TextUtils.equals(String.valueOf(n0nVar.nm()), "0") && !TextUtils.isEmpty(this.oom)) {
            arrayList.add(this.oom);
        }
        if (TextUtils.equals(String.valueOf(n0nVar.nm()), "2")) {
            String strNo = n0nVar.no();
            if (!TextUtils.isEmpty(this.oom)) {
                arrayList.add(this.oom);
            }
            String strO0 = o0(n0nVar);
            if (!TextUtils.isEmpty(strO0)) {
                arrayList.add(strO0);
            }
            if (arrayList.size() == 0) {
                stringBuffer.append(strNo);
                stringBuffer.append(" url,");
            }
        }
        if (TextUtils.equals(String.valueOf(n0nVar.nm()), "1")) {
            if (!TextUtils.isEmpty(this.o0o)) {
                arrayList.add(this.o0o);
                z = true;
            } else {
                stringBuffer.append("icon_u,");
                z = false;
            }
            if (!TextUtils.isEmpty(this.o0n)) {
                arrayList.add(this.o0n);
            } else {
                stringBuffer.append("full_u,");
                z = false;
            }
            if (!TextUtils.isEmpty(this.oom)) {
                arrayList.add(this.oom);
            } else {
                stringBuffer.append("video_u,");
                z = false;
            }
        } else {
            z = true;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(n0nVar.nm());
        if (TextUtils.equals(sb.toString(), "3")) {
            if (!TextUtils.isEmpty(this.o0o)) {
                arrayList.add(this.o0o);
            } else {
                stringBuffer.append("icon_u,");
                z = false;
            }
            if (!TextUtils.isEmpty(this.o0n)) {
                arrayList.add(this.o0n);
            } else {
                stringBuffer.append("full_u,");
                z = false;
            }
            if (this.omn == 1) {
                if (!TextUtils.isEmpty(this.oom)) {
                    arrayList.add(this.oom);
                } else {
                    stringBuffer.append("video_u,");
                    z = false;
                }
            }
        }
        if (TextUtils.equals(String.valueOf(n0nVar.nm()), "4")) {
            if (TextUtils.isEmpty(this.oom)) {
                if (!TextUtils.isEmpty(this.o0n)) {
                    arrayList.add(this.o0n);
                } else {
                    stringBuffer.append("full_u,");
                    z = false;
                }
            } else {
                arrayList.add(this.oom);
                if (!TextUtils.isEmpty(this.o0n)) {
                    arrayList.add(this.o0n);
                }
            }
        }
        if (z) {
            return arrayList;
        }
        this.oo = stringBuffer.substring(0, stringBuffer.length() - 1);
        return null;
    }
}
