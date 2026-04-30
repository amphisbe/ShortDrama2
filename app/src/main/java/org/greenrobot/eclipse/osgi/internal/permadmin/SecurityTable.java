package org.greenrobot.eclipse.osgi.internal.permadmin;

import java.security.Permission;
import java.security.PermissionCollection;
import java.util.Enumeration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.greenrobot.eclipse.osgi.internal.permadmin.IL;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public class SecurityTable extends PermissionCollection {
    static final int ABSTAIN = 4;
    static final int DENIED = 2;
    static final int GRANTED = 1;
    private static final int MUTABLE = 22;
    static final int POSTPONED = 8;
    private static final long serialVersionUID = -1800193310096318060L;
    private final transient Map<IL1Iii, Integer> evaluationCache = new ConcurrentHashMap(10000);
    private final IL[] rows;
    private final I1I securityAdmin;

    private boolean checkMutable(BundlePermissions bundlePermissions, IL1Iii iL1Iii, IL il2) {
        throw null;
    }

    private Integer handlePostponedConditions(IL1Iii iL1Iii, boolean z, boolean z2, IL.IL1Iii[] iL1IiiArr, int i) {
        if (!z2) {
            return null;
        }
        int i2 = i < 0 ? 2 : iL1IiiArr[i].f32825IL1Iii;
        boolean z3 = true;
        if (i < 0) {
            i = iL1IiiArr.length;
        }
        for (int i3 = i - 1; i3 >= 0 && z3; i3--) {
            int i4 = iL1IiiArr[i3].f32825IL1Iii;
            if ((i4 & 8) == 8) {
                if ((i4 & i2) == 0) {
                    z3 = false;
                } else {
                    iL1IiiArr[i3] = IL.f18884IL;
                }
            }
        }
        if (!z3) {
            throw null;
        }
        if (!z) {
            this.evaluationCache.put(iL1Iii, Integer.valueOf(i2));
        }
        return Integer.valueOf(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        r3 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0084, code lost:
    
        r13 = handlePostponedConditions(r2, r3, r4, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0088, code lost:
    
        if (r13 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x008e, code lost:
    
        return r13.intValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x008f, code lost:
    
        if (r4 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0091, code lost:
    
        r0 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0092, code lost:
    
        if (r3 != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0096, code lost:
    
        if ((r0 & 8) == 8) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0098, code lost:
    
        r12.evaluationCache.put(r2, java.lang.Integer.valueOf(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a1, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int evaluate(org.greenrobot.eclipse.osgi.internal.permadmin.BundlePermissions r13, java.security.Permission r14) {
        /*
            r12 = this;
            r0 = 4
            if (r13 != 0) goto L4
            return r0
        L4:
            org.greenrobot.eclipse.osgi.internal.permadmin.IL1Iii r2 = new org.greenrobot.eclipse.osgi.internal.permadmin.IL1Iii
            r2.<init>(r13, r14)
            boolean r14 = r12.isEmpty()
            if (r14 == 0) goto L19
            java.util.Map<org.greenrobot.eclipse.osgi.internal.permadmin.IL1Iii, java.lang.Integer> r13 = r12.evaluationCache
            java.lang.Integer r14 = java.lang.Integer.valueOf(r0)
            r13.put(r2, r14)
            return r0
        L19:
            java.util.Map<org.greenrobot.eclipse.osgi.internal.permadmin.IL1Iii, java.lang.Integer> r14 = r12.evaluationCache
            java.lang.Object r14 = r14.get(r2)
            java.lang.Integer r14 = (java.lang.Integer) r14
            r1 = 1
            r3 = 0
            if (r14 == 0) goto L38
            int r4 = r14.intValue()
            r5 = 22
            r4 = r4 & r5
            if (r4 != r5) goto L30
            r4 = r1
            goto L31
        L30:
            r4 = r3
        L31:
            if (r4 != 0) goto L39
            int r13 = r14.intValue()
            return r13
        L38:
            r4 = r3
        L39:
            org.greenrobot.eclipse.osgi.internal.permadmin.I丨L[] r5 = r12.rows
            int r5 = r5.length
            org.greenrobot.eclipse.osgi.internal.permadmin.I丨L$IL1Iii[] r5 = new org.greenrobot.eclipse.osgi.internal.permadmin.IL.IL1Iii[r5]
            r6 = -1
            r7 = r4
            r8 = r6
            r4 = r3
        L42:
            org.greenrobot.eclipse.osgi.internal.permadmin.I丨L[] r9 = r12.rows
            int r10 = r9.length
            r11 = 8
            if (r3 >= r10) goto L4b
            if (r6 == r8) goto L4e
        L4b:
            r1 = r12
            r3 = r7
            goto L84
        L4e:
            r10 = 0
            if (r14 != 0) goto L58
            r9 = r9[r3]
            boolean r9 = r12.checkMutable(r13, r2, r10)
            r7 = r7 | r9
        L58:
            org.greenrobot.eclipse.osgi.internal.permadmin.I丨L[] r9 = r12.rows     // Catch: java.lang.Exception -> L5d
            r9 = r9[r3]     // Catch: java.lang.Exception -> L5d
            throw r10     // Catch: java.lang.Exception -> L5d
        L5d:
            org.greenrobot.eclipse.osgi.internal.permadmin.I丨L$IL1Iii r9 = org.greenrobot.eclipse.osgi.internal.permadmin.IL.f18884IL
            r5[r3] = r9
            int r9 = r9.f32825IL1Iii
            r10 = r9 & 4
            if (r10 != r0) goto L68
            goto L81
        L68:
            r10 = r9 & 8
            if (r10 != r11) goto L6e
            r4 = r1
            goto L81
        L6e:
            if (r4 != 0) goto L80
            if (r7 != 0) goto L7b
            java.util.Map<org.greenrobot.eclipse.osgi.internal.permadmin.IL1Iii, java.lang.Integer> r13 = r12.evaluationCache
            java.lang.Integer r14 = java.lang.Integer.valueOf(r9)
            r13.put(r2, r14)
        L7b:
            r13 = r5[r3]
            int r13 = r13.f32825IL1Iii
            return r13
        L80:
            r6 = r3
        L81:
            int r3 = r3 + 1
            goto L42
        L84:
            java.lang.Integer r13 = r1.handlePostponedConditions(r2, r3, r4, r5, r6)
            if (r13 == 0) goto L8f
            int r13 = r13.intValue()
            return r13
        L8f:
            if (r4 == 0) goto L92
            r0 = r11
        L92:
            if (r3 != 0) goto La1
            r13 = r0 & 8
            if (r13 == r11) goto La1
            java.util.Map<org.greenrobot.eclipse.osgi.internal.permadmin.IL1Iii, java.lang.Integer> r13 = r1.evaluationCache
            java.lang.Integer r14 = java.lang.Integer.valueOf(r0)
            r13.put(r2, r14)
        La1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.osgi.internal.permadmin.SecurityTable.evaluate(org.greenrobot.eclipse.osgi.internal.permadmin.BundlePermissions, java.security.Permission):int");
    }

    public IL getRow(int i) {
        IL[] ilArr = this.rows;
        if (ilArr.length > i && i >= 0) {
            IL il2 = ilArr[i];
        }
        return null;
    }

    @Override // java.security.PermissionCollection
    public boolean implies(Permission permission) {
        return (evaluate(null, permission) & 1) != 0;
    }

    @Override // java.security.PermissionCollection
    public void add(Permission permission) {
        throw new SecurityException();
    }

    public void clearEvaluationCache() {
        this.evaluationCache.clear();
    }

    @Override // java.security.PermissionCollection
    public Enumeration<Permission> elements() {
        return BundlePermissions.EMPTY_ENUMERATION;
    }

    public String[] getEncodedRows() {
        IL[] ilArr = this.rows;
        String[] strArr = new String[ilArr.length];
        if (ilArr.length <= 0) {
            return strArr;
        }
        IL il2 = ilArr[0];
        throw null;
    }

    public IL getRow(String str) {
        IL[] ilArr = this.rows;
        if (ilArr.length <= 0) {
            return null;
        }
        IL il2 = ilArr[0];
        throw null;
    }

    public IL[] getRows() {
        return this.rows;
    }

    public boolean isEmpty() {
        return this.rows.length == 0;
    }

    public SecurityTable(I1I i1i, IL[] ilArr) {
        if (ilArr != null) {
            this.rows = ilArr;
            return;
        }
        throw new NullPointerException("rows cannot be null!!");
    }
}
