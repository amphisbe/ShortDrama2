package org.greenrobot.eclipse.core.runtime.preferences;

import java.util.EventObject;
import org.greenrobot.osgi.service.prefs.BackingStoreException;
import p074L1lI.I1I;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes10.dex */
public interface IEclipsePreferences extends org.greenrobot.osgi.service.prefs.IL1Iii {

    public interface IL1Iii {
        void IL1Iii(NodeChangeEvent nodeChangeEvent);

        void ILil(NodeChangeEvent nodeChangeEvent);
    }

    public interface ILil {
        void IL1Iii(PreferenceChangeEvent preferenceChangeEvent);
    }

    public static final class NodeChangeEvent extends EventObject {
        private static final long serialVersionUID = 1;
        private org.greenrobot.osgi.service.prefs.IL1Iii child;

        public org.greenrobot.osgi.service.prefs.IL1Iii getChild() {
            return this.child;
        }

        public NodeChangeEvent(org.greenrobot.osgi.service.prefs.IL1Iii iL1Iii, org.greenrobot.osgi.service.prefs.IL1Iii iL1Iii2) {
            super(iL1Iii);
            this.child = iL1Iii2;
        }

        public org.greenrobot.osgi.service.prefs.IL1Iii getParent() {
            return (org.greenrobot.osgi.service.prefs.IL1Iii) getSource();
        }
    }

    public static final class PreferenceChangeEvent extends EventObject {
        private static final long serialVersionUID = 1;
        private String key;
        private Object newValue;
        private Object oldValue;

        public String getKey() {
            return this.key;
        }

        public Object getNewValue() {
            return this.newValue;
        }

        public org.greenrobot.osgi.service.prefs.IL1Iii getNode() {
            return (org.greenrobot.osgi.service.prefs.IL1Iii) ((EventObject) this).source;
        }

        public Object getOldValue() {
            return this.oldValue;
        }

        public PreferenceChangeEvent(Object obj, String str, Object obj2, Object obj3) {
            super(obj);
            if (str != null && (obj instanceof org.greenrobot.osgi.service.prefs.IL1Iii)) {
                this.key = str;
                this.newValue = obj3;
                this.oldValue = obj2;
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    @Override // org.greenrobot.osgi.service.prefs.IL1Iii
    org.greenrobot.osgi.service.prefs.IL1Iii IL1Iii(String str);

    void ILL(IL1Iii iL1Iii);

    void ILil(IL1Iii iL1Iii);

    /* JADX INFO: renamed from: Ll丨1 */
    void mo10193Ll1(I1I i1i) throws BackingStoreException;

    /* JADX INFO: renamed from: L丨1丨1丨I */
    void mo10195L11I(ILil iLil);

    /* JADX INFO: renamed from: 丨il */
    void mo10206il(ILil iLil);
}
