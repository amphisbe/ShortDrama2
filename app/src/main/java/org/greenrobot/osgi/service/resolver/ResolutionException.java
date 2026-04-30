package org.greenrobot.osgi.service.resolver;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ResolutionException extends Exception {
    private static final long serialVersionUID = 1;
    private final transient Collection<Object> unresolvedRequirements;

    public ResolutionException(String str, Throwable th, Collection<Object> collection) {
        super(str, th);
        if (collection == null || collection.isEmpty()) {
            this.unresolvedRequirements = null;
        } else {
            this.unresolvedRequirements = Collections.unmodifiableCollection(new ArrayList(collection));
        }
    }

    private static Collection<Object> emptyCollection() {
        return Collections.EMPTY_LIST;
    }

    public Collection<Object> getUnresolvedRequirements() {
        Collection<Object> collection = this.unresolvedRequirements;
        return collection != null ? collection : emptyCollection();
    }

    public ResolutionException(String str) {
        super(str);
        this.unresolvedRequirements = null;
    }

    public ResolutionException(Throwable th) {
        super(th);
        this.unresolvedRequirements = null;
    }
}
