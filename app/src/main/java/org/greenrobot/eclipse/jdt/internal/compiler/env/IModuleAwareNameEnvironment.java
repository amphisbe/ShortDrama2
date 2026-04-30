package org.greenrobot.eclipse.jdt.internal.compiler.env;

import java.util.function.Predicate;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment;
import org.greenrobot.eclipse.jdt.internal.compiler.env.IUpdatableModule;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes12.dex */
public interface IModuleAwareNameEnvironment extends InterfaceC1119 {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class LookupStrategy {
        private static /* synthetic */ int[] $SWITCH_TABLE$org$eclipse$jdt$internal$compiler$env$IModuleAwareNameEnvironment$LookupStrategy;
        static final /* synthetic */ boolean $assertionsDisabled = false;
        public static final LookupStrategy Any;
        public static final LookupStrategy AnyNamed;
        private static final /* synthetic */ LookupStrategy[] ENUM$VALUES;
        public static final LookupStrategy Named;
        public static final LookupStrategy Unnamed;

        public enum I1I extends LookupStrategy {
            public I1I(String str, int i) {
                super(str, i, null);
            }

            @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment.LookupStrategy
            public <T> boolean matchesWithName(T t, Predicate<T> predicate, Predicate<T> predicate2) {
                return true;
            }
        }

        public enum IL1Iii extends LookupStrategy {
            public IL1Iii(String str, int i) {
                super(str, i, null);
            }

            @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment.LookupStrategy
            public <T> boolean matchesWithName(T t, Predicate<T> predicate, Predicate<T> predicate2) {
                if (LookupStrategy.$assertionsDisabled || predicate2 != null) {
                    return predicate.test(t) && predicate2.test(t);
                }
                throw new AssertionError("name match needs a nameMatcher");
            }
        }

        static {
            IL1Iii iL1Iii = new IL1Iii("Named", 0);
            Named = iL1Iii;
            ILil iLil = new ILil("AnyNamed", 1);
            AnyNamed = iLil;
            I1I i1i = new I1I("Any", 2);
            Any = i1i;
            IL il2 = new IL("Unnamed", 3);
            Unnamed = il2;
            ENUM$VALUES = new LookupStrategy[]{iL1Iii, iLil, i1i, il2};
        }

        private LookupStrategy(String str, int i) {
        }

        public static /* synthetic */ boolean IL1Iii(Object obj) {
            return true;
        }

        public abstract <T> boolean matchesWithName(T t, Predicate<T> predicate, Predicate<T> predicate2);

        public enum ILil extends LookupStrategy {
            public ILil(String str, int i) {
                super(str, i, null);
            }

            @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment.LookupStrategy
            public <T> boolean matchesWithName(T t, Predicate<T> predicate, Predicate<T> predicate2) {
                return predicate.test(t);
            }
        }

        /* JADX INFO: renamed from: org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment$LookupStrategy$I丨L, reason: invalid class name */
        public enum IL extends LookupStrategy {
            public IL(String str, int i) {
                super(str, i, null);
            }

            @Override // org.greenrobot.eclipse.jdt.internal.compiler.env.IModuleAwareNameEnvironment.LookupStrategy
            public <T> boolean matchesWithName(T t, Predicate<T> predicate, Predicate<T> predicate2) {
                return !predicate.test(t);
            }
        }

        public static /* synthetic */ int[] $SWITCH_TABLE$org$eclipse$jdt$internal$compiler$env$IModuleAwareNameEnvironment$LookupStrategy() {
            int[] iArr = $SWITCH_TABLE$org$eclipse$jdt$internal$compiler$env$IModuleAwareNameEnvironment$LookupStrategy;
            if (iArr != null) {
                return iArr;
            }
            int[] iArr2 = new int[values().length];
            try {
                iArr2[Any.ordinal()] = 3;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr2[AnyNamed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Named.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Unnamed.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $SWITCH_TABLE$org$eclipse$jdt$internal$compiler$env$IModuleAwareNameEnvironment$LookupStrategy = iArr2;
            return iArr2;
        }

        public /* synthetic */ LookupStrategy(String str, int i, LookupStrategy lookupStrategy) {
            this(str, i);
        }

        public static LookupStrategy get(char[] cArr) {
            return cArr == org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.f18377I ? Any : cArr == org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.f32417IlLlL ? AnyNamed : cArr == org.greenrobot.eclipse.jdt.internal.compiler.lookup.ILL.f32416IiIllLI ? Unnamed : Named;
        }

        public static LookupStrategy valueOf(String str) {
            return (LookupStrategy) Enum.valueOf(LookupStrategy.class, str);
        }

        public static LookupStrategy[] values() {
            LookupStrategy[] lookupStrategyArr = ENUM$VALUES;
            int length = lookupStrategyArr.length;
            LookupStrategy[] lookupStrategyArr2 = new LookupStrategy[length];
            System.arraycopy(lookupStrategyArr, 0, lookupStrategyArr2, 0, length);
            return lookupStrategyArr2;
        }

        public <T> boolean matches(T t, Predicate<T> predicate) {
            return matchesWithName(t, predicate, new Predicate() { // from class: org.greenrobot.eclipse.jdt.internal.compiler.env.lI丨II
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return IModuleAwareNameEnvironment.LookupStrategy.IL1Iii(obj);
                }
            });
        }

        public static String getStringName(char[] cArr) {
            if ($SWITCH_TABLE$org$eclipse$jdt$internal$compiler$env$IModuleAwareNameEnvironment$LookupStrategy()[get(cArr).ordinal()] != 1) {
                return null;
            }
            return String.valueOf(cArr);
        }
    }

    /* JADX INFO: renamed from: IL丨丨l */
    LIll mo2812ILl(char[][] cArr, char[] cArr2);

    LIll Lil(char[] cArr, char[][] cArr2, char[] cArr3);

    char[][] LlLI1(char[] cArr);

    /* JADX INFO: renamed from: Ll丨1 */
    l mo2815Ll1(char[] cArr);

    void iIi1(IUpdatableModule iUpdatableModule, IUpdatableModule.UpdateKind updateKind);

    char[][] iIlLiL(char[][] cArr, char[] cArr2);

    /* JADX INFO: renamed from: lIi丨I */
    boolean mo2817lIiI(char[][] cArr, char[] cArr2, boolean z);

    /* JADX INFO: renamed from: lI丨lii */
    char[][] mo2819lIlii(char[][] cArr, char[] cArr2);

    /* JADX INFO: renamed from: ll丨L1ii */
    char[][] mo2820llL1ii();
}
