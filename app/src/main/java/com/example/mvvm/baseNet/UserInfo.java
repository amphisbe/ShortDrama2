package com.example.mvvm.baseNet;

import com.example.mvvm.utils.MainConstant;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.internal.AnalyticsEvents;
import com.tapjoy.TJDeviceNetworkKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: d:\wangs\Desktop\apk\storymorph-apktodo.io\com.pointsculture.storymorph\classes4.dex */
@Metadata(d1 = {"\u0000)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b,\n\u0002\u0010\b\n\u0003\b¯\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0004\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010*\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010+\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010,\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010-\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010.\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010/\u001a\u000200\u0012\b\u00101\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u00102\u001a\u000200\u0012\b\u00103\u001a\u0004\u0018\u00010\u0003\u0012\b\u00104\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u00105\u001a\u000200\u0012\u0006\u00106\u001a\u000200\u0012\b\u00107\u001a\u0004\u0018\u00010\u0003\u0012\b\u00108\u001a\u0004\u0018\u00010\u0003\u0012\b\u00109\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b:\u0010;J\f\u0010¨\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010©\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010ª\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010«\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¬\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010®\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¯\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010°\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010±\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010²\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010³\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010´\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010µ\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¶\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010·\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¸\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¹\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010º\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010»\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¼\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010½\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¾\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¿\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010À\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Á\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Â\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ã\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ä\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Å\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Æ\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ç\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010È\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010É\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ê\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ë\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ì\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Í\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Î\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ï\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ð\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ñ\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ò\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ó\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010Ô\u0001\u001a\u000200HÆ\u0003J\f\u0010Õ\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010Ö\u0001\u001a\u000200HÆ\u0003J\f\u0010×\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ø\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\n\u0010Ù\u0001\u001a\u000200HÆ\u0003J\n\u0010Ú\u0001\u001a\u000200HÆ\u0003J\f\u0010Û\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ü\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010Ý\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008a\u0005\u0010Þ\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010/\u001a\u0002002\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u00102\u001a\u0002002\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u00105\u001a\u0002002\b\b\u0002\u00106\u001a\u0002002\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0017\u0010ß\u0001\u001a\u00030à\u00012\n\u0010á\u0001\u001a\u0005\u0018\u00010â\u0001HÖ\u0003J\n\u0010ã\u0001\u001a\u000200HÖ\u0001J\n\u0010ä\u0001\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010=\"\u0004\bA\u0010?R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010=\"\u0004\bC\u0010?R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010=\"\u0004\bE\u0010?R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010=\"\u0004\bG\u0010?R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010=\"\u0004\bI\u0010?R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010=\"\u0004\bK\u0010?R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010=\"\u0004\bM\u0010?R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010=\"\u0004\bO\u0010?R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010=\"\u0004\bQ\u0010?R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010=\"\u0004\bS\u0010?R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010=\"\u0004\bU\u0010?R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u0010=\"\u0004\bW\u0010?R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010=\"\u0004\bY\u0010?R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010=\"\u0004\b[\u0010?R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010=\"\u0004\b]\u0010?R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010=\"\u0004\b_\u0010?R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010=\"\u0004\ba\u0010?R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010=\"\u0004\bc\u0010?R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010=\"\u0004\be\u0010?R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010=\"\u0004\bg\u0010?R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010=\"\u0004\bi\u0010?R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010=\"\u0004\bk\u0010?R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010=\"\u0004\bm\u0010?R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010=\"\u0004\bo\u0010?R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010=\"\u0004\bq\u0010?R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010=\"\u0004\bs\u0010?R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010=\"\u0004\bu\u0010?R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010=\"\u0004\bw\u0010?R\u001c\u0010 \u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010=\"\u0004\by\u0010?R\u001c\u0010!\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010=\"\u0004\b{\u0010?R\u001c\u0010\"\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010=\"\u0004\b}\u0010?R\u001c\u0010#\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010=\"\u0004\b\u007f\u0010?R\u001e\u0010$\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010=\"\u0005\b\u0081\u0001\u0010?R\u001e\u0010%\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u0010=\"\u0005\b\u0083\u0001\u0010?R\u001e\u0010&\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010=\"\u0005\b\u0085\u0001\u0010?R\u001e\u0010'\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010=\"\u0005\b\u0087\u0001\u0010?R\u001e\u0010(\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u0010=\"\u0005\b\u0089\u0001\u0010?R\u001d\u0010)\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b)\u0010=\"\u0005\b\u008a\u0001\u0010?R\u001d\u0010*\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b*\u0010=\"\u0005\b\u008b\u0001\u0010?R\u001e\u0010+\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010=\"\u0005\b\u008d\u0001\u0010?R\u001d\u0010,\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b,\u0010=\"\u0005\b\u008e\u0001\u0010?R\u001e\u0010-\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008f\u0001\u0010=\"\u0005\b\u0090\u0001\u0010?R\u001e\u0010.\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010=\"\u0005\b\u0092\u0001\u0010?R\u001d\u0010/\u001a\u000200X\u0086\u000e¢\u0006\u0011\n\u0000\u001a\u0005\b/\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001e\u00101\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010=\"\u0005\b\u0097\u0001\u0010?R\u001e\u00102\u001a\u000200X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0098\u0001\u0010\u0093\u0001\"\u0006\b\u0099\u0001\u0010\u0095\u0001R\u001e\u00103\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0001\u0010=\"\u0005\b\u009b\u0001\u0010?R\u001e\u00104\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0001\u0010=\"\u0005\b\u009d\u0001\u0010?R\u001e\u00105\u001a\u000200X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009e\u0001\u0010\u0093\u0001\"\u0006\b\u009f\u0001\u0010\u0095\u0001R\u001e\u00106\u001a\u000200X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b \u0001\u0010\u0093\u0001\"\u0006\b¡\u0001\u0010\u0095\u0001R\u001e\u00107\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0001\u0010=\"\u0005\b£\u0001\u0010?R\u001e\u00108\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¤\u0001\u0010=\"\u0005\b¥\u0001\u0010?R\u001e\u00109\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¦\u0001\u0010=\"\u0005\b§\u0001\u0010?¨\u0006å\u0001"}, d2 = {"Lcom/example/mvvm/baseNet/UserInfo;", "Ljava/io/Serializable;", "userid", "", "nickname", AnalyticsEvents.PARAMETER_SHARE_DIALOG_CONTENT_PHOTO, MainConstant.GGC, "state", "restrictstate", "restricturl", "isshowrestrictpage", "balancegold", "todaygold", "totalgold", "parentflag", "weixinkefu", "todayGoldCustom", "balanceGoldCustom", "totalGoldCustom", "whatsappkefu", "messengerkefu", "emailkefu", "weixinkefuimg", MainConstant.WECHAT_BUSINESS, MainConstant.WHATSAPP_BUSINESS, "isreddot", TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE, "facebookopenid", "facebookname", "googleopenid", "googlename", MainConstant.FACEBOOKKEFU, "email", "country", "mobileRegionCode", "userAppToken", "isfristlogin", "guideurl", "modifyCountryUrl", "canBindingMobile", "pushState", "isShowRedHotCommcnd", "isShowRedHotReplyCommcnd", "newNicknameStatus", "isShowRedMyArticle", "sex", "birthday", "isRegister", "", "countryName", "whetherShow", "effectiveTime", "vipTime", "maturity", "showRed", "methodJump", "totalDiamonds", "couponCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUserid", "()Ljava/lang/String;", "setUserid", "(Ljava/lang/String;)V", "getNickname", "setNickname", "getPhoto", "setPhoto", "getGgc", "setGgc", "getState", "setState", "getRestrictstate", "setRestrictstate", "getRestricturl", "setRestricturl", "getIsshowrestrictpage", "setIsshowrestrictpage", "getBalancegold", "setBalancegold", "getTodaygold", "setTodaygold", "getTotalgold", "setTotalgold", "getParentflag", "setParentflag", "getWeixinkefu", "setWeixinkefu", "getTodayGoldCustom", "setTodayGoldCustom", "getBalanceGoldCustom", "setBalanceGoldCustom", "getTotalGoldCustom", "setTotalGoldCustom", "getWhatsappkefu", "setWhatsappkefu", "getMessengerkefu", "setMessengerkefu", "getEmailkefu", "setEmailkefu", "getWeixinkefuimg", "setWeixinkefuimg", "getWechatBusiness", "setWechatBusiness", "getWhatsAppBusiness", "setWhatsAppBusiness", "getIsreddot", "setIsreddot", "getMobile", "setMobile", "getFacebookopenid", "setFacebookopenid", "getFacebookname", "setFacebookname", "getGoogleopenid", "setGoogleopenid", "getGooglename", "setGooglename", "getFacebookkefu", "setFacebookkefu", "getEmail", "setEmail", "getCountry", "setCountry", "getMobileRegionCode", "setMobileRegionCode", "getUserAppToken", "setUserAppToken", "getIsfristlogin", "setIsfristlogin", "getGuideurl", "setGuideurl", "getModifyCountryUrl", "setModifyCountryUrl", "getCanBindingMobile", "setCanBindingMobile", "getPushState", "setPushState", "setShowRedHotCommcnd", "setShowRedHotReplyCommcnd", "getNewNicknameStatus", "setNewNicknameStatus", "setShowRedMyArticle", "getSex", "setSex", "getBirthday", "setBirthday", "()I", "setRegister", "(I)V", "getCountryName", "setCountryName", "getWhetherShow", "setWhetherShow", "getEffectiveTime", "setEffectiveTime", "getVipTime", "setVipTime", "getMaturity", "setMaturity", "getShowRed", "setShowRed", "getMethodJump", "setMethodJump", "getTotalDiamonds", "setTotalDiamonds", "getCouponCount", "setCouponCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component50", "component51", "component52", "component53", "component54", "copy", "equals", "", "other", "", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "kotlin_mvvm_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UserInfo implements Serializable {

    @Nullable
    private String balanceGoldCustom;

    @Nullable
    private String balancegold;

    @Nullable
    private String birthday;

    @Nullable
    private String canBindingMobile;

    @Nullable
    private String country;

    @Nullable
    private String countryName;

    @Nullable
    private String couponCount;

    @Nullable
    private String effectiveTime;

    @Nullable
    private String email;

    @Nullable
    private String emailkefu;

    @Nullable
    private String facebookkefu;

    @Nullable
    private String facebookname;

    @Nullable
    private String facebookopenid;

    @Nullable
    private String ggc;

    @Nullable
    private String googlename;

    @Nullable
    private String googleopenid;

    @Nullable
    private String guideurl;
    private int isRegister;

    @Nullable
    private String isShowRedHotCommcnd;

    @Nullable
    private String isShowRedHotReplyCommcnd;

    @Nullable
    private String isShowRedMyArticle;

    @Nullable
    private String isfristlogin;

    @Nullable
    private String isreddot;

    @Nullable
    private String isshowrestrictpage;
    private int maturity;

    @Nullable
    private String messengerkefu;

    @Nullable
    private String methodJump;

    @Nullable
    private String mobile;

    @Nullable
    private String mobileRegionCode;

    @Nullable
    private String modifyCountryUrl;

    @Nullable
    private String newNicknameStatus;

    @Nullable
    private String nickname;

    @Nullable
    private String parentflag;

    @Nullable
    private String photo;

    @Nullable
    private String pushState;

    @Nullable
    private String restrictstate;

    @Nullable
    private String restricturl;

    @Nullable
    private String sex;
    private int showRed;

    @Nullable
    private String state;

    @Nullable
    private String todayGoldCustom;

    @Nullable
    private String todaygold;

    @Nullable
    private String totalDiamonds;

    @Nullable
    private String totalGoldCustom;

    @Nullable
    private String totalgold;

    @Nullable
    private String userAppToken;

    @Nullable
    private String userid;

    @Nullable
    private String vipTime;

    @Nullable
    private String wechatBusiness;

    @Nullable
    private String weixinkefu;

    @Nullable
    private String weixinkefuimg;

    @Nullable
    private String whatsAppBusiness;

    @Nullable
    private String whatsappkefu;
    private int whetherShow;

    public UserInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @Nullable String str21, @Nullable String str22, @Nullable String str23, @Nullable String str24, @Nullable String str25, @Nullable String str26, @Nullable String str27, @Nullable String str28, @Nullable String str29, @Nullable String str30, @Nullable String str31, @Nullable String str32, @Nullable String str33, @Nullable String str34, @Nullable String str35, @Nullable String str36, @Nullable String str37, @Nullable String str38, @Nullable String str39, @Nullable String str40, @Nullable String str41, @Nullable String str42, @Nullable String str43, @Nullable String str44, int i, @Nullable String str45, int i2, @Nullable String str46, @Nullable String str47, int i3, int i4, @Nullable String str48, @Nullable String str49, @Nullable String str50) {
        this.userid = str;
        this.nickname = str2;
        this.photo = str3;
        this.ggc = str4;
        this.state = str5;
        this.restrictstate = str6;
        this.restricturl = str7;
        this.isshowrestrictpage = str8;
        this.balancegold = str9;
        this.todaygold = str10;
        this.totalgold = str11;
        this.parentflag = str12;
        this.weixinkefu = str13;
        this.todayGoldCustom = str14;
        this.balanceGoldCustom = str15;
        this.totalGoldCustom = str16;
        this.whatsappkefu = str17;
        this.messengerkefu = str18;
        this.emailkefu = str19;
        this.weixinkefuimg = str20;
        this.wechatBusiness = str21;
        this.whatsAppBusiness = str22;
        this.isreddot = str23;
        this.mobile = str24;
        this.facebookopenid = str25;
        this.facebookname = str26;
        this.googleopenid = str27;
        this.googlename = str28;
        this.facebookkefu = str29;
        this.email = str30;
        this.country = str31;
        this.mobileRegionCode = str32;
        this.userAppToken = str33;
        this.isfristlogin = str34;
        this.guideurl = str35;
        this.modifyCountryUrl = str36;
        this.canBindingMobile = str37;
        this.pushState = str38;
        this.isShowRedHotCommcnd = str39;
        this.isShowRedHotReplyCommcnd = str40;
        this.newNicknameStatus = str41;
        this.isShowRedMyArticle = str42;
        this.sex = str43;
        this.birthday = str44;
        this.isRegister = i;
        this.countryName = str45;
        this.whetherShow = i2;
        this.effectiveTime = str46;
        this.vipTime = str47;
        this.maturity = i3;
        this.showRed = i4;
        this.methodJump = str48;
        this.totalDiamonds = str49;
        this.couponCount = str50;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserid() {
        return this.userid;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTodaygold() {
        return this.todaygold;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTotalgold() {
        return this.totalgold;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getParentflag() {
        return this.parentflag;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getWeixinkefu() {
        return this.weixinkefu;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getTodayGoldCustom() {
        return this.todayGoldCustom;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getBalanceGoldCustom() {
        return this.balanceGoldCustom;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getTotalGoldCustom() {
        return this.totalGoldCustom;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getWhatsappkefu() {
        return this.whatsappkefu;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getMessengerkefu() {
        return this.messengerkefu;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getEmailkefu() {
        return this.emailkefu;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getWeixinkefuimg() {
        return this.weixinkefuimg;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getWechatBusiness() {
        return this.wechatBusiness;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getWhatsAppBusiness() {
        return this.whatsAppBusiness;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getIsreddot() {
        return this.isreddot;
    }

    @Nullable
    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getMobile() {
        return this.mobile;
    }

    @Nullable
    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getFacebookopenid() {
        return this.facebookopenid;
    }

    @Nullable
    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getFacebookname() {
        return this.facebookname;
    }

    @Nullable
    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getGoogleopenid() {
        return this.googleopenid;
    }

    @Nullable
    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getGooglename() {
        return this.googlename;
    }

    @Nullable
    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getFacebookkefu() {
        return this.facebookkefu;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPhoto() {
        return this.photo;
    }

    @Nullable
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getMobileRegionCode() {
        return this.mobileRegionCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getUserAppToken() {
        return this.userAppToken;
    }

    @Nullable
    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getIsfristlogin() {
        return this.isfristlogin;
    }

    @Nullable
    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getGuideurl() {
        return this.guideurl;
    }

    @Nullable
    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getModifyCountryUrl() {
        return this.modifyCountryUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getCanBindingMobile() {
        return this.canBindingMobile;
    }

    @Nullable
    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getPushState() {
        return this.pushState;
    }

    @Nullable
    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getIsShowRedHotCommcnd() {
        return this.isShowRedHotCommcnd;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGgc() {
        return this.ggc;
    }

    @Nullable
    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getIsShowRedHotReplyCommcnd() {
        return this.isShowRedHotReplyCommcnd;
    }

    @Nullable
    /* JADX INFO: renamed from: component41, reason: from getter */
    public final String getNewNicknameStatus() {
        return this.newNicknameStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getIsShowRedMyArticle() {
        return this.isShowRedMyArticle;
    }

    @Nullable
    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getSex() {
        return this.sex;
    }

    @Nullable
    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getBirthday() {
        return this.birthday;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final int getIsRegister() {
        return this.isRegister;
    }

    @Nullable
    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getCountryName() {
        return this.countryName;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final int getWhetherShow() {
        return this.whetherShow;
    }

    @Nullable
    /* JADX INFO: renamed from: component48, reason: from getter */
    public final String getEffectiveTime() {
        return this.effectiveTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component49, reason: from getter */
    public final String getVipTime() {
        return this.vipTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getState() {
        return this.state;
    }

    /* JADX INFO: renamed from: component50, reason: from getter */
    public final int getMaturity() {
        return this.maturity;
    }

    /* JADX INFO: renamed from: component51, reason: from getter */
    public final int getShowRed() {
        return this.showRed;
    }

    @Nullable
    /* JADX INFO: renamed from: component52, reason: from getter */
    public final String getMethodJump() {
        return this.methodJump;
    }

    @Nullable
    /* JADX INFO: renamed from: component53, reason: from getter */
    public final String getTotalDiamonds() {
        return this.totalDiamonds;
    }

    @Nullable
    /* JADX INFO: renamed from: component54, reason: from getter */
    public final String getCouponCount() {
        return this.couponCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRestrictstate() {
        return this.restrictstate;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRestricturl() {
        return this.restricturl;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIsshowrestrictpage() {
        return this.isshowrestrictpage;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBalancegold() {
        return this.balancegold;
    }

    @NotNull
    public final UserInfo copy(@Nullable String userid, @Nullable String nickname, @Nullable String photo, @Nullable String ggc, @Nullable String state, @Nullable String restrictstate, @Nullable String restricturl, @Nullable String isshowrestrictpage, @Nullable String balancegold, @Nullable String todaygold, @Nullable String totalgold, @Nullable String parentflag, @Nullable String weixinkefu, @Nullable String todayGoldCustom, @Nullable String balanceGoldCustom, @Nullable String totalGoldCustom, @Nullable String whatsappkefu, @Nullable String messengerkefu, @Nullable String emailkefu, @Nullable String weixinkefuimg, @Nullable String wechatBusiness, @Nullable String whatsAppBusiness, @Nullable String isreddot, @Nullable String mobile, @Nullable String facebookopenid, @Nullable String facebookname, @Nullable String googleopenid, @Nullable String googlename, @Nullable String facebookkefu, @Nullable String email, @Nullable String country, @Nullable String mobileRegionCode, @Nullable String userAppToken, @Nullable String isfristlogin, @Nullable String guideurl, @Nullable String modifyCountryUrl, @Nullable String canBindingMobile, @Nullable String pushState, @Nullable String isShowRedHotCommcnd, @Nullable String isShowRedHotReplyCommcnd, @Nullable String newNicknameStatus, @Nullable String isShowRedMyArticle, @Nullable String sex, @Nullable String birthday, int isRegister, @Nullable String countryName, int whetherShow, @Nullable String effectiveTime, @Nullable String vipTime, int maturity, int showRed, @Nullable String methodJump, @Nullable String totalDiamonds, @Nullable String couponCount) {
        return new UserInfo(userid, nickname, photo, ggc, state, restrictstate, restricturl, isshowrestrictpage, balancegold, todaygold, totalgold, parentflag, weixinkefu, todayGoldCustom, balanceGoldCustom, totalGoldCustom, whatsappkefu, messengerkefu, emailkefu, weixinkefuimg, wechatBusiness, whatsAppBusiness, isreddot, mobile, facebookopenid, facebookname, googleopenid, googlename, facebookkefu, email, country, mobileRegionCode, userAppToken, isfristlogin, guideurl, modifyCountryUrl, canBindingMobile, pushState, isShowRedHotCommcnd, isShowRedHotReplyCommcnd, newNicknameStatus, isShowRedMyArticle, sex, birthday, isRegister, countryName, whetherShow, effectiveTime, vipTime, maturity, showRed, methodJump, totalDiamonds, couponCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) other;
        return Intrinsics.areEqual(this.userid, userInfo.userid) && Intrinsics.areEqual(this.nickname, userInfo.nickname) && Intrinsics.areEqual(this.photo, userInfo.photo) && Intrinsics.areEqual(this.ggc, userInfo.ggc) && Intrinsics.areEqual(this.state, userInfo.state) && Intrinsics.areEqual(this.restrictstate, userInfo.restrictstate) && Intrinsics.areEqual(this.restricturl, userInfo.restricturl) && Intrinsics.areEqual(this.isshowrestrictpage, userInfo.isshowrestrictpage) && Intrinsics.areEqual(this.balancegold, userInfo.balancegold) && Intrinsics.areEqual(this.todaygold, userInfo.todaygold) && Intrinsics.areEqual(this.totalgold, userInfo.totalgold) && Intrinsics.areEqual(this.parentflag, userInfo.parentflag) && Intrinsics.areEqual(this.weixinkefu, userInfo.weixinkefu) && Intrinsics.areEqual(this.todayGoldCustom, userInfo.todayGoldCustom) && Intrinsics.areEqual(this.balanceGoldCustom, userInfo.balanceGoldCustom) && Intrinsics.areEqual(this.totalGoldCustom, userInfo.totalGoldCustom) && Intrinsics.areEqual(this.whatsappkefu, userInfo.whatsappkefu) && Intrinsics.areEqual(this.messengerkefu, userInfo.messengerkefu) && Intrinsics.areEqual(this.emailkefu, userInfo.emailkefu) && Intrinsics.areEqual(this.weixinkefuimg, userInfo.weixinkefuimg) && Intrinsics.areEqual(this.wechatBusiness, userInfo.wechatBusiness) && Intrinsics.areEqual(this.whatsAppBusiness, userInfo.whatsAppBusiness) && Intrinsics.areEqual(this.isreddot, userInfo.isreddot) && Intrinsics.areEqual(this.mobile, userInfo.mobile) && Intrinsics.areEqual(this.facebookopenid, userInfo.facebookopenid) && Intrinsics.areEqual(this.facebookname, userInfo.facebookname) && Intrinsics.areEqual(this.googleopenid, userInfo.googleopenid) && Intrinsics.areEqual(this.googlename, userInfo.googlename) && Intrinsics.areEqual(this.facebookkefu, userInfo.facebookkefu) && Intrinsics.areEqual(this.email, userInfo.email) && Intrinsics.areEqual(this.country, userInfo.country) && Intrinsics.areEqual(this.mobileRegionCode, userInfo.mobileRegionCode) && Intrinsics.areEqual(this.userAppToken, userInfo.userAppToken) && Intrinsics.areEqual(this.isfristlogin, userInfo.isfristlogin) && Intrinsics.areEqual(this.guideurl, userInfo.guideurl) && Intrinsics.areEqual(this.modifyCountryUrl, userInfo.modifyCountryUrl) && Intrinsics.areEqual(this.canBindingMobile, userInfo.canBindingMobile) && Intrinsics.areEqual(this.pushState, userInfo.pushState) && Intrinsics.areEqual(this.isShowRedHotCommcnd, userInfo.isShowRedHotCommcnd) && Intrinsics.areEqual(this.isShowRedHotReplyCommcnd, userInfo.isShowRedHotReplyCommcnd) && Intrinsics.areEqual(this.newNicknameStatus, userInfo.newNicknameStatus) && Intrinsics.areEqual(this.isShowRedMyArticle, userInfo.isShowRedMyArticle) && Intrinsics.areEqual(this.sex, userInfo.sex) && Intrinsics.areEqual(this.birthday, userInfo.birthday) && this.isRegister == userInfo.isRegister && Intrinsics.areEqual(this.countryName, userInfo.countryName) && this.whetherShow == userInfo.whetherShow && Intrinsics.areEqual(this.effectiveTime, userInfo.effectiveTime) && Intrinsics.areEqual(this.vipTime, userInfo.vipTime) && this.maturity == userInfo.maturity && this.showRed == userInfo.showRed && Intrinsics.areEqual(this.methodJump, userInfo.methodJump) && Intrinsics.areEqual(this.totalDiamonds, userInfo.totalDiamonds) && Intrinsics.areEqual(this.couponCount, userInfo.couponCount);
    }

    public int hashCode() {
        String str = this.userid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.nickname;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.photo;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.ggc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.state;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.restrictstate;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.restricturl;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.isshowrestrictpage;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.balancegold;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.todaygold;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.totalgold;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.parentflag;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.weixinkefu;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.todayGoldCustom;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.balanceGoldCustom;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.totalGoldCustom;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.whatsappkefu;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.messengerkefu;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.emailkefu;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.weixinkefuimg;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.wechatBusiness;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.whatsAppBusiness;
        int iHashCode22 = (iHashCode21 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.isreddot;
        int iHashCode23 = (iHashCode22 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.mobile;
        int iHashCode24 = (iHashCode23 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.facebookopenid;
        int iHashCode25 = (iHashCode24 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.facebookname;
        int iHashCode26 = (iHashCode25 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.googleopenid;
        int iHashCode27 = (iHashCode26 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.googlename;
        int iHashCode28 = (iHashCode27 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.facebookkefu;
        int iHashCode29 = (iHashCode28 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.email;
        int iHashCode30 = (iHashCode29 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.country;
        int iHashCode31 = (iHashCode30 + (str31 == null ? 0 : str31.hashCode())) * 31;
        String str32 = this.mobileRegionCode;
        int iHashCode32 = (iHashCode31 + (str32 == null ? 0 : str32.hashCode())) * 31;
        String str33 = this.userAppToken;
        int iHashCode33 = (iHashCode32 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.isfristlogin;
        int iHashCode34 = (iHashCode33 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.guideurl;
        int iHashCode35 = (iHashCode34 + (str35 == null ? 0 : str35.hashCode())) * 31;
        String str36 = this.modifyCountryUrl;
        int iHashCode36 = (iHashCode35 + (str36 == null ? 0 : str36.hashCode())) * 31;
        String str37 = this.canBindingMobile;
        int iHashCode37 = (iHashCode36 + (str37 == null ? 0 : str37.hashCode())) * 31;
        String str38 = this.pushState;
        int iHashCode38 = (iHashCode37 + (str38 == null ? 0 : str38.hashCode())) * 31;
        String str39 = this.isShowRedHotCommcnd;
        int iHashCode39 = (iHashCode38 + (str39 == null ? 0 : str39.hashCode())) * 31;
        String str40 = this.isShowRedHotReplyCommcnd;
        int iHashCode40 = (iHashCode39 + (str40 == null ? 0 : str40.hashCode())) * 31;
        String str41 = this.newNicknameStatus;
        int iHashCode41 = (iHashCode40 + (str41 == null ? 0 : str41.hashCode())) * 31;
        String str42 = this.isShowRedMyArticle;
        int iHashCode42 = (iHashCode41 + (str42 == null ? 0 : str42.hashCode())) * 31;
        String str43 = this.sex;
        int iHashCode43 = (iHashCode42 + (str43 == null ? 0 : str43.hashCode())) * 31;
        String str44 = this.birthday;
        int iHashCode44 = (((iHashCode43 + (str44 == null ? 0 : str44.hashCode())) * 31) + this.isRegister) * 31;
        String str45 = this.countryName;
        int iHashCode45 = (((iHashCode44 + (str45 == null ? 0 : str45.hashCode())) * 31) + this.whetherShow) * 31;
        String str46 = this.effectiveTime;
        int iHashCode46 = (iHashCode45 + (str46 == null ? 0 : str46.hashCode())) * 31;
        String str47 = this.vipTime;
        int iHashCode47 = (((((iHashCode46 + (str47 == null ? 0 : str47.hashCode())) * 31) + this.maturity) * 31) + this.showRed) * 31;
        String str48 = this.methodJump;
        int iHashCode48 = (iHashCode47 + (str48 == null ? 0 : str48.hashCode())) * 31;
        String str49 = this.totalDiamonds;
        int iHashCode49 = (iHashCode48 + (str49 == null ? 0 : str49.hashCode())) * 31;
        String str50 = this.couponCount;
        return iHashCode49 + (str50 != null ? str50.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "UserInfo(userid=" + this.userid + ", nickname=" + this.nickname + ", photo=" + this.photo + ", ggc=" + this.ggc + ", state=" + this.state + ", restrictstate=" + this.restrictstate + ", restricturl=" + this.restricturl + ", isshowrestrictpage=" + this.isshowrestrictpage + ", balancegold=" + this.balancegold + ", todaygold=" + this.todaygold + ", totalgold=" + this.totalgold + ", parentflag=" + this.parentflag + ", weixinkefu=" + this.weixinkefu + ", todayGoldCustom=" + this.todayGoldCustom + ", balanceGoldCustom=" + this.balanceGoldCustom + ", totalGoldCustom=" + this.totalGoldCustom + ", whatsappkefu=" + this.whatsappkefu + ", messengerkefu=" + this.messengerkefu + ", emailkefu=" + this.emailkefu + ", weixinkefuimg=" + this.weixinkefuimg + ", wechatBusiness=" + this.wechatBusiness + ", whatsAppBusiness=" + this.whatsAppBusiness + ", isreddot=" + this.isreddot + ", mobile=" + this.mobile + ", facebookopenid=" + this.facebookopenid + ", facebookname=" + this.facebookname + ", googleopenid=" + this.googleopenid + ", googlename=" + this.googlename + ", facebookkefu=" + this.facebookkefu + ", email=" + this.email + ", country=" + this.country + ", mobileRegionCode=" + this.mobileRegionCode + ", userAppToken=" + this.userAppToken + ", isfristlogin=" + this.isfristlogin + ", guideurl=" + this.guideurl + ", modifyCountryUrl=" + this.modifyCountryUrl + ", canBindingMobile=" + this.canBindingMobile + ", pushState=" + this.pushState + ", isShowRedHotCommcnd=" + this.isShowRedHotCommcnd + ", isShowRedHotReplyCommcnd=" + this.isShowRedHotReplyCommcnd + ", newNicknameStatus=" + this.newNicknameStatus + ", isShowRedMyArticle=" + this.isShowRedMyArticle + ", sex=" + this.sex + ", birthday=" + this.birthday + ", isRegister=" + this.isRegister + ", countryName=" + this.countryName + ", whetherShow=" + this.whetherShow + ", effectiveTime=" + this.effectiveTime + ", vipTime=" + this.vipTime + ", maturity=" + this.maturity + ", showRed=" + this.showRed + ", methodJump=" + this.methodJump + ", totalDiamonds=" + this.totalDiamonds + ", couponCount=" + this.couponCount + ")";
    }

    @Nullable
    public final String getBalanceGoldCustom() {
        return this.balanceGoldCustom;
    }

    @Nullable
    public final String getBalancegold() {
        return this.balancegold;
    }

    @Nullable
    public final String getBirthday() {
        return this.birthday;
    }

    @Nullable
    public final String getCanBindingMobile() {
        return this.canBindingMobile;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getCountryName() {
        return this.countryName;
    }

    @Nullable
    public final String getCouponCount() {
        return this.couponCount;
    }

    @Nullable
    public final String getEffectiveTime() {
        return this.effectiveTime;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getEmailkefu() {
        return this.emailkefu;
    }

    @Nullable
    public final String getFacebookkefu() {
        return this.facebookkefu;
    }

    @Nullable
    public final String getFacebookname() {
        return this.facebookname;
    }

    @Nullable
    public final String getFacebookopenid() {
        return this.facebookopenid;
    }

    @Nullable
    public final String getGgc() {
        return this.ggc;
    }

    @Nullable
    public final String getGooglename() {
        return this.googlename;
    }

    @Nullable
    public final String getGoogleopenid() {
        return this.googleopenid;
    }

    @Nullable
    public final String getGuideurl() {
        return this.guideurl;
    }

    @Nullable
    public final String getIsfristlogin() {
        return this.isfristlogin;
    }

    @Nullable
    public final String getIsreddot() {
        return this.isreddot;
    }

    @Nullable
    public final String getIsshowrestrictpage() {
        return this.isshowrestrictpage;
    }

    public final int getMaturity() {
        return this.maturity;
    }

    @Nullable
    public final String getMessengerkefu() {
        return this.messengerkefu;
    }

    @Nullable
    public final String getMethodJump() {
        return this.methodJump;
    }

    @Nullable
    public final String getMobile() {
        return this.mobile;
    }

    @Nullable
    public final String getMobileRegionCode() {
        return this.mobileRegionCode;
    }

    @Nullable
    public final String getModifyCountryUrl() {
        return this.modifyCountryUrl;
    }

    @Nullable
    public final String getNewNicknameStatus() {
        return this.newNicknameStatus;
    }

    @Nullable
    public final String getNickname() {
        return this.nickname;
    }

    @Nullable
    public final String getParentflag() {
        return this.parentflag;
    }

    @Nullable
    public final String getPhoto() {
        return this.photo;
    }

    @Nullable
    public final String getPushState() {
        return this.pushState;
    }

    @Nullable
    public final String getRestrictstate() {
        return this.restrictstate;
    }

    @Nullable
    public final String getRestricturl() {
        return this.restricturl;
    }

    @Nullable
    public final String getSex() {
        return this.sex;
    }

    public final int getShowRed() {
        return this.showRed;
    }

    @Nullable
    public final String getState() {
        return this.state;
    }

    @Nullable
    public final String getTodayGoldCustom() {
        return this.todayGoldCustom;
    }

    @Nullable
    public final String getTodaygold() {
        return this.todaygold;
    }

    @Nullable
    public final String getTotalDiamonds() {
        return this.totalDiamonds;
    }

    @Nullable
    public final String getTotalGoldCustom() {
        return this.totalGoldCustom;
    }

    @Nullable
    public final String getTotalgold() {
        return this.totalgold;
    }

    @Nullable
    public final String getUserAppToken() {
        return this.userAppToken;
    }

    @Nullable
    public final String getUserid() {
        return this.userid;
    }

    @Nullable
    public final String getVipTime() {
        return this.vipTime;
    }

    @Nullable
    public final String getWechatBusiness() {
        return this.wechatBusiness;
    }

    @Nullable
    public final String getWeixinkefu() {
        return this.weixinkefu;
    }

    @Nullable
    public final String getWeixinkefuimg() {
        return this.weixinkefuimg;
    }

    @Nullable
    public final String getWhatsAppBusiness() {
        return this.whatsAppBusiness;
    }

    @Nullable
    public final String getWhatsappkefu() {
        return this.whatsappkefu;
    }

    public final int getWhetherShow() {
        return this.whetherShow;
    }

    public final int isRegister() {
        return this.isRegister;
    }

    @Nullable
    public final String isShowRedHotCommcnd() {
        return this.isShowRedHotCommcnd;
    }

    @Nullable
    public final String isShowRedHotReplyCommcnd() {
        return this.isShowRedHotReplyCommcnd;
    }

    @Nullable
    public final String isShowRedMyArticle() {
        return this.isShowRedMyArticle;
    }

    public final void setBalanceGoldCustom(@Nullable String str) {
        this.balanceGoldCustom = str;
    }

    public final void setBalancegold(@Nullable String str) {
        this.balancegold = str;
    }

    public final void setBirthday(@Nullable String str) {
        this.birthday = str;
    }

    public final void setCanBindingMobile(@Nullable String str) {
        this.canBindingMobile = str;
    }

    public final void setCountry(@Nullable String str) {
        this.country = str;
    }

    public final void setCountryName(@Nullable String str) {
        this.countryName = str;
    }

    public final void setCouponCount(@Nullable String str) {
        this.couponCount = str;
    }

    public final void setEffectiveTime(@Nullable String str) {
        this.effectiveTime = str;
    }

    public final void setEmail(@Nullable String str) {
        this.email = str;
    }

    public final void setEmailkefu(@Nullable String str) {
        this.emailkefu = str;
    }

    public final void setFacebookkefu(@Nullable String str) {
        this.facebookkefu = str;
    }

    public final void setFacebookname(@Nullable String str) {
        this.facebookname = str;
    }

    public final void setFacebookopenid(@Nullable String str) {
        this.facebookopenid = str;
    }

    public final void setGgc(@Nullable String str) {
        this.ggc = str;
    }

    public final void setGooglename(@Nullable String str) {
        this.googlename = str;
    }

    public final void setGoogleopenid(@Nullable String str) {
        this.googleopenid = str;
    }

    public final void setGuideurl(@Nullable String str) {
        this.guideurl = str;
    }

    public final void setIsfristlogin(@Nullable String str) {
        this.isfristlogin = str;
    }

    public final void setIsreddot(@Nullable String str) {
        this.isreddot = str;
    }

    public final void setIsshowrestrictpage(@Nullable String str) {
        this.isshowrestrictpage = str;
    }

    public final void setMaturity(int i) {
        this.maturity = i;
    }

    public final void setMessengerkefu(@Nullable String str) {
        this.messengerkefu = str;
    }

    public final void setMethodJump(@Nullable String str) {
        this.methodJump = str;
    }

    public final void setMobile(@Nullable String str) {
        this.mobile = str;
    }

    public final void setMobileRegionCode(@Nullable String str) {
        this.mobileRegionCode = str;
    }

    public final void setModifyCountryUrl(@Nullable String str) {
        this.modifyCountryUrl = str;
    }

    public final void setNewNicknameStatus(@Nullable String str) {
        this.newNicknameStatus = str;
    }

    public final void setNickname(@Nullable String str) {
        this.nickname = str;
    }

    public final void setParentflag(@Nullable String str) {
        this.parentflag = str;
    }

    public final void setPhoto(@Nullable String str) {
        this.photo = str;
    }

    public final void setPushState(@Nullable String str) {
        this.pushState = str;
    }

    public final void setRegister(int i) {
        this.isRegister = i;
    }

    public final void setRestrictstate(@Nullable String str) {
        this.restrictstate = str;
    }

    public final void setRestricturl(@Nullable String str) {
        this.restricturl = str;
    }

    public final void setSex(@Nullable String str) {
        this.sex = str;
    }

    public final void setShowRed(int i) {
        this.showRed = i;
    }

    public final void setShowRedHotCommcnd(@Nullable String str) {
        this.isShowRedHotCommcnd = str;
    }

    public final void setShowRedHotReplyCommcnd(@Nullable String str) {
        this.isShowRedHotReplyCommcnd = str;
    }

    public final void setShowRedMyArticle(@Nullable String str) {
        this.isShowRedMyArticle = str;
    }

    public final void setState(@Nullable String str) {
        this.state = str;
    }

    public final void setTodayGoldCustom(@Nullable String str) {
        this.todayGoldCustom = str;
    }

    public final void setTodaygold(@Nullable String str) {
        this.todaygold = str;
    }

    public final void setTotalDiamonds(@Nullable String str) {
        this.totalDiamonds = str;
    }

    public final void setTotalGoldCustom(@Nullable String str) {
        this.totalGoldCustom = str;
    }

    public final void setTotalgold(@Nullable String str) {
        this.totalgold = str;
    }

    public final void setUserAppToken(@Nullable String str) {
        this.userAppToken = str;
    }

    public final void setUserid(@Nullable String str) {
        this.userid = str;
    }

    public final void setVipTime(@Nullable String str) {
        this.vipTime = str;
    }

    public final void setWechatBusiness(@Nullable String str) {
        this.wechatBusiness = str;
    }

    public final void setWeixinkefu(@Nullable String str) {
        this.weixinkefu = str;
    }

    public final void setWeixinkefuimg(@Nullable String str) {
        this.weixinkefuimg = str;
    }

    public final void setWhatsAppBusiness(@Nullable String str) {
        this.whatsAppBusiness = str;
    }

    public final void setWhatsappkefu(@Nullable String str) {
        this.whatsappkefu = str;
    }

    public final void setWhetherShow(int i) {
        this.whetherShow = i;
    }
}
