package org.greenrobot.eclipse.osgi.internal.permadmin;

import java.io.FilePermission;
import java.security.AccessController;
import java.security.AllPermission;
import java.security.Permission;
import java.security.PermissionCollection;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes2.dex */
public final class PermissionInfoCollection extends PermissionCollection {
    static final String ALL_FILES = "<<ALL FILES>>";
    private static final String ALL_PERMISSION_NAME = AllPermission.class.getName();
    static final String FILE_PERMISSION_NAME = FilePermission.class.getName();
    private static final Class<?>[] noArgClassArray;
    private static final Class<?>[] oneStringClassArray;
    private static final Class<?>[][] permClassArrayArgs;
    private static final long serialVersionUID = 3140511562980923957L;
    private static final Class<?>[] twoStringClassArray;
    private final Map<Class<? extends Permission>, PermissionCollection> cachedPermissionCollections = new HashMap();
    private final Map<BundlePermissions, PermissionCollection> cachedRelativeFilePermissionCollections;
    private final boolean hasAllPermission;
    private final p144l1LILI1.IL1Iii[] permInfos;

    public class IL1Iii implements PrivilegedExceptionAction {

        /* JADX INFO: renamed from: I1I, reason: collision with root package name */
        public final /* synthetic */ PermissionCollection f32827I1I;

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ BundlePermissions f32829ILil;

        /* JADX INFO: renamed from: I丨L, reason: contains not printable characters */
        public final /* synthetic */ Class f18886IL;

        public IL1Iii(BundlePermissions bundlePermissions, PermissionCollection permissionCollection, Class cls) {
            this.f32829ILil = bundlePermissions;
            this.f32827I1I = permissionCollection;
            this.f18886IL = cls;
        }

        @Override // java.security.PrivilegedExceptionAction
        public Object run() throws Exception {
            PermissionInfoCollection.this.addPermissions(this.f32829ILil, this.f32827I1I, this.f18886IL);
            return null;
        }
    }

    @Override // java.security.PermissionCollection
    public boolean implies(Permission permission) {
        return implies(null, permission);
    }

    static {
        Class<?>[] clsArr = {String.class, String.class};
        twoStringClassArray = clsArr;
        Class<?>[] clsArr2 = {String.class};
        oneStringClassArray = clsArr2;
        Class<?>[] clsArr3 = new Class[0];
        noArgClassArray = clsArr3;
        permClassArrayArgs = new Class[][]{clsArr3, clsArr2, clsArr};
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.security.PermissionCollection cacheCollection(org.greenrobot.eclipse.osgi.internal.permadmin.BundlePermissions r4, java.lang.Class<? extends java.security.Permission> r5, java.security.PermissionCollection r6) {
        /*
            r3 = this;
            java.util.Map<java.lang.Class<? extends java.security.Permission>, java.security.PermissionCollection> r0 = r3.cachedPermissionCollections
            monitor-enter(r0)
            if (r4 == 0) goto L19
            java.util.Map<org.greenrobot.eclipse.osgi.internal.permadmin.BundlePermissions, java.security.PermissionCollection> r1 = r3.cachedRelativeFilePermissionCollections     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            java.lang.String r1 = org.greenrobot.eclipse.osgi.internal.permadmin.PermissionInfoCollection.FILE_PERMISSION_NAME     // Catch: java.lang.Throwable -> L17
            java.lang.String r2 = r5.getName()     // Catch: java.lang.Throwable -> L17
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            r1 = 1
            goto L1a
        L17:
            r4 = move-exception
            goto L3f
        L19:
            r1 = 0
        L1a:
            if (r1 == 0) goto L25
            java.util.Map<org.greenrobot.eclipse.osgi.internal.permadmin.BundlePermissions, java.security.PermissionCollection> r2 = r3.cachedRelativeFilePermissionCollections     // Catch: java.lang.Throwable -> L17
            java.lang.Object r2 = r2.get(r4)     // Catch: java.lang.Throwable -> L17
        L22:
            java.security.PermissionCollection r2 = (java.security.PermissionCollection) r2     // Catch: java.lang.Throwable -> L17
            goto L2c
        L25:
            java.util.Map<java.lang.Class<? extends java.security.Permission>, java.security.PermissionCollection> r2 = r3.cachedPermissionCollections     // Catch: java.lang.Throwable -> L17
            java.lang.Object r2 = r2.get(r5)     // Catch: java.lang.Throwable -> L17
            goto L22
        L2c:
            if (r2 == 0) goto L30
            r6 = r2
            goto L3d
        L30:
            if (r1 == 0) goto L38
            java.util.Map<org.greenrobot.eclipse.osgi.internal.permadmin.BundlePermissions, java.security.PermissionCollection> r5 = r3.cachedRelativeFilePermissionCollections     // Catch: java.lang.Throwable -> L17
            r5.put(r4, r6)     // Catch: java.lang.Throwable -> L17
            goto L3d
        L38:
            java.util.Map<java.lang.Class<? extends java.security.Permission>, java.security.PermissionCollection> r4 = r3.cachedPermissionCollections     // Catch: java.lang.Throwable -> L17
            r4.put(r5, r6)     // Catch: java.lang.Throwable -> L17
        L3d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            return r6
        L3f:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L17
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.osgi.internal.permadmin.PermissionInfoCollection.cacheCollection(org.greenrobot.eclipse.osgi.internal.permadmin.BundlePermissions, java.lang.Class, java.security.PermissionCollection):java.security.PermissionCollection");
    }

    @Override // java.security.PermissionCollection
    public void add(Permission permission) {
        throw new SecurityException();
    }

    public void clearPermissionCache() {
        synchronized (this.cachedPermissionCollections) {
            try {
                this.cachedPermissionCollections.clear();
                Map<BundlePermissions, PermissionCollection> map = this.cachedRelativeFilePermissionCollections;
                if (map != null) {
                    map.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.security.PermissionCollection
    public Enumeration<Permission> elements() {
        return BundlePermissions.EMPTY_ENUMERATION;
    }

    public PermissionCollection getCachedCollection(BundlePermissions bundlePermissions, Class<? extends Permission> cls) {
        synchronized (this.cachedPermissionCollections) {
            if (bundlePermissions != null) {
                try {
                    if (this.cachedRelativeFilePermissionCollections != null && FILE_PERMISSION_NAME.equals(cls.getName())) {
                        return this.cachedRelativeFilePermissionCollections.get(bundlePermissions);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return this.cachedPermissionCollections.get(cls);
        }
    }

    public p144l1LILI1.IL1Iii[] getPermissionInfos() {
        return this.permInfos;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean implies(BundlePermissions bundlePermissions, Permission permission) {
        if (this.hasAllPermission) {
            return true;
        }
        Class<?> cls = permission.getClass();
        PermissionCollection cachedCollection = getCachedCollection(bundlePermissions, cls);
        if (cachedCollection == null) {
            PermissionCollection permissionCollectionNewPermissionCollection = permission.newPermissionCollection();
            if (permissionCollectionNewPermissionCollection == null) {
                permissionCollectionNewPermissionCollection = new ILil();
            }
            try {
                AccessController.doPrivileged(new IL1Iii(bundlePermissions, permissionCollectionNewPermissionCollection, cls));
                cachedCollection = cacheCollection(bundlePermissions, cls, permissionCollectionNewPermissionCollection);
            } catch (Exception e) {
                e = e;
                if (e instanceof PrivilegedActionException) {
                    e = ((PrivilegedActionException) e).getException();
                }
                throw new SecurityException("Exception creating permissions: " + cls + ": " + e.getMessage(), e);
            }
        }
        return cachedCollection.implies(permission);
    }

    public PermissionInfoCollection(p144l1LILI1.IL1Iii[] iL1IiiArr) {
        this.permInfos = iL1IiiArr;
        if (iL1IiiArr.length <= 0) {
            this.hasAllPermission = false;
            this.cachedRelativeFilePermissionCollections = null;
            setReadOnly();
            return;
        }
        p144l1LILI1.IL1Iii iL1Iii = iL1IiiArr[0];
        throw null;
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:159)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:480)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:381)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:90)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:61)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:380)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void addPermissions(org.greenrobot.eclipse.osgi.internal.permadmin.BundlePermissions r2, java.security.PermissionCollection r3, java.lang.Class<? extends java.security.Permission> r4) throws java.lang.Exception {
        /*
            r1 = this;
            r4.getName()
            java.lang.Class<?>[][] r2 = org.greenrobot.eclipse.osgi.internal.permadmin.PermissionInfoCollection.permClassArrayArgs
            int r2 = r2.length
            int r2 = r2 + (-1)
        L8:
            r3 = 0
            if (r2 >= 0) goto Ld
            r2 = r3
            goto L15
        Ld:
            java.lang.Class<?>[][] r0 = org.greenrobot.eclipse.osgi.internal.permadmin.PermissionInfoCollection.permClassArrayArgs     // Catch: java.lang.NoSuchMethodException -> L39
            r0 = r0[r2]     // Catch: java.lang.NoSuchMethodException -> L39
            java.lang.reflect.Constructor r2 = r4.getConstructor(r0)     // Catch: java.lang.NoSuchMethodException -> L39
        L15:
            if (r2 == 0) goto L21
            l1LIL丨I1.IL1Iii[] r2 = r1.permInfos
            int r4 = r2.length
            if (r4 > 0) goto L1d
            return
        L1d:
            r4 = 0
            r2 = r2[r4]
            throw r3
        L21:
            java.lang.NoSuchMethodException r2 = new java.lang.NoSuchMethodException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = r4.getName()
            r3.<init>(r4)
            java.lang.String r4 = ".<init>()"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        L39:
            int r2 = r2 + (-1)
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.eclipse.osgi.internal.permadmin.PermissionInfoCollection.addPermissions(org.greenrobot.eclipse.osgi.internal.permadmin.BundlePermissions, java.security.PermissionCollection, java.lang.Class):void");
    }
}
