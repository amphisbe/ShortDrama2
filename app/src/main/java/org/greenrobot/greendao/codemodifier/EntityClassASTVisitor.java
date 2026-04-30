package org.greenrobot.greendao.codemodifier;

import androidx.exifinterface.media.ExifInterface;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.share.internal.ShareConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.thinkup.core.common.n.mo;
import java.io.File;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.reflect.KClass;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.io.FilenameUtils;
import org.greenrobot.greendao.codemodifier.GeneratorHint;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p065LiL.C1;
import p065LiL.I11L;
import p065LiL.I11li1;
import p065LiL.InterfaceC1286ILl;
import p065LiL.Lil;
import p065LiL.LlLI1;
import p065LiL.iIi1;
import p065LiL.iIlLiL;
import p065LiL.lIiI;
import p065LiL.lIlii;
import p065LiL.lL;
import p065LiL.llL1ii;
import p065LiL.llliI;
import p2841.AbstractC3824IiL;
import p2841.AbstractC3826Lil;
import p2841.C3832ill;
import p2841.C3835l11;
import p2841.C3851I;
import p2841.C3854l1L;
import p2841.I;
import p2841.I11IIi;
import p2841.IIi1II;
import p2841.IL1;
import p2841.IliI;
import p2841.L1iI1;
import p2841.Lii1ii;
import p2841.LllL;
import p2841.iI;
import p2841.iI1L1Ll;
import p2841.iI1LI;
import p2841.iIIi1;
import p2841.iL11ll;
import p2841.li;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0019\u001a\u00020\u0018*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\"\u0010\u001c\u001a\u00020\u000e\"\u0006\b\u0000\u0010\u001b\u0018\u0001*\b\u0012\u0004\u0012\u00020\u000b0\u0004H\u0082\b¢\u0006\u0004\b\u001c\u0010\u001dJ(\u0010 \u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u001f\u0018\u0001*\u00020\u001e*\b\u0012\u0004\u0012\u00020\u000b0\u0004H\u0082\b¢\u0006\u0004\b \u0010!J-\u0010(\u001a\u00020'2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0012H\u0002¢\u0006\u0004\b(\u0010)J-\u0010+\u001a\u00020*2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u0012H\u0002¢\u0006\u0004\b+\u0010,J5\u00100\u001a\u00020/2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010.\u001a\u00020-2\u0006\u0010&\u001a\u00020\u0012H\u0002¢\u0006\u0004\b0\u00101J'\u00103\u001a\u0004\u0018\u0001022\u0006\u0010%\u001a\u00020$2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\"H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0018H\u0002¢\u0006\u0004\b5\u00106J\u001f\u00109\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u0002H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020>H\u0016¢\u0006\u0004\b<\u0010?J\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020@H\u0016¢\u0006\u0004\b<\u0010AJ\u0015\u0010B\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020\u000b¢\u0006\u0004\bB\u0010CJ\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020DH\u0016¢\u0006\u0004\b<\u0010EJ\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020FH\u0016¢\u0006\u0004\b<\u0010GJ\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020HH\u0016¢\u0006\u0004\b<\u0010IJ\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b<\u0010JJ\u0017\u0010K\u001a\u00020\u00182\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020MH\u0016¢\u0006\u0004\b<\u0010NJ\u0017\u0010K\u001a\u00020\u00182\u0006\u0010.\u001a\u00020MH\u0016¢\u0006\u0004\bK\u0010OJ\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020PH\u0016¢\u0006\u0004\b<\u0010QJ\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010.\u001a\u00020RH\u0016¢\u0006\u0004\b<\u0010SJ\u001f\u0010W\u001a\u0004\u0018\u00010V2\u0006\u0010U\u001a\u00020T2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\bW\u0010XR\"\u0010Y\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\bY\u0010[\"\u0004\b\\\u0010]R\"\u0010^\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001d\u0010d\u001a\b\u0012\u0004\u0012\u00020/0\"8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001d\u0010i\u001a\b\u0012\u0004\u0012\u00020h0\"8\u0006¢\u0006\f\n\u0004\bi\u0010e\u001a\u0004\bj\u0010gR\u001d\u0010k\u001a\b\u0012\u0004\u0012\u00020h0\"8\u0006¢\u0006\f\n\u0004\bk\u0010e\u001a\u0004\bl\u0010gR\u001d\u0010n\u001a\b\u0012\u0004\u0012\u00020m0\"8\u0006¢\u0006\f\n\u0004\bn\u0010e\u001a\u0004\bo\u0010gR\u001d\u0010p\u001a\b\u0012\u0004\u0012\u00020m0\"8\u0006¢\u0006\f\n\u0004\bp\u0010e\u001a\u0004\bq\u0010gR\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020>0\"8\u0006¢\u0006\f\n\u0004\br\u0010e\u001a\u0004\bs\u0010gR\u001d\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00020\"8\u0006¢\u0006\f\n\u0004\bt\u0010e\u001a\u0004\bu\u0010gR$\u0010v\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010_\u001a\u0004\bw\u0010a\"\u0004\bx\u0010cR$\u0010y\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\by\u0010_\u001a\u0004\bz\u0010a\"\u0004\b{\u0010cR&\u0010|\u001a\u0004\u0018\u00010R8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R \u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020'0\"8\u0006¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010e\u001a\u0005\b\u0083\u0001\u0010gR \u0010\u0084\u0001\u001a\b\u0012\u0004\u0012\u00020*0\"8\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010e\u001a\u0005\b\u0085\u0001\u0010gR.\u0010\u0087\u0001\u001a\t\u0012\u0005\u0012\u00030\u0086\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0087\u0001\u0010e\u001a\u0005\b\u0088\u0001\u0010g\"\u0006\b\u0089\u0001\u0010\u008a\u0001R&\u0010\u008b\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010Z\u001a\u0005\b\u008c\u0001\u0010[\"\u0005\b\u008d\u0001\u0010]R&\u0010\u008e\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u008e\u0001\u0010Z\u001a\u0005\b\u008f\u0001\u0010[\"\u0005\b\u0090\u0001\u0010]R&\u0010\u0091\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0091\u0001\u0010Z\u001a\u0005\b\u0092\u0001\u0010[\"\u0005\b\u0093\u0001\u0010]R&\u0010\u0094\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0094\u0001\u0010Z\u001a\u0005\b\u0095\u0001\u0010[\"\u0005\b\u0096\u0001\u0010]R&\u0010\u0097\u0001\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u0097\u0001\u0010Z\u001a\u0005\b\u0098\u0001\u0010[\"\u0005\b\u0099\u0001\u0010]R(\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009a\u0001\u0010_\u001a\u0005\b\u009b\u0001\u0010a\"\u0005\b\u009c\u0001\u0010cR(\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010_\u001a\u0005\b\u009e\u0001\u0010a\"\u0005\b\u009f\u0001\u0010cR*\u0010 \u0001\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0005\b¤\u0001\u0010LR\u001c\u0010¥\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¥\u0001\u0010eR\u001c\u0010¦\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0\"8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¦\u0001\u0010eR\u0018\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\r\n\u0004\b\u0003\u0010_\u001a\u0005\b§\u0001\u0010aR\u001e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\r\n\u0004\b\u0005\u0010e\u001a\u0005\b¨\u0001\u0010gR\u001a\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u000f\n\u0005\b\u0007\u0010©\u0001\u001a\u0006\bª\u0001\u0010«\u0001R\u001a\u0010\b\u001a\u00020\u00068\u0006¢\u0006\u000f\n\u0005\b\b\u0010©\u0001\u001a\u0006\b¬\u0001\u0010«\u0001R\u001b\u0010¯\u0001\u001a\u00020\u0002*\u00020\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010®\u0001R\u001d\u0010²\u0001\u001a\u0004\u0018\u00010\u0002*\u00020\u00158BX\u0082\u0004¢\u0006\b\u001a\u0006\b°\u0001\u0010±\u0001R\u001b\u0010´\u0001\u001a\u00020\u0002*\u00020\u00158BX\u0082\u0004¢\u0006\b\u001a\u0006\b³\u0001\u0010±\u0001R$\u0010¸\u0001\u001a\u0005\u0018\u00010µ\u0001*\b\u0012\u0004\u0012\u00020\u000b0\u00048BX\u0082\u0004¢\u0006\b\u001a\u0006\b¶\u0001\u0010·\u0001R \u0010º\u0001\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u000b0\u00048BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¹\u0001\u0010\u001d¨\u0006»\u0001"}, d2 = {"Lorg/greenrobot/greendao/codemodifier/EntityClassASTVisitor;", "Lorg/greenrobot/greendao/codemodifier/LazyVisitor;", "", ShareConstants.FEED_SOURCE_PARAM, "", "classesInPackage", "", "keepFieldsStartLineNumber", "keepFieldsEndLineNumber", "<init>", "(Ljava/lang/String;Ljava/util/List;II)V", "L丨丨丨1/Lil;", "Lkotlin/reflect/KClass;", "klass", "", "hasType", "(L丨丨丨1/Lil;Lkotlin/reflect/KClass;)Z", "L丨丨丨1/丨丨LllL;", "Lorg/greenrobot/greendao/codemodifier/VariableType;", "toVariableType", "(L丨丨丨1/丨丨LllL;)Lorg/greenrobot/greendao/codemodifier/VariableType;", "L丨丨丨1/I丨iL;", "Lorg/greenrobot/greendao/codemodifier/GeneratorHint$Generated;", ViewHierarchyConstants.HINT_KEY, "", "checkUntouched", "(L丨丨丨1/I丨iL;Lorg/greenrobot/greendao/codemodifier/GeneratorHint$Generated;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "has", "(Ljava/util/List;)Z", "", "T", "proxy", "(Ljava/util/List;)Ljava/lang/annotation/Annotation;", "", "fa", "L丨丨丨1/iL1丨1ll;", "fieldName", "variableType", "Lorg/greenrobot/greendao/codemodifier/OneRelation;", "oneRelation", "(Ljava/util/List;L丨丨丨1/iL1丨1ll;Lorg/greenrobot/greendao/codemodifier/VariableType;)Lorg/greenrobot/greendao/codemodifier/OneRelation;", "Lorg/greenrobot/greendao/codemodifier/ManyRelation;", "manyRelation", "(Ljava/util/List;L丨丨丨1/iL1丨1ll;Lorg/greenrobot/greendao/codemodifier/VariableType;)Lorg/greenrobot/greendao/codemodifier/ManyRelation;", "L丨丨丨1/L1iI1;", "node", "Lorg/greenrobot/greendao/codemodifier/ParsedProperty;", "parseProperty", "(Ljava/util/List;L丨丨丨1/iL1丨1ll;L丨丨丨1/L1iI1;Lorg/greenrobot/greendao/codemodifier/VariableType;)Lorg/greenrobot/greendao/codemodifier/ParsedProperty;", "Lorg/greenrobot/greendao/codemodifier/CustomType;", "findConvert", "(L丨丨丨1/iL1丨1ll;Ljava/util/List;)Lorg/greenrobot/greendao/codemodifier/CustomType;", "checkInnerCustomTypes", "()V", "typeClassName", "outerClassName", "checkIfInnerTypeThenStatic", "(Ljava/lang/String;Ljava/lang/String;)V", "L丨丨丨1/il丨l丨;", "visit", "(L丨丨丨1/il丨l丨;)Z", "L丨丨丨1/iI丨1LI;", "(L丨丨丨1/iI丨1LI;)Z", "L丨丨丨1/丨iI丨Ii丨1;", "(L丨丨丨1/丨iI丨Ii丨1;)Z", "visitAnnotation", "(L丨丨丨1/Lil;)Z", "L丨丨丨1/li;", "(L丨丨丨1/li;)Z", "L丨丨丨1/IliI;", "(L丨丨丨1/IliI;)Z", "L丨丨丨1/IL1;", "(L丨丨丨1/IL1;)Z", "(L丨丨丨1/L1iI1;)Z", "endVisit", "(L丨丨丨1/L1iI1;)V", "L丨丨丨1/iI1L1丨Ll;", "(L丨丨丨1/iI1L1丨Ll;)Z", "(L丨丨丨1/iI1L1丨Ll;)V", "L丨丨丨1/iI;", "(L丨丨丨1/iI;)Z", "L丨丨丨1/丨丨I丨;", "(L丨丨丨1/丨丨I丨;)Z", "Ljava/io/File;", "javaFile", "Lorg/greenrobot/greendao/codemodifier/ParsedEntity;", "createParsedEntity", "(Ljava/io/File;Ljava/lang/String;)Lorg/greenrobot/greendao/codemodifier/ParsedEntity;", "isEntity", "Z", "()Z", "setEntity", "(Z)V", "schemaName", "Ljava/lang/String;", "getSchemaName", "()Ljava/lang/String;", "setSchemaName", "(Ljava/lang/String;)V", "properties", "Ljava/util/List;", "getProperties", "()Ljava/util/List;", "Lorg/greenrobot/greendao/codemodifier/TransientField;", "transientFields", "getTransientFields", "legacyTransientFields", "getLegacyTransientFields", "Lorg/greenrobot/greendao/codemodifier/Method;", "constructors", "getConstructors", "methods", "getMethods", "imports", "getImports", "staticInnerClasses", "getStaticInnerClasses", "packageName", "getPackageName", "setPackageName", "entityTableName", "getEntityTableName", "setEntityTableName", "typeDeclaration", "L丨丨丨1/丨丨I丨;", "getTypeDeclaration", "()L丨丨丨1/丨丨I丨;", "setTypeDeclaration", "(L丨丨丨1/丨丨I丨;)V", "oneRelations", "getOneRelations", "manyRelations", "getManyRelations", "Lorg/greenrobot/greendao/codemodifier/TableIndex;", "tableIndexes", "getTableIndexes", "setTableIndexes", "(Ljava/util/List;)V", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "getActive", "setActive", "keepSource", "getKeepSource", "setKeepSource", "createTable", "getCreateTable", "setCreateTable", "generateConstructors", "getGenerateConstructors", "setGenerateConstructors", "generateGettersSetters", "getGenerateGettersSetters", "setGenerateGettersSetters", "protobufClassName", "getProtobufClassName", "setProtobufClassName", "usedNotNullAnnotation", "getUsedNotNullAnnotation", "setUsedNotNullAnnotation", "lastField", "L丨丨丨1/L1iI1;", "getLastField", "()L丨丨丨1/L1iI1;", "setLastField", "methodAnnotations", "fieldAnnotations", "getSource", "getClassesInPackage", "I", "getKeepFieldsStartLineNumber", "()I", "getKeepFieldsEndLineNumber", "getTypeName", "(L丨丨丨1/丨丨LllL;)Ljava/lang/String;", "typeName", "getCodePlace", "(L丨丨丨1/I丨iL;)Ljava/lang/String;", "codePlace", "getOriginalCode", "originalCode", "Lorg/greenrobot/greendao/codemodifier/GeneratorHint;", "getGeneratorHint", "(Ljava/util/List;)Lorg/greenrobot/greendao/codemodifier/GeneratorHint;", "generatorHint", "getHasNotNull", "hasNotNull", "greendao-code-modifier"}, k = 1, mv = {1, 4, 0})
public final class EntityClassASTVisitor extends LazyVisitor {
    private boolean active;

    @NotNull
    private final List<String> classesInPackage;

    @NotNull
    private final List<Method> constructors;
    private boolean createTable;

    @Nullable
    private String entityTableName;
    private final List<AbstractC3826Lil> fieldAnnotations;
    private boolean generateConstructors;
    private boolean generateGettersSetters;

    @NotNull
    private final List<iI1LI> imports;
    private boolean isEntity;
    private final int keepFieldsEndLineNumber;
    private final int keepFieldsStartLineNumber;
    private boolean keepSource;

    @Nullable
    private L1iI1 lastField;

    @NotNull
    private final List<TransientField> legacyTransientFields;

    @NotNull
    private final List<ManyRelation> manyRelations;
    private final List<AbstractC3826Lil> methodAnnotations;

    @NotNull
    private final List<Method> methods;

    @NotNull
    private final List<OneRelation> oneRelations;

    @Nullable
    private String packageName;

    @NotNull
    private final List<ParsedProperty> properties;

    @Nullable
    private String protobufClassName;

    @NotNull
    private String schemaName;

    @NotNull
    private final String source;

    @NotNull
    private final List<String> staticInnerClasses;

    @NotNull
    private List<TableIndex> tableIndexes;

    @NotNull
    private final List<TransientField> transientFields;

    @Nullable
    private C3851I typeDeclaration;

    @Nullable
    private String usedNotNullAnnotation;

    public /* synthetic */ EntityClassASTVisitor(String str, List list, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? CollectionsKt.emptyList() : list, i, i2);
    }

    private final String getTypeName(@NotNull LllL lllL) {
        iL11ll il11llM17718lIIiIlL;
        iL11ll il11llM17718lIIiIlL2;
        String strI1 = null;
        try {
            C3851I c3851i = this.typeDeclaration;
            return JdtUtilsKt.typeName(lllL, (c3851i == null || (il11llM17718lIIiIlL2 = c3851i.m17718lIIiIlL()) == null) ? null : il11llM17718lIIiIlL2.I1(), this.imports, this.packageName, this.classesInPackage);
        } catch (IllegalArgumentException e) {
            StringBuilder sb = new StringBuilder();
            sb.append("Error processing \"");
            C3851I c3851i2 = this.typeDeclaration;
            if (c3851i2 != null && (il11llM17718lIIiIlL = c3851i2.m17718lIIiIlL()) != null) {
                strI1 = il11llM17718lIIiIlL.I1();
            }
            sb.append(strI1);
            sb.append("\": ");
            sb.append(e.getMessage());
            throw new RuntimeException(sb.toString(), e);
        }
    }

    private final OneRelation oneRelation(List<AbstractC3826Lil> fa, iL11ll fieldName, VariableType variableType) {
        String strNullIfBlank;
        Object next;
        llliI lllii;
        Object next2;
        lL lLVar;
        String strNameInDb;
        List<AbstractC3826Lil> list = fa;
        Iterator<T> it = list.iterator();
        while (true) {
            strNullIfBlank = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (hasType((AbstractC3826Lil) next, Reflection.getOrCreateKotlinClass(llliI.class))) {
                break;
            }
        }
        AbstractC3826Lil abstractC3826Lil = (AbstractC3826Lil) next;
        if (abstractC3826Lil != null) {
            Object objInvoke = AnnotationProxy.INSTANCE.invoke(abstractC3826Lil, llliI.class);
            if (objInvoke == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.greendao.annotation.ToOne");
            }
            lllii = (llliI) objInvoke;
        } else {
            lllii = null;
        }
        if (lllii == null) {
            Intrinsics.throwNpe();
        }
        String string = fieldName.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "fieldName.toString()");
        Variable variable = new Variable(variableType, string);
        String strNullIfBlank2 = FunsKt.nullIfBlank(lllii.joinProperty());
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if (hasType((AbstractC3826Lil) next2, Reflection.getOrCreateKotlinClass(lL.class))) {
                break;
            }
        }
        AbstractC3826Lil abstractC3826Lil2 = (AbstractC3826Lil) next2;
        if (abstractC3826Lil2 != null) {
            Object objInvoke2 = AnnotationProxy.INSTANCE.invoke(abstractC3826Lil2, lL.class);
            if (objInvoke2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.greendao.annotation.Property");
            }
            lLVar = (lL) objInvoke2;
        } else {
            lLVar = null;
        }
        if (lLVar != null && (strNameInDb = lLVar.nameInDb()) != null) {
            strNullIfBlank = FunsKt.nullIfBlank(strNameInDb);
        }
        String str = strNullIfBlank;
        boolean hasNotNull = getHasNotNull(fa);
        boolean z = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it3 = list.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if (hasType((AbstractC3826Lil) it3.next(), Reflection.getOrCreateKotlinClass(C1.class))) {
                    z = true;
                    break;
                }
            }
        }
        return new OneRelation(variable, strNullIfBlank2, str, hasNotNull, z);
    }

    private final ParsedProperty parseProperty(List<AbstractC3826Lil> fa, iL11ll fieldName, L1iI1 node, VariableType variableType) {
        String strI1;
        Object next;
        lL lLVar;
        Object next2;
        llL1ii lll1ii;
        Object next3;
        LlLI1 llLI1;
        String strNullIfBlank;
        boolean z;
        String strNameInDb;
        iL11ll il11llM17718lIIiIlL;
        String strValue;
        List<AbstractC3826Lil> list = fa;
        Iterator<T> it = list.iterator();
        while (true) {
            strI1 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (hasType((AbstractC3826Lil) next, Reflection.getOrCreateKotlinClass(lL.class))) {
                break;
            }
        }
        AbstractC3826Lil abstractC3826Lil = (AbstractC3826Lil) next;
        if (abstractC3826Lil != null) {
            Object objInvoke = AnnotationProxy.INSTANCE.invoke(abstractC3826Lil, lL.class);
            if (objInvoke == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.greendao.annotation.Property");
            }
            lLVar = (lL) objInvoke;
        } else {
            lLVar = null;
        }
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if (hasType((AbstractC3826Lil) next2, Reflection.getOrCreateKotlinClass(llL1ii.class))) {
                break;
            }
        }
        AbstractC3826Lil abstractC3826Lil2 = (AbstractC3826Lil) next2;
        if (abstractC3826Lil2 != null) {
            Object objInvoke2 = AnnotationProxy.INSTANCE.invoke(abstractC3826Lil2, llL1ii.class);
            if (objInvoke2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.greendao.annotation.Index");
            }
            lll1ii = (llL1ii) objInvoke2;
        } else {
            lll1ii = null;
        }
        Iterator<T> it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
            if (hasType((AbstractC3826Lil) next3, Reflection.getOrCreateKotlinClass(LlLI1.class))) {
                break;
            }
        }
        AbstractC3826Lil abstractC3826Lil3 = (AbstractC3826Lil) next3;
        if (abstractC3826Lil3 != null) {
            Object objInvoke3 = AnnotationProxy.INSTANCE.invoke(abstractC3826Lil3, LlLI1.class);
            if (objInvoke3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.greendao.annotation.Id");
            }
            llLI1 = (LlLI1) objInvoke3;
        } else {
            llLI1 = null;
        }
        if ((lll1ii == null || (strValue = lll1ii.value()) == null) ? false : !StringsKt.isBlank(strValue)) {
            StringBuilder sb = new StringBuilder();
            sb.append("A value for @Index is only supported if @Index is used inside @Entity. ");
            sb.append("See field '");
            sb.append(fieldName);
            sb.append("' in class ");
            C3851I c3851i = this.typeDeclaration;
            if (c3851i != null && (il11llM17718lIIiIlL = c3851i.m17718lIIiIlL()) != null) {
                strI1 = il11llM17718lIIiIlL.I1();
            }
            sb.append(strI1);
            sb.append(FilenameUtils.EXTENSION_SEPARATOR);
            throw new RuntimeException(sb.toString());
        }
        boolean z2 = false;
        CustomType customTypeFindConvert = findConvert(fieldName, fa);
        lL lLVar2 = lLVar;
        String string = fieldName.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "fieldName.toString()");
        Variable variable = new Variable(variableType, string);
        EntityIdParams entityIdParams = llLI1 != null ? new EntityIdParams(llLI1.autoincrement()) : null;
        PropertyIndex propertyIndex = lll1ii != null ? new PropertyIndex(FunsKt.nullIfBlank(lll1ii.name()), lll1ii.unique()) : null;
        LllL lllLM17350lIIiIlL = node.m17350lIIiIlL();
        Intrinsics.checkExpressionValueIsNotNull(lllLM17350lIIiIlL, "node.type");
        if (lllLM17350lIIiIlL.m17824I() || getHasNotNull(fa)) {
            strNullIfBlank = null;
            z = true;
        } else {
            strNullIfBlank = null;
            z = false;
        }
        if (lLVar2 != null && (strNameInDb = lLVar2.nameInDb()) != null) {
            strNullIfBlank = FunsKt.nullIfBlank(strNameInDb);
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it4 = list.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                if (hasType((AbstractC3826Lil) it4.next(), Reflection.getOrCreateKotlinClass(C1.class))) {
                    z2 = true;
                    break;
                }
            }
        }
        return new ParsedProperty(variable, entityIdParams, propertyIndex, z, strNullIfBlank, customTypeFindConvert, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0207 A[LOOP:5: B:80:0x0201->B:82:0x0207, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x021c A[EDGE_INSN: B:139:0x021c->B:84:0x021c BREAK  A[LOOP:11: B:34:0x00b0->B:140:?]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0243 A[LOOP:10: B:90:0x023d->B:92:0x0243, LOOP_END] */
    @Override // p2841.AbstractC3828Ll1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void endVisit(@org.jetbrains.annotations.NotNull p2841.L1iI1 r13) {
        /*
            Method dump skipped, instruction units count: 713
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.greenrobot.greendao.codemodifier.EntityClassASTVisitor.endVisit(丨丨丨1.L1iI1):void");
    }

    @Override // org.greenrobot.greendao.codemodifier.LazyVisitor, p2841.AbstractC3828Ll1
    public boolean visit(@NotNull C3832ill node) {
        return true;
    }

    public EntityClassASTVisitor(@NotNull String str, @NotNull List<String> list, int i, int i2) {
        this.source = str;
        this.classesInPackage = list;
        this.keepFieldsStartLineNumber = i;
        this.keepFieldsEndLineNumber = i2;
        this.schemaName = "default";
        this.properties = new ArrayList();
        this.transientFields = new ArrayList();
        this.legacyTransientFields = new ArrayList();
        this.constructors = new ArrayList();
        this.methods = new ArrayList();
        this.imports = new ArrayList();
        this.staticInnerClasses = new ArrayList();
        this.oneRelations = new ArrayList();
        this.manyRelations = new ArrayList();
        this.tableIndexes = CollectionsKt.emptyList();
        this.createTable = true;
        this.generateConstructors = true;
        this.generateGettersSetters = true;
        this.methodAnnotations = new ArrayList();
        this.fieldAnnotations = new ArrayList();
    }

    private final void checkIfInnerTypeThenStatic(String typeClassName, String outerClassName) {
        List listSplit$default = StringsKt.split$default((CharSequence) typeClassName, new String[]{mo.ono}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return;
        }
        List listTakeLast = CollectionsKt.takeLast(listSplit$default, 2);
        if (!Intrinsics.areEqual(outerClassName, (String) listTakeLast.get(0)) || this.staticInnerClasses.contains(listTakeLast.get(1))) {
            return;
        }
        throw new IllegalArgumentException("Inner class " + typeClassName + " in " + outerClassName + " has to be static. Only static classes are supported if converters or custom types (@Convert) are defined as inner classes.");
    }

    private final void checkInnerCustomTypes() {
        iL11ll il11llM17718lIIiIlL;
        String strI1;
        C3851I c3851i = this.typeDeclaration;
        if (c3851i == null || (il11llM17718lIIiIlL = c3851i.m17718lIIiIlL()) == null || (strI1 = il11llM17718lIIiIlL.I1()) == null) {
            return;
        }
        for (ParsedProperty parsedProperty : this.properties) {
            if (parsedProperty.getCustomType() != null) {
                checkIfInnerTypeThenStatic(parsedProperty.getVariable().getType().getName(), strI1);
                checkIfInnerTypeThenStatic(parsedProperty.getCustomType().getConverterClassName(), strI1);
            }
        }
    }

    private final CustomType findConvert(iL11ll fieldName, List<AbstractC3826Lil> fa) {
        String strI1;
        Object next;
        iL11ll il11llM17718lIIiIlL;
        LllL lllLM17414LlLiLL;
        Iterator<T> it = fa.iterator();
        while (true) {
            strI1 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (hasType((AbstractC3826Lil) next, Reflection.getOrCreateKotlinClass(lIiI.class))) {
                break;
            }
        }
        AbstractC3826Lil abstractC3826Lil = (AbstractC3826Lil) next;
        if (!(abstractC3826Lil instanceof IL1)) {
            return null;
        }
        IL1 il1 = (IL1) abstractC3826Lil;
        I i = JdtUtilsKt.get(il1, "converter");
        if (!(i instanceof Lii1ii)) {
            i = null;
        }
        Lii1ii lii1ii = (Lii1ii) i;
        String typeName = (lii1ii == null || (lllLM17414LlLiLL = lii1ii.m17414LlLiLL()) == null) ? null : getTypeName(lllLM17414LlLiLL);
        I i2 = JdtUtilsKt.get(il1, "columnType");
        if (!(i2 instanceof Lii1ii)) {
            i2 = null;
        }
        Lii1ii lii1ii2 = (Lii1ii) i2;
        LllL lllLM17414LlLiLL2 = lii1ii2 != null ? lii1ii2.m17414LlLiLL() : null;
        if (typeName != null && lllLM17414LlLiLL2 != null) {
            return new CustomType(typeName, toVariableType(lllLM17414LlLiLL2));
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Missing @Convert arguments for field '");
        sb.append(fieldName);
        sb.append("' in ");
        C3851I c3851i = this.typeDeclaration;
        if (c3851i != null && (il11llM17718lIIiIlL = c3851i.m17718lIIiIlL()) != null) {
            strI1 = il11llM17718lIIiIlL.I1();
        }
        sb.append(strI1);
        throw new RuntimeException(sb.toString());
    }

    private final String getCodePlace(@NotNull AbstractC3824IiL abstractC3824IiL) {
        iL11ll il11llM17718lIIiIlL;
        StringBuilder sb = new StringBuilder();
        C3851I c3851i = this.typeDeclaration;
        sb.append((c3851i == null || (il11llM17718lIIiIlL = c3851i.m17718lIIiIlL()) == null) ? null : il11llM17718lIIiIlL.I1());
        sb.append(AbstractJsonLexerKt.COLON);
        sb.append(JdtUtilsKt.getLineNumber(abstractC3824IiL));
        return sb.toString();
    }

    private final GeneratorHint getGeneratorHint(@NotNull List<? extends AbstractC3826Lil> list) {
        Object next;
        Lil lil;
        List<? extends AbstractC3826Lil> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (hasType((AbstractC3826Lil) it.next(), Reflection.getOrCreateKotlinClass(iIlLiL.class))) {
                    return GeneratorHint.Keep.INSTANCE;
                }
            }
        }
        Iterator<T> it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (hasType((AbstractC3826Lil) next, Reflection.getOrCreateKotlinClass(Lil.class))) {
                break;
            }
        }
        AbstractC3826Lil abstractC3826Lil = (AbstractC3826Lil) next;
        if (abstractC3826Lil != null) {
            Object objInvoke = AnnotationProxy.INSTANCE.invoke(abstractC3826Lil, Lil.class);
            if (objInvoke == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.greendao.annotation.Generated");
            }
            lil = (Lil) objInvoke;
        } else {
            lil = null;
        }
        if (lil != null) {
            return new GeneratorHint.Generated(lil.hash());
        }
        return null;
    }

    private final boolean getHasNotNull(@NotNull List<? extends AbstractC3826Lil> list) {
        List<? extends AbstractC3826Lil> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (AbstractC3826Lil abstractC3826Lil : list2) {
            I11IIi i11IIiM17417LlLiLL = abstractC3826Lil.m17417LlLiLL();
            Intrinsics.checkExpressionValueIsNotNull(i11IIiM17417LlLiLL, "it.typeName");
            if (Intrinsics.areEqual(i11IIiM17417LlLiLL.m17197I(), "NotNull")) {
                return true;
            }
            I11IIi i11IIiM17417LlLiLL2 = abstractC3826Lil.m17417LlLiLL();
            Intrinsics.checkExpressionValueIsNotNull(i11IIiM17417LlLiLL2, "it.typeName");
            if (Intrinsics.areEqual(i11IIiM17417LlLiLL2.m17197I(), "NonNull")) {
                return true;
            }
        }
        return false;
    }

    private final String getOriginalCode(@NotNull AbstractC3824IiL abstractC3824IiL) {
        return StringsKt.substring(this.source, new IntRange(abstractC3824IiL.I11li1(), (abstractC3824IiL.I11li1() + abstractC3824IiL.m17302ILl()) - 1));
    }

    private final /* synthetic */ <A> boolean has(@NotNull List<? extends AbstractC3826Lil> list) {
        List<? extends AbstractC3826Lil> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (AbstractC3826Lil abstractC3826Lil : list2) {
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_MEASUREMENT_IN_PROGRESS);
            if (hasType(abstractC3826Lil, Reflection.getOrCreateKotlinClass(Object.class))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List] */
    private final ManyRelation manyRelation(List<AbstractC3826Lil> fa, iL11ll fieldName, VariableType variableType) {
        Object obj;
        Object next;
        I11L i11l;
        Object next2;
        Object next3;
        I11li1 i11li1;
        JoinEntitySpec joinEntitySpec;
        List<OrderProperty> indexSpec;
        List<AbstractC3826Lil> list = fa;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (hasType((AbstractC3826Lil) next, Reflection.getOrCreateKotlinClass(I11L.class))) {
                break;
            }
        }
        AbstractC3826Lil abstractC3826Lil = (AbstractC3826Lil) next;
        if (abstractC3826Lil != null) {
            Object objInvoke = AnnotationProxy.INSTANCE.invoke(abstractC3826Lil, I11L.class);
            if (objInvoke == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.greendao.annotation.ToMany");
            }
            i11l = (I11L) objInvoke;
        } else {
            i11l = null;
        }
        if (i11l == null) {
            Intrinsics.throwNpe();
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
            if (hasType((AbstractC3826Lil) next2, Reflection.getOrCreateKotlinClass(lIlii.class))) {
                break;
            }
        }
        if (!(next2 instanceof IL1)) {
            next2 = null;
        }
        IL1 il1 = (IL1) next2;
        Iterator it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it3.next();
            if (hasType((AbstractC3826Lil) next3, Reflection.getOrCreateKotlinClass(I11li1.class))) {
                break;
            }
        }
        AbstractC3826Lil abstractC3826Lil2 = (AbstractC3826Lil) next3;
        if (abstractC3826Lil2 != null) {
            Object objInvoke2 = AnnotationProxy.INSTANCE.invoke(abstractC3826Lil2, I11li1.class);
            if (objInvoke2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.greendao.annotation.OrderBy");
            }
            i11li1 = (I11li1) objInvoke2;
        } else {
            i11li1 = null;
        }
        String string = fieldName.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "fieldName.toString()");
        Variable variable = new Variable(variableType, string);
        String strNullIfBlank = FunsKt.nullIfBlank(i11l.referencedJoinProperty());
        iIi1[] iii1ArrJoinProperties = i11l.joinProperties();
        ArrayList arrayList = new ArrayList(iii1ArrJoinProperties.length);
        for (iIi1 iii1 : iii1ArrJoinProperties) {
            arrayList.add(new JoinOnProperty(iii1.name(), iii1.referencedName()));
        }
        if (il1 != null) {
            Object objInvoke3 = AnnotationProxy.INSTANCE.invoke(il1, lIlii.class);
            if (objInvoke3 == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.greendao.annotation.JoinEntity");
            }
            lIlii lilii = (lIlii) objInvoke3;
            I i = JdtUtilsKt.get(il1, "entity");
            if (i == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.eclipse.jdt.core.dom.TypeLiteral");
            }
            LllL lllLM17414LlLiLL = ((Lii1ii) i).m17414LlLiLL();
            Intrinsics.checkExpressionValueIsNotNull(lllLM17414LlLiLL, "(it[\"entity\"] as TypeLiteral).type");
            joinEntitySpec = new JoinEntitySpec(getTypeName(lllLM17414LlLiLL), lilii.sourceProperty(), lilii.targetProperty());
        } else {
            joinEntitySpec = null;
        }
        if (i11li1 != null) {
            String strValue = i11li1.value();
            if (StringsKt.isBlank(strValue)) {
                indexSpec = CollectionsKt.emptyList();
            } else {
                try {
                    indexSpec = FunsKt.parseIndexSpec(strValue);
                } catch (IllegalArgumentException e) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Can't parse @OrderBy.value for ");
                    C3851I c3851i = this.typeDeclaration;
                    sb.append(c3851i != null ? c3851i.m17718lIIiIlL() : null);
                    sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                    sb.append(fieldName);
                    sb.append(" because of: ");
                    sb.append(e.getMessage());
                    sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                    throw new RuntimeException(sb.toString(), e);
                }
            }
            obj = indexSpec;
        }
        return new ManyRelation(variable, strNullIfBlank, arrayList, joinEntitySpec, obj);
    }

    private final /* synthetic */ <T extends Annotation> T proxy(@NotNull List<? extends AbstractC3826Lil> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Intrinsics.reifiedOperationMarker(4, "T");
            if (hasType((AbstractC3826Lil) next, Reflection.getOrCreateKotlinClass(Annotation.class))) {
                break;
            }
        }
        AbstractC3826Lil abstractC3826Lil = (AbstractC3826Lil) next;
        if (abstractC3826Lil == null) {
            return null;
        }
        AnnotationProxy annotationProxy = AnnotationProxy.INSTANCE;
        Intrinsics.reifiedOperationMarker(4, "T");
        Object objInvoke = annotationProxy.invoke(abstractC3826Lil, Annotation.class);
        Intrinsics.reifiedOperationMarker(1, "T");
        return (T) objInvoke;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final VariableType toVariableType(@NotNull LllL lllL) {
        List list;
        if (lllL instanceof C3854l1L) {
            List listI1IILIIL = ((C3854l1L) lllL).I1IILIIL();
            Intrinsics.checkExpressionValueIsNotNull(listI1IILIIL, "this.typeArguments()");
            list = SequencesKt.toList(SequencesKt.filterNotNull(SequencesKt.map(CollectionsKt.asSequence(listI1IILIIL), new Function1<Object, VariableType>() { // from class: org.greenrobot.greendao.codemodifier.EntityClassASTVisitor$toVariableType$arguments$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                @Nullable
                public final VariableType invoke(@Nullable Object obj) {
                    if (obj instanceof LllL) {
                        return this.this$0.toVariableType((LllL) obj);
                    }
                    return null;
                }
            })));
        } else {
            list = null;
        }
        String typeName = getTypeName(lllL);
        boolean zM17824I = lllL.m17824I();
        String string = lllL.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "toString()");
        return new VariableType(typeName, zM17824I, string, list);
    }

    @Nullable
    public final ParsedEntity createParsedEntity(@NotNull File javaFile, @NotNull String source) {
        if (!this.isEntity) {
            return null;
        }
        checkInnerCustomTypes();
        C3851I c3851i = this.typeDeclaration;
        if (c3851i == null) {
            Intrinsics.throwNpe();
        }
        iL11ll il11llM17718lIIiIlL = c3851i.m17718lIIiIlL();
        Intrinsics.checkExpressionValueIsNotNull(il11llM17718lIIiIlL, "node.name");
        String strI1 = il11llM17718lIIiIlL.I1();
        Intrinsics.checkExpressionValueIsNotNull(strI1, "node.name.identifier");
        String str = this.schemaName;
        boolean z = this.active;
        List<ParsedProperty> list = this.properties;
        List<TransientField> list2 = this.transientFields;
        List<TransientField> list3 = this.legacyTransientFields;
        List<Method> list4 = this.constructors;
        List<Method> list5 = this.methods;
        List<iI1LI> list6 = this.imports;
        String str2 = this.packageName;
        if (str2 == null) {
            str2 = "";
        }
        return new ParsedEntity(strI1, str, z, list, list2, list3, list4, list5, c3851i, list6, str2, this.entityTableName, this.oneRelations, this.manyRelations, this.tableIndexes, javaFile, source, this.keepSource, this.createTable, this.generateConstructors, this.generateGettersSetters, this.protobufClassName, this.usedNotNullAnnotation, this.lastField);
    }

    public final boolean getActive() {
        return this.active;
    }

    @NotNull
    public final List<String> getClassesInPackage() {
        return this.classesInPackage;
    }

    @NotNull
    public final List<Method> getConstructors() {
        return this.constructors;
    }

    public final boolean getCreateTable() {
        return this.createTable;
    }

    @Nullable
    public final String getEntityTableName() {
        return this.entityTableName;
    }

    public final boolean getGenerateConstructors() {
        return this.generateConstructors;
    }

    public final boolean getGenerateGettersSetters() {
        return this.generateGettersSetters;
    }

    @NotNull
    public final List<iI1LI> getImports() {
        return this.imports;
    }

    public final int getKeepFieldsEndLineNumber() {
        return this.keepFieldsEndLineNumber;
    }

    public final int getKeepFieldsStartLineNumber() {
        return this.keepFieldsStartLineNumber;
    }

    public final boolean getKeepSource() {
        return this.keepSource;
    }

    @Nullable
    public final L1iI1 getLastField() {
        return this.lastField;
    }

    @NotNull
    public final List<TransientField> getLegacyTransientFields() {
        return this.legacyTransientFields;
    }

    @NotNull
    public final List<ManyRelation> getManyRelations() {
        return this.manyRelations;
    }

    @NotNull
    public final List<Method> getMethods() {
        return this.methods;
    }

    @NotNull
    public final List<OneRelation> getOneRelations() {
        return this.oneRelations;
    }

    @Nullable
    public final String getPackageName() {
        return this.packageName;
    }

    @NotNull
    public final List<ParsedProperty> getProperties() {
        return this.properties;
    }

    @Nullable
    public final String getProtobufClassName() {
        return this.protobufClassName;
    }

    @NotNull
    public final String getSchemaName() {
        return this.schemaName;
    }

    @NotNull
    public final String getSource() {
        return this.source;
    }

    @NotNull
    public final List<String> getStaticInnerClasses() {
        return this.staticInnerClasses;
    }

    @NotNull
    public final List<TableIndex> getTableIndexes() {
        return this.tableIndexes;
    }

    @NotNull
    public final List<TransientField> getTransientFields() {
        return this.transientFields;
    }

    @Nullable
    public final C3851I getTypeDeclaration() {
        return this.typeDeclaration;
    }

    @Nullable
    public final String getUsedNotNullAnnotation() {
        return this.usedNotNullAnnotation;
    }

    /* JADX INFO: renamed from: isEntity, reason: from getter */
    public final boolean getIsEntity() {
        return this.isEntity;
    }

    public final void setActive(boolean z) {
        this.active = z;
    }

    public final void setCreateTable(boolean z) {
        this.createTable = z;
    }

    public final void setEntity(boolean z) {
        this.isEntity = z;
    }

    public final void setEntityTableName(@Nullable String str) {
        this.entityTableName = str;
    }

    public final void setGenerateConstructors(boolean z) {
        this.generateConstructors = z;
    }

    public final void setGenerateGettersSetters(boolean z) {
        this.generateGettersSetters = z;
    }

    public final void setKeepSource(boolean z) {
        this.keepSource = z;
    }

    public final void setLastField(@Nullable L1iI1 l1iI1) {
        this.lastField = l1iI1;
    }

    public final void setPackageName(@Nullable String str) {
        this.packageName = str;
    }

    public final void setProtobufClassName(@Nullable String str) {
        this.protobufClassName = str;
    }

    public final void setSchemaName(@NotNull String str) {
        this.schemaName = str;
    }

    public final void setTableIndexes(@NotNull List<TableIndex> list) {
        this.tableIndexes = list;
    }

    public final void setTypeDeclaration(@Nullable C3851I c3851i) {
        this.typeDeclaration = c3851i;
    }

    public final void setUsedNotNullAnnotation(@Nullable String str) {
        this.usedNotNullAnnotation = str;
    }

    @Override // org.greenrobot.greendao.codemodifier.LazyVisitor, p2841.AbstractC3828Ll1
    public boolean visit(@NotNull iI1LI node) {
        this.imports.add(node);
        return true;
    }

    private final void checkUntouched(@NotNull AbstractC3824IiL abstractC3824IiL, GeneratorHint.Generated generated) {
        String string;
        if (generated.getHash() != -1 && generated.getHash() != CodeCompare.INSTANCE.codeHash(getOriginalCode(abstractC3824IiL))) {
            if (abstractC3824IiL instanceof iI1L1Ll) {
                iI1L1Ll ii1l1ll = (iI1L1Ll) abstractC3824IiL;
                if (ii1l1ll.m17454iILiiLl()) {
                    string = "Constructor";
                } else {
                    string = "Method '" + ii1l1ll.m17449iIl1il() + '\'';
                }
            } else if (abstractC3824IiL instanceof L1iI1) {
                StringBuilder sb = new StringBuilder();
                sb.append("Field '");
                String originalCode = getOriginalCode(abstractC3824IiL);
                if (originalCode == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                sb.append(StringsKt.trim((CharSequence) originalCode).toString());
                sb.append('\'');
                string = sb.toString();
            } else {
                string = "Node";
            }
            throw new RuntimeException(StringsKt.trimIndent("\n                        " + string + " (see " + getCodePlace(abstractC3824IiL) + ") has been changed after generation.\n                        Please either mark it with @Keep annotation instead of @Generated to keep it untouched,\n                        or use @Generated (without hash) to allow to replace it.\n                        "));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasType(@NotNull AbstractC3826Lil abstractC3826Lil, KClass<?> kClass) {
        I11IIi typeName = abstractC3826Lil.m17417LlLiLL();
        Intrinsics.checkExpressionValueIsNotNull(typeName, "typeName");
        if (typeName.m17199iILilI()) {
            I11IIi typeName2 = abstractC3826Lil.m17417LlLiLL();
            Intrinsics.checkExpressionValueIsNotNull(typeName2, "typeName");
            if (Intrinsics.areEqual(typeName2.m17197I(), kClass.getSimpleName()) && JdtUtilsKt.has(this.imports, kClass)) {
                return true;
            }
            return false;
        }
        I11IIi typeName3 = abstractC3826Lil.m17417LlLiLL();
        Intrinsics.checkExpressionValueIsNotNull(typeName3, "typeName");
        return Intrinsics.areEqual(typeName3.m17197I(), kClass.getQualifiedName());
    }

    @Override // org.greenrobot.greendao.codemodifier.LazyVisitor, p2841.AbstractC3828Ll1
    public boolean visit(@NotNull iIIi1 node) {
        I11IIi i11IIiM17776I = node.m17776I();
        Intrinsics.checkExpressionValueIsNotNull(i11IIiM17776I, "node.name");
        this.packageName = i11IIiM17776I.m17197I();
        return true;
    }

    public final boolean visitAnnotation(@NotNull AbstractC3826Lil node) {
        LllL lllLM17414LlLiLL;
        String typeName;
        AbstractC3824IiL abstractC3824IiLM17318lIlii = node.m17318lIlii();
        if (abstractC3824IiLM17318lIlii instanceof C3851I) {
            if (hasType(node, Reflection.getOrCreateKotlinClass(InterfaceC1286ILl.class))) {
                this.isEntity = true;
                Object objInvoke = AnnotationProxy.INSTANCE.invoke(node, InterfaceC1286ILl.class);
                if (objInvoke != null) {
                    InterfaceC1286ILl interfaceC1286ILl = (InterfaceC1286ILl) objInvoke;
                    this.schemaName = interfaceC1286ILl.schema();
                    this.active = interfaceC1286ILl.active();
                    this.entityTableName = FunsKt.nullIfBlank(interfaceC1286ILl.nameInDb());
                    this.createTable = interfaceC1286ILl.createInDb();
                    this.generateConstructors = interfaceC1286ILl.generateConstructors();
                    this.generateGettersSetters = interfaceC1286ILl.generateGettersSetters();
                    if (node instanceof IL1) {
                        I i = JdtUtilsKt.get((IL1) node, "protobuf");
                        String strNullIfBlank = null;
                        if (!(i instanceof Lii1ii)) {
                            i = null;
                        }
                        Lii1ii lii1ii = (Lii1ii) i;
                        if (lii1ii != null && (lllLM17414LlLiLL = lii1ii.m17414LlLiLL()) != null && (typeName = getTypeName(lllLM17414LlLiLL)) != null) {
                            strNullIfBlank = FunsKt.nullIfBlank(typeName);
                        }
                        this.protobufClassName = strNullIfBlank;
                        if (strNullIfBlank != null && this.entityTableName == null) {
                            throw new RuntimeException("Set nameInDb in the " + ((C3851I) abstractC3824IiLM17318lIlii).m17718lIIiIlL() + " @Entity annotation. An explicit table name is required when specifying a protobuf class.");
                        }
                    }
                    try {
                        llL1ii[] lll1iiArrIndexes = interfaceC1286ILl.indexes();
                        ArrayList arrayList = new ArrayList(lll1iiArrIndexes.length);
                        for (llL1ii lll1ii : lll1iiArrIndexes) {
                            arrayList.add(new TableIndex(FunsKt.nullIfBlank(lll1ii.name()), FunsKt.parseIndexSpec(lll1ii.value()), lll1ii.unique()));
                        }
                        this.tableIndexes = arrayList;
                    } catch (IllegalArgumentException e) {
                        throw new RuntimeException("Can't parse @Index.value for " + ((C3851I) abstractC3824IiLM17318lIlii).m17718lIIiIlL() + " because of: " + e.getMessage(), e);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.greendao.annotation.Entity");
                }
            } else if (hasType(node, Reflection.getOrCreateKotlinClass(iIlLiL.class))) {
                this.keepSource = true;
            }
        } else if (abstractC3824IiLM17318lIlii instanceof iI1L1Ll) {
            this.methodAnnotations.add(node);
        } else if (abstractC3824IiLM17318lIlii instanceof L1iI1) {
            this.fieldAnnotations.add(node);
        }
        return true;
    }

    @Override // org.greenrobot.greendao.codemodifier.LazyVisitor, p2841.AbstractC3828Ll1
    public boolean visit(@NotNull li node) {
        return visitAnnotation(node);
    }

    @Override // org.greenrobot.greendao.codemodifier.LazyVisitor, p2841.AbstractC3828Ll1
    public boolean visit(@NotNull IliI node) {
        return visitAnnotation(node);
    }

    @Override // org.greenrobot.greendao.codemodifier.LazyVisitor, p2841.AbstractC3828Ll1
    public boolean visit(@NotNull IL1 node) {
        return visitAnnotation(node);
    }

    @Override // org.greenrobot.greendao.codemodifier.LazyVisitor, p2841.AbstractC3828Ll1
    public boolean visit(@NotNull L1iI1 node) {
        return this.isEntity;
    }

    @Override // org.greenrobot.greendao.codemodifier.LazyVisitor, p2841.AbstractC3828Ll1
    public boolean visit(@NotNull iI1L1Ll node) {
        return this.isEntity;
    }

    @Override // org.greenrobot.greendao.codemodifier.LazyVisitor, p2841.AbstractC3828Ll1
    public boolean visit(@NotNull iI node) {
        List<String> list = this.staticInnerClasses;
        iL11ll il11llM17718lIIiIlL = node.m17718lIIiIlL();
        Intrinsics.checkExpressionValueIsNotNull(il11llM17718lIIiIlL, "node.name");
        String strI1 = il11llM17718lIIiIlL.I1();
        Intrinsics.checkExpressionValueIsNotNull(strI1, "node.name.identifier");
        list.add(strI1);
        return false;
    }

    @Override // org.greenrobot.greendao.codemodifier.LazyVisitor, p2841.AbstractC3828Ll1
    public boolean visit(@NotNull C3851I node) {
        if (node.m17318lIlii() instanceof C3851I) {
            if (!IIi1II.L1iI1(node.m17391LlLiLL())) {
                return false;
            }
            List<String> list = this.staticInnerClasses;
            iL11ll il11llM17718lIIiIlL = node.m17718lIIiIlL();
            Intrinsics.checkExpressionValueIsNotNull(il11llM17718lIIiIlL, "node.name");
            String strI1 = il11llM17718lIIiIlL.I1();
            Intrinsics.checkExpressionValueIsNotNull(strI1, "node.name.identifier");
            list.add(strI1);
            return false;
        }
        this.typeDeclaration = node;
        return true;
    }

    @Override // p2841.AbstractC3828Ll1
    public void endVisit(@NotNull iI1L1Ll node) {
        GeneratorHint generatorHint = getGeneratorHint(this.methodAnnotations);
        if (generatorHint instanceof GeneratorHint.Generated) {
            checkUntouched(node, (GeneratorHint.Generated) generatorHint);
        }
        iL11ll il11llM17449iIl1il = node.m17449iIl1il();
        Intrinsics.checkExpressionValueIsNotNull(il11llM17449iIl1il, "node.name");
        String strM17197I = il11llM17449iIl1il.m17197I();
        Intrinsics.checkExpressionValueIsNotNull(strM17197I, "node.name.fullyQualifiedName");
        List listILI1Ll = node.ILI1Ll();
        Intrinsics.checkExpressionValueIsNotNull(listILI1Ll, "node.parameters()");
        ArrayList arrayList = new ArrayList();
        for (Object obj : listILI1Ll) {
            if (obj instanceof C3835l11) {
                arrayList.add(obj);
            }
        }
        ArrayList<C3835l11> arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (Object obj2 : arrayList) {
            if (obj2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type org.greenrobot.eclipse.jdt.core.dom.SingleVariableDeclaration");
            }
            arrayList2.add((C3835l11) obj2);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (C3835l11 c3835l11 : arrayList2) {
            LllL lllLM17681i1I1I1l = c3835l11.m17681i1I1I1l();
            Intrinsics.checkExpressionValueIsNotNull(lllLM17681i1I1I1l, "it.type");
            VariableType variableType = toVariableType(lllLM17681i1I1I1l);
            iL11ll il11llM17335iILilI = c3835l11.m17335iILilI();
            Intrinsics.checkExpressionValueIsNotNull(il11llM17335iILilI, "it.name");
            String strI1 = il11llM17335iILilI.I1();
            Intrinsics.checkExpressionValueIsNotNull(strI1, "it.name.identifier");
            arrayList3.add(new Variable(variableType, strI1));
        }
        Method method = new Method(strM17197I, arrayList3, node, generatorHint);
        if (node.m17454iILiiLl()) {
            this.constructors.add(method);
        } else {
            this.methods.add(method);
        }
        this.methodAnnotations.clear();
    }
}
