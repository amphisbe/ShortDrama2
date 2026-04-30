package org.greenrobot.apache.felix.resolver.reason;

import java.util.Collection;
import org.greenrobot.osgi.service.resolver.ResolutionException;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes9.dex */
public class ReasonException extends ResolutionException {
    private static final long serialVersionUID = -5276675175114379539L;
    private final Reason reason;

    public enum Reason {
        DynamicImport,
        FragmentNotSelected,
        MissingRequirement,
        UseConstraint;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Reason[] valuesCustom() {
            Reason[] reasonArrValuesCustom = values();
            int length = reasonArrValuesCustom.length;
            Reason[] reasonArr = new Reason[length];
            System.arraycopy(reasonArrValuesCustom, 0, reasonArr, 0, length);
            return reasonArr;
        }
    }

    public Reason getReason() {
        return this.reason;
    }

    public ReasonException(Reason reason, String str, Throwable th, Collection<Object> collection) {
        super(str, th, collection);
        this.reason = reason;
    }
}
