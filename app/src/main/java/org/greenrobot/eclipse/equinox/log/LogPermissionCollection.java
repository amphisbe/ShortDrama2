package org.greenrobot.eclipse.equinox.log;

import java.security.Permission;
import java.security.PermissionCollection;
import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public final class LogPermissionCollection extends PermissionCollection {
    private static final long serialVersionUID = -1955409691185916778L;
    LogPermission logPermission;

    public class IL1Iii implements Enumeration {

        /* JADX INFO: renamed from: IL1Iii, reason: collision with root package name */
        public boolean f32184IL1Iii;

        public IL1Iii() {
            this.f32184IL1Iii = LogPermissionCollection.this.logPermission != null;
        }

        @Override // java.util.Enumeration
        /* JADX INFO: renamed from: IL1Iii, reason: merged with bridge method [inline-methods] */
        public Permission nextElement() {
            if (!this.f32184IL1Iii) {
                throw new NoSuchElementException();
            }
            this.f32184IL1Iii = false;
            return LogPermissionCollection.this.logPermission;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.f32184IL1Iii;
        }
    }

    @Override // java.security.PermissionCollection
    public void add(Permission permission) {
        if (!(permission instanceof LogPermission)) {
            throw new IllegalArgumentException("invalid permission: " + permission);
        }
        if (isReadOnly()) {
            throw new SecurityException("attempt to add a LogPermission to a readonly LogPermissionCollection");
        }
        if (permission != null) {
            this.logPermission = (LogPermission) permission;
        }
    }

    @Override // java.security.PermissionCollection
    public Enumeration<Permission> elements() {
        return new IL1Iii();
    }

    @Override // java.security.PermissionCollection
    public boolean implies(Permission permission) {
        LogPermission logPermission = this.logPermission;
        return logPermission != null && logPermission.implies(permission);
    }
}
