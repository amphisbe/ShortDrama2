package org.greenrobot.osgi.framework;

import androidx.webkit.ProxyConfig;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.AccessController;
import java.security.BasicPermission;
import java.security.Permission;
import java.security.PermissionCollection;
import java.security.PrivilegedAction;
import java.util.HashMap;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public final class AdminPermission extends BasicPermission {
    private static final int ACTION_ALL = 4063;
    private static final int ACTION_CLASS = 1;
    private static final int ACTION_CONTEXT = 1024;
    private static final int ACTION_EXECUTE = 2;
    private static final int ACTION_EXTENSIONLIFECYCLE = 512;
    private static final int ACTION_LIFECYCLE = 4;
    private static final int ACTION_LISTENER = 8;
    private static final int ACTION_METADATA = 16;
    static final int ACTION_NONE = 0;
    private static final int ACTION_RESOLVE = 64;
    private static final int ACTION_RESOURCE = 128;
    private static final int ACTION_STARTLEVEL = 256;
    private static final int ACTION_WEAVE = 2048;
    public static final String CLASS = "class";
    public static final String CONTEXT = "context";
    public static final String EXECUTE = "execute";
    public static final String EXTENSIONLIFECYCLE = "extensionLifecycle";
    public static final String LIFECYCLE = "lifecycle";
    public static final String LISTENER = "listener";
    public static final String METADATA = "metadata";
    public static final String RESOLVE = "resolve";
    public static final String RESOURCE = "resource";
    public static final String STARTLEVEL = "startlevel";
    public static final String WEAVE = "weave";
    private static final ThreadLocal<I1I> recurse = new ThreadLocal<>();
    static final long serialVersionUID = 307051004521261705L;
    transient int action_mask;
    private volatile String actions;
    final transient I1I bundle;
    transient IiL filter;
    private volatile transient Map<String, Object> properties;

    public class IL1Iii implements PrivilegedAction {

        /* JADX INFO: renamed from: ILil, reason: collision with root package name */
        public final /* synthetic */ Map f32840ILil;

        public IL1Iii(Map map) {
            this.f32840ILil = map;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Void run() {
            AdminPermission.this.getClass();
            throw null;
        }
    }

    public AdminPermission() {
        this((IiL) null, ACTION_ALL);
    }

    private static IiL parseFilter(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.equals(ProxyConfig.MATCH_ALL_SCHEMES)) {
            return null;
        }
        try {
            return L11I.IL1Iii(strTrim);
        } catch (InvalidSyntaxException e) {
            throw new IllegalArgumentException("invalid filter", e);
        }
    }

    private synchronized void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        setTransients(parseFilter(getName()), parseActions(this.actions));
    }

    private synchronized void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            if (this.actions == null) {
                getActions();
            }
            objectOutputStream.defaultWriteObject();
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdminPermission)) {
            return false;
        }
        AdminPermission adminPermission = (AdminPermission) obj;
        if (this.action_mask == adminPermission.action_mask) {
            IiL iiL = this.filter;
            IiL iiL2 = adminPermission.filter;
            if (iiL != null ? iiL.equals(iiL2) : iiL2 == null) {
                return true;
            }
        }
        return false;
    }

    public AdminPermission(String str, String str2) {
        this(parseFilter(str), parseActions(str2));
    }

    private static String createName(I1I i1i) {
        if (i1i == null) {
            throw new IllegalArgumentException("bundle must not be null");
        }
        return "(id=" + i1i.ILI1Ll() + ")";
    }

    private Map<String, Object> getProperties() {
        Map<String, Object> map = this.properties;
        if (map != null) {
            return map;
        }
        ThreadLocal<I1I> threadLocal = recurse;
        if (threadLocal.get() == null) {
            return null;
        }
        threadLocal.set(null);
        try {
            HashMap map2 = new HashMap(4);
            AccessController.doPrivileged(new IL1Iii(map2));
            this.properties = map2;
            threadLocal.set(null);
            return map2;
        } catch (Throwable th) {
            recurse.set(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x02b3  */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:393:0x043b
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int parseActions(java.lang.String r18) {
        /*
            Method dump skipped, instruction units count: 1168
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.osgi.framework.AdminPermission.parseActions(java.lang.String):int");
    }

    private void setTransients(IiL iiL, int i) {
        this.filter = iiL;
        if (i == 0 || (i & ACTION_ALL) != i) {
            throw new IllegalArgumentException("invalid action string");
        }
        this.action_mask = i;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public String getActions() {
        String str = this.actions;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        int i = this.action_mask;
        if ((i & 1) == 1) {
            sb.append("class");
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if ((i & 2) == 2) {
            sb.append(EXECUTE);
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if ((i & 512) == 512) {
            sb.append(EXTENSIONLIFECYCLE);
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if ((i & 4) == 4) {
            sb.append("lifecycle");
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if ((i & 8) == 8) {
            sb.append("listener");
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if ((i & 16) == 16) {
            sb.append("metadata");
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if ((i & 64) == 64) {
            sb.append(RESOLVE);
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if ((i & 128) == 128) {
            sb.append(RESOURCE);
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if ((i & 256) == 256) {
            sb.append(STARTLEVEL);
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if ((i & 1024) == 1024) {
            sb.append(CONTEXT);
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if ((i & 2048) == 2048) {
            sb.append(WEAVE);
            sb.append(AbstractJsonLexerKt.COMMA);
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        String string = sb.toString();
        this.actions = string;
        return string;
    }

    @Override // java.security.BasicPermission, java.security.Permission
    public boolean implies(Permission permission) {
        if (!(permission instanceof AdminPermission)) {
            return false;
        }
        AdminPermission adminPermission = (AdminPermission) permission;
        if (adminPermission.filter != null) {
            return false;
        }
        return implies0(adminPermission, 0);
    }

    public boolean implies0(AdminPermission adminPermission, int i) {
        int i2 = i | this.action_mask;
        int i3 = adminPermission.action_mask;
        return (i2 & i3) == i3 && this.filter == null;
    }

    @Override // java.security.Permission
    public PermissionCollection newPermissionCollection() {
        return new ILil();
    }

    public AdminPermission(I1I i1i, String str) {
        super(createName(i1i));
        this.actions = null;
        setTransients(null, parseActions(str));
    }

    public int hashCode() {
        return ((getName().hashCode() + 527) * 31) + getActions().hashCode();
    }

    public AdminPermission(IiL iiL, int i) {
        super(iiL == null ? ProxyConfig.MATCH_ALL_SCHEMES : iiL.toString());
        this.actions = null;
        setTransients(iiL, i);
    }
}
